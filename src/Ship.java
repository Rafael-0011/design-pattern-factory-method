public class Ship implements Transport {
    @Override
    public void deliver(String packageName, String destination) {
        System.out.println("🚢 Navio entregando " + packageName + " para " + destination);
        System.out.println("   Carga: Muito grande | Rota: Via marítima (econômico)");
    }

    @Override
    public double getCost() {
        return 50.00;
    }

    @Override
    public int getEstimatedTime() {
        return 120;
    }
}

