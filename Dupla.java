package so.ifsc.Lista.Ex2;

public class Dupla <T, U> {

    private T primeiro;
    private U segundo;

    public Dupla(T primeiro, U segundo){
        this.primeiro = primeiro;
        this.segundo = segundo;
    }

    public T getPrimeiro() {
        return primeiro;
    }

    public void setPrimeiro(T primeiro) {
        this.primeiro = primeiro;
    }

    public U getSegundo() {
        return segundo;
    }

    public void setSegundo(U segundo) {
        this.segundo = segundo;
    }

    public void trocarValores(){
//        getClass().equals vai pegar o tipo e comparar com o segundo
        if(primeiro != null && segundo != null && primeiro.getClass().equals(segundo.getClass())){
//            faz a troca dos valores
            T temp= primeiro;
            primeiro = (T) segundo;
            segundo = (U) temp;
        }else{
            throw new IllegalArgumentException("Tipos incompátiveis");
        }
    }
    public void exibirDupla(){
        System.out.println("Dupla: ["+ primeiro+ ", " + segundo+"]");
    }
}
