	/**
	 * This program does swaps the positions of
	 * two different elements in an array.
	 * @author Kadie Jenkins
	 * @version Monday, June 16, 2025
	 */
	
	/**
	 * This method will exchange the positions of the two elements
	 * k and j.
	 * @param k:  First element to exchange 
	 * @param j: Second element to exchange
	 * @return  The original arrary order and the exchanged 
	 * array order
	 */
	
	public static <T> void swap(T[] array, int k, int j)
	{
		T temp = array[k];
	    array[k] = array[j];
	    array[j] = temp;
	    }
	