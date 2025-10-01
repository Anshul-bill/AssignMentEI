package Creational.Builder_Pattern;
class GamingPC {
    private final String cpu;
    private final int ram;
    private final String gpu;
    private final String storage;
    private final String coolingSystem;

    private GamingPC(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.gpu = builder.gpu;
        this.storage = builder.storage;
        this.coolingSystem = builder.coolingSystem;
    }

    @Override
    public String toString() {
        return "GamingPC [CPU=" + cpu + ", RAM=" + ram + "GB, GPU=" + gpu + ", Storage=" + storage + ", Cooling=" + coolingSystem + "]";
    }

    public static class Builder {
        private final String cpu;
        private final int ram;
        private String gpu = "Integrated";
        private String storage = "512GB SSD";
        private String coolingSystem = "Stock Air Cooler";

        public Builder(String cpu, int ram) {
            this.cpu = cpu;
            this.ram = ram;
        }

        public Builder withGpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder withStorage(String storage) {
            this.storage = storage;
            return this;
        }

        public Builder withCooling(String cooling) {
            this.coolingSystem = cooling;
            return this;
        }

        public GamingPC build() {
            return new GamingPC(this);
        }
    }
}

public class PC {
    public static void main(String[] args) {
        GamingPC entryLevelPC = new GamingPC.Builder("Intel i5", 16).build();
        System.out.println("Entry Level PC: " + entryLevelPC);

        GamingPC highEndPC = new GamingPC.Builder("AMD Ryzen 9", 64)
                .withGpu("NVIDIA RTX 4090")
                .withStorage("4TB NVMe SSD")
                .withCooling("Liquid Cooling")
                .build();
        System.out.println("High-End PC: " + highEndPC);
    }
}