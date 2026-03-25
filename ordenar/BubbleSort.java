package strategy2.ordenar;

public class BubbleSort implements Ordenador {

    private void bubbleSort(int[] itens){
        int n = itens.length;
        boolean trocou;

        for (int i = 0; i < n - 1; i++) {
            trocou = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (itens[j] > itens[j + 1]) {
                    // troca
                    int temp = itens[j];
                    itens[j] = itens[j + 1];
                    itens[j + 1] = temp;

                    trocou = true;
                }
            }

            // otimização: se não houve troca, já está ordenado
            if (!trocou) {
                break;
            }
        }
    }

    @Override
    public void ordenar(int[] itens){
        bubbleSort(itens);
    }
}