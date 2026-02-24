package medvet;

import medvet.model.Pet;
import medvet.service.PetService;
import medvet.exception.PetInexistenteException;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private PetService service = new PetService();

    private JTextField campoNome;
    private JTextField campoEspecie;
    private JTextArea areaResultado;

    public TelaPrincipal() {

        setTitle("Sistema MedVet");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        campoNome = new JTextField(15);
        campoEspecie = new JTextField(15);

        JButton botaoCadastrar = new JButton("Cadastrar");
        JButton botaoBuscar = new JButton("Buscar");

        areaResultado = new JTextArea(5, 30);

        add(new JLabel("Nome:"));
        add(campoNome);

        add(new JLabel("Espécie:"));
        add(campoEspecie);

        add(botaoCadastrar);
        add(botaoBuscar);

        add(areaResultado);

        // AÇÃO DO BOTÃO CADASTRAR
        botaoCadastrar.addActionListener(e -> {
            String nome = campoNome.getText();
            String especie = campoEspecie.getText();

            service.adicionarPet(new Pet(nome, especie));
            areaResultado.setText("Pet cadastrado com sucesso!");
        });

        // AÇÃO DO BOTÃO BUSCAR
        botaoBuscar.addActionListener(e -> {
            try {
                Pet pet = service.buscarPet(campoNome.getText());
                areaResultado.setText("Pet encontrado: " + pet.getNome());
            } catch (PetInexistenteException ex) {
                areaResultado.setText("Pet não encontrado!");
            }
        });

        setVisible(true);
    }
}