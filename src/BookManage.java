import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class BookManage {
    public static void addBook(Scanner sc) {
        System.out.println("请输入你要添加的书的id");
        String id = sc.nextLine();

        System.out.println("请输入你要添加的书的名字");
        String name = sc.nextLine();

        System.out.println("请输入你要添加的书的作者");
        String author = sc.nextLine();

        System.out.println("该书的状态");
        String status = sc.nextLine();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(Main.BOOK_FILE, true))) {
            bw.write(id + "," + name + "," + author + "," + status);
            bw.newLine();
            System.out.println("添加成功");

        } catch (IOException e) {
            System.out.println("添加失败" + e.getMessage());
        }
        sortByIdQuick();
    }

    public static void showAllBooks() {
        try (BufferedReader br = new BufferedReader(new FileReader(Main.BOOK_FILE))) {
            String line;
            Boolean falg = false;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String id = parts[0];
                    String name = parts[1];
                    String author = parts[2];
                    String status = parts[3];
                    System.out.println("图书id：" + id + "，名字：" + name + "，作者:" + author + ",状态:" + status);
                    falg = true;
                }
            }
            if (!falg) {
                System.out.println("暂无图书信息");
            }
        } catch (IOException e) {
            System.out.println("读取文件失败" + e.getMessage());
        }
    }

    public static void searchBookByName(Scanner sc) {
        System.out.println("请输入要查找的书名");
        String name = sc.nextLine();
        try (BufferedReader br = new BufferedReader(new FileReader(Main.BOOK_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[1].equals(name)) {
                    System.out.println("已找到该书：" + parts[1]);
                    return;
                }
                System.out.println("未找到该书");
            }

        } catch (IOException e) {
            System.out.println("读取文件失败" + e.getMessage());
        }
    }

    public static void borrowBook(Scanner sc, String username) {
        System.out.println("请输入书名");
        String name = sc.nextLine();
        ArrayList<String> lines = new ArrayList<>();
        boolean found = false;
        boolean success = false;
        try (BufferedReader br = new BufferedReader(new FileReader(Main.BOOK_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4 && parts[1].equals(name)) {
                    found = true;
                    if (parts[3].equals("1")) {
                        parts[3] = username;
                        String newLine = parts[0] + "," + parts[1] + "," + parts[2] + "," + parts[3];
                        lines.add(newLine);
                        success = true;
                    } else {
                        System.out.println("这本书已经被" + parts[3] + " 借走了");
                        lines.add(line);
                    }
                } else {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("读取文件失败" + e.getMessage());
        }
        if (!found) {
            System.out.println("没有找到这本书");
            return;
        }
        File file = new File(Main.BOOK_FILE);
        if (success) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                for (String s : lines) {
                    bw.write(s);
                    bw.newLine();
                }
                System.out.println("借书成功");
            } catch (IOException e) {
                System.out.println("文件写入失败" + e.getMessage());
            }
        }

    }

    public static void backBook(Scanner sc, String username) {
        ArrayList<String> lines = new ArrayList<>();
        String line;
        System.out.println("请输入要归还的书籍名称");
        String name = sc.nextLine();
        boolean success = false;
        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader(Main.BOOK_FILE))) {
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4 && parts[1].equals(name)) {
                    found = true;
                    if (parts[3].equals(username)) {
                        parts[3] = "1";
                        String newLine = parts[0] + "," + parts[1] + "," + parts[2] + "," + parts[3];
                        lines.add(newLine);
                        success = true;

                    } else {
                        System.out.println("该书还未被借走");
                        lines.add(line);
                    }
                } else {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("读取文件失败" + e.getMessage());
        }
        if (!found) {
            System.out.println("未找到该书");
            return;
        }
        if (success) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(Main.BOOK_FILE))) {
                for (String s : lines) {
                    bw.write(s);
                    bw.newLine();
                }
                System.out.println("还书成功");
            } catch (IOException e) {
                System.out.println("写入失败" + e.getMessage());
            }
        }

    }

    public static void deleteBook(Scanner sc) {
        ArrayList<String> lines = new ArrayList<>();
        String line;
        System.out.println("输入要删除的书籍名称");
        String name = sc.nextLine();
        boolean found = false;
        boolean success = false;
        System.out.println("确定要删除该图书？");
        System.out.println("1.确定 2.取消");
        int choice = sc.nextInt();
        if (choice == 1) {
            try (BufferedReader br = new BufferedReader(new FileReader(Main.BOOK_FILE))) {
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 4 && parts[1].equals(name)) {
                        found = true;
                    } else {
                        lines.add(line);
                    }
                }
            } catch (IOException e) {
                System.out.println("读取失败" + e.getMessage());
            }

            if (found) {
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(Main.BOOK_FILE))) {
                    for (String s : lines) {
                        bw.write(s);
                        bw.newLine();
                    }
                    System.out.println("删除成功");
                } catch (Exception e) {
                    System.out.println("写入失败" + e.getMessage());
                }
            }
        } else {
            System.out.println("取消成功");
            return;
        }
    }

    public static int getId(String line) {
        String[] parts = line.split(",");
        return Integer.parseInt(parts[0]);
    }

    public static void sortByIdQuick() {
        File file = new File(Main.BOOK_FILE);
        ArrayList<String> lines = new ArrayList<>();
        //读取文件
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("读取失败" + e.getMessage());
            return;
        }
        if (lines.size() > 1) {
            quickSort(lines, 0, lines.size() - 1);
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (String s : lines) {
                bw.write(s);
                bw.newLine();
            }
            System.out.println("已按id排序完成");
        } catch (IOException e) {
            System.out.println("写入失败" + e.getMessage());
        }
    }

    //快速排序主函数
    public static void quickSort(ArrayList<String> lines, int left, int right) {
        if (left >= right) {
            return;
        }
        int pivotIndex = partition(lines, left, right);

        quickSort(lines, left, pivotIndex - 1);
        quickSort(lines, pivotIndex + 1, right);
    }

    //分区函数
    public static int partition(ArrayList<String> lines, int left, int right) {
        String pivotLine = lines.get(left);
        int pivotId = getId(pivotLine);
        int i = left;
        int j = right;
        while (i < j) {
            while (i < j && getId(lines.get(j)) >= pivotId) {
                j--;
            }
            while (i < j && getId(lines.get(i)) <= pivotId) {
                i++;
            }
            if (i < j) {
                swap(lines, i, j);
            }
        }
        swap(lines, left, i);
        return i;
    }

    public static void swap(ArrayList<String> lines, int i, int j) {
        String temp = lines.get(i);
        lines.set(i, lines.get(j));
        lines.set(j, temp);
    }

    public static void checkBookByUsername(Scanner sc, String username) {
        String line;
        boolean ok;
        try (BufferedReader br = new BufferedReader(new FileReader(Main.BOOK_FILE))) {
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (!parts[3].equals(Main.currentUser)) {
                    ;
                    ok = false;
                } else {
                    ok = true;
                    if (ok) {
                        System.out.println(line);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("读取失败" + e.getMessage());
        }
    }
}