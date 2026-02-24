package medvet;

public class PetInexistenteException extends Exception {

    public PetInexistenteException() {
        super();
    }

    public PetInexistenteException(String mensagem) {
        super(mensagem);
    }
}