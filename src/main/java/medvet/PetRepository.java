package medvet;

public interface PetRepository {

    void adicionarPet(Pet pet);

    Pet buscarPet(String nome) throws PetInexistenteException;

    void removerPet(String nome) throws PetInexistenteException;
}