import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    // Danh sach luu ten nhan vien quan cafe
    public List<String> staffList = new ArrayList<>();
    public Scanner inputNumber = new Scanner(System.in);
    public Scanner inputString = new Scanner(System.in);

    public void showMainMenu() {
        int choice;
        do {
            System.out.println("\n======= QUAN LY NHAN VIEN QUAN CAFE =======");
            System.out.println("1. Them nhan vien");
            System.out.println("2. Sua ten nhan vien");
            System.out.println("3. Xoa nhan vien");
            System.out.println("4. Hien thi danh sach");
            System.out.println("5. Tim kiem nhan vien");
            System.out.println("0. Thoat");
            System.out.print("Vui long nhap lua chon: ");
            choice = inputNumber.nextInt();

            switch (choice) {
                case 1:
                    addStaff();
                    break;
                case 2:
                    updateStaff();
                    break;
                case 3:
                    removeStaff();
                    break;
                case 4:
                    showAllStaff();
                    break;
                case 5:
                    searchStaff();
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("khong hop le, vui long nhap lai!");
            }
        } while (choice != 0);
    }

    // Chuc nang 1: Them nhan vien
    public void addStaff() {
        System.out.println("\n====== Them Nhan Vien ======");
        System.out.print("Nhap ten nhan vien: ");
        String name = inputString.nextLine();
        staffList.add(name);
        System.out.println("Them nhan vien thanh cong!");
    }

    // Chuc nang 2: Sua ten nhan vien
    public void updateStaff() {
        System.out.println("\n====== Cap Nhat Nhan Vien ======");
        System.out.print("Nhap ten nhan vien can sua: ");
        String oldName = inputString.nextLine();

        int updateIndex = staffList.indexOf(oldName);
        if (updateIndex == -1) {
            System.out.println("Nhan vien khong ton tai trong danh sach!");
        } else {
            System.out.print("Nhap ten moi: ");
            String newName = inputString.nextLine();
            staffList.set(updateIndex, newName);
            System.out.println("Cap nhat ten thanh cong!");
        }
    }

    // Chuc nang 3: Xoa nhan vien
    public void removeStaff() {
        System.out.println("\n====== Xoa Nhan Vien ======");
        System.out.print("Nhap ten nhan vien can xoa: ");
        String name = inputString.nextLine();

        int removeIndex = staffList.indexOf(name);
        if (removeIndex == -1) {
            System.out.println("Nhan vien khong ton tai trong danh sach!");
        } else {
            staffList.remove(removeIndex);
            System.out.println("Xoa nhan vien thanh cong!");
        }
    }

    // Chuc nang 4: Hien thi danh sach
    public void showAllStaff() {
        System.out.println("\n====== Danh Sach Nhan Vien ======");
        if (staffList.isEmpty()) {
            System.out.println("Danh sach hien dang trong!");
        } else {
            for (int i = 0; i < staffList.size(); i++) {
                System.out.println((i + 1) + ". " + staffList.get(i));
            }
        }
    }

    // Chuc nang 5: Tim kiem nhan vien
    public void searchStaff() {
        System.out.println("\n====== Tim Kiem Nhan Vien ======");
        System.out.print("Nhap ten nhan vien can tim: ");
        String searchName = inputString.nextLine();

        if (staffList.contains(searchName)) {
            System.out.println("Da tim thay nhan vien: " + searchName);
        } else {
            System.out.println("Khong tim thay nhan vien nay!");
        }
    }

    public static void main(String[] args) {
        Main main = new Main();
        main.showMainMenu();
    }
}