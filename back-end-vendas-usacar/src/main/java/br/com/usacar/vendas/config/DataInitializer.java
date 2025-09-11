package br.com.usacar.vendas.config;


/**import br.com.usacar.vendas.model.StatusCarroModel;
import br.com.usacar.vendas.repository.StatusCarroRepository;
import org.hibernate.annotations.Comment;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final StatusCarroRepository statusCarroRepository;

    public DataInitializer(StatusCarroRepository statusCarroRepository) {
        this.statusCarroRepository = statusCarroRepository;
    }

    @Override
    public void run(String... args) {
        adicionarStatusSeNaoExistir("Disponível");
        adicionarStatusSeNaoExistir("Vendido");
        adicionarStatusSeNaoExistir("Reservado"); // Novo status
    }

    private void adicionarStatusSeNaoExistir(String nomeStatus) {
        boolean existe = statusCarroRepository
                .findAll()
                .stream()
                .anyMatch(s -> s.getNome().equalsIgnoreCase(nomeStatus));

        if (!existe) {
            StatusCarroModel status = new StatusCarroModel();
            status.setNome(nomeStatus);
            statusCarroRepository.save(status);
            System.out.println("✅ Status adicionado: " + nomeStatus);
        }
    }
}
*/