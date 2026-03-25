package strategy2;

import java.util.Random;

import strategy2.ordenar.BubbleSort;
import strategy2.ordenar.ListaInteiros;
import strategy2.ordenar.QuickSort;

public class Sistema {

	public static void main(String[] args) {

		ListaInteiros lista = new ListaInteiros();

        lista.add(7);
        lista.add(4);
        lista.add(1);
        lista.add(2);
       lista.sort(new BubbleSort());

       System.out.println(lista);
	}

}
