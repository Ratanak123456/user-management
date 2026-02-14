package controller;

import dto.EmployeeCreateDto;
import dto.EmployeeUpdateRequest;
import dto.PaginatedResponse;
import exception.EmployeeException;
import model.service.EmployeeService;
import view.EmployeeView;

import java.util.Scanner;

public class EmployeeController {
    private final EmployeeView employeeView;
    private final EmployeeService employeeService;
    private static final Scanner scanner = new Scanner(System.in);

    // Pagination state
    private int currentPage = 1;
    private int currentPageSize = 5;

    public EmployeeController(EmployeeView employeeView, EmployeeService employeeService) {
        this.employeeView = employeeView;
        this.employeeService = employeeService;
    }

    public void createEmployee(){
        EmployeeCreateDto createDto = employeeView.displayCreateRequest();
        try {
            employeeView.displaySingleEmployee(employeeService.createEmployee(createDto));
        } catch (EmployeeException e) {
            employeeView.displayError(e.getMessage());
        }
    }

    // This method is kept for completeness, but not directly used in the menu.
    // It can be called if needed elsewhere.
    public void getAllEmployees(){
        employeeView.displayAllEmployees(employeeService.getAllEmployees());
    }

    private void fetchAndDisplayPage(int pageNumber, int pageSize) {
        try {
            PaginatedResponse<dto.EmployeeResponse> response =
                    employeeService.getAllEmployeesPaginated(pageNumber, pageSize);
            employeeView.displayPaginatedEmployees(response);
            currentPage = response.pageNumber(); // in case service adjusted it
        } catch (Exception e) {
            employeeView.displayError(e.getMessage());
        }
    }

    public void navigateEmployees() {
        // Reset to first page if needed, but keep current page size
        currentPage = 1;

        boolean navigating = true;
        while (navigating) {
            fetchAndDisplayPage(currentPage, currentPageSize);

            System.out.println("\n--- Pagination Navigation ---");
            System.out.println("1. Next page");
            System.out.println("2. Previous page");
            System.out.println("3. Go to specific page");
            System.out.println("4. Change page size");
            System.out.println("0. Exit to main menu");
            System.out.print("Choose option: ");

            String input = scanner.nextLine();
            int option;
            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                employeeView.displayError("Invalid option. Please enter a number.");
                continue;
            }

            switch (option) {
                case 1:
                    currentPage++;
                    break;
                case 2:
                    if (currentPage > 1) {
                        currentPage--;
                    } else {
                        System.out.println("Already on first page.");
                    }
                    break;
                case 3:
                    System.out.print("Enter page number: ");
                    try {
                        int newPage = Integer.parseInt(scanner.nextLine());
                        if (newPage >= 1) {
                            currentPage = newPage;
                        } else {
                            System.out.println("Page number must be at least 1.");
                        }
                    } catch (NumberFormatException e) {
                        employeeView.displayError("Invalid page number.");
                    }
                    break;
                case 4:
                    System.out.print("Enter new page size (e.g., 5, 10, 15): ");
                    try {
                        int newSize = Integer.parseInt(scanner.nextLine());
                        if (newSize > 0) {
                            currentPageSize = newSize;
                            currentPage = 1; // reset to first page with new size
                        } else {
                            System.out.println("Page size must be positive.");
                        }
                    } catch (NumberFormatException e) {
                        employeeView.displayError("Invalid page size.");
                    }
                    break;
                case 0:
                    navigating = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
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
                case 2 -> navigateEmployees();   // Now option 2 is the paginated employee list
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 0 -> {
                    System.out.println("Exit");
                    System.exit(0);
                }
                default -> System.out.println("Invalid option. Please choose again.");
            }
        }
    }
}