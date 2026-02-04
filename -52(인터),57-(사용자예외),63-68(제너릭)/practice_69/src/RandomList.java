import java.util.ArrayList;
class RandomList<T> {
    ArrayList<T> list;
    
    public RandomList() {
        list = new ArrayList<T>();
    }
    
    public void add(T item) {
        list.add(item);
    }
    public T selectLast() {
        int lastIndex = list.size() - 1;
        return list.get(lastIndex);
    }
    public void print() {
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + "     ");
        }
    }
}