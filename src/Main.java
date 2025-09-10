
import java.util.*;

// Основной класс проекта с реализацией всех задач
public  class Main {
//Метод для получения уникальных элементов из списка
// @param list - входящий ArrayList элементов
// @return-Set уникальных элементов
public static Set<Object> getUniqueElements(ArrayList<Object> list) {
    Set<Object> uniqueSet = new HashSet<>(); // Создаем пустое множество, которое будет хранить уникальные элементы
    for (Object element: list) { // Перебор все элементы входного списка
        uniqueSet.add(element); // Добавляем элемент в множество, дубликаты игнорируются автоматически
    }
    return uniqueSet; // Возвращаем множество уникальных элементов
    }
// Проверка, являются ли две строки анаграммами
// @param s первая строка
// @param t вторая строка
// @return true, если аннаграммы, иначе false

public static boolean areAnagrams(String s, String t) {
    s= s.toLowerCase().replaceAll("\\s",""); // Приводим 1ую строку к нижнему регистру и убираем пробелы
    t= t.toLowerCase().replaceAll("\\s", "" ); // То же для 2ой строки

    if (s.length() != t.length()) {  // Если длины строк не совпадают, они не могут быть анаграммами
        return false;
    }

    char[] sChars = s.toCharArray();  // Преобразуем 1ую строку в массив символов
    char[] tChars = t.toCharArray();  // То же для 2ой строки

    Arrays.sort(sChars); // Сортируем массив символов 1ой строки
    Arrays.sort(tChars); // Сортируем массив символов 2ой строки

    return Arrays.equals(sChars,tChars); // проверка, равны ли отсортированные массивы
}
// Внутренний класс для операций над множествами
public static class Powerfulset {
// Возвращает пересечение двух множеств
    public Set<Object> intersection(Set<Object> set1, Set<Object> set2) {
        Set<Object> result = new HashSet<>(set1); // Создаем копию 1го множества
        result.retainAll(set2); // Удерживаем только элементы, присутствующие и в set2
        return result; // возврат рез-та
    }
// Возвращает объединение двух множеств
public Set<Object> union(Set<Object> set1, Set<Object> set2) {
  Set<Object> result = new HashSet<>(set1); // Создаем копию 1го множества
  result.addAll(set2);  // Добавляем все элементы из 2го
  return result; // возвращаем результат
}
// Возвращает разность множеств (элементы 1го, которых нет во 2ом)
public Set<Object> relativeComplement(Set<Object> set1, Set<Object> set2) {
    Set<Object> result = new HashSet<>(set1); // Создаем копию 1го множества
    result.removeAll(set2); // Удаляем все элементы, присут-е во 2ом
    return result; // Возвращаем результат
}
}

public static void main(String[] args) {
// 1. Задача1 :Получение уникальных элементов из ArrayList
    System.out.println("=== Задача 1: Уникальные элементы ArrayList===");
    ArrayList<Object> list = new ArrayList<>(); // создание списка
    list.add(1);
    list.add(2);
    list.add(2);
    list.add(3);
    list.add(1);
    list.add("тест");
    list.add("тест");
    list.add(4);

    Set<Object> uniqueltems = getUniqueElements(list); // вызываем метод для получения уникальных элементов
    System.out.println("Исходный список: " + list); // выводим нач-ый список
    System.out.println("Уникальные элементы: " + uniqueltems); // выводим уникальные элементы
    System.out.println();

// 2. Задача2: Проверка анаграмм
    System.out.println("=== Задача 2: Проверка анаграмм ===");
    Scanner scanner = new Scanner(System.in);
    System.out.println("Введите первую строку: ");
    String s1 = scanner.nextLine();
    System.out.println("Введите вторую строку: ");
    String s2 = scanner.nextLine();

    boolean isAnagram = areAnagrams(s1, s2); // проверка анаграммы ли
    System.out.println("Результат: " + isAnagram); // выводим результат
    System.out.println();

// 3. Задача3: Операции над множествами
    System.out.println("=== Задача 3: Операции над множествами ===");
    Powerfulset ps = new Powerfulset(); // создаем объект класса Powerfulset
// Создаем два множества для примера
    Set<Object> set1 = new HashSet<>();
    set1.add(1);
    set1.add(2);
    set1.add(3);

    Set<Object> set2 = new HashSet<>();
    set2.add(0);
    set2.add(1);
    set2.add(2);
    set2.add(4);
// выводим два множества
    System.out.println("Множество 1: " + set1);
    System.out.println("Множество 2: " + set2);
// вызываем и выводим пересечение
    System.out.println("Пересечение: " + ps.intersection(set1, set2));

// Объединение
    System.out.println("Объединение: " + ps.union(set1, set2));

// Разность (элементы первого, которых нет во втором)
    System.out.println("Разность(set1\\set2): " + ps.relativeComplement(set1, set2));
}

}

