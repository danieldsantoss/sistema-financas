import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Arquivo {

    public static List<String> ler(String nome) {
        try {
            Path caminho = Path.of(nome);
            if (Files.exists(caminho)) {
                return Files.readAllLines(caminho);
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    public static void salvar(String nome, List<String> linhas) {
        try {
            Files.write(Path.of(nome), linhas);
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }
}
