class Device { 
    void control() { 
        System.out.println("Generic device control"); 
    } 
}
class SmartClassroom extends Device {
    void control() { 
        System.out.println("Classroom: Lights, AC, Projector managed"); 
    }
}
class SmartLab extends Device {
    void control() { 
        System.out.println("Lab: Equipment and safety systems managed"); 
    }
}
class SmartLibrary extends Device {
    void control() { 
        System.out.println("Library: Track occupancy and book availability"); 
    }
}
public class Campus {
    public static void main(String[] args) {
        Device[] devices = { new SmartClassroom(), new SmartLab(), new SmartLibrary() };
        for (Device d : devices) {
            if (d instanceof SmartClassroom) ((SmartClassroom)d).control();
            else if (d instanceof SmartLab) ((SmartLab)d).control();
            else if (d instanceof SmartLibrary) ((SmartLibrary)d).control();
        }
    }
}
