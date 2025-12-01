public class manager {

    Employee[] employees = new Employee[15]; 
    int c = 0; 

    public void add(Employee e) {
        if (c < 15) {
            employees[c] = e;
            c++;
        } else {
            System.out.println("عدد الموظفين ممتلئ");
        }
    }

    public Employee search(int id) {
        for (int i = 0; i < c; i++) {
            if (employees[i].getId() == id) {
                return employees[i];
            }
        }
        return null;
    }

    public boolean remove(int id) {
        for (int i = 0; i < c; i++) {
            if (employees[i].getId() == id) {

                employees[i] = employees[c - 1];
                employees[c - 1] = null;

                c--;
                return true;
            }
        }
        return false;
    }

    public void list() {
        if (c == 0) {
            System.out.println("لم تتم أضافة اي موظف بعد...!");
            return;
        }

        for (int i = 0; i < c; i++) {
            System.out.println(employees[i]);
        }
    }
}