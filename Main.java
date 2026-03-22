package so.ifsc.Lista.Ex2;

public class Main {
    public static void main(String[] args) {
        Dupla<Integer, Integer> dupla1 = new Dupla<>(10,20);
        dupla1.exibirDupla();
        dupla1.trocarValores();
        dupla1.exibirDupla();

        Dupla<Integer, String> dupla2 = new Dupla<>(120, "text");
        dupla2.exibirDupla();
//        dupla2.trocarValores();
        try {
            dupla2.trocarValores();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
