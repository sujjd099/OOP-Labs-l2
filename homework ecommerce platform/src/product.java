public class product {
   private String name;
   private double price;
   private String description;
   private int quantity;
   private int code;
   
   public product (String name,double price,String description,int quantity,int code){
     this.name=name;
     this.price=price;
     this.description=description;
     this.quantity=quantity;
     this.code=code;
   }
   public String getname() {
    return name;
}

public double getprice() {
    return price;
}

public String getdescription() {
    return description;
}

public int getquantity() {
    return quantity;
}
public int getcode(){
    return code;
}

//for mannger
public void addquantity(int quantity){
    if(quantity>=0){
    this.quantity+=quantity;
    System.out.println("the new quantity after manager restock : "+this.quantity);
    }else
    System.out.println("the quantity can not be negtive");

}

public void addtocart(int quantity){
   if(quantity<=this.quantity){
    this.quantity-=quantity;
    System.out.println("the add sucsuss,the new quantity after customer buy : "+this.quantity);
   }else
    System.out.println("sorry we do not have that much from this item");
}
    
}
