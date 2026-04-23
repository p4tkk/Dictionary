import java.io.*;
import java.util.*;

/** Абстрактная реализация логики работы с файлом и фильтрации данных */
public abstract class AbstractDictionaryService implements DictionaryService {
    /** Путь к текстовому файлу словаря */
    private final String filePath;
    /** Регулярное выражение для проверки ключей конкретного языка */
    private final String regex;

    /** Конструктор для инициализации пути и правил валидации */
    public AbstractDictionaryService(String filePath, String regex) {
        this.filePath = filePath;
        this.regex = regex;
    }

    /** Читает файл и возвращает только те записи, ключи которых прошли валидацию */
    @Override
    public Map<String, String> readAll() {
        Map<String, String> data = new LinkedHashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("=");
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    if (key.matches(regex)) {
                        data.put(key, parts[1].trim());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        }
        return data;
    }

    @Override
    public boolean isValidKey(String key) {
        return key.matches(regex);
    }

    /** Добавляет новую запись в конец файла, если ключ соответствует формату */
    @Override
    public void add(String key, String value) {
        if (!isValidKey(key)) { // Используем новый метод для проверки
            System.out.println("Ошибка: ключ не соответствует требованиям языка!");
            return;
        }
        try (FileWriter fw = new FileWriter(filePath, true)) {
            fw.write(key + "=" + value + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Удаляет запись, переписывая файл без строк с указанным ключом */
    @Override
    public void delete(String key) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.startsWith(key + "=")) {
                    lines.add(line);
                }
            }
        } catch (IOException e) { e.printStackTrace(); }

        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            for (String line : lines) pw.println(line);
        } catch (IOException e) { e.printStackTrace(); }
    }

    /** Ищет перевод в списке отфильтрованных валидных записей */
    @Override
    public String find(String key) {
        return readAll().get(key);
    }
}