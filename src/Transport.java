public interface Transport {
    void deliver(String packageName, String destination);
    double getCost();
    int getEstimatedTime();
}

