package com.example.demo.securityproj1.controller;

import com.example.demo.securityproj1.entity.Employee;
import com.example.demo.securityproj1.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RestController
@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService)
    {
        this.employeeService = employeeService;
    }

//    @GetMapping
//    public List<Employee> getAllEmployees()
//    {
//        return employeeService.getAllEmployees();
//    }

    @GetMapping("/list")
    public String getAllEmployees(Model theModel)
    {
        List<Employee> theEmployees = employeeService.getAllEmployees();
        theModel.addAttribute("employees", theEmployees);
        return "employees/list-employees";
    }

    @GetMapping("/{employeeId}")
    public Employee getEmployeeById(@PathVariable Integer employeeId)
    {
        return employeeService.getEmployeeById(employeeId);
    }

    @GetMapping("/showFormForAdd")
    public String showFormForAdd(Model theModel)
    {
        Employee theEmployee = new Employee();
        theModel.addAttribute("employee", theEmployee);
        return "employees/employee-form";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee)
    {
        employeeService.createEmployee(employee);

        // use a redirect to prevent duplicate submissions
        return "redirect:/employees/list";
    }

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee)
    {
        return employeeService.createEmployee(employee);
    }

    @GetMapping("showFormForUpdate")
    public String showFormForUpdate(@RequestParam("employeeId") int theId, Model theModel)
    {
        // Find the employee to be updated
        Employee theEmployee = employeeService.getEmployeeById(theId);

        // Set this employee as a model attribute to pre-populate the form
        theModel.addAttribute("employee", theEmployee);

        return "employees/employee-form";
    }

    @PutMapping("/{employeeId}")
    public Employee updateEmployee(@PathVariable Integer employeeId, @RequestBody Employee employee)
    {
        return employeeService.updateEmployee(employeeId, employee);
    }

    @GetMapping("/delete")      //Notice that this is GetMapping and not DeleteMapping
    public String deleteEmployee(@RequestParam("employeeId") int empId)
    {
        //Employee theEmployee = employeeService.getEmployeeById(empId);  // no need to GET the employee by id, simply delete by id
        employeeService.deleteEmployee(empId);

        //Simply redirect to employees list;
        return "redirect:/employees/list";     // This kind of redirect redirects to the above code in controller where /list is mapped.
    }

    @DeleteMapping("/{employeeId}")
    public void deleteEmployee(@PathVariable Integer employeeId)
    {
        employeeService.deleteEmployee(employeeId);
    }
}
