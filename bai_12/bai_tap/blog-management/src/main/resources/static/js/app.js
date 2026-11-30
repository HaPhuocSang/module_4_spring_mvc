
// ==========================================
// 1. XỬ LÝ MODAL XÁC NHẬN XÓA
// ==========================================

(() => {
    const modal = document.getElementById("deleteModal");
    if (!modal) return;
    let targetForm = null;
    const message = document.getElementById("deleteMessage");
    const cancelButton = document.getElementById("cancelDelete");
    const confirmButton = document.getElementById("confirmDelete");

    // Đóng Modal
    const closeModal = () => {
        modal.classList.remove("show");
        targetForm = null;
    };

    // Bắt sự kiện click nút Xóa
    document.addEventListener("click", event => {
        const button = event.target.closest(".js-delete");
        if (!button) return;
        targetForm = document.getElementById(button.dataset.form);
        if (!targetForm) return;
        const name = button.dataset.name || "mục này";
        message.textContent = `Bạn có chắc chắn muốn xóa "${name}" không? Hành động này không thể hoàn tác.`;
        modal.classList.add("show");
    });

    // Nhấn Hủy
    if (cancelButton) {
        cancelButton.addEventListener("click", closeModal);
    }

    // Nhấn Xác nhận xóa
    if (confirmButton) {
        confirmButton.addEventListener("click", () => {
            if (targetForm) {
                targetForm.submit();
            }
        });
    }

    // Nhấn ra ngoài Modal
    modal.addEventListener("click", event => {
        if (event.target === modal) {
            closeModal();
        }
    });

    // Nhấn phím ESC
    document.addEventListener("keydown", event => {
        if (event.key === "Escape") {
            closeModal();
        }
    });
})();

// ==========================================
// 2. TÌM KIẾM AJAX VÀ TẢI THÊM BÀI VIẾT
// ==========================================

(() => {
    // Lấy các phần tử HTML
    const searchForm = document.getElementById("searchForm");
    const keywordInput = document.getElementById("keyword");
    const blogList = document.getElementById("blogList");
    const loadMoreBtn = document.getElementById("loadMoreBtn");
    const emptyState = document.getElementById("emptyState");
    const blogCount = document.getElementById("blogCount");

    if (!searchForm || !keywordInput || !blogList || !loadMoreBtn) return;

    // Lấy đường dẫn từ HTML
    const apiUrl = blogList.dataset.apiUrl;
    const baseUrl = blogList.dataset.baseUrl;

    // Các biến quản lý phân trang
    let currentPage = 1;
    const pageSize = 20;
    let currentKeyword = "";
    let currentRequest = null;
    let isLoading = false;

    // ==========================================
    // 3. CHUYỂN DỮ LIỆU THÀNH HTML AN TOÀN
    // ==========================================

    function escapeHtml(value) {
        return String(value ?? "").replace(/[&<>"']/g, char => ({
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#039;"
        })[char]);
    }

    // ==========================================
    // 4. ĐỊNH DẠNG NGÀY THÁNG
    // ==========================================

    function formatDate(date) {
        if (!date) return "Chưa cập nhật";
        const value = new Date(date);
        if (isNaN(value.getTime())) return "Chưa cập nhật";
        return value.toLocaleString("vi-VN");
    }

    // ==========================================
    // 5. TẠO GIAO DIỆN CHO MỘT BÀI VIẾT
    // ==========================================

    function createBlogCard(blog, index) {
        const id = encodeURIComponent(blog.id);
        const title = escapeHtml(blog.title);
        const content = escapeHtml(blog.content);
        const categoryName = escapeHtml(blog.categoryName);
        const name = escapeHtml(blog.title);
        const detailUrl = `${baseUrl}${id}/detail`;
        const editUrl = `${baseUrl}${id}/edit`;
        const formId = `delete-blog-${id}`;

        return `
            <article class="blog-card">
                <div class="card-top">
                    <span class="card-number">#${index}</span>
                    <span class="category-pill">${categoryName}</span>
                </div>
                <h3><a href="${detailUrl}">${title}</a></h3>
                <p class="excerpt">${content.length > 145 ? content.substring(0, 145) + "..." : content}</p>
                <div class="card-footer">
                    <span>◷ ${escapeHtml(formatDate(blog.createdAt))}</span>
                    <a href="${detailUrl}">Đọc tiếp →</a>
                </div>
                <div class="card-actions">
                    <a href="${editUrl}">Chỉnh sửa</a>
                    <form id="${formId}" action="${baseUrl}delete" method="post">
                        <input type="hidden" name="id" value="${id}">
                        <button type="button" class="link-danger js-delete" data-form="${formId}" data-name="${name}">Xóa</button>
                    </form>
                </div>
            </article>
        `;
    }

    // ==========================================
    // 6. GỌI AJAX LẤY DANH SÁCH BÀI VIẾT
    // ==========================================

    function fetchBlogs(reset = false) {
        if (isLoading && !reset) return;

        // Hủy request cũ khi tìm kiếm mới
        if (reset && currentRequest) {
            currentRequest.abort();
            currentRequest = null;
            isLoading = false;
        }

        // Đặt lại danh sách khi tìm kiếm
        if (reset) {
            currentPage = 0;
            blogList.innerHTML = "";
            blogList.style.display = "grid";
            emptyState.style.display = "none";
            loadMoreBtn.style.display = "inline-block";
        }

        isLoading = true;
        loadMoreBtn.disabled = true;
        loadMoreBtn.textContent = "Đang tải...";

        // Gửi AJAX request
        const request = $.ajax({
            url: apiUrl,
            type: "GET",
            dataType: "json",
            data: {
                keyword: currentKeyword,
                page: currentPage,
                size: pageSize,
                direction: "desc"
            },
            success: function (data) {
                if (currentRequest !== request) return;

                // Kiểm tra danh sách rỗng
                if (reset && data.content.length === 0) {
                    emptyState.style.display = "block";
                    blogList.style.display = "none";
                } else {
                    emptyState.style.display = "none";
                    blogList.style.display = "grid";

                    // Duyệt qua từng bài viết
                    data.content.forEach((blog, index) => {
                        const html = createBlogCard(blog, currentPage * pageSize + index + 1);
                        $(blogList).append(html);
                    });
                }

                // Cập nhật tổng số bài viết
                if (blogCount) {
                    blogCount.textContent = data.totalElements + " bài viết";
                }

                // Kiểm tra còn bài viết không
                if (data.last || data.content.length === 0) {
                    loadMoreBtn.style.display = "none";
                } else {
                    loadMoreBtn.style.display = "inline-block";
                }

                // Chuyển sang trang tiếp theo
                currentPage++;
            },
            error: function (xhr, status) {
                if (status !== "abort") {
                    alert("Có lỗi xảy ra khi tải bài viết!");
                }
            },
            complete: function () {
                if (currentRequest !== request) return;
                isLoading = false;
                currentRequest = null;
                loadMoreBtn.disabled = false;
                loadMoreBtn.textContent = "Tải thêm";
            }
        });

        currentRequest = request;
    }

    // ==========================================
    // 7. TÌM KIẾM KHI SUBMIT FORM
    // ==========================================

    searchForm.addEventListener("submit", event => {
        event.preventDefault();
        currentKeyword = keywordInput.value.trim();
        fetchBlogs(true);
    });

    // ==========================================
    // 8. TẢI THÊM BÀI VIẾT
    // ==========================================

    loadMoreBtn.addEventListener("click", () => {
        fetchBlogs(false);
    });
})();
