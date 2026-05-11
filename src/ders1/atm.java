package ders1;

import java.util.Scanner;

class User {
    String name;
    String password;
    double balance;
    String iban;

    public User(String name, String password, double balance, String iban) {
        this.name = name;
        this.password = password;
        this.balance = balance;
        this.iban = iban;
    }
}
public class atm {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        
        User tuna = new User("Tuna", "1414", 7500, "TR76 0009 9012 3456 7800 1000 01");
        User yahya = new User("Yahya", "1234", 9000, "TR06 0529 9012 8256 5600 1911 14");

        User currentUser = null;
        
        int hak = 3;

        System.out.println("*** ATM'YE HOŞGELDİNİZ ***");
     
      while (currentUser == null && hak > 0) {

            System.out.print("Kullanıcı Adı: ");
            String name = scanner.nextLine();

            System.out.print("Şifre: ");
            String password = scanner.nextLine();

            if (name.equals(tuna.name) && password.equals(tuna.password)) {
                currentUser = tuna;
            } 
            else if (name.equals(yahya.name) && password.equals(yahya.password)) {
                currentUser = yahya;
            } 
            else {
                hak--;
                System.out.println("Hatalı giriş! Kalan hak: " + hak);
            }
        }

        if (currentUser == null) {
            System.out.println("Hesap kilitlendi!");
            return;
        }
        
        while (true) {

            System.out.println("\n--- İŞLEM MENÜSÜ ---");
            System.out.println("1 - Bakiye Görüntüle");
            System.out.println("2 - Para Çek");
            System.out.println("3 - Para Yatır");
            System.out.println("0 - Çıkış");

            System.out.print("Seçim: ");
            String secim = scanner.nextLine();

            switch (secim) {

                case "1":
                    System.out.println("Güncel Bakiye: " + currentUser.balance + " TL");
                    break;

                case "2":
                    System.out.print("Çekilecek tutar: ");
                    double cek = scanner.nextDouble();
                    scanner.nextLine(); 

                    if (cek <= currentUser.balance) {
                        currentUser.balance -= cek;
                        System.out.println("Para çekildi. Yeni bakiye: " + currentUser.balance);
                    } else {
                        System.out.println("Yetersiz bakiye!");
                    }
                    break;

                case "3":
                    System.out.print("Yatırılacak tutar: ");
                    double yatir = scanner.nextDouble();
                    scanner.nextLine();

                    currentUser.balance += yatir;
                    System.out.println("Para yatırıldı. Yeni bakiye: " + currentUser.balance);
                    break;

                case "0":
                    System.out.println("Çıkış yapılıyor...");
                    return;

                default:
                    System.out.println("Geçersiz seçim!");
            }
        }
    }
}