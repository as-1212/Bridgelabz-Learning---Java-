import java.util.Scanner;
public class CSV {
    static ArrayList<ArrayList<String>> parse(String input) {
        ArrayList<ArrayList<String>> data = new ArrayList<>();
        int i = 0; 
        StringBuilder field = new StringBuilder(); 
        ArrayList<String> row = new ArrayList<>(); 
        boolean quote = false;
        while (i < input.length()) {
            char c = input.charAt(i);
            if (c == '"') { 
                quote = !quote; 
            }
            else if (c == ',' && !quote) { 
                row.add(field.toString().trim()); 
                field.setLength(0); 
            }
            else if (c == '\n' && !quote) { 
                row.add(field.toString().trim()); 
                data.add(new ArrayList<>(row)); 
                row.clear(); 
                field.setLength(0); 
            }
            else { 
                field.append(c); 
            }
            i++;
        }
        if (field.length() > 0) { 
            row.add(field.toString().trim()); 
            data.add(row); 
        }
        return data;
    }
    static void analyze(ArrayList<ArrayList<String>> data) {
        System.out.println("Total Records: " + data.size());
        for (int col = 0; col < data.get(0).size(); col++) {
            boolean numeric = true; 
            ArrayList<Double> vals = new ArrayList<>();
            HashSet<String> unique = new HashSet<>();
            for (int r = 1; r < data.size(); r++) {
                String f = data.get(r).get(col);
                if (f.matches("\\d+(\\.\\d+)?")) {
                    vals.add(Double.parseDouble(f)); 
                }
                else {
                    numeric = false;
                }
                unique.add(f);
            }
            if (numeric) {
                double min=Collections.min(vals) , max=Collections.max(vals) , avg=vals.stream().mapToDouble(x->x).average().orElse(0);
                System.out.println("Column " + data.get(0).get(col) + ": Min=" + min + " Max=" + max + " Avg=" + avg);
            } 
            else {
                System.out.println("Column " + data.get(0).get(col) + ": Unique=" + unique.size());
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.isEmpty()) {
                break;
            }
            sb.append(line).append("\n");
        }
        ArrayList<ArrayList<String>> data = parse(sb.toString());
        analyze(data);
    }
}
