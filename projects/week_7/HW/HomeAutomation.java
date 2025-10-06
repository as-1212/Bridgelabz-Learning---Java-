class SmartDevice { 
    void control() { 
        System.out.println("Generic device control"); 
    } 
}
class SmartTV extends SmartDevice {
    void control() { 
        System.out.println("TV: Manage channels, volume, apps"); 
    }
}
class SmartThermostat extends SmartDevice {
    void control() { 
        System.out.println("Thermostat: Control temp, humidity"); 
    }
}
class SmartSecurity extends SmartDevice {
    void control() { 
        System.out.println("Security: Cameras, alarms, access control"); 
    }
}
class SmartKitchen extends SmartDevice {
    void control() { 
        System.out.println("Kitchen: Cooking times, recipes"); 
    }
}
public class HomeAutomation {
    public static void main(String[] args) {
        SmartDevice[] devices = { new SmartTV(), new SmartThermostat(), new SmartSecurity(), new SmartKitchen() };
        for (SmartDevice d : devices) {
            if (d instanceof SmartTV) ((SmartTV)d).control();
            else if (d instanceof SmartThermostat) ((SmartThermostat)d).control();
            else if (d instanceof SmartSecurity) ((SmartSecurity)d).control();
            else if (d instanceof SmartKitchen) ((SmartKitchen)d).control();
        }
    }
}
