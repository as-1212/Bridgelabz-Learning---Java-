import java.util.Random;
class OTP {
    public static int generateOTP() {
        return (int) (100000 + Math.random() * 900000);
    }
    public static boolean checkUnique(int[] otps) {
        for (int i = 0; i < otps.length; i++) {
            for (int j = i + 1; j < otps.length; j++) {
                if (otps[i] == otps[j]) {
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int[] otps = new int[10];
        for (int i = 0; i < 10; i++) {
            otps[i] = generateOTP();
        }
        System.out.println("Generated OTPs:");
        for (int otp : otps) {
            System.out.println(otp);
        }
        if (checkUnique(otps)) {
            System.out.println("All OTPs are unique.");
        } 
		else {
            System.out.println("There are duplicate OTPs.");
        }
    }
}
