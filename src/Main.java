import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static ArrayList<Student> studentList = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("================ MENU ===============");
            System.out.println("1. Nhap danh sach sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo ten");
            System.out.println("4. Phan loai sinh vien theo GPA");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("===================================");
            System.out.println("Lua chon cua ban: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        inputStudents(scanner);
                        break;
                    case 2:
                        displayStudents();
                        break;
                    case 3:
                        searchStudentsByName(scanner);
                        break;
                    case 4:
                        rankedStudents();
                        break;
                    case 0:
                        System.out.println("Thoat chuong trinh. Cam on ban da su dung!");
                        System.exit(0);
                    default:
                        System.out.println("Lua chon khong hop le. Vui long chon lai!");
                }
            } catch (NumberFormatException e) {
                System.err.println("Vui long nhap so!");
            }
        } while (true);
    }

    public static void inputStudents( Scanner scanner) {
        System.out.println("Nhap so luong sinh vien muon them: ");
        int n;
        try{
            n = Integer.parseInt(scanner.nextLine());
        }catch(NumberFormatException e){
            System.err.println("Loi: So luong phai la so nguyen!");
            return;
        }

        if (n <= 0) {
            System.err.println("So luong sinh vien phai lon hon 0!");
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin sinh vien thu " + (i + 1) + ":");
            String name= "";
            double gpa = 0;
            while (true) {
                System.out.println("Nhap ten sinh vien: ");
                name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    System.err.println("Ten sinh vien khong duoc de trong. Vui long nhap lai!");
                } else break;
            }
            while (true) {
                System.out.println("Nhap GPA sinh vien: ");
                try{
                    gpa = Double.parseDouble(scanner.nextLine().trim());
                    if (gpa < 0 || gpa > 10) {
                        System.err.println("GPA phai tu 0 den 10. Vui long nhap lai!");
                    }else{
                        break;
                    }
                }catch(NumberFormatException e){
                    System.err.println("Loi: Vui long nhap diem GPA bang con so!");
                }
            }
            studentList.add(new Student(name, gpa));
            System.out.println("=> Da them thanh cong sinh vien thu " + (i + 1));
        }
    }

    public static void displayStudents() {
        if (studentList.isEmpty()) {
            System.out.println("Danh sach sinh vien trong!");
            return;
        }
        System.out.println("Danh sach sinh vien:");
        for (Student student : studentList) {
            System.out.println(student);
        }
    }

    public static void searchStudentsByName(Scanner scanner) {
        System.out.println("\nNhap ten sinh vien can tim: ");
        String searchName = scanner.nextLine().trim().toLowerCase();
        boolean isFound = false;

        System.out.println("KET QUA TIM KIEM");
        for(Student student : studentList) {
            if(student.getName().toLowerCase().contains(searchName)) {
                System.out.println(student);
                isFound = true;
            }
        }
        if(!isFound) {
            System.err.println("Khong tim thay sinh vien nao co ten chua '" + searchName + "'!");
        }
    }

    public static void rankedStudents() {
        System.out.println("\n--- BANG XEP LOAI SINH VIEN ---");
        if (studentList.isEmpty()) {
            System.out.println("Danh sach sinh vien trong!");
        }else{
            for (Student student : studentList) {
                System.out.println(student + " | Xep loai: " + student.getRank());
            }
        }
    }
}