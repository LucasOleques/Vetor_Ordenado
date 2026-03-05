public class VetorOrdenado {
    int capacidade;
    int ultimaPosicao;
    int[] vetor;

    public VetorOrdenado(int capacidade){
        this.capacidade = capacidade;
        this.ultimaPosicao = -1;
        this.vetor = new int[capacidade];
    }

    public void imprimir(){
        if (this.ultimaPosicao == -1){ 
            System.out.println("O vetor está vazio");
        } else {
            for (int i = 0; i <= this.ultimaPosicao; i++){
                System.out.println(i + " - " + this.vetor[i]);
            }
        }
    }

    public void inserir(int valor){
        if (this.ultimaPosicao == this.capacidade -1){
            System.out.println("Capacidade máxima atingida");
            return;
        }

        int posicao = 0;

        for( int i = 0; i <= this.ultimaPosicao; i++ ){
            posicao = i;
            if (this.vetor[i] > valor){
                break;
            }
            if (i == this.ultimaPosicao){
                posicao = i + 1;
            }
        }

        int x = this.ultimaPosicao;
        while ( x >= posicao){
            this.vetor[x + 1] = this.vetor[x];
            x -= 1;
        }

        this.vetor[posicao] = valor;
        this.ultimaPosicao += 1;
    }
}