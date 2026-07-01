package com.kamal.MyProject.DesignPatternExamples;

/*When to Use ( memory save)
Large number of similar objects
Object creation is expensive
Many objects share common data*/
// real world example: ola uber where we have common object like vechicle type, model, colour

import java.util.HashMap;
import java.util.Map;

public class FlyWeightPattern {

    public static void main(String[] args) {
        VehicleType car1 = VehicleFactory.getVehicle("CAR");
        VehicleType car2 = VehicleFactory.getVehicle("CAR");
        VehicleType bike1 = VehicleFactory.getVehicle("BIKE");

        car1.display("DL01AB1234");
        car2.display("DL02CD5678");
        bike1.display("DL03EF9999");

        System.out.println(car1 == car2);
    }

    static class VehicleType {

        private String type;

        VehicleType(String type) {
            this.type = type;
        }

        public void display(String vehicleNo) {
            System.out.println(type + " : " + vehicleNo);
        }


    }

    class VehicleFactory {

        private static Map<String, VehicleType> cache =
                new HashMap<>();

        public static VehicleType getVehicle(String type) {

            VehicleType vehicleType = cache.get(type);
            if (vehicleType == null) {
                vehicleType = new VehicleType(type);
                cache.put(type, vehicleType);
                System.out.println(type + " created!");
            }
            return vehicleType;
        }
    }
}

