package medvet;

import java.util.ArrayList;
import java.util.List;

public class PetService implements PetRepository {

    private List<Pet> pets = new ArrayList<>();

    @Override
    public void adicionarPet(Pet pet) {
        pets.add(pet);
    }

    @Override
    public Pet buscarPet(String nome) throws PetInexistenteException {
        for (Pet pet : pets) {
            if (pet.getNome().equalsIgnoreCase(nome)) {
                return pet;
            }
        }
        throw new PetInexistenteException("Pet não encontrado.");
    }

    @Override
    public void removerPet(String nome) throws PetInexistenteException {
        Pet pet = buscarPet(nome);
        pets.remove(pet);
    }
}