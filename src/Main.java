public class Main {
    public static void main(String[] args) {
        System.out.println("\n=== FACTORY METHOD PATTERN ===\n");

        demonstrarPadraoFactoryMethod();
        compararOpcoes();
        cenariosPraticos();
    }

    private static void demonstrarPadraoFactoryMethod() {
        System.out.println("--- Criando diferentes transportes via Factory ---\n");

        String[] tipos = {"bicycle", "truck", "airplane", "ship"};

        for (String tipo : tipos) {
            Transport transporte = TransportFactory.createTransport(tipo);
            System.out.println("Tipo: " + tipo.toUpperCase());
            transporte.deliver("Pacote", "Destino");
            System.out.println("Custo: R$ " + transporte.getCost());
            System.out.println("Tempo: " + transporte.getEstimatedTime() + " horas\n");
        }
    }

    private static void compararOpcoes() {
        System.out.println("\n--- Comparação de Opções ---\n");
        System.out.println("Transporte  | Custo    | Tempo  | Melhor para");
        System.out.println("----------- | -------- | ------ | ---------------");

        exibirComparacao("Bicycle", "bicycle", "Leve/Local");
        exibirComparacao("Truck", "truck", "Grande volume");
        exibirComparacao("Airplane", "airplane", "Rápido/Urgente");
        exibirComparacao("Ship", "ship", "Internacional");
    }

    private static void exibirComparacao(String nome, String tipo, String melhorPara) {
        Transport t = TransportFactory.createTransport(tipo);
        System.out.printf("%-11s | R$ %-5.0f | %2dh   | %s\n", nome, t.getCost(), t.getEstimatedTime(), melhorPara);
    }

    private static void cenariosPraticos() {
        System.out.println("\n--- Cenários Práticos ---\n");

        System.out.println("1. Entrega local urgente:");
        Transport t1 = TransportFactory.createTransport("bicycle");
        t1.deliver("Documento", "Centro da cidade");
        System.out.println();

        System.out.println("2. Distribuição de produtos:");
        Transport t2 = TransportFactory.createTransport("truck");
        t2.deliver("1000 unidades", "Rio de Janeiro");
        System.out.println();

        System.out.println("3. Entrega internacional rápida:");
        Transport t3 = TransportFactory.createTransport("airplane");
        t3.deliver("Amostra premium", "Nova York");
        System.out.println();

        System.out.println("4. Importação de contêineres:");
        Transport t4 = TransportFactory.createTransport("ship");
        t4.deliver("10 contêineres", "Porto de Santos");
        System.out.println();
    }
}