// Thêm smartphone mới
function addNewSmartPhone(event) {

    // Ngăn form tải lại trang
    event.preventDefault();

    // Lấy dữ liệu từ form
    let producer = $('#producer').val();
    let model = $('#model').val();
    let price = Number($('#price').val());

    // Tạo đối tượng smartphone
    let newSmartphone = {
        producer: producer,
        model: model,
        price: price
    };

    // Gửi dữ liệu lên Spring Boot bằng AJAX
    $.ajax({
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        },

        type: "POST",

        data: JSON.stringify(newSmartphone),

        url: "/api/smartphones",

        success: function () {
            alert("Thêm smartphone thành công!");

            // Xóa dữ liệu trong form
            $('#producer').val('');
            $('#model').val('');
            $('#price').val('');

            // Hiển thị lại danh sách
            successHandler();
        },

        error: function (xhr) {
            console.log(xhr.responseText);
            alert("Thêm smartphone thất bại!");
        }
    });
}


// Hiển thị danh sách smartphone
function successHandler() {

    $.ajax({
        type: "GET",

        url: "/api/smartphones",

        success: function (data) {

            let content = '<table id="display-list" border="1"><tr>' +
                '<th>Producer</th>' +
                '<th>Model</th>' +
                '<th>Price</th>' +
                '<th>Delete</th>' +
                '</tr>';

            for (let i = 0; i < data.length; i++) {
                content += getSmartphone(data[i]);
            }

            content += "</table>";

            document.getElementById('smartphoneList').innerHTML = content;

            document.getElementById('smartphoneList').style.display = "block";

            document.getElementById('add-smartphone').style.display = "none";

            document.getElementById('title').style.display = "block";

            document.getElementById('display').style.display = "none";

            document.getElementById('display-create').style.display = "inline-block";
        },

        error: function (xhr) {
            console.log(xhr.responseText);
            alert("Không thể tải danh sách smartphone!");
        }
    });
}


// Hiển thị form thêm mới
function displayFormCreate() {

    document.getElementById('smartphoneList').style.display = "none";

    document.getElementById('add-smartphone').style.display = "block";

    document.getElementById('display-create').style.display = "none";

    document.getElementById('display').style.display = "inline-block";

    document.getElementById('title').style.display = "none";
}


// Tạo một dòng smartphone trong bảng
function getSmartphone(smartphone) {
    return `<tr>
                <td>${smartphone.producer}</td>
                <td>${smartphone.model}</td>
                <td>${smartphone.price}</td>
                <td class="btn">
                    <button class="deleteSmartphone"
                            onclick="deleteSmartphone(${smartphone.id})">
                        Delete
                    </button>
                </td>
            </tr>`;
}


// Xóa smartphone
function deleteSmartphone(id) {
    $.ajax({
        type: "DELETE",
        url: `/api/smartphones/${id}`,
        success: function () {
            alert("Xóa smartphone thành công!");
            successHandler();
        },
        error: function (xhr) {
            console.log(xhr.responseText);
            alert("Xóa smartphone thất bại!");
        }
    });
}