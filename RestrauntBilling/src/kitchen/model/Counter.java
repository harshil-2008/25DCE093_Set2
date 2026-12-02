
package kitchen.model;

public abstract class Counter implements Runnable {

    private String name;
    private String[] items;
    private DaySales sales;

    private int bills;
    private int rejected;
    private int amountCollected;

    public Counter(String name, String[] items, DaySales sales) {

        this.name=name;
        this.items=items;
        this.sales=sales;

        bills=0;
        rejected=0;
        amountCollected=0;
    }

    public abstract int extraCharge();

    @Override
    public void run() 
    {

        for (int i = 0; i < items.length; i++) 
        {
            String item=items[i];
            int price;
            try 
            {
                price = Menu.price(item) + extraCharge();
            }
            catch (ItemUnavailableException e) 
            {
                rejected++;
                System.out.println(name + " rejected: " + e.getMessage());
                continue;
            }

            try 
            {
                Thread.sleep(50);
            }
            catch (InterruptedException e) 
            {
                Thread.currentThread().interrupt();
                return;
            }

            int billNumber = sales.issueBill(price);

            bills++;
            amountCollected = amountCollected + price;

            System.out.println(String.format("B%02d", billNumber)+ " " + name+ " " + item+ " Rs. " + price);
        }
    }

    public String getName() 
    {
        return name;
    }

    public int getBills() 
    {
        return bills;
    }

    public int getRejected() 
    {
        return rejected;
    }

    public int getAmount() 
    {
        return amountCollected;
    }
}
