import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.*;
import java.util.HashMap;
import java.util.Map;
public class Main{
    static final String USER_FILE = "Users.txt";
    static final String BOOK_FILE = "Book.txt";
    public static String currentUser = null;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("===图书管理系统===");
            System.out.println("1.登录");
            System.out.println("2.注册");
            System.out.println("3.忘记密码");
            System.out.println("4.退出");
            System.out.println("请输入你的选择");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    File file = new File("User.txt");
                    System.out.println(file.getAbsolutePath());
                    int loginSuccess = UserManage.loginUp(sc);

                    if(loginSuccess == 2){
                        System.out.println("登录成功！");
                        UserMenu.userMenu(sc);
                    }
                    else if(loginSuccess == 1){
                        System.out.println("管理员登录成功");
                        AdminMenu.adminMenu(sc);
                    }
                    else if(loginSuccess == 0){
                        System.out.println("当前没有用户");
                    }
                    else{
                        System.out.println("用户名或密码错误");
                    }
                    break;
                case 2:
                    UserManage.register(sc);
                    break;
                case 3:
                    UserManage.changePassword(sc);
                    break;
                case 4:
                    System.out.println("退出系统");
                    sc.close();
                    return;
                default:
                    System.out.println("输入无效，请重新输入！");
            }
        }
    }
}