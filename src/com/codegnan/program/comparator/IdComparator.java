package com.codegnan.program.comparator;


import java.util.Comparator;

public class IdComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		
		int currentId = 0,anotherId = 0;
		
		if(o1 instanceof Product ) {
			Product currentProduct = (Product) o1;
			Product anotherProduct = (Product) o2;
			
			currentId = currentProduct.getProductId();
			anotherId = anotherProduct.getProductId();
		}
		else if(o1 instanceof Order ) {
			Order currentOrder = (Order) o1;
			Order anotherOrder = (Order) o2;
			
			currentId = currentOrder.getOrderId();
			anotherId = anotherOrder.getOrderId();
		}
		
		else if(o1 instanceof Customer ) {
			Customer currentCustomer = (Customer) o1;
			Customer anotherCustomer = (Customer) o2;
			
			currentId = currentCustomer.getCustomerId();
			anotherId = anotherCustomer.getCustomerId();
			
		}
		if(currentId > anotherId) {
			return -1;
		}
		else if(currentId < anotherId) {
			return 1;
		}
		return 0;
	}

}
