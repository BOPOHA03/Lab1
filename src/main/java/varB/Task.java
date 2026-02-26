package varB;

import java.util.*;

public class Task {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        System.out.println("Введите целые числа (для окончания введите 'stop'):");
        while (scanner.hasNext()) {
            if (scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
            } else {
                String input = scanner.next();
                if (input.equalsIgnoreCase("stop")) {
                    break;
                }
            }
        }

        if (numbers.isEmpty()) {
            System.out.println("Чисел нет");
            return;
        }

        System.out.println("Исходные числа: " + numbers);

        // 1. Четные и нечетные
        List<Integer> even = new ArrayList<>();
        List<Integer> odd = new ArrayList<>();
        for (int n : numbers) {
            if (n % 2 == 0) even.add(n);
            else odd.add(n);
        }
        System.out.println("Четные: " + even);
        System.out.println("Нечетные: " + odd);

        // 2. Минимум и максимум
        int min = numbers.get(0);
        int max = numbers.get(0);
        for (int n : numbers) {
            if (n < min) min = n;
            if (n > max) max = n;
        }
        System.out.println("Минимум: " + min);
        System.out.println("Максимум: " + max);

        // 3. Деление на 3 или 9
        List<Integer> div3or9 = new ArrayList<>();
        for (int n : numbers) {
            if (n % 3 == 0) div3or9.add(n);
        }
        System.out.println("Делятся на 3 или 9: " + div3or9);

        // 4. Деление на 5 и 7
        List<Integer> div5and7 = new ArrayList<>();
        for (int n : numbers) {
            if (n % 5 == 0 && n % 7 == 0) div5and7.add(n);
        }
        System.out.println("Делятся на 5 и 7: " + div5and7);

        // 5. Трехзначные с разными цифрами
        List<Integer> threeDigitUnique = new ArrayList<>();
        for (int n : numbers) {
            if (n >= 100 && n <= 999) {
                int a = n / 100;
                int b = (n / 10) % 10;
                int c = n % 10;
                if (a != b && a != c && b != c) {
                    threeDigitUnique.add(n);
                }
            }
        }
        System.out.println("Трехзначные с разными цифрами: " + threeDigitUnique);

        // 6. Простые числа
        List<Integer> primes = new ArrayList<>();
        for (int n : numbers) {
            if (n > 1) {
                boolean isPrime = true;
                for (int i = 2; i <= Math.sqrt(n); i++) {
                    if (n % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) primes.add(n);
            }
        }
        System.out.println("Простые: " + primes);

        // 7. Сортировка
        List<Integer> sortedAsc = new ArrayList<>(numbers);
        Collections.sort(sortedAsc);
        List<Integer> sortedDesc = new ArrayList<>(numbers);
        Collections.sort(sortedDesc, Collections.reverseOrder());
        System.out.println("По возрастанию: " + sortedAsc);
        System.out.println("По убыванию: " + sortedDesc);

        // 8. Частота встречаемости
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : numbers) {
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }
        List<Map.Entry<Integer, Integer>> freqList = new ArrayList<>(freq.entrySet());
        freqList.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
        List<Integer> byFreq = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : freqList) {
            byFreq.add(e.getKey());
        }
        System.out.println("По убыванию частоты: " + byFreq);

        // 9. Счастливые числа
        List<Integer> lucky = new ArrayList<>();
        for (int n : numbers) {
            if (n >= 100000 && n <= 999999) {
                int first = n / 1000;
                int second = n % 1000;
                int sumFirst = 0, sumSecond = 0;
                int temp = first;
                while (temp > 0) {
                    sumFirst += temp % 10;
                    temp /= 10;
                }
                temp = second;
                while (temp > 0) {
                    sumSecond += temp % 10;
                    temp /= 10;
                }
                if (sumFirst == sumSecond) {
                    lucky.add(n);
                }
            }
        }
        System.out.println("Счастливые: " + lucky);

        // 10. Палиндромы
        List<Integer> palindromes = new ArrayList<>();
        for (int n : numbers) {
            String s = String.valueOf(n);
            boolean isPal = true;
            for (int i = 0; i < s.length() / 2; i++) {
                if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                    isPal = false;
                    break;
                }
            }
            if (isPal) palindromes.add(n);
        }
        System.out.println("Палиндромы: " + palindromes);

        // 11. Полусумма соседей
        List<Integer> halfSum = new ArrayList<>();
        for (int i = 1; i < numbers.size() - 1; i++) {
            int prev = numbers.get(i - 1);
            int curr = numbers.get(i);
            int next = numbers.get(i + 1);
            if (curr * 2 == prev + next) { // избегаем деления
                halfSum.add(curr);
            }
        }
        System.out.println("Равны полусумме соседей: " + halfSum);
    }
}
