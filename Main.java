import java.util.Scanner;
import java.io.File;

public class Main {
    /** Главный цикл программы для выбора типа словаря и пути к файлу */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n    Главное меню ");
            System.out.println("1. Выбрать Латинский словарь (4 символа)");
            System.out.println("2. Выбрать Цифровой словарь (5 символов)");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");

            String choice = scanner.nextLine();
            if (choice.equals("0")) break;

            /** Запрос пути к файлу словаря на диске у пользователя */
            System.out.print("Введите путь к файлу словаря: ");
            String path = scanner.nextLine();

            /** Предварительная проверка наличия файла перед созданием сервиса */
            File file = new File(path);
            if (!file.exists()) {
                System.out.println("Внимание: Файл не найден. Будет создан новый при записи.");
            }

            /** Фабричная логика создания нужного сервиса в зависимости от выбора */
            DictionaryService activeService;
            if (choice.equals("1")) {
                activeService = new LatinDictionary(path);
            } else if (choice.equals("2")) {
                activeService = new NumericDictionary(path);
            } else {
                System.out.println("Неверный выбор.");
                continue;
            }

            /** Переход в подменю для работы с конкретным файлом */
            handleDictionary(activeService, scanner);
        }
    }

    /** Меню действий внутри выбранного словаря (просмотр, добавление, удаление, поиск) */
    private static void handleDictionary(DictionaryService service, Scanner sc) {
        while (true) {
            System.out.println("\nТекущий файл: " + service.getName());
            System.out.println("1. Просмотр записей");
            System.out.println("2. Добавить запись");
            System.out.println("3. Удалить по ключу");
            System.out.println("4. Поиск по ключу");
            System.out.println("0. Вернуться в главное меню");
            System.out.print("Действие: ");

            String action = sc.nextLine();
            if (action.equals("0")) break;

            switch (action) {
                /** Вывод только тех записей, которые соответствуют правилам словаря */
                case "1" -> {
                    var entries = service.readAll();
                    if (entries.isEmpty()) {
                        System.out.println("Словарь пуст или не содержит валидных данных.");
                    } else {
                        entries.forEach((k, v) -> System.out.println(k + " - " + v));
                    }
                }
                /** Ввод данных и вызов метода добавления с валидацией */
                case "2" -> {
                    System.out.print("Введите ключ: ");
                    String k = sc.nextLine();

                    if (!service.isValidKey(k)) {
                        System.out.println("Ошибка: ключ не соответствует формату словаря!");
                    } else {
                        System.out.print("Введите перевод: ");
                        String v = sc.nextLine();
                        service.add(k, v);
                        System.out.println("Запись успешно добавлена.");
                    }
                }
                /** Удаление строки из файла по введеному ключу */
                case "3" -> {
                    System.out.print("Введите ключ для удаления: ");
                    service.delete(sc.nextLine());
                    System.out.println("Готово.");
                }
                /** Поиск перевода среди валидированных данных */
                case "4" -> {
                    System.out.print("Ключ для поиска: ");
                    String res = service.find(sc.nextLine());
                    System.out.println(res != null ? "Результат: " + res : "Запись не найдена.");
                }
                default -> System.out.println("Неверная команда.");
            }
        }
    }
}