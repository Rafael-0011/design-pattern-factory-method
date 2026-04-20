public class Bicycle implements Transport {
    @Override
    public void deliver(String packageName, String destination) {
        System.out.println("🚴 Bicicleta entregando " + packageName + " para " + destination);
        System.out.println("   Carga: Leve | Rota: Via cicloviária (sustentável)");
    }

    @Override
    public double getCost() {
        return 10.00;
    }

    @Override
    public int getEstimatedTime() {
        return 2;
    }
}

