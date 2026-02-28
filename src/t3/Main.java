package t3;

public class Main {

    public static void main(String[] args) {

        MobilePhone phone = new MobilePhone(50);  

        phone.charge(30);   
        phone.use(20);      

        phone.displayBatteryLevel();
    }
}