package view;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;
import dto.EmployeeUpdateRequest;
import dto.PaginatedResponse;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class EmployeeView {
    private final static Scanner scanner = new Scanner(System.in);

    private static final BorderStyle DEFAULT_BORDER = BorderStyle.UNICODE_BOX_DOUBLE_BORDER;

    public EmployeeCreateDto displayCreateRequest(){
        System.out.print("[+] Enter Full Name: ");
        String fullName = scanner.nextLine();

        System.out.print("[+] Enter Salary: ");
        Double salary = null;
        try {
            salary = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Error: Invalid salary format. Please enter a valid number.");
            return displayCreateRequest();
        }

        System.out.print("[+] Enter Hire Date (yyyy-mm-dd): ");
        LocalDate hireDate = null;
        try {
            String hireDateStr = scanner.nextLine();
            String[] date = hireDateStr.split("-");
            int year = Integer.parseInt(date[0]);
            int month = Integer.parseInt(date[1]);
            int day = Integer.parseInt(date[2]);
            hireDate = LocalDate.of(year, month, day);
        } catch (Exception e) {
            System.err.println("Error: Invalid date format. Please use yyyy-mm-dd.");
            return displayCreateRequest();
        }

        System.out.print("[+] Enter Birth Date (yyyy-mm-dd): ");
        LocalDate birthDate = null;
        try {
            String birthDateStr = scanner.nextLine();
            String[] birthDateArr = birthDateStr.split("-");
            int birthYear = Integer.parseInt(birthDateArr[0]);
            int birthMonth = Integer.parseInt(birthDateArr[1]);
            int birthDay = Integer.parseInt(birthDateArr[2]);
            birthDate = LocalDate.of(birthYear, birthMonth, birthDay);
        } catch (Exception e) {
            System.err.println("Error: Invalid date format. Please use yyyy-mm-dd.");
            return displayCreateRequest();
        }

        return new EmployeeCreateDto(fullName, salary, hireDate, birthDate);
    }

    public void displaySingleEmployee(EmployeeResponse employeeResponse){
        Table table = new Table(2, DEFAULT_BORDER);

        CellStyle headerStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        CellStyle labelStyle = new CellStyle(CellStyle.HorizontalAlign.right);
        CellStyle valueStyle = new CellStyle(CellStyle.HorizontalAlign.left);

        table.addCell(
                " Employee INFORMATION ",
                headerStyle,
                2
        );

        table.addCell(" ID ", labelStyle);
        table.addCell(employeeResponse.id().toString(), valueStyle);

        table.addCell(" Full Name ", labelStyle);
        table.addCell(employeeResponse.fullName(), valueStyle);

        table.addCell(" Salary ", labelStyle);
        table.addCell("$" + String.format("%,.2f", employeeResponse.salary()), valueStyle);

        table.addCell(" Hire Date ", labelStyle);
        table.addCell(employeeResponse.hireDate().toString(), valueStyle);

        System.out.println(table.render());
    }

    public void displayAllEmployees(List<EmployeeResponse> employees) {
        Table table = new Table(4, DEFAULT_BORDER);

        CellStyle headerStyle = new CellStyle(CellStyle.HorizontalAlign.center);

        table.addCell(" ID ", headerStyle);
        table.addCell(" Full Name ", headerStyle);
        table.addCell(" Salary ", headerStyle);
        table.addCell(" Hire Date ", headerStyle);

        CellStyle dataStyle = new CellStyle(CellStyle.HorizontalAlign.center);

        for (EmployeeResponse employee : employees) {
            table.addCell(employee.id().toString(), dataStyle);
            table.addCell(employee.fullName(), dataStyle);
            table.addCell("$" + String.format("%,.2f", employee.salary()), dataStyle);
            table.addCell(employee.hireDate().toString(), dataStyle);
        }

        System.out.println(table.render());
    }

    public void displayPaginatedEmployees(PaginatedResponse<EmployeeResponse> response) {
        System.out.println("\n--- Page " + response.pageNumber() + " of " + response.totalPages() +
                " (Total Employees: " + response.totalElements() + ") ---");
        displayAllEmployees(response.content());
        System.out.println("----------------------------------------");
    }

    public EmployeeUpdateRequest displayUpdateRequest(){
        System.out.print("[+] Enter New Full Name: ");
        String fullName = scanner.nextLine();

        System.out.print("[+] Enter New Salary: ");
        Double salary = null;
        try {
            salary = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Error: Invalid salary format. Please enter a valid number.");
            return displayUpdateRequest();
        }

        return new EmployeeUpdateRequest(fullName, salary);
    }

    public void displayError(String message){
        System.err.println("Error: " + message);
    }

    public int showMenuAndGetOption(){
        Table menuTable = new Table(1, BorderStyle.UNICODE_BOX);
        CellStyle menuStyle = new CellStyle(CellStyle.HorizontalAlign.left);

        menuTable.addCell(" Employee Management System ",
                new CellStyle(CellStyle.HorizontalAlign.center));
        menuTable.addCell("1. Create Employee", menuStyle);
        menuTable.addCell("2. View Employees (Paginated)", menuStyle);  // updated description
        menuTable.addCell("3. Update Employee", menuStyle);
        menuTable.addCell("4. Delete Employee", menuStyle);
        menuTable.addCell("0. Exit", menuStyle);

        System.out.println(menuTable.render());
        System.out.print("Choose an option: ");

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Error: Invalid option. Please enter a number.");
            return showMenuAndGetOption();
        }
    }
}