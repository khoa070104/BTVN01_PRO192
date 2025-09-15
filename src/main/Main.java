package main;

import java.util.Scanner;

public class Main {
    
    // Scanner - Nhập xuất trong Java
    
    // Nhập dữ liệu từ terminal : System.in
    
    
    // chỉ có static ms chơi đc vs static
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
//        
//        // TH hay xảy ra trong khi dùng scanner
//        
////        int a = sc.nextInt(); // 123\n
////        sc.nextLine();
////        String str = sc.nextLine();
//        
//        // Tìm giải pháp
//        
//        
//        // Giải pháp 1: tạo 1 hàm sc.nextLine() rông để nuốt \n
//        
//        // Giải pháp 2: Dùng parse
//                                        // "123\n"
//        int a = Integer.parseInt(  sc.nextLine()  ); 
//        String str = sc.nextLine();
//        
//        
//        
//        
//        
//        
//        
//        
//        // PARSE -> Cơ chế chuyển 1 chuỗi str sang 1 giá trị bất kì
//        
//        
        String abc = "123";
        String abcd = "123.12";
        int money =  Integer.parseInt(abc) ;
        double money2 = Double.parseDouble(abcd);
//        
//        
//        // KDL: int
//
//
//        // Wrapper Class - KIỂU DỮ LIỆU DẠNG CLASS
//        // primitive type : int, double, boolean, char,...
//        // Wrapper Class : Integer, Double , String, Boolean...
//        
//        
//        System.out.println(money);

            printHello();
            Main test = new Main();
            test.helloKitty();
            
            
            Student std = new Student("DE100", "KHOA", "7/1/04", "0322", "SE");
            //std.enterPoint();
            
            std.nameClass();
            // b. nameClass();
            Student.nameClass();
            
           
            System.out.println(std.getAverage());
    }
    
    public void helloKitty(){ // non-static
        System.out.println("CinChao");
    }
    
    public static void printHello(){ // static
        System.out.println("Hello");
    }
}
