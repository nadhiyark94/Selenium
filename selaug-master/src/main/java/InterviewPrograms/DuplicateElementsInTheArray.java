package InterviewPrograms;

public class DuplicateElementsInTheArray {
	
	//using count array
	
	public static void main(String[] args) 
    {
	
		int arr[] = {4, 2, 4, 5, 2, 3, 1}; 
		int size = arr.length;
		
		/*
	        int count[] = new int[size]; 
	         
	        int i; 
	  
	        System.out.println("Repeated elements are : "); 
	        for (i = 0; i < size; i++)  
	        { 
	            if (count[arr[i]] == 1) 
	                System.out.print(arr[i] + " "); 
	            else
	                count[arr[i]]++; 
	        } 
	    */
		
		
		System.out.println("Repeated Elements are :"); 
		int i,j;
        for (i = 0; i < size; i++)  
        { 
            for (j = i + 1; j < size; j++)  
            { 
                if (arr[i] == arr[j])  
                    System.out.print(arr[i] + " "); 
            } 
        } 
    } 
    
    } 
	  
	     
	        
	        
	       
	  
