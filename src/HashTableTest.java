public class HashTableTest {

    public static void main(String[] args) {
        HashTable hashTable = new HashTable(5);
        hashTable.add(1,"Yağız");
        hashTable.add(4,"Ayça");
        hashTable.add(14,"Memet");
        hashTable.add(12,"Yağmur");
        hashTable.add(10,"Musa");
        hashTable.add(24,"Yiğit");
        hashTable.add(22,"Neziha");
        hashTable.add(33,"Tuba");
        hashTable.add(43,"Nihat");
        hashTable.add(53,"Ela");

        hashTable.delete(24);
        hashTable.delete(10);
        //hashTable.delete(1);
        //hashTable.delete(22);
        hashTable.delete(33);


        hashTable.print();


    }
}
