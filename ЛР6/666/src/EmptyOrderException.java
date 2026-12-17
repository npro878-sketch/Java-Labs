// extends Exception - значит, исключение проверяемое (checked):
// Java заставит либо поймать его (catch), либо написать throws в объявлении метода
public class EmptyOrderException extends Exception {
    public EmptyOrderException(String message) {
        super(message);  // текст ошибки передаём родителю - потом его отдаст getMessage()
    }
}