/** Реализация словаря для латинских слов длиной ровно 4 символа */
public class LatinDictionary extends AbstractDictionaryService {
    /** Путь к файлу для отображения в меню */
    private final String path;

    /** Инициализирует сервис с правилом: только 4 латинских буквы */
    public LatinDictionary(String path) {
        super(path, "^[a-zA-Z]{4}$");
        this.path = path;
    }

    /** Возвращает название типа словаря и путь к его источнику */
    @Override
    public String getName() {
        return "Латинский (4 символа) -> " + path;
    }
}