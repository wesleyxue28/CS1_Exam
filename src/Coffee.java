public class Coffee {
    public int orderNumber;
    public String beanFlavor;
    public boolean isIced;



    public Coffee(int porderNumber, String pbeanFlavor, boolean pisIced) {
        orderNumber = porderNumber;
        beanFlavor = pbeanFlavor;
        isIced = pisIced;
    }

    public void printInfo(){
        System.out.println("The Order Number is: " + orderNumber);
        System.out.println("The Bean Flavor is: " + beanFlavor);
        System.out.println("It is " + isIced+ " that coffee is iced.");
    }


}
