
public class Main {
    public static void main(String[] args) {
        System.out.println();

        // Задача 1
        taskBorder(1, true);

        int firstFriday = 5;

        for (int d = firstFriday; d <= 31; d += 7) {
            System.out.println("Сегодня пятница, " + d + "-е число. Необходимо подготовить отчет");
        }

        // Задача 2
        taskBorder(2, false);

        int needDistance = 42195;
        int currentDistance = 0;

        do {
            System.out.println("Держитесь! Осталось " + (needDistance - currentDistance) + " метров");
            currentDistance += 500;
        } while (currentDistance < needDistance);

        for (int cd = 0; cd < needDistance; cd += 500) {
            System.out.println("Держитесь! Осталось " + (needDistance - cd) + " метров");
        }

        // Задача 3
        taskBorder(3, false);

        int parkingCost = 100;
        int allMoney = 1000;

        int days = 0;
        int currentMoney = allMoney;

        while (currentMoney >= parkingCost) {
            days++;
            if (days % 5 != 0) {
                currentMoney -= parkingCost;
            }
        }

        System.out.println("(while) Количество дней, на которые хватит бюджета: " + days);

        days = 0;
        currentMoney = allMoney;

        for (; currentMoney >= parkingCost; days++) {
            if ((days + 1) % 5 != 0) {
                currentMoney -= parkingCost;
            }
        }

        System.out.println("(for) Количество дней, на которые хватит бюджета: " + days);

        // Задача 4
        taskBorder(4, false);

        int month = 0;
        double total = 0;

        while (true) {
            month++;
            total += 15000;
            if (month % 6 == 0) {
                total *= 1.07;
            }
            System.out.println((int) total);
            if (total > 12000000) {
                break;
            }
        }

        // Задача 5
        taskBorder(5, false);

        int charge = 20;
        int minute = 0;
        int overheats = 0;
        int stopChargeMinute = 0;

        while (charge < 100) {
            minute++;

            if (stopChargeMinute > 0) {
                stopChargeMinute--;
                continue;
            }

            if (minute % 10 == 0) {
                overheats++;
                if (overheats > 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;
                }
                stopChargeMinute = 2;
                System.out.println("Зарядка приостановлена, чтобы избежать перегрева");
                continue;
            }

            charge += 2;
            System.out.println("Идёт зарядка. Текущий заряд: " + charge + "%");
        }

        System.out.println("Время зарядки составило " + minute + " минут");
    }

    public static void taskBorder(int taskNum, boolean isStart) {
        if (isStart == false) {
            System.out.println("-------------------------------");
        }

        System.out.println("ЗАДАЧА " + taskNum);
    }
}
