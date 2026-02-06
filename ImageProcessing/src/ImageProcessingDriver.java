import images.APImage;

/**
 * Simple Driver Class for Image Processing Program
 * This driver simply calls the main menu method from ImageProcessor
 * 
 * @author Student Names
 * @version 1.0
 */
public class ImageProcessingDriver {
    
    /**
     * Main method - entry point of the program
     * Delegates to ImageProcessor.runImageProcessingMenu()
     */
    public static void main(String[] args) {
        // Call the menu method from ImageProcessor class
        ImageProcessor.runImageProcessingMenu();
    }
}