// Subklasse 1 – sund version
class HealthySnackMachine extends SnackMachine {
    public HealthySnackMachine(String location) {
        //kalder superklassens konstruktør
        super(location);
    }

    // <-- OVERRIDING (samme signatur som i superklassen)
    @Override
    public void dispense() {
        // bruger basisadfærd fra superklassen ...
        super.dispense();
        // ... og udvider
        System.out.println("[" + location + "] + gratis gulerodsstave ");
    }
}