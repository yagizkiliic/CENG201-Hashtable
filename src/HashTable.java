public class HashTable {

    Node[] array;
    int size;

    public HashTable(int size){
        this.size = size;
        array = new Node[size];
        for (int i=0; i<size;i++){
            array[i] = new Node();
        }
    }
    int Hash(int key){
        return(key % size);
    }
   void add(int key, String name){
        int index = Hash(key);  // İlk olarak index değeri olan node'a konumlandı. -> 13 ise 3 nolu nodeArray'de
        Node newNode = new Node(key,name);
        Node temp = array[index];
        while (temp.next != null){ // ilgili array'in sonuna ekledik
            temp = temp.next;
        }
        temp.next = newNode;
   }

    void prepend(int key, String name){
        int index = Hash(key);
        Node newNode = new Node(key, name);
        newNode.next = array[index].next;
        array[index].next = newNode;
    }





    void delete(int key){
        int index = Hash(key); // Silinecek düğümün dizi index'i
        Node temp = array[index];
        Node temp2 = array[index];

        if (temp.next == null){
            System.out.println("There is no node");
        } else if (temp.next.next == null && temp.next.key == key) {
            //System.out.println(temp.next.name +"deleted");
            temp.next = null;
        }else {
            while(temp.next != null){
                temp2 = temp;
                temp = temp.next;
                if (temp.key == key){
                    //System.out.println(temp.name +"deleted");
                    temp2.next = temp.next;
                }

            }
        }
    }

    void print(){
        for (int i=0; i<size;i++){
            Node temp = array[i];
            System.out.print("Array"+"["+i+"] ->");
            if (temp.next != null){
                while (temp.next != null){
                    System.out.print(temp.next.name + "-" + temp.next.key +"->");
                    temp = temp.next;
                }
            }
            System.out.println();
        }
    }



}
