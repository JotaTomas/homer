public class Main {
    public static void main(String[] args) {
        ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();

        lista.inserirFim("Homer");
        lista.inserirFim("Marge");
        lista.imprimir();

        lista.limpar();
        lista.imprimir();

        lista.inserirFim("Homer");
        lista.inserirPosicao("Bart", 0);
        lista.inserirPosicao("Moll", 1);
        lista.imprimir();
        lista.limpar();

        lista.inserirFim("Homer");
        lista.inserirFim("Bart");
        lista.inserirInicio("Lisa");
        lista.imprimir();
        System.out.println("Tamanho: " + lista.tamanho());
        lista.limpar();
        lista.imprimir();

        lista.inserirFim("Homer");
        lista.inserirFim("Maggie");
        lista.inserirPosicao("Bart", 0);
        lista.inserirPosicao("Marge", 1);
        lista.imprimir();
        System.out.println("Lisa está na lista? " + lista.contem("Lisa"));
        lista.limpar();

        lista.inserirFim("Homer");
        lista.inserirFim("Bart");
        lista.imprimir();
        System.out.println("Tamanho: " + lista.tamanho());
        System.out.println("Contém Marge? " + lista.contem("Marge"));
        System.out.println("Contém Homer? " + lista.contem("Homer"));
        System.out.println("Contém Bart? " + lista.contem("Bart"));
        System.out.println("Contém Maggie? " + lista.contem("Maggie"));
        lista.limpar();

        lista.inserirInicio("Homer");
        lista.inserirInicio("Bart");
        lista.inserirFim("Marge");
        lista.inserirPosicao("Maggie", 1);
        lista.inserirInicio("Ned Flanders");
        lista.inserirFim("Sr. Burns");
        lista.imprimir();

        lista.removerFim();
        lista.imprimir();

        lista.removerPosicao(1);
        lista.imprimir();
        System.out.println("Tamanho: " + lista.tamanho());
        System.out.println("Contém Marge? " + lista.contem("Marge"));
        System.out.println("Contém Homer? " + lista.contem("Homer"));
        System.out.println("Contém Bart? " + lista.contem("Bart"));
        System.out.println("Contém Maggie? " + lista.contem("Maggie"));

        lista.removerInicio();
        lista.imprimir();
        System.out.println("Tamanho: " + lista.tamanho());

        System.out.println("Contém Marge? " + lista.contem("Marge"));
        System.out.println("Contém Homer? " + lista.contem("Homer"));
        System.out.println("Contém Bart? " + lista.contem("Bart"));
        System.out.println("Contém Maggie? " + lista.contem("Maggie"));
        lista.limpar();
        lista.imprimir();
    }
}