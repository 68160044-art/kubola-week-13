class Person6 {
    private int id;
    private String firstname;
    private String lastname;

    public void setId(int i) { id = i; }
    public int getId() { return id; }

    public void setFirstname(String f) { firstname = f; }
    public String getFirstname() { return firstname; }

    public void setLastname(String l) { lastname = l; }
    public String getLastname() { return lastname; }

    public String toString() {
        return id + " " + firstname + " " + lastname;
    }
}

class Employee6 extends Person6 {
    private double salary;

    public void setSalary(double s) { salary = s; }
    public double getSalary() { return salary; }

    public String toString() {
        return super.toString() + " " + salary;
    }
}

class Customer6 extends Person6 {
    private String tel;

    public void setTel(String t) { tel = t; }
    public String getTel() { return tel; }

    public String toString() {
        return super.toString() + " " + tel;
    }
}

public class Test6 {
    public static void main(String[] args) {

        Employee6 e1 = new Employee6();
        Customer6 c1 = new Customer6();

        e1.setId(111);
        e1.setFirstname("Robert");
        e1.setLastname("Peterson");
        e1.setSalary(20000);

        c1.setId(101);
        c1.setFirstname("Jane");
        c1.setLastname("Smith");
        c1.setTel("0879208767");

        System.out.println(c1);
        System.out.println(e1);
    }
}
