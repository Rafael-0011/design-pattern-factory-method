public class Truck implements Transport {
    @Override
    public void deliver(String packageName, String destination) {
        System.out.println("🚚 Caminhão entregando " + packageName + " para " + destination);
        System.out.println("   Carga: Grande volume | Rota: Via terrestre");
    }

    @Override
    public double getCost() {
        return 150.00;
    }

    @Override
    public int getEstimatedTime() {
        return 48;
    }
}

