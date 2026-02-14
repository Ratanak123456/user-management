package controller;

import dto.EmployeeCreateDto;
import dto.EmployeeUpdateRequest;
import exception.EmployeeException;
import model.service.EmployeeService;
import view.EmployeeView;

import java.util.Scanner;

public class EmployeeController {
    private final EmployeeView employeeView;
    private final EmployeeService employeeService;
    private static final Scanner scanner = new Scanner(System.in);

    public EmployeeController(EmployeeView employeeView, EmployeeService employeeService) {
        this.employeeView = employeeView;
        this.employeeService = employeeService;
    }

    public void createEmployee(){
        EmployeeCreateDto createDto= employeeView.displayCreateRequest();
        try {
            employeeView.displaySingleEmployee(employeeService.createEmployee(createDto));
        } catch (EmployeeException e) {
            employeeView.displayError(e.getMessage());
        }
    }

    public void getAllEmployees(){
        employeeView.displayAllEmployees(employeeService.getAllEmployees());
    }

    public void updateEmployee() {
        System.out.print("[+] Enter Employee ID to Update: ");
        Long id = Long.parseLong(scanner.nextLine());
        EmployeeUpdateRequest updateRequest = employeeView.displayUpdateRequest();
        try {
            employeeView.displaySingleEmployee(employeeService.updateEmployee(id, updateRequest));
        } catch (EmployeeException e) {
            employeeView.displayError(e.getMessage());
        }
    }

    public void deleteEmployee() {
        System.out.print("[+] Enter Employee ID to Delete: ");
        Long id = Long.parseLong(scanner.nextLine());
        employeeService.deleteEmployee(id);
        System.out.println("Employee with ID " + id + " deleted successfully.");
    }

    public void run(){
        while (true){
            int option = employeeView.showMenuAndGetOption();

            switch (option){
                case 1 -> createEmployee();
                case 2 -> getAllEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 0 -> {
                    System.out.println("Exit");
                    System.exit(0);
                }
            }
        }
    }

}
