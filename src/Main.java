import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        try (Scanner scan = new Scanner(System.in)) {
            System.out.println("Digite a capacidade do vetor:");
            int capacidade_vetor = scan.nextInt();
            VetorOrdenado vetor_ordenando = new VetorOrdenado(capacidade_vetor);
            System.out.println("Digite os valores para inserir no vetor:");
            for (int i = 0; i < capacidade_vetor; i++){
                int valor = scan.nextInt();
                vetor_ordenando.inserir(valor);
            }
            System.out.println("\nVetor ordenado:");
            vetor_ordenando.imprimir();
        } catch (Exception e) {
            System.out.println("Ocorreu um erro: " + e.getMessage());
        }
    }
}
