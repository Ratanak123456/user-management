import controller.EmployeeController;
import db.EmployeeDb;
import mapper.EmployeeMapper;
import model.dao.EmployeeDao;
import model.dao.EmployeeDaoImpl;
import model.service.EmployeeService;
import model.service.EmployeeServiceImpl;
import view.EmployeeView;

public class App {
    public static void main(String[] args) {
        EmployeeDb employeeDb = new EmployeeDb();
        EmployeeDao employeeDao = new EmployeeDaoImpl(employeeDb);
        EmployeeMapper mapper = new EmployeeMapper();

        EmployeeService employeeService = new EmployeeServiceImpl(employeeDao, mapper);
        EmployeeView employeeView = new EmployeeView();

        EmployeeController employeeController = new EmployeeController(employeeView,employeeService);
        employeeController.run();
    }
}
