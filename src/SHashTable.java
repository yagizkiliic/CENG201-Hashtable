public class SHashTable {

    StringNode[] dataMap;
    int size;

    public SHashTable(int size) {
       dataMap = new StringNode[size];
    }

    private int hash(String key){
        int hash = 0;
        char[] keyChars = key.toCharArray();
        for (int i = 0; i<keyChars.length; i++){
            int asciiValue = keyChars[i];
            hash = (hash+asciiValue*23)% dataMap.length;
        }
        return  hash;
    }

    public void set(String key, int value){
        int index = hash(key);
        StringNode newNode = new StringNode(key,value);
        if (dataMap[index] == null){
            dataMap[index] = newNode;
        }else {
            StringNode temp = dataMap[index];
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public void setPrepend(String key, int value){
        int index = hash(key);
        StringNode newNode = new StringNode(key,value);
        if (dataMap[index] == null){
            dataMap[index] = newNode;
        }else {
           newNode.next = dataMap[index];
           dataMap[index] = newNode;
        }
    }

    public int get(String key){
        int index = hash(key);
        StringNode temp = dataMap[index];
        while (temp != null){
            if (temp.next.equals(key)){
                return temp.value;
            }
            temp = temp.next;
        }
        return 0;
    }

    public void printTable() {
        for (int i = 0; i < dataMap.length; i++) {
            System.out.println(i + ":");
            StringNode temp = dataMap[i];
            while (temp != null) {
                System.out.println("  {" + temp.key + "= " + temp.value + "}");
                temp = temp.next;
            }
        }
    }
}

