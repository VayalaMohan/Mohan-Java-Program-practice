package mohan.collection.practice;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/**
 * Collections is an api, store homogenioue and hetrogenious objects without any
 * size limitation It does provided set of methods to manage the data with
 * effort less Due to this improve the performance and more efficient. Improve
 * the code quality It would provided 3 set of Interfaces to manage the objects.
 * 1. List --> ArrayList, LinkedArrayList, Stack and queue, vector 2. Set -->
 * HashSet, LinkedHashSet, TreeSet, 3. Map --> HashMap, LinkedHashMap,
 * HashTable, TreeMap, ConcurrentHashMap 4. Queue -> 5. Dequeue -> * Each one
 * has designed by own purpose. Each one has their own behavior and purpose
 * 
 * @author Mohan
 *
 */
public class CollectionUtil implements Collection {

	public static void main(String[] args) {

		// Set example
		Set<String> set = new HashSet<>();
		set.add(null);
		set.add("apple");
		set.add("banana");
		set.add("orange");
		set.add(null); // Duplicate ignored
		//System.out.println("Set: " + set);
		
		System.out.println("A".compareTo("Z")); 
		System.out.println("a".compareTo(null)); 

	}

	@Override
	public boolean add(Object arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean addAll(Collection arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void clear() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean contains(Object arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean containsAll(Collection arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Iterator iterator() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean remove(Object arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean removeAll(Collection arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean retainAll(Collection arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Object[] toArray() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object[] toArray(Object[] arg0) {
		// TODO Auto-generated method stub
		return null;
	}

}
