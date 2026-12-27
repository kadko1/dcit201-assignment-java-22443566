// Name: Kwaku Opoku Adomako
// Student ID: 22443566
// Question 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // fixed stipend
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}