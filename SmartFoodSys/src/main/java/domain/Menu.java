package domain;

public class Menu {
	private final int id;
    private final String name;
    private final double price;
    private boolean available ;
    
    
    
    
    public Menu(int id, String name, double price, boolean available){
    	 this.id = id;
         this.name = name;
         this.price = price;
         this.available = available;
    }
    
    public int getId() {
      	 
      	 return id;
       }
       
       public String getName() {
      	 
      	 return name;
       }

      public double getPrice() {
   	 
   	     return price ;
       }
      
      
      public boolean isAvailable() {
     	 
      return available ;
		}    

      
      public void setAvailable(boolean available) {
      	 
          this.available = available ;
    		} 
}
