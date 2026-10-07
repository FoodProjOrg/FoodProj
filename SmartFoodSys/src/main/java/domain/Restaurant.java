package domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Restaurant {
	private final int id;
    private final String name;
    private boolean open;
    private final List<Menu> menu = new ArrayList<>();

    
    public Restaurant(int id , String name , boolean open) {
    	this.id= id ; 
    	this.name=name ; 
    	this.open = open ;
    }
    
    public int getId() {
   	 
   	 return id;
    }
    
    public String getName() {
   	 
   	 return name;
    }

   public boolean isOpen() {
	 
	 return open ;
    }
   
   
   public void setOpen(boolean open) {
  	 
  	 this.open = open;
       }
   
   
   public List<Menu> getMenu() { return Collections.unmodifiableList(menu); }

}
