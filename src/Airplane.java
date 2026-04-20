public class Airplane implements Transport {
    @Override
    public void deliver(String packageName, String destination) {
        System.out.println("✈️  Avião entregando " + packageName + " para " + destination);
        System.out.println("   Carga: Pequena/Média | Rota: Via aérea (rápido)");
    }

    @Override
    public double getCost() {
        return 500.00;
    }

    @Override
    public int getEstimatedTime() {
        return 6;
    }
}

