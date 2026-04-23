/** Реализация словаря для цифровых ключей длиной ровно 5 символов */
public class NumericDictionary extends AbstractDictionaryService {
    /** Путь к файлу для отображения в меню */
    private final String path;

    /** Инициализирует сервис с правилом: только 5 цифр */
    public NumericDictionary(String path) {
        super(path, "^[0-9]{5}$");
        this.path = path;
    }

    /** Возвращает название типа словаря и путь к его источнику */
    @Override
    public String getName() {
        return "Цифровой (5 цифр) -> " + path;
    }
}