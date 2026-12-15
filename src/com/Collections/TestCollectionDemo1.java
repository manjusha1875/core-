package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {
  Collection<String>c1=new ArrayList();
  // it accept <String> ..<generic type >
  c1.add("manju");
  c1.add("java");
  c1.add("Vcube");
  c1.add(null);
  c1.add(null);
  System.out.println(c1);
	}

}
