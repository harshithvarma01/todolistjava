package factory;

import dao.ToDoDAO;
import dao.ToDoDAOImpl;

public class ToDoDAOFactory {

    // Static method to get ToDoDAO instance
    public static ToDoDAO getToDoDAOInstance() {
        return new ToDoDAOImpl();
    }
}