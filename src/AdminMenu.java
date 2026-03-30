import java.util.Scanner;

public class AdminMenu {
    public static void adminMenu(Scanner sc){
        while(true){
            System.out.println("===管理员系统===");
            System.out.println("1.添加图书");
            System.out.println("2.删除图书");
            System.out.println("3.查看所有图书");
            System.out.println("4.退出当前账号");
            System.out.println("请输入选择");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    BookManage.addBook(sc);
                    break;
                case 2:
                    BookManage.deleteBook(sc);
                    break;
                case 3:
                    BookManage.showAllBooks();
                    break;
                case 4:
                    System.out.println("退出账号成功");
                    return;
                default:
                    System.out.println("输入无效请重新输入");
            }
        }
    }
}
