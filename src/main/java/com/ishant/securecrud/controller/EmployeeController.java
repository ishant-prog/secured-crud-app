package com.ishant.securecrud.controller;

import com.ishant.securecrud.model.Employee;
import com.ishant.securecrud.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Secured CRUD routes - every URL under /employees requires login. */
@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    // READ (list)
    @GetMapping
    public String list(Model model) {
        model.addAttribute("employees", repository.findAll());
        return "employees/list";
    }

    // CREATE (form)
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("title", "Add Employee");
        return "employees/form";
    }

    // CREATE / UPDATE (submit)
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("employee") Employee employee,
                       BindingResult result, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("title", employee.getId() == null ? "Add Employee" : "Edit Employee");
            return "employees/form";
        }
        repository.save(employee);
        ra.addFlashAttribute("message", "Employee saved successfully.");
        return "redirect:/employees";
    }

    // UPDATE (form)
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return repository.findById(id).map(emp -> {
            model.addAttribute("employee", emp);
            model.addAttribute("title", "Edit Employee");
            return "employees/form";
        }).orElseGet(() -> {
            ra.addFlashAttribute("error", "Employee not found.");
            return "redirect:/employees";
        });
    }

    // DELETE (ADMIN only - enforced in SecurityConfig)
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        repository.deleteById(id);
        ra.addFlashAttribute("message", "Employee deleted.");
        return "redirect:/employees";
    }
}
