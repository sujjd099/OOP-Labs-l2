public class start {
    public static void main(String[] args) throws Exception {
       customer c=new customer("soujoud");
       product p=new product("dress",100.0,"a red dress with princess Ball gown",4,987);

       System.out.println("welcome "+c.getname()+" to our shop");
       System.out.println("the product you chose is :");
       System.out.println(p.getname()+" it cost "+p.getprice()+" and there are only "+p.getquantity());
       System.out.println("---------------------------------------");

       p.addtocart(1);
       p.addtocart(5);
       p.addquantity(20);
       p.addtocart(5);

    }
}
