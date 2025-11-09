public class Transportadora {
    private Encomenda[] encomendas = new Encomenda[10];
    private int quantidade = 0;

    public void adicionarEncomenda(Encomenda encomenda) {

        if(quantidade < encomendas.length) {
            encomendas[quantidade] = encomenda;
            quantidade ++;
        }


        else{
            System.out.println("Encomenda já esta cheio!")

       ;
        }
    }


    public void listarEncomendas() {
        for(int i = 0; i < quantidade; i++){
            encomendas[i].exibirInfo();
        }
    }

    public Encomenda buscarPorCodigo(int codigo) {
        System.out.println("=======Buscador===\n");

        for(int i = 0; i < quantidade; i++){

               if(codigo == encomendas[i].getCodigo()){
                   return encomendas[i];
               }

        }
         return null;
    }


}
