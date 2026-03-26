package hw.ch02;

public class Main {
    public static void main(String[] args) {
        System.out.println("학번 이름");

        Charger koreanCharger = new KoreanOutletAdaptor();
        Smartphone smartphone = new Smartphone(koreanCharger);
        smartphone.charge();
    }
}
