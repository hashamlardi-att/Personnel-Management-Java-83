import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        manager m = new manager();

        while (true) {
            System.out.println("\n===== ادارة شؤون الموظفين =====");
            System.out.println("+. لتسجيل موظف جديد");
            System.out.println("#. للبحث عن موظف");
            System.out.println("-. لحذف موظف ");
            System.out.println("&. لطللب القائمة الكاملة للموظفين");
            System.out.println("^. للخروج");
            System.out.print("أختر: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "+":
                    System.out.print("قم بادخال رقم المعرف  الجديد........»»»    ");
                    int id = sc.nextInt();

                    sc.nextLine();  
                    System.out.print("قم بأدخال الاسم ....... »»»     ");
                    String name = sc.nextLine();
                    System.out.print("قم بأدخال القسم الذي يعمل فيه..........»»»    ");
                    String department = sc.nextLine();
                    System.out.print("قم بأدخال الراتب الشهري .......»»»       ");
                    double salary = sc.nextDouble();

                    m.add(new Employee(id, name, department, salary));
                    break;

                case "#":
                    System.out.print("قم بادخال رقم المعرف  للبحث-------------»»    ");
                    int searchId = sc.nextInt();
                    Employee found = m.search(searchId);

                    if (found != null)
                        System.out.println(found);
                    else
                        System.out.println("!!!.........لم يتم ايجاد الموظف..........!!!");
                    break;

                case "-":
                    System.out.print("قم بادخال رقم المعرف للحذف----------.");
                    int removeId = sc.nextInt();

                    if (m.remove(removeId))
                        System.out.println("------------تم الحذف");
                    else
                        System.out.println("!!!.........لم يتم ايجاد الموظف..........!!!");
                    break;

                case "&":
                    m.list();
                    break;

                case "^":
                    System.out.println("......تم تسجيل الخروج!......");
                    return;

                default:
                    System.out.println(" تم الإجراء بنجاح");
            }
        }
    }
}