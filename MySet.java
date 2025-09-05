package application;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MySet<E> implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<E> mySet;

	public MySet() {
		this.mySet = new ArrayList<E>();
	}
	
	public boolean add(E e) {
		for (E e1 : mySet) {
			if (e.equals(e1)) {
				return false;
			}
		}
		mySet.add(e);
		return true;
	}
	
	public List<E> get() {
		return this.mySet;
	}
	
	public E get(int i) {
		return this.mySet.get(i);
	}

	boolean isEmpty() {
		return mySet.isEmpty();
	}
	
	public boolean remove(E e) {
		int removeIndex = -1;
		for (int i = 0; i < mySet.size(); i++) {
			if (mySet.get(i).equals(e)) {
				removeIndex = i;
			}
		}
		if (removeIndex < 0) {
			return false;
		}
		mySet.remove(removeIndex);
		return true;
	}
	
	
	public int size() {
		return mySet.size();
	}
	
	public boolean contains(E e) {
		for (E e1 : mySet) {
			if (e.equals(e1)) {
				return false;
			}
		}
		return true;
	}
	//void clear();
	//iterator( )


	
}
