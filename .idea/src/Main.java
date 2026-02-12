/*Opgave 1:

public class Main {
    public double balance;
    public String accountName;

    void main(){
        accountName="Emil";
        deposit100();
        deposit100();
        withdraw50();
        printBalance();
    }
    public void deposit100(){
        balance=balance+100;
    }
    public void withdraw50(){
        balance=balance-50;
    }
    public void printBalance(){
        System.out.println(balance);
    }
}
 */
/* Opgave 2:
public class Main {
public int assignmentPoints=0;
public int examPoints=0;
public int projectPoints=0;
    void main(){
    addAssignmentPoints(25);
    addExamPoints(40);
    addProjectPoints(30);
    printTotal();

    }
    public void addAssignmentPoints(int points){
    assignmentPoints=points;
    }
    public void addExamPoints(int points){
    examPoints=points;
    }
    public void addProjectPoints(int points){
    projectPoints=points;
    }
    public void printTotal(){
        int total=assignmentPoints+examPoints+projectPoints;
        System.out.println("Total score: "+total);
    }

}

 */
/*Opgave 3:
public class Main {
    double applyDiscount(double price, double discountPercent) {
        return price * (1 - discountPercent / 100);
    }
    double addTax(double price){
        return price*1.25;
    }
    double calculateFinalPrice(double basePrice,double discount){
        double priceAfterDiscount=applyDiscount(basePrice,discount);
        double finalPrice=addTax(priceAfterDiscount);
        return finalPrice;
    }

        void main() {
        double finalPrice=calculateFinalPrice(500,  20);
            System.out.println("Slutpris: "+finalPrice+" kr");
        }


    }

 */
public class Main {
    void main(){

    }
}




