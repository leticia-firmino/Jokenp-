import java.util.Random;

public class Player {
    String nome;
    int jogadaAtual;
    int numVitoria;

    //construtor 
    public Player(String nome){ //como o argumento só ta o "nome", quando for chamar ele no GameLouncher, coloca só o nome do jogador 
        this.nome = nome;
        this.jogadaAtual = -1;
        this.numVitoria = 0;
    }

    public int jogada() {
        Random r = new Random();
        jogadaAtual = r.nextInt(3); //coloca o número sorteado em "jogadaAtual"
        return jogadaAtual;
    }

    public String nomeJogada() {

        switch (jogadaAtual){
            case 0:
                return "Pedra";
            case 1:
                return "Papel";
            case 2:
                return "Tesoura";
            default:
                return "";
        }
    }



    public void adicionarVitoria() {
     this.numVitoria++;
    }

/*     public String getNome() {
        return this.nome;
    }

    public int getNumVitoria() {
        return this.numVitoria;
    }

    public int getJogadaAtual() {
        return this.jogadaAtual;
    } 
*/
}
//Um getter é um método usado para acessar (ler) o valor de um atributo privado ou protegido de uma classe.