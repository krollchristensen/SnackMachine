public class Main {
    public static void main(String[] args) {
        SnackMachine base = new SnackMachine("Kantinen");
        SnackMachine healthy = new HealthySnackMachine("Biblioteket");
        SnackMachine gamer = new GamerSnackMachine("eSports-lokalet");

        // Polymorfi: samme reference-type, forskellig runtime-adfærd
        SnackMachine[] machines = { base, healthy, gamer };

        for (SnackMachine m : machines) {
            m.dispense();                    // kalder hver klasses override af dispense()
        }

        System.out.println();

        // OVERLOAD i brug: vælg snack med parameter
        base.dispense("chokolade");
        gamer.dispense("nachos");            // kalder GamerSnackMachine.dispense(String)

    }
}