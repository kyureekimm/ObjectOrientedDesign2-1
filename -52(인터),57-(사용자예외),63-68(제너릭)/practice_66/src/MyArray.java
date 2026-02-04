
 class MyArray {
	 static <T> T pickNew(T[] array, int index) throws NoSuchIndexException {
	        if (index < 0 || index >= array.length) {
	            throw(new NoSuchIndexException());
	        }
	        return array[index];
	    }
	    static <T> void displayArray(T[] array) {
	        for (int i = 0; i < array.length; i++) {
	            System.out.print(array[i] + "     ");
	        }
	    }
	    static <T> void swap(T[] array, int i, int j) {
	        T tmp;
	        tmp = array[i];
	        array[i] = array[j];
	        array[j] = tmp;
	    }
}
