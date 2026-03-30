import java.util.Scanner;

public class UserMenu {
    public static void userMenu(Scanner sc){
        while(true){
            System.out.println("===借阅书籍系统===");
            System.out.println("1.显示所有书籍");
            System.out.println("2.查找书籍");
            System.out.println("3.借书");
            System.out.println("4.还书");
            System.out.println("5.查看我所借的书");
            System.out.println("6.退出账号");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    BookManage.showAllBooks();
                    break;
                case 2:
                    BookManage.searchBookByName(sc);
                    break;
                case 3:
                    if(UserManage.isUserExists(Main.currentUser)){
                        BookManage.borrowBook(sc,Main.currentUser);
                    }
                    else{
                        System.out.println("当前账户不存在");
                    }
                    break;
                case 4:

                    if(UserManage.isUserExists(Main.currentUser)){
                        BookManage.backBook(sc,Main.currentUser);
                    }
                    else{
                        System.out.println("账号不存在");
                    }
                    break;
                case 5:
                    BookManage.checkBookByUsername(sc,Main.currentUser);
                    break;

                case 6:
                    System.out.println("退出账号成功");
                    return;
                default:
                    System.out.println("输入无效");
            }
        }
    }
}
