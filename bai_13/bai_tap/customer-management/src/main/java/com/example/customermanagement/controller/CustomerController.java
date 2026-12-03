package com.example.customermanagement.controller;

import com.example.customermanagement.dto.CustomerDto;
import com.example.customermanagement.service.ICustomerService;
import jakarta.validation.Valid;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Locale;

@Controller
@RequestMapping("/")
public class CustomerController {
    private final ICustomerService customerService;
    private final MessageSource messageSource;


    public CustomerController(ICustomerService customerService, MessageSource messageSource) {
        this.customerService = customerService;
        this.messageSource = messageSource;
    }

    @GetMapping
    public String index(@RequestParam(defaultValue = "0") Integer page, @RequestParam(defaultValue = "6") Integer size, Model model) {
        Page<CustomerDto> customers = customerService.findAll(page, size);
        model.addAttribute("customers", customers);
        model.addAttribute("page", page);
        model.addAttribute("size", size);
        model.addAttribute("keyword", "");
        model.addAttribute("currentPage", "index");
        return "index";
    }

    @GetMapping("/search")
    public String search(@RequestParam(defaultValue = "") String keyword, @RequestParam(defaultValue = "0") Integer page, @RequestParam(defaultValue = "6") Integer size, Model model, Locale locale) {
        Page<CustomerDto> customers = customerService.findByName(keyword, page, size);
        model.addAttribute("customers", customers);
        model.addAttribute("page", page);
        model.addAttribute("size", size);
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentPage", "index");
        return "index";
    }

    @GetMapping("/{id}/update")
    public String showUpdate(@PathVariable("id") Long id, Model model, Locale locale) {
        CustomerDto customer = customerService.findById(id).orElseThrow(() -> new IllegalArgumentException(messageSource.getMessage("customer.notFound", null, locale)));
        model.addAttribute("customer", customer);
        return "update";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("customer") CustomerDto customer, BindingResult bindingResult, Locale locale, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "update";
        }
        boolean result = customerService.update(customer);
        if (!result) {
            throw new IllegalStateException(messageSource.getMessage( "customer.updateFailed", null, locale));
        }
        redirectAttributes.addFlashAttribute("success", messageSource.getMessage("customer.updateSuccess", null, locale));
        return "redirect:/";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("customer", new CustomerDto());
        return "add";
    }

    @PostMapping("/add")
    public String create(@Valid @ModelAttribute("customer") CustomerDto customer, BindingResult bindingResult, RedirectAttributes redirectAttributes, Locale locale) {
        if (bindingResult.hasErrors()) {
            return "add";
        }
        boolean result = customerService.save(customer);
        if (!result) {
            throw new IllegalStateException(messageSource.getMessage("customer.addFailed", null, locale));
        }
        redirectAttributes.addFlashAttribute("success", messageSource.getMessage("customer.addSuccess", null, locale));
        return "redirect:/";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes, Locale locale) {
        if (!customerService.findById(id).isPresent()) {
            throw new IllegalArgumentException(messageSource.getMessage("error.notFound", null, locale));
        }
        boolean result = customerService.deleteById(id);
        if (!result) {
            throw new IllegalStateException(messageSource.getMessage("customer.deleteFailed", null, locale));
        }
        redirectAttributes.addFlashAttribute("success", messageSource.getMessage("customer.deleteSuccess", null, locale));
        return "redirect:/";
    }

}
