package Projeto.Exceptions;

public class NaoTemContatosException extends Exception {
    @Override
    public String getMessage() {
        return "\nNao existem contatos.\n";
    }
}
