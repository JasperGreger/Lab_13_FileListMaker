import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class FileListMaker {
    static void main() {
        ArrayList<String> myList = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        boolean done = false;
        boolean needtobeSaved = false;

        try {

            do {
                String menuInput = SafeInput.getRegExString(in, "\nWhat would you like to do? Open, Add, Move, Insert, Save, Delete, Clear, View, or Quit?", "[OoAaMmIiSsDdCcVvQq]");
                menuInput = menuInput.toUpperCase();

                switch (menuInput) {
                    case "O":
                        ArrayList<String> fileList = null;
                        if(needtobeSaved == true){
                            boolean saveOpen = SafeInput.getYNConfirm(in, "Wait! You have unsaved changes! Would you like to save?");
                            if(saveOpen == true){
                                Savefile(myList);
                                needtobeSaved = false;
                                fileList = Openfile();
                            }else{
                                fileList = Openfile();
                            }
                        }else{
                            fileList = Openfile();
                        }
                        if (fileList != null){
                            myList = fileList;
                        }
                        break;

                    case "A":
                        myList.add(AddIndex());
                        needtobeSaved = true;
                        break;

                    case "M":
                        if (myList.isEmpty()) {
                            System.out.print("There are no indexes to move!");
                        } else {
                            for (int x = 0; x < myList.size(); x++) {
                                System.out.print(x + ": " + myList.get(x) + "\n");
                            }
                            Move(myList);
                            needtobeSaved = true;
                        }
                        break;

                    case "I":
                        for (int x = 0; x < myList.size(); x++) {
                            System.out.print(x + ": " + myList.get(x) + "\n");
                        }
                        InsertIndex(myList);
                        needtobeSaved = true;
                        break;

                    case "S":

                        Savefile(myList);
                        needtobeSaved = false;

                        break;

                    case "D":
                        if (myList.isEmpty()) {
                            System.out.print("There are no indexes to delete!");
                        } else {

                            for (int x = 0; x < myList.size(); x++) {
                                System.out.print(x + ": " + myList.get(x) + "\n");
                            }
                            Delete(myList);
                            needtobeSaved = true;
                        }
                        break;

                    case "C":
                        myList.clear();
                        needtobeSaved = true;
                        break;

                    case "V":
                        View(myList);
                        break;

                    case "Q":

                        if(needtobeSaved){
                            boolean saveQuit = SafeInput.getYNConfirm(in,"Wait! You have unsaved changes! Would you like to save?");
                        if(saveQuit == true){
                            Savefile(myList);
                            needtobeSaved = false;
                        }
                        }
                        if (QuitMenu() == true) {
                            done = true;
                        } else {
                            done = false;
                        }

                }
            } while (!done);

        } catch(FileNotFoundException e){
            System.out.println("File cannot be found!");

        } catch (IOException e){
            System.out.println("IO Error");
        }


    }


    static ArrayList<String> Openfile() throws IOException {
        JFileChooser chooser = new JFileChooser();
        File workingDirectory = new File("user.dir");
        chooser.setCurrentDirectory(workingDirectory);

        File selectedFile = null;

        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected, closing program.");
            return null;
        } else {

            selectedFile = chooser.getSelectedFile();
        }

        ArrayList<String> list = (ArrayList<String>) Files.readAllLines(chooser.getSelectedFile().toPath());

        System.out.println("Opening file: " + selectedFile);
        for (String l : list) {
            System.out.println(l);
        }

        return list;
    }

    private static String AddIndex(){
        Scanner in = new Scanner(System.in);
       String index = SafeInput.getNonZeroLenString(in, "What would you like to add?");

        return index;
    }

    private static void Move(ArrayList<String> list){
        Scanner in =  new Scanner(System.in);
        int orig = SafeInput.getRangedInt(in, "What index would you like to move?", 0, list.size()-1);
        int newloc = SafeInput.getRangedInt(in, "Where would you like to move it to?", 0, list.size()-1);
        String item = list.remove(orig);
        list.add(newloc, item);

    }

    private static void InsertIndex(ArrayList<String> list){
        Scanner in = new Scanner(System.in);
        int loc = SafeInput.getInt(in,"Where would you like to add your index?");
        String ins = AddIndex();
        list.add(loc,ins);

    }

    private static void Savefile(ArrayList<String> list) throws IOException {
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File("."));
        chooser.setDialogTitle("Save Text File");

        if(chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();

            String filePath = file.getAbsolutePath();

            if (!filePath.toLowerCase().endsWith(".txt")) {
                file = new File(filePath + ".txt");
            }

            Files.write(Path.of(filePath), list);

            System.out.println("Save Successful!");
        }else if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
            System.out.println("Save Cancelled!");
        }
    }

    private static void Delete(ArrayList<String> list){
        Scanner in = new Scanner(System.in);
        list.remove(SafeInput.getRangedInt(in, "What index would you like to delete?", 0, list.size()-1));
    }

    private static void View(ArrayList<String> list) throws IOException {
        System.out.println("File View: ------------------------------");

        for(String l:list){
            System.out.println(l);
        }

    }

    private static boolean QuitMenu(){
        Scanner in = new Scanner(System.in);
        boolean quit = SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
        return quit;
    }







}
