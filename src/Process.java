import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class Process extends Thread {
    String userHome = System.getProperty("user.home");
    int line = 0;
    Scanner reader = null;
    FileWriter writer = null;
    DatabaseHandle dbHandle = new DatabaseHandle();

    public void run() {
        while (true) {
            handleFile();
            try {
                Thread.sleep(30000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void handleFile() {
        File downloadDir = new File(userHome + File.separator + "Documents");
        File[] files = downloadDir.listFiles();
        for (File file : files) {
            String fileName = file.getName();
            if (file.isFile() && fileName.endsWith(".txt") && !fileName.equals("backup.txt") && !fileName.equals("error.txt")) {
                try {
                    reader = new Scanner(file);
                    while (reader.hasNextLine()) {
                        String data = reader.nextLine();
                        line++;

                        String[] part = data.split(",");

                        String name = part[0].trim();
                        String age = part[1].trim();
                        String email = part[2].trim();
                        String phone = part[3].trim();
                        String gender = part[4].trim();
                        Person person = new Person(name, age, email, phone, gender);
                        if (part.length < 5) {
                            System.out.println("Nhap thieu du lieu");
                            System.out.println("Lỗi ở dòng " + line);
                            writer = new FileWriter(userHome + File.separator + "Documents" + File.separator + "error.txt", true);
                            writer.write(name + ", " + age + ", " + email + ", " + phone + ", " + gender + ", \n");
                            continue;
                        }
                        if (person.check(line) == true) {
                            try {
                                if (dbHandle.isDuplicate(name, email, phone)) {
                                    System.out.println("Dòng " + line + ": Dữ liệu bị trùng lặp");
                                    writer = new FileWriter(userHome + File.separator + "Documents" + File.separator + "error.txt", true);
                                    writer.write(name + ", " + age + ", " + email + ", " + phone + ", " + gender + ", \n");
                                } else {
                                    boolean isInserted = dbHandle.insertPerson(person);
                                    if (isInserted == true) {
                                        writer = new FileWriter(userHome + File.separator + "Documents" + File.separator + "backup.txt", true);
                                        writer.write(name + ", " + age + ", " + email + ", " + phone + ", " + gender + ", \n");
                                    }
                                    else{
                                        writer = new FileWriter(userHome + File.separator + "Documents" + File.separator + "error.txt", true);
                                        writer.write(name + ", " + age + ", " + email + ", " + phone + ", " + gender + ", \n");
                                    }
                                }

                            } catch (IOException e) {
                                System.out.println("An error occurred.");
                                e.printStackTrace();
                            } finally {
                                if (writer != null) {
                                    writer.close();
                                }

                            }
                        } else {
                            try {
                                writer = new FileWriter(userHome + File.separator + "Documents" + File.separator + "error.txt", true);
                                writer.write(name + ", " + age + ", " + email + ", " + phone + ", " + gender + ", \n");

                            } catch (IOException e) {
                                System.out.println("An error occurred.");
                                e.printStackTrace();
                            } finally {
                                if (writer != null) {
                                    writer.close();
                                }
                            }
                        }
                    }
                } catch (IOException e) {
                    System.out.println("An error occurred.");
                    e.printStackTrace();
                } finally {

                    reader.close();

                    try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
                        raf.setLength(0);
                    } catch (IOException e) {
                        System.out.println("Không thể xóa file gốc (File đang mở)");
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}