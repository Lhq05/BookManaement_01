import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class UserManage {


    public static boolean isUserExists(String username) {
        File file = new File(Main.USER_FILE);
        if (!file.exists()) {
            return false;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(Main.USER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2 && parts[0].equals(username)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("读取失败" + e.getMessage());
        }
        return false;
    }

    public static void register(Scanner sc) {
        System.out.println("请输入用户名");
        String username = sc.nextLine();
        if (username.equals("1")) {
            System.out.println("用户名不合规");
            return;
        }
        if (isUserExists(username)) {
            System.out.println("该用户已存在，请登录");
            return;
        }
        System.out.println("请输入密码");
        String password = sc.nextLine();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(Main.USER_FILE, true))) {
            bw.write(username + "," + password);
            bw.newLine();
            System.out.println("注册成功");
        } catch (IOException e) {
            System.out.println("注册失败" + e.getMessage());
        }

    }

    public static int loginUp(Scanner sc) {
        System.out.println("请输入用户名");
        String username = sc.nextLine();

        System.out.println("请输入密码");
        String password = sc.nextLine();

        // 先判断管理员
        if (username.equals("admin") && password.equals("123456")) {
            Main.currentUser = "admin";
            return 1;
        }

        File file = new File(Main.USER_FILE);
        if (!file.exists()) {
            System.out.println("当前没有用户，请先注册");
            return 0;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length >= 2) {
                    if (parts[0].equals(username) && parts[1].equals(password)) {
                        Main.currentUser = parts[0];
                        return 2;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("读取文件失败：" + e.getMessage());
        }

        System.out.println("用户名或密码错误");
        return 0;
    }

    public static void changePassword(Scanner sc) {
        System.out.println("请输入用户名");
        String username = sc.nextLine();

        File file = new File(Main.USER_FILE);
        if (!file.exists()) {
            System.out.println("当前没有用户，请先注册");
            return;
        }

        ArrayList<String> lines = new ArrayList<>();
        boolean found = false;
        boolean success = false;

        System.out.println("请输入旧密码");
        String oldPassword = sc.nextLine();

        System.out.println("请输入新密码");
        String newPassword = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);

                if (parts.length >= 2 && parts[0].equals(username)) {
                    found = true;

                    // 旧密码错误
                    if (!parts[1].equals(oldPassword)) {
                        System.out.println("旧密码错误");
                        return;
                    }

                    // 新旧密码不能重复
                    if (parts[1].equals(newPassword)) {
                        System.out.println("新密码不能与旧密码相同");
                        return;
                    }

                    parts[1] = newPassword;
                    String newLine = parts[0] + "," + parts[1];
                    lines.add(newLine);
                    success = true;
                } else {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("读取文件失败：" + e.getMessage());
            return;
        }

        if (!found) {
            System.out.println("用户名不存在");
            return;
        }

        if (success) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                for (String s : lines) {
                    bw.write(s);
                    bw.newLine();
                }
                System.out.println("密码修改成功");
            } catch (IOException e) {
                System.out.println("写入文件失败：" + e.getMessage());
            }
        }
    }
}
