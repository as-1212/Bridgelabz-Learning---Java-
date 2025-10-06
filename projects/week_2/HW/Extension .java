import java.util.Scanner;
public class Extension {
    static class FileInfo {
        String name, ext, category, newName;
        FileInfo(String full) {
            int dot = full.lastIndexOf(".");
            name = dot==-1?full:full.substring(0,dot);
            ext = dot==-1?"":full.substring(dot+1);
        }
    }
    static String categorize(String ext) {
        if (ext.equals("txt")||ext.equals("doc")) {
            return "Document";
        }
        if (ext.equals("jpg")||ext.equals("png")) {
            return "Image";
        }
        if (ext.equals("mp3")||ext.equals("wav")) {
            return "Audio";
        }
        return "Unknown";
    }
    static void organize(ArrayList<FileInfo> files) {
        HashMap<String,Integer> count = new HashMap<>();
        for (FileInfo f: files) {
            f.category = categorize(f.ext);
            count.put(f.category, count.getOrDefault(f.category,0)+1);
            f.newName = f.category + "_" + count.get(f.category) + "." + f.ext;
        }
        System.out.println("Report:");
        for (FileInfo f: files) {
            System.out.println(f.name+"."+f.ext+" -> "+f.newName+" ["+f.category+"]");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<FileInfo> files = new ArrayList<>();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.isEmpty()) {
                break;
            }
            files.add(new FileInfo(line));
        }
        organize(files);
    }
}




