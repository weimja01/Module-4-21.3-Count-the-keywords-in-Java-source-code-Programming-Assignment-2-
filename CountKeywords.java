/*Jeff Weimer
 * Module 4 Programming Assignment (2)
 * 9/25/2025
 */
import java.util.*;
import java.io.*;

public class CountKeywords {
  public static void main(String[] args) throws Exception {
    if (args.length != 1) {
      System.out.println("Usage: java CountKeywords <filename>");
      System.exit(1);
    }
    
    String filename = args[0];
    File file = new File(filename);
    
    if (file.exists()) {
      System.out.println("The number of keywords in " + filename
        + " is " + countKeywords(file));
    }
    else {
      System.out.println("File " + filename + " does not exist");
    }
  }

  public static int countKeywords(File file) throws Exception {
    // Array of all Java keywords + true, false and null
    String[] keywordString = {"abstract", "assert", "boolean",
        "break", "byte", "case", "catch", "char", "class", "const",
        "continue", "default", "do", "double", "else", "enum",
        "extends", "for", "final", "finally", "float", "goto",
        "if", "implements", "import", "instanceof", "int",
        "interface", "long", "native", "new", "package", "private",
        "protected", "public", "return", "short", "static",
        "strictfp", "super", "switch", "synchronized", "this",
        "throw", "throws", "transient", "try", "void", "volatile",
        "while", "true", "false", "null"};

    Set<String> keywordSet = new HashSet<>(Arrays.asList(keywordString));
    int count = 0;

    // Read the entire file content
    StringBuilder content = new StringBuilder();
    Scanner fileScanner = new Scanner(file);
    while (fileScanner.hasNextLine()) {
      content.append(fileScanner.nextLine()).append("\n");
    }
    fileScanner.close();
    
    String sourceCode = content.toString();
    
    // Remove comments and strings from the source code
    String cleanedCode = removeCommentsAndStrings(sourceCode);
    
    // Tokenize the cleaned code and count keywords
    Scanner tokenScanner = new Scanner(cleanedCode);
    while (tokenScanner.hasNext()) {
      String word = tokenScanner.next();
      if (keywordSet.contains(word)) {
        count++;
      }
    }
    tokenScanner.close();

    return count;
  }
  
  private static String removeCommentsAndStrings(String source) {
    StringBuilder result = new StringBuilder();
    int i = 0;
    
    while (i < source.length()) {
      char current = source.charAt(i);
      
      // Check for line comment //
      if (i < source.length() - 1 && current == '/' && source.charAt(i + 1) == '/') {
        // Skip until end of line
        while (i < source.length() && source.charAt(i) != '\n') {
          i++;
        }
        if (i < source.length()) {
          result.append('\n'); // Keep the newline
          i++;
        }
      }
      // Check for block comment /*
      else if (i < source.length() - 1 && current == '/' && source.charAt(i + 1) == '*') {
        i += 2; // Skip /*
        // Skip until */
        while (i < source.length() - 1) {
          if (source.charAt(i) == '*' && source.charAt(i + 1) == '/') {
            i += 2; // Skip */
            break;
          }
          if (source.charAt(i) == '\n') {
            result.append('\n'); // Preserve line breaks
          }
          i++;
        }
      }
      // Check for string literals
      else if (current == '"') {
        i++; // Skip opening quote
        // Skip until closing quote, handling escape sequences
        while (i < source.length()) {
          if (source.charAt(i) == '"') {
            i++; // Skip closing quote
            break;
          }
          if (source.charAt(i) == '\\' && i < source.length() - 1) {
            i += 2; // Skip escape sequence
          } else {
            i++;
          }
        }
      }
      // Check for character literals
      else if (current == '\'') {
        i++; // Skip opening quote
        // Skip until closing quote, handling escape sequences
        while (i < source.length()) {
          if (source.charAt(i) == '\'') {
            i++; // Skip closing quote
            break;
          }
          if (source.charAt(i) == '\\' && i < source.length() - 1) {
            i += 2; // Skip escape sequence
          } else {
            i++;
          }
        }
      }
      // Regular character - add to result
      else {
        result.append(current);
        i++;
      }
    }
    
    return result.toString();
  }
}

