import BankAcant.BanckAcaunt;

import java.util.Scanner;
void main(){
    Scanner scanner = new Scanner(System.in);
    BanckAcaunt banckAcaunt = null;
    int pinCode = 1234;
    boolean dostup = false;
    while (true){
        System.out.println();
        System.out.println("Bir operraciya tanda");
        menu();
        int choise = scanner.nextByte();
        switch (choise){
            case 1:{
                System.out.println("Fio jaz:");
                String fio = scanner.next();
                banckAcaunt = new BanckAcaunt(fio, 0);
                System.out.println("schet iygiliktuu achyldy!:" + fio);
                break;
            }
            case 2:{
                System.out.println("Акаунтка кируу учун атынды жаз: ");
                String name = scanner.next();
                if (banckAcaunt != null & banckAcaunt.ownerName.equalsIgnoreCase(name)) {
                    System.out.println("пин код жаз");
                    int pin = scanner.nextInt();
                    if (pin == pinCode) {
                        System.out.println("доступ ачылды");
                        dostup = true;
                        break;
                    } else {
                        System.out.println("пин код туура эмес");
                        break;
                    }
                }else {
                    System.out.println("Акаунт жок же атын туура эмес!!!");
                }
                break;
            }
            case 3:
                if (dostup){
                    System.out.println("kancha akcha salasyn: ?");
                    double amount = scanner.nextDouble();
                    banckAcaunt.deposite(amount);
                    System.out.print("vash balance: ");
                    banckAcaunt.printBalance();
                }else {
                    System.out.println("akauntka kir!!!");
                }
                break;
            case 4:
                if (dostup) {
                    System.out.println("Kancha akcha chygarasys?");
                    double amount = scanner.nextDouble();
                    banckAcaunt.withDrow(amount);
                    banckAcaunt.printBalance();
                }else {
                    System.out.println("akauntka kir!!!");
                }
                break;
            case 5:
                if (dostup){
                    System.out.println("vash balns");
                    banckAcaunt.printBalance();
                }else {
                    System.out.println("akauntka kir!!!");

                }
                break;
            case 6:
                System.out.println("dovidaniya!");
                System.exit(0);
        }
    }
}
public static void menu(){
    System.out.println("""
                 1. счет ачуу
                 2. счетко киру
                 3. Акча салуу
                 4. Акча чыгаруу
                 5. Баланс текшеруу
                 6. Системаны токтоту
              
               
                 """);
}