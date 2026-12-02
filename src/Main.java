void main() {
    ArrayList<Integer> sayilar= new ArrayList<Integer>();
    sayilar.add(0,8);
    sayilar.add(1,10);
    sayilar.add(2,6);
    sayilar.add(3,2);
    sayilar.add(4,3);
    sayilar.add(5,5);
    sayilar.add(6,1);
    sayilar.add(7,4);
    sayilar.add(8,7);
    sayilar.add(9,9);
    System.out.println("İlk hali="+sayilar);
    for(int i=1;i<999;i++){
        if (sayilar.get(0)>sayilar.get(1)){
            int gecici = sayilar.get(0);
            sayilar.set(0,sayilar.get(1));
            sayilar.set(1,gecici);
        } else if (sayilar.get(1)>sayilar.get(2)) {
            int gecici = sayilar.get(1);
            sayilar.set(1,sayilar.get(2));
            sayilar.set(2,gecici);
        }else if (sayilar.get(2)>sayilar.get(3)) {
            int gecici = sayilar.get(2);
            sayilar.set(2, sayilar.get(3));
            sayilar.set(3, gecici);
        }else if (sayilar.get(3)>sayilar.get(4)) {
            int gecici = sayilar.get(3);
            sayilar.set(3, sayilar.get(4));
            sayilar.set(4, gecici);
        }else if (sayilar.get(4)>sayilar.get(5)) {
            int gecici = sayilar.get(4);
            sayilar.set(4, sayilar.get(5));
            sayilar.set(5, gecici);
        }else if (sayilar.get(5)>sayilar.get(6)) {
            int gecici = sayilar.get(5);
            sayilar.set(5, sayilar.get(6));
            sayilar.set(6, gecici);
        }else if (sayilar.get(6)>sayilar.get(7)) {
            int gecici = sayilar.get(6);
            sayilar.set(6, sayilar.get(7));
            sayilar.set(7, gecici);
        }else if (sayilar.get(7)>sayilar.get(8)) {
            int gecici = sayilar.get(7);
            sayilar.set(7, sayilar.get(8));
            sayilar.set(8, gecici);
        }else if (sayilar.get(8)>sayilar.get(9)) {
            int gecici = sayilar.get(8);
            sayilar.set(8, sayilar.get(9));
            sayilar.set(9, gecici);
        }
    }
    System.out.println("Son hali="+sayilar);
}