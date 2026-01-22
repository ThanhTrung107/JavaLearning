import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Person {
    String name;
    String age;
    String email;
    String phone;
    String gender;
    public Person(String name, String age, String email, String phone, String gender) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
    }
    public boolean check(int line){
        boolean flag = true;
        try {
            Integer.parseInt(age);
        } catch (NumberFormatException e) {
            System.out.println("Độ tuổi phải là số");
            flag = false;
        }
        try {
            Integer.parseInt(phone);
            if(phone.length() != 10){
                System.out.println("Số điện thoại phải đủ 10 chữ số");
                flag = false;
            }
            if(!phone.startsWith("0")){
                System.out.println("Số điện thoại phải đúng định dạng");
                flag = false;
            }
        } catch (NumberFormatException e) {
            System.out.println("Số điện thoại phải là số");
            flag = false;
        }
        if (!email.contains("@")) {
            System.out.println("Email phải chứa ký tự @");
            flag = false;
        }
        if(Integer.parseInt(gender) != 1 && Integer.parseInt(gender) != 0){
            System.out.println("Giới tính phải là nam hoặc nữ");
            flag = false;
        }
        return flag;
    }


}
