public class Game{
    Player[] players = new Player[3]; //guardar array de jogadores 
    
    public Game(Player p1, Player p2, Player p3) {//os parâmetros permitem passar objetos Player para dentro do construtor na hora de criar o jogo
        players[0] = p1;
        players[1] = p2;
        players[2] = p3;
    }//preenche as 3 posicões do array 


int contadorVitorias = 3;
int rodada= 0;

    //método que inicia o jogo
    public void ganhador(){
        while (players[0].numVitoria < contadorVitorias &&
               players[1].numVitoria < contadorVitorias &&
               players[2].numVitoria < contadorVitorias) {

            rodada++;

            System.out.println("\n========================\n");
            System.out.println("Rodada "+ rodada + ":");

            for (int i = 0; i<3; i++){
                players[i].jogada();
                System.out.println(players[i].nome + ": " + players[i].nomeJogada());
            }

            int j1 = players[0].jogadaAtual;
            int j2 = players[1].jogadaAtual;
            int j3 = players[2].jogadaAtual;  
            int jogadaVencedora;
            //todos iguais
            if (j1 == j2 && j2 == j3){
                System.out.println("Empate! Ninguém pontua.");
                
            }
            //todos diferentes
            else if (j1 != j2 && j1 != j3 && j2 != j3){
                System.out.println("Empate! Ninguém pontua.");
            }
            else {
                if ((j1 == 0 && (j2 == 2 || j3 == 2)) || 
                    (j2 == 0 && (j1 == 2 || j3 == 2)) ||
                    (j3 == 0 && (j1 == 2 || j2 == 2))){
                        jogadaVencedora = 0;
                } else if ((j1 == 1 && (j2 == 0 || j3 == 0)) || 
                           (j2 == 1 && (j1 == 0 || j3 == 0)) ||
                           (j3 == 1 && (j1 == 0 || j2 == 0))){
                            jogadaVencedora = 1;
                } else {
                    jogadaVencedora = 2;   
                }
                //dar o ponto a quem venceu
                for (int i = 0; i < 3; i++){
                    if (players[i].jogadaAtual == jogadaVencedora){
                        players[i].numVitoria++;
                        System.out.println("Vencedor(es): " + players[i].nome);
                    }
                }
                
            }

       }
    //vencedor depois das 3 paartidas
    System.out.println("\n=== Fim de jogo ===");
    System.out.println("Rodadas totais: " + rodada);
    System.out.println("Placar final: " 
    + players[0].nome + "=" + players[0].numVitoria + " | " 
    + players[1].nome + "=" + players[1].numVitoria + " | " 
    + players[2].nome + "=" + players[2].numVitoria );

    for (int i = 0; i<3; i++){
        if (players[i].numVitoria >= contadorVitorias){
            System.out.println("Vencedor: " + players[i].nome);
        }
    }
    }


}