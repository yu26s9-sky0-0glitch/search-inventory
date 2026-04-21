package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    static void main(){
        //get the loaded Inventory
        ArrayList<Product> inventory = getInventory();
        int command;
        //start a loop with prompt
        do{
            command = Console.promptForInt("""
                    What do you want to do?
                    1- List all products
                    2- Lookup a product by its id
                    3- Find all products within a price range
                    4- Add a new product
                    5- Quit the application
                    Enter command:""");

        //use switch command control the flow
            switch (command){
                case 1:
                    listAllProducts(inventory);
                    break;

                case 2:
                    lookupById(inventory);
                    break;

                case 3:
                    lookupByPrice(inventory);
                    break;

                case 4:
                    addProduct(inventory);
                    break;

                case 5:
                    break;
                default:
                    System.out.println("Invalid Command! Please Try Again. ");
            }
        }while (command!=5);
        //exit loop if 5

    }




    //load the data from csv split it and load into the inventory class
    private static ArrayList<Product> getInventory() {
        //load csv and split it
        ArrayList<Product> inventory = new ArrayList<Product>();
        try{
        FileReader fr = new FileReader("data/inventory.csv");
        BufferedReader bufReader = new BufferedReader(fr);
        String input;
        while((input = bufReader.readLine()) != null){
            String[] parts = input.split("\\|");
            //parse all inputs into required type and add it into Product inventory.
            inventory.add(new Product(Integer.parseInt(parts[0]),parts[1],Float.parseFloat(parts[2])));
        }}catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return inventory;
    }


    //1 loop and call display
    private static void listAllProducts(ArrayList<Product> inventory) {
        //sort before displaying so all newly added items are sorted too
        inventory.sort(Comparator.comparing(Product::getName));
        for (Product p : inventory) {
            displayProduct(p);
        }
    }


    //prompt for id loop through match and call display

    private static void lookupById(ArrayList<Product> inventory) {
        int id = Console.promptForInt("Enter the product id: ");
        for (Product p : inventory) {
            if (p.getId() == id) {
                displayProduct(p);
            }

        }
    }
    // 3 prompt for price min and max split loop through find the items within range and call display
    private static void lookupByPrice(ArrayList<Product> inventory) {
        //ask for range
        String price = Console.promptForString("Enter the price range (100 - 200): ");
        //split and convert it
        String[] parts = price.split("-");
        float min = Float.parseFloat(parts[0]);
        float max = Float.parseFloat(parts[1]);
        //look it up
        for (Product p : inventory) {
            if (p.getPrice() >= min && p.getPrice() <= max) {
                displayProduct(p);
            }
        }
    }
 //4 prompt for id name string and inventory.add(Product(id,name,price)

    private static void addProduct(ArrayList<Product> inventory) {
        int id = Console.promptForInt("Enter the id (Ex: 1111): ");
        String name = Console.promptForString("Enter the Name of the product: ");
        float price = Console.promptForFloat("Enter the price: ");
        inventory.add(new Product(id,name,price));
    }

// displays formatted product
    private static void displayProduct(Product p) {
        System.out.printf("id: %d %s - Price: $%.2f%n",
                p.getId(), p.getName(), p.getPrice());
    }


}
