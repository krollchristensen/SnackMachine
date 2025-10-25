// Superklasse
class SnackMachine {
    protected String location;
    //super(...) skal ramme denne
    public SnackMachine(String location) {

        this.location = location;
    }

    // OVERLOAD 1: ingen parametre
    public void dispense() {

        System.out.println("[" + location + "] Dispenser: chips");
    }

    // OVERLOAD 2: samme navn, anden parameterliste
    public void dispense(String item) {

        System.out.println("[" + location + "] Dispenser: " + item);
    }
}