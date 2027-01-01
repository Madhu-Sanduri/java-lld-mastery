package oops.basics;

import java.io.*;

public class D{
    public static final String path="C:\\Users\\MADHU\\Downloads\\test.txt";
    public static void writing() throws IOException {


        BufferedWriter bufferedReader = null;

        try {
            bufferedReader= new BufferedWriter(new FileWriter(path));
            bufferedReader.write("""
                    Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.
                    To generate standard placeholder text, see the tool below:
                    Need a different length or format? Let me know your target length and requirements.""");
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        finally {
            bufferedReader.close();
        }

    }

    public static void reading() throws IOException {
        BufferedReader bufferedReader = null;

        try {
            bufferedReader = new BufferedReader(new FileReader(path));
            System.out.println(bufferedReader.readLine());
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        finally {
            bufferedReader.close();
        }
    }

    public static void main(String[] args) throws IOException {
        D demo = new D();
        writing();
        reading();
    }
}
