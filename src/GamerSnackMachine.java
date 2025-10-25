// Subklasse 2 – gamer version
class GamerSnackMachine extends SnackMachine {
    public GamerSnackMachine(String location) {

        super(location);
    }
    // override med helt anden adfærd
    @Override
    public void dispense() {

        System.out.println("[" + location + "] Dispenser: energidrik ⚡ + chips");
    }

    // (valgfrit) Vi kan også OVERRIDE overload-varianten:
    @Override
    public void dispense(String item) {
        System.out.println("[" + location + "] Dispenser (pro mode): " + item + " x2");
    }
}
