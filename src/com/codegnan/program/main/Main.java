package com.codegnan.program.main;

import java.util.ArrayList;
import java.util.Collections;

import com.codegnan.program.comparator.Product;
import com.codegnan.program.comparator.IdComparator;

public class Main {

	public static void main(String[] args) {
		Product product1 = new Product(01,100,"dress");
		Product product5 = new Product(05,100,"pant");
		Product product2 = new Product(02,100,"ball");
		
		Product product3 = new Product(03,100,"fridge");
		Product product4 = new Product(04,100,"tv");
		
		ArrayList list = new ArrayList();
		list.add(product1);
		list.add(product2);
		list.add(product3);
		list.add(product4);
		list.add(product5);
		
		Collections.sort(list, new IdComparator());
		
		for(Object obj : list) {
			Product product = (Product) obj;
			System.out.println("Product id : "+ product.getProductId());
			System.out.println("Product Name : "+product.getProductName());
			System.out.println("Product Price : "+product.getProductPrice());
			System.out.println();
		}
		
		

	}

}
