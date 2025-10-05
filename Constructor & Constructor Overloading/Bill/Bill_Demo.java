//10.	Create a class Bill for electricity bill with constructor accepting units and computing total as:
//•	₹3/unit for first 100
//•	₹5/unit for next 100
//•	₹10/unit for beyond 200

class Bill {
    int units;
    double total;

    Bill(int units) {
        this.units = units;

        if (units <= 100) {
            total = units * 3;
        } else if (units <= 200) {
            total = (100 * 3) + ((units - 100) * 5);
        } else {
            total = (100 * 3) + (100 * 5) + ((units - 200) * 10);
        }
    }

    void display() {
        System.out.println("Units consumed: " + units);
        System.out.println("Total bill: ₹" + total);
    }
}

class Bill_Demo {
    public static void main(String args[]) {
        Bill b1 = new Bill(250); 
        b1.display();
    }
}