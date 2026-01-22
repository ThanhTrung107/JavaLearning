////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    public static void main(String[] args) {
//        public void handleFile() {
//            line = 0;
//
//            try {
//                File readFile = new File(userHome + File.separator + "Downloads" + File.separator + "list.txt");
//                reader = new Scanner(readFile);
//
//                while (reader.hasNextLine()) {
//                    String data = reader.nextLine();
//                    line++;
//
//                    String[] part = data.split(",");
//                    if (part.length < 5) {
//                        System.out.println("Nhap thieu du lieu");
//                        System.out.println("Lỗi ở dòng " + line);
//                        continue;
//                    }
//
//                    String name = part[0].trim();
//                    String age = part[1].trim();
//                    String email = part[2].trim();
//                    String phone = part[3].trim();
//                    String gender = part[4].trim();
//
//                    Person person = new Person(name, age, email, phone, gender);
//
//                    if (person.check(line)) {
//                        if (dbHandle.isDuplicate(name, email, phone)) {
//                            System.out.println("Dòng " + line + ": Dữ liệu bị trùng lặp");
//                        } else if (dbHandle.insertPerson(person)) {
//                            writer = new FileWriter(userHome + File.separator + "Downloads" + File.separator + "backup.txt", true);
//                            writer.write(name + ", " + age + ", " + email + ", " + phone + ", " + gender + "\n");
//                            writer.close();
//                            writer = null;
//                        }
//                    } else {
//                        writer = new FileWriter(userHome + File.separator + "Downloads" + File.separator + "error.txt", true);
//                        writer.write(name + ", " + age + ", " + email + ", " + phone + ", " + gender + "\n");
//                        writer.close();
//                        writer = null;
//                    }
//                }
//
//            } catch (IOException e) {
//                System.out.println("An error occurred.");
//                e.printStackTrace();
//            } finally {
//                try {
//                    if (writer != null) writer.close();
//                } catch (IOException ignored) {}
//
//                if (reader != null) reader.close();
//
//                try (RandomAccessFile raf = new RandomAccessFile(
//                        userHome + File.separator + "Downloads" + File.separator + "list.txt", "rw")) {
//                    raf.setLength(0);
//                } catch (IOException e) {
//                    System.out.println("Không thể xóa file gốc (File đang mở)");
//                    e.printStackTrace();
//                }
//            }
//        }
//
//    }
//}