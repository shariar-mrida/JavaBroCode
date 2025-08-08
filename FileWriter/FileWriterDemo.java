
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo{
    public static void main(String[] args){
        // How to write a file using Java(4 popular options)

        // FileWriter = Good for small or medium-sized text files
        // BufferedWriter = Better performance for large amounts of text
        // PrintWriter = Best for structured data, like reprots or logs
        //FileOutputStream = Best for binary files (e.g., images, audio files)

        // String filePath = "path" ;// we can use String for passing the file path
        // We can also pass text content this way!//triple qoutes """ """ for multiline content
        try(FileWriter writer = new FileWriter("test.txt")){// for file path we have to use double slash because java sees single slash as escape sequence
    
            writer.write("I like pizza!");
            System.out.println("File has been written!");
        }catch(FileNotFoundException e){
            System.out.println("File not found!");
        }
         catch (IOException e) {
            System.out.println("Could not write file!");
        }
    }
}