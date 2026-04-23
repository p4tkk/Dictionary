import java.util.Map;

/** Интерфейс сервиса для управления записями словаря и их валидации */
public interface DictionaryService {
    /** Получить все валидные записи из файла в виде Map */
    Map<String, String> readAll();

    /** Добавить новую пару в файл, если ключ проходит проверку */
    void add(String key, String value);

    /** Удалить строку из файла по конкретному ключу */
    void delete(String key);

    /** Найти перевод слова по ключу среди валидных записей */
    String find(String key);

    /** Получить описание словаря и путь к файлу для вывода в меню */
    String getName();

    /** Проверить, соответствует ли ключ правилам данного словаря */
    boolean isValidKey(String key);
}