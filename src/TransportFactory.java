public class TransportFactory {

    public static Transport createTransport(String transportType) {
        switch (transportType.toLowerCase()) {
            case "truck":
                return new Truck();
            case "airplane":
                return new Airplane();
            case "ship":
                return new Ship();
            case "bicycle":
                return new Bicycle();
            default:
                throw new IllegalArgumentException(
                    "Tipo de transporte desconhecido: " + transportType +
                    "\nTipos válidos: truck, airplane, ship, bicycle"
                );
        }
    }
}

