public class Teste14 {
    public static void main(String[]args){
        Pilha<Integer>pilha= new Pilha<Integer>(5);

        for(int i=1;i<=10;i++){
            pilha.empilha(i);
        }
        System.out.println(pilha);
        System.out.println(pilha.tamanho());
    }    
}
