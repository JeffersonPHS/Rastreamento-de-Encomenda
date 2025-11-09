public class Main {
    public static void main(String[] args) {
        Transportadora p = new Transportadora();
        System.out.println("=======Lista de Encomendas===\n");

        p.adicionarEncomenda(new Encomenda(1, "Jefferson", "Rua", "Postado" ));
        p.adicionarEncomenda(new Encomenda(2, "Markus", "Rua", "Postado" ));
        p.adicionarEncomenda(new Encomenda(3, "Mathues", "Rua", "Postado" ));
        p.adicionarEncomenda(new Encomenda(4, "Isabela", "Rua", "Postado" ));
        p.adicionarEncomenda(new Encomenda(5, "Robson", "Rua", "Postado" ));

        p.listarEncomendas();







// === Buscar emcomenda ====

        Encomenda t = p.buscarPorCodigo(166);
        if(t == null){
            System.out.println("Essa Encomenda nao existe!");
        } else

        t.exibirInfo();


// === Buscar emcomenda ====

        Encomenda encomendaEncontrada = p.buscarPorCodigo(3);

        encomendaEncontrada.atualizarStatus("Em trânsito");
        encomendaEncontrada.exibirInfo();

    }


}