import alarm.model.Alarm;
import alarm.services.AlarmManager;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final AlarmManager alarmManager = new AlarmManager();

    public static void main(String[] args) {
        boolean flag = true;

        while (flag) {
            showMenu();
            int answer = sc.nextInt();
            sc.nextLine();

            switch (answer) {
                case 1:
                        addAlarm();
                             break;
                case 2:
                        listAlarms();
                break;
                case 3:
                        flag = false;
                break;
                default: System.out.println("Неверный ввод");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n===== МЕНЮ =====");
        System.out.println("1. Добавить будильник");
        System.out.println("2. Проверить будильники");
        System.out.println("3. Выйти из приложения");
    }

    private static void addAlarm() {
        System.out.println("Введите дату и время (2025-08-10 07:30):");
        String input = sc.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime dateTime = LocalDateTime.parse(input, formatter);

        System.out.println("Название будильника:");
        String message = sc.nextLine();

        System.out.println("Укажите звук будильника (default.mp3):");
        String sound = sc.nextLine();

        Alarm alarm = new Alarm.AlarmBuilder()
                .setAlarmTime(dateTime)
                .setAlarmMessage(message)
                .setAlarmSound(sound)
                .build();

        alarmManager.addAlarm(alarm);

        System.out.println("Будильник добавлен: " + alarm);
    }

    private static void listAlarms() {
        System.out.println("\nСписок будильников:");
        if (alarmManager.getAlarms().isEmpty()) {
            System.out.println("Пока нет будильников.");
            return;
        }
        for (Alarm a : alarmManager.getAlarms()) {
            System.out.println(a);
        }
    }
}
