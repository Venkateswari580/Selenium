package collections;

import java.util.HashSet;
import java.util.Iterator;

public class Hashset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//HashSet<Integer> hs=new HashSet<>();
		//HashSet<Integer> hs1=new HashSet<>(100);
		/*HashSet<Integer> hs=new HashSet<Integer>();
		hs.add(20);
		hs.add(35);
		hs.add(40);
		hs.add(null);
		System.out.println(hs);
		hs.remove(null);
		System.out.println(hs);
		System.out.println(hs.contains(35));
		System.out.println(hs.contains("cgt"));
		
		System.out.println(hs.isEmpty());
		/*for(Object o:hs)
		{
			System.out.println(o);
		}
		Iterator<Integer> it=hs.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());	
		}
		
		HashSet<Integer> evennumbers=new HashSet<>();
		evennumbers.add(2);
		evennumbers.add(4);
		evennumbers.add(6);
		System.out.println(evennumbers);
		
		HashSet<Integer> numbers=new HashSet<>();
		numbers.addAll(evennumbers);
		numbers.add(8);
		System.out.println(numbers);
		numbers.removeAll(evennumbers);
		System.out.println(numbers);
		
		*/
		
		//union,intersection,difference
		HashSet<Integer> set=new HashSet<>();
		set.add(1);
		set.add(2);
		set.add(3);
		set.add(4);
		set.add(5);
		System.out.println("first set:"+set);
		HashSet<Integer> set1=new HashSet<>();
		set1.add(3);
		set1.add(4);
		set1.add(5);
		System.out.println("Second set:"+set1);
		//union
		//set.addAll(set1);
		//System.out.println(set);
		
		//intersection
		//set.retainAll(set1);
		//System.out.println(set);
		
		//difference
	//	set.removeAll(set1);
		//System.out.println(set);
		
		//subset of set
		System.out.println(set.containsAll(set1));
		

	}

}
