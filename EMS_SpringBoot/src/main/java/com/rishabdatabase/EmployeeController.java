package com.rishabdatabase;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import ch.qos.logback.core.net.SyslogOutputStream;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeInterface employeeInterface;

	private EmployeeService service;
	public EmployeeController(EmployeeService service, EmployeeInterface employeeInterface) {
		this.service = service;
		this.employeeInterface = employeeInterface;
	}
	
	// showAllEmployees
	@GetMapping
	public String showAllEmployees (Model model) {
		model.addAttribute("employees", service.getAllEmployee());
		return "list";
	}
	
	// addEmployeeForm
	@GetMapping("/add")
	public String addEmployeeForm(Model model) {
		model.addAttribute("employee",new Employee());
		return "add";
	}
	
	@PostMapping("/add")
	public String saveEmployee(@ModelAttribute Employee employee) {
		service.saveEmployee(employee);
		return "redirect:/employees";
	}
	
	@GetMapping("/edit/{id}")
	public String editEmployeeForm(@PathVariable Long id, Model model) {
		model.addAttribute("employee",service.getEmployeeById(id));
		System.out.println("HI");
		return "edit";
		
	}
	
	@PostMapping("/edit/{id}")
	public String updateEmployee(@PathVariable Long id, @ModelAttribute Employee employee) {
		employee.setId(id);
		service.saveEmployee(employee);
		return "redirect:/employees";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable Long id) {
		service.deleteEmployee(id);
		return "redirect:/employees";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
