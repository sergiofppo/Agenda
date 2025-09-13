package Projeto.Exceptions;

public class AgendaCheiaException extends Exception {
    @Override
    public String getMessage() {
        return "\nAgenda ja esta cheia.\n";
    }
}
