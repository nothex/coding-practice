import java.util.ArrayList;

public class AL2D
{
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> groceryList=new ArrayList();

        ArrayList<String> bakeryList= new ArrayList<String>();
        bakeryList.add("pasta");
        bakeryList.add("Donuts");
        bakeryList.add("Garlic bread");

        ArrayList<String> produceList= new ArrayList<String>();
        produceList.add("tomatoes");
        produceList.add("zucchini");
        produceList.add("peppers");

        ArrayList<String> drinkList= new ArrayList<String>();
        drinkList.add("soda");
        drinkList.add("coffee");

        groceryList.add(bakeryList);
        groceryList.add(produceList);
        groceryList.add(drinkList);
        System.out.println(groceryList.get(2).get(1));

    }
}
