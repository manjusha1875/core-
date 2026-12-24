
        package com.Collections;

        import java.util.ArrayList;
        import java.util.Collections;
        import java.util.Comparator;

        public class comparator {

            public static void main(String[] args) {

                ArrayList<Mobile> list = new ArrayList<>();

                list.add(new Mobile("T10", "Redmi", "Blue", 16000.00));
                list.add(new Mobile("A15", "Samsung", "Black", 20000.00));
                list.add(new Mobile("V30", "Vivo", "White", 18000.00));
                list.add(new Mobile("G5", "Realme", "Green", 12000.00));

                Comparator<Mobile> comp = new Comparator<Mobile>() {

                    @Override
                    public int compare(Mobile m1, Mobile m2) {
                        return Double.compare(m1.price, m2.price);
                    }
                };

                Collections.sort(list, comp);

                for (Mobile m : list) {
                    System.out.println(m);
                }
            }
        }
