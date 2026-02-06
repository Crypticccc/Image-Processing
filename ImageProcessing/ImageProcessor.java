import images.APImage;
import images.Pixel;
import java.util.Random;
import java.util.Scanner;

/**
 * FINAL PROJECT — AP Computer Science A
 *
 * Image Processing Application using Pixel[][] arrays and nested loops.
 * Images are represented as pixels[row][col] == pixels[y][x].
 *
 * @author - Sreyas Kishore
 * @author - Brian Hoang
 * @author - Bryan Do
 * @author - Amogh Bondili
 *
 * @version 2.0
 */
public class ImageProcessor {

    private static final Random random = new Random();
    private static final Scanner scanner = new Scanner(System.in);

    private static APImage currentImage = null;
    private static String currentFilename = "smokey.jpg";

    // ================================================================
    // MAIN MENU (NO SWITCH/CASE)
    // ================================================================

    /**
     * Runs the menu-driven image processing application.
     *
     * @author Sreyas Kishore
     */
    public static void runImageProcessingMenu() {
        System.out.println("=================================================");
        System.out.println("     Image Processing Application");
        System.out.println("=================================================\n");

        loadDefaultImage();

        boolean running = true;
        while (running) {
            running = displayMenuAndProcess();
        }

        System.out.println("\nThank you for using the Image Processing Application!");
        scanner.close();
    }

    /**
     * Loads the default image file into the program (smokey.jpg by default).
     *
     * @author Sreyas Kishore
     */
    private static void loadDefaultImage() {
        try {
            currentImage = new APImage(currentFilename);
            System.out.println("Default image '" + currentFilename + "' loaded successfully.");
            System.out.println("Image dimensions: " + currentImage.getWidth() + " x " + currentImage.getHeight() + " pixels\n");
        } catch (Exception e) {
            System.out.println("Warning: Could not load default image. You can select a file from the menu.");
            currentImage = null;
        }
    }

    /**
     * Displays the menu, reads the user's choice, and runs the selected operation.
     *
     * @return true to keep running; false to exit
     * @author Sreyas Kishore
     */
    private static boolean displayMenuAndProcess() {
        System.out.println("\n=================================================");
        System.out.println("MAIN MENU - Image Processing Options");
        System.out.println("=================================================");
        System.out.println("1.  Load Image File");
        System.out.println("2.  Convert to Black and White");
        System.out.println("3.  Convert to Grayscale");
        System.out.println("4.  Convert to Luminance Grayscale");
        System.out.println("5.  Rotate Image Left (90°)");
        System.out.println("6.  Rotate Image Right (90°)");
        System.out.println("7.  Rotate Image 180°");
        System.out.println("8.  Apply Sepia Effect");
        System.out.println("9.  Darken Image");
        System.out.println("10. Brighten Image");
        System.out.println("11. Apply Color Filter");
        System.out.println("12. Posterize Image");
        System.out.println("13. Photographic Negative");
        System.out.println("14. Sharpen Image");
        System.out.println("15. Blur Image");
        System.out.println("16. Shrink Image");
        System.out.println("17. Enlarge Image");
        System.out.println("18. Display Current Image");
        System.out.println("0.  Exit");
        System.out.println("=================================================");
        System.out.print("Enter your choice: ");

        int choice = getIntInput();
        System.out.println();

        if (choice == 0) return false;

        if (choice == 1) {
            loadImageFile();
            return true;
        }

        if (choice == 18) {
            displayCurrentImage();
            return true;
        }

        if (!checkImageLoaded()) return true;

        APImage original = currentImage.clone();
        Pixel[][] pixels = imageTo2DArray(currentImage);

        if (choice == 2) {
            convertToBlackAndWhite2D(pixels);
            arrayToImage(pixels, currentImage);
            System.out.println("Black and white conversion applied!");
            displayComparison(original, currentImage);

        } else if (choice == 3) {
            convertToGrayscale2D(pixels);
            arrayToImage(pixels, currentImage);
            System.out.println("Grayscale conversion applied!");
            displayComparison(original, currentImage);

        } else if (choice == 4) {
            convertToLuminanceGrayscale2D(pixels);
            arrayToImage(pixels, currentImage);
            System.out.println("Luminance grayscale conversion applied!");
            displayComparison(original, currentImage);

        } else if (choice == 5) {
            currentImage = rotateLeft2D(pixels);
            System.out.println("Image rotated 90° left!");
            displayComparison(original, currentImage);

        } else if (choice == 6) {
            currentImage = rotateRight2D(pixels);
            System.out.println("Image rotated 90° right!");
            displayComparison(original, currentImage);

        } else if (choice == 7) {
            currentImage = rotate1802D(pixels);
            System.out.println("Image rotated 180°!");
            displayComparison(original, currentImage);

        } else if (choice == 8) {
            applySepiaEffect2D(pixels);
            arrayToImage(pixels, currentImage);
            System.out.println("Sepia effect applied!");
            displayComparison(original, currentImage);

        } else if (choice == 9) {
            System.out.print("Enter darkening factor (e.g., 50 for moderate darkening): ");
            int factor = getIntInput();
            if (factor <= 0) {
                System.out.println("Factor must be positive. Operation cancelled.");
                return true;
            }
            darkenImage2D(pixels, factor);
            arrayToImage(pixels, currentImage);
            System.out.println("Image darkened by factor of " + factor + "!");
            displayComparison(original, currentImage);

        } else if (choice == 10) {
            System.out.print("Enter brightening factor (e.g., 50 for moderate brightening): ");
            int factor = getIntInput();
            if (factor <= 0) {
                System.out.println("Factor must be positive. Operation cancelled.");
                return true;
            }
            brightenImage2D(pixels, factor);
            arrayToImage(pixels, currentImage);
            System.out.println("Image brightened by factor of " + factor + "!");
            displayComparison(original, currentImage);

        } else if (choice == 11) {
            System.out.println("Enter RGB values for the color filter:");
            System.out.print("Red value (0-255): ");
            int r = getIntInput();
            System.out.print("Green value (0-255): ");
            int g = getIntInput();
            System.out.print("Blue value (0-255): ");
            int b = getIntInput();

            if (!isValidRGB(r) || !isValidRGB(g) || !isValidRGB(b)) {
                System.out.println("Invalid RGB values. Must be between 0 and 255.");
                return true;
            }

            applyColorFilter2D(pixels, r, g, b);
            arrayToImage(pixels, currentImage);
            System.out.println("Color filter applied: RGB(" + r + ", " + g + ", " + b + ")");
            displayComparison(original, currentImage);

        } else if (choice == 12) {
            posterizeImage2D(pixels);
            arrayToImage(pixels, currentImage);
            System.out.println("Posterization effect applied!");
            displayComparison(original, currentImage);

        } else if (choice == 13) {
            photographicNegative2D(pixels);
            arrayToImage(pixels, currentImage);
            System.out.println("Photographic negative effect applied!");
            displayComparison(original, currentImage);

        } else if (choice == 14) {
            System.out.print("Enter threshold value (0-255, recommended: 10-30): ");
            int threshold = getIntInput();
            System.out.print("Enter degree of sharpness (recommended: 10-30): ");
            int degree = getIntInput();

            if (threshold < 0 || threshold > 255 || degree <= 0) {
                System.out.println("Invalid values. Operation cancelled.");
                return true;
            }

            sharpenImage2D(pixels, threshold, degree);
            arrayToImage(pixels, currentImage);
            System.out.println("Image sharpened (threshold: " + threshold + ", degree: " + degree + ")");
            displayComparison(original, currentImage);

        } else if (choice == 15) {
            blurImage2D(pixels);
            arrayToImage(pixels, currentImage);
            System.out.println("Blur effect applied!");
            displayComparison(original, currentImage);

        } else if (choice == 16) {
            System.out.print("Enter shrinkage factor (2 = half size, 3 = one-third size, etc.): ");
            int factor = getIntInput();
            if (factor < 2) {
                System.out.println("Shrinkage factor must be at least 2. Operation cancelled.");
                return true;
            }

            currentImage = shrink2D(pixels, factor);
            System.out.println("Image shrunk by factor of " + factor + "!");
            System.out.println("New dimensions: " + currentImage.getWidth() + " x " + currentImage.getHeight());
            displayComparison(original, currentImage);

        } else if (choice == 17) {
            System.out.print("Enter enlargement factor (2 = double size, 3 = triple size, etc.): ");
            int factor = getIntInput();
            if (factor < 2) {
                System.out.println("Enlargement factor must be at least 2. Operation cancelled.");
                return true;
            }

            currentImage = enlarge2D(pixels, factor);
            System.out.println("Image enlarged by factor of " + factor + "!");
            System.out.println("New dimensions: " + currentImage.getWidth() + " x " + currentImage.getHeight());
            displayComparison(original, currentImage);

        } else {
            System.out.println("Invalid choice. Please try again.");
        }

        return true;
    }

    // ================================================================
    // MENU HELPERS
    // ================================================================

    /**
     * Loads a new image file specified by the user.
     *
     * @author Sreyas Kishore
     */
    private static void loadImageFile() {
        System.out.print("Enter image filename (e.g., myimage.jpg): ");
        scanner.nextLine(); // clear buffer
        String filename = scanner.nextLine().trim();

        if (filename.isEmpty()) {
            System.out.println("No filename entered. Keeping current image.");
            return;
        }

        try {
            currentImage = new APImage(filename);
            currentFilename = filename;
            System.out.println("Image '" + filename + "' loaded successfully!");
            System.out.println("Dimensions: " + currentImage.getWidth() + " x " + currentImage.getHeight() + " pixels");
            currentImage.draw();
        } catch (Exception e) {
            System.out.println("Error: Could not load image '" + filename + "'");
            System.out.println("Make sure the file exists and is in JPEG format.");
        }
    }

    /**
     * Displays the currently loaded image and prints its metadata.
     *
     * @author Sreyas Kishore
     */
    private static void displayCurrentImage() {
        if (!checkImageLoaded()) return;
        currentImage.draw();
        System.out.println("Current image displayed.");
        System.out.println("Filename: " + currentFilename);
        System.out.println("Dimensions: " + currentImage.getWidth() + " x " + currentImage.getHeight() + " pixels");
    }

    /**
     * Checks whether an image is currently loaded.
     *
     * @return true if an image is loaded; false otherwise
     * @author Sreyas Kishore
     */
    private static boolean checkImageLoaded() {
        if (currentImage == null) {
            System.out.println("Error: No image loaded. Please load an image first (Option 1).");
            return false;
        }
        return true;
    }

    /**
     * Displays the original and processed images side-by-side (drawn sequentially).
     *
     * @param original the original image copy
     * @param processed the processed image
     * @author Sreyas Kishore
     */
    private static void displayComparison(APImage original, APImage processed) {
        System.out.println("\nDisplaying original and processed images...");
        original.draw();
        processed.draw();
    }

    /**
     * Reads and validates an integer from user input.
     *
     * @return the next valid integer entered by the user
     * @author Sreyas Kishore
     */
    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    /**
     * Checks whether an RGB component value is within the valid range [0, 255].
     *
     * @param value the value to validate
     * @return true if the value is between 0 and 255 inclusive; false otherwise
     * @author Brian Hoang
     */
    private static boolean isValidRGB(int value) {
        return value >= 0 && value <= 255;
    }

    // ================================================================
    // 2D ARRAY BRIDGE HELPERS (APImage <-> Pixel[][])
    // ================================================================

    /**
     * Converts an APImage into a Pixel[][] representation in row-major order.
     *
     * @param img the source image
     * @return a 2D Pixel array where pixels[row][col] == pixels[y][x]
     * @author Bryan Do
     */
    private static Pixel[][] imageTo2DArray(APImage img) {
        int width = img.getWidth();
        int height = img.getHeight();
        Pixel[][] pixels = new Pixel[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                pixels[y][x] = img.getPixel(x, y);
            }
        }
        return pixels;
    }

    /**
     * Writes a Pixel[][] array's RGB values back into an existing APImage.
     *
     * @param pixels the 2D pixel array
     * @param img the destination image to modify
     * @author Bryan Do
     */
    private static void arrayToImage(Pixel[][] pixels, APImage img) {
        int height = pixels.length;
        int width = pixels[0].length;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Pixel src = pixels[y][x];
                Pixel dst = img.getPixel(x, y);
                dst.setRed(src.getRed());
                dst.setGreen(src.getGreen());
                dst.setBlue(src.getBlue());
            }
        }
    }

    /**
     * Copies the red channel from a Pixel[][] into an int[][] for safe neighbor reads.
     *
     * @param pixels the 2D pixel array
     * @return a 2D array containing red channel values
     * @author Amogh Bondili
     */
    private static int[][] copyRed(Pixel[][] pixels) {
        int h = pixels.length;
        int w = pixels[0].length;
        int[][] r = new int[h][w];
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                r[y][x] = pixels[y][x].getRed();
            }
        }
        return r;
    }

    /**
     * Copies the green channel from a Pixel[][] into an int[][] for safe neighbor reads.
     *
     * @param pixels the 2D pixel array
     * @return a 2D array containing green channel values
     * @author Amogh Bondili
     */
    private static int[][] copyGreen(Pixel[][] pixels) {
        int h = pixels.length;
        int w = pixels[0].length;
        int[][] g = new int[h][w];
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                g[y][x] = pixels[y][x].getGreen();
            }
        }
        return g;
    }

    /**
     * Copies the blue channel from a Pixel[][] into an int[][] for safe neighbor reads.
     *
     * @param pixels the 2D pixel array
     * @return a 2D array containing blue channel values
     * @author Amogh Bondili
     */
    private static int[][] copyBlue(Pixel[][] pixels) {
        int h = pixels.length;
        int w = pixels[0].length;
        int[][] b = new int[h][w];
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                b[y][x] = pixels[y][x].getBlue();
            }
        }
        return b;
    }

    // ================================================================
    // IMAGE PROCESSING ALGORITHMS (ALL Pixel[][] + NESTED LOOPS)
    // ================================================================

    /**
     * Converts an image to black and white using a threshold of 128 on average intensity.
     *
     * @param pixels the 2D pixel array to modify
     * @author Brian Hoang
     */
    public static void convertToBlackAndWhite2D(Pixel[][] pixels) {
        int h = pixels.length;
        int w = pixels[0].length;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = pixels[y][x];
                int avg = (p.getRed() + p.getGreen() + p.getBlue()) / 3;
                if (avg < 128) {
                    p.setRed(0);
                    p.setGreen(0);
                    p.setBlue(0);
                } else {
                    p.setRed(255);
                    p.setGreen(255);
                    p.setBlue(255);
                }
            }
        }
    }

    /**
     * Converts an image to grayscale by setting RGB to the average of (R, G, B).
     *
     * @param pixels the 2D pixel array to modify
     * @author Brian Hoang
     */
    public static void convertToGrayscale2D(Pixel[][] pixels) {
        int h = pixels.length;
        int w = pixels[0].length;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = pixels[y][x];
                int avg = (p.getRed() + p.getGreen() + p.getBlue()) / 3;
                p.setRed(avg);
                p.setGreen(avg);
                p.setBlue(avg);
            }
        }
    }

    /**
     * Converts an image to luminance grayscale using weighted RGB values.
     *
     * @param pixels the 2D pixel array to modify
     * @author Brian Hoang
     */
    public static void convertToLuminanceGrayscale2D(Pixel[][] pixels) {
        int h = pixels.length;
        int w = pixels[0].length;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = pixels[y][x];
                int lum = (int) (p.getRed() * 0.299 + p.getGreen() * 0.587 + p.getBlue() * 0.114);
                lum = clamp(lum);
                p.setRed(lum);
                p.setGreen(lum);
                p.setBlue(lum);
            }
        }
    }

    /**
     * Applies a sepia effect by first converting to luminance grayscale, then tinting red/blue.
     *
     * @param pixels the 2D pixel array to modify
     * @author Brian Hoang
     */
    public static void applySepiaEffect2D(Pixel[][] pixels) {
        convertToLuminanceGrayscale2D(pixels);

        int h = pixels.length;
        int w = pixels[0].length;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = pixels[y][x];
                int gray = p.getRed();
                int red, blue;

                if (gray < 63) {
                    red = (int) (gray * 1.1);
                    blue = (int) (gray * 0.9);
                } else if (gray < 192) {
                    red = (int) (gray * 1.15);
                    blue = (int) (gray * 0.85);
                } else {
                    red = (int) (gray * 1.08);
                    blue = (int) (gray * 0.93);
                }

                p.setRed(clamp(red));
                p.setBlue(clamp(blue));
            }
        }
    }

    /**
     * Darkens an image by subtracting a factor from each RGB component.
     *
     * @param pixels the 2D pixel array to modify
     * @param factor the amount to subtract from each RGB component
     * @author Amogh Bondili
     */
    public static void darkenImage2D(Pixel[][] pixels, int factor) {
        int h = pixels.length;
        int w = pixels[0].length;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = pixels[y][x];
                p.setRed(clamp(p.getRed() - factor));
                p.setGreen(clamp(p.getGreen() - factor));
                p.setBlue(clamp(p.getBlue() - factor));
            }
        }
    }

    /**
     * Brightens an image by adding a factor to each RGB component.
     *
     * @param pixels the 2D pixel array to modify
     * @param factor the amount to add to each RGB component
     * @author Amogh Bondili
     */
    public static void brightenImage2D(Pixel[][] pixels, int factor) {
        int h = pixels.length;
        int w = pixels[0].length;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = pixels[y][x];
                p.setRed(clamp(p.getRed() + factor));
                p.setGreen(clamp(p.getGreen() + factor));
                p.setBlue(clamp(p.getBlue() + factor));
            }
        }
    }

    /**
     * Applies a color filter by averaging each pixel's RGB with the filter RGB values.
     *
     * @param pixels the 2D pixel array to modify
     * @param filterR red filter component (0-255)
     * @param filterG green filter component (0-255)
     * @param filterB blue filter component (0-255)
     * @author Brian Hoang
     */
    public static void applyColorFilter2D(Pixel[][] pixels, int filterR, int filterG, int filterB) {
        int h = pixels.length;
        int w = pixels[0].length;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = pixels[y][x];
                int r = (p.getRed() + filterR) / 2;
                int g = (p.getGreen() + filterG) / 2;
                int b = (p.getBlue() + filterB) / 2;
                p.setRed(clamp(r));
                p.setGreen(clamp(g));
                p.setBlue(clamp(b));
            }
        }
    }

    /**
     * Posterizes an image by converting to grayscale and mapping pixels to two random colors.
     *
     * @param pixels the 2D pixel array to modify
     * @author Amogh Bondili
     */
    public static void posterizeImage2D(Pixel[][] pixels) {
        int c1r = random.nextInt(256);
        int c1g = random.nextInt(256);
        int c1b = random.nextInt(256);

        int c2r = random.nextInt(256);
        int c2g = random.nextInt(256);
        int c2b = random.nextInt(256);

        convertToGrayscale2D(pixels);

        int h = pixels.length;
        int w = pixels[0].length;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = pixels[y][x];
                int gray = p.getRed();
                if (gray < 128) {
                    p.setRed(c1r);
                    p.setGreen(c1g);
                    p.setBlue(c1b);
                } else {
                    p.setRed(c2r);
                    p.setGreen(c2g);
                    p.setBlue(c2b);
                }
            }
        }
    }

    /**
     * Creates a photographic negative by converting to grayscale and inverting RGB.
     *
     * @param pixels the 2D pixel array to modify
     * @author Brian Hoang
     */
    public static void photographicNegative2D(Pixel[][] pixels) {
        convertToGrayscale2D(pixels);

        int h = pixels.length;
        int w = pixels[0].length;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = pixels[y][x];
                p.setRed(255 - p.getRed());
                p.setGreen(255 - p.getGreen());
                p.setBlue(255 - p.getBlue());
            }
        }
    }

    /**
     * Blurs an image by averaging the four direct neighbors (left/right/top/bottom) of each interior pixel.
     *
     * @param pixels the 2D pixel array to modify
     * @author Amogh Bondili
     */
    public static void blurImage2D(Pixel[][] pixels) {
        int h = pixels.length;
        int w = pixels[0].length;

        int[][] r = copyRed(pixels);
        int[][] g = copyGreen(pixels);
        int[][] b = copyBlue(pixels);

        for (int y = 1; y < h - 1; y++) {
            for (int x = 1; x < w - 1; x++) {
                int avgR = (r[y][x - 1] + r[y][x + 1] + r[y - 1][x] + r[y + 1][x]) / 4;
                int avgG = (g[y][x - 1] + g[y][x + 1] + g[y - 1][x] + g[y + 1][x]) / 4;
                int avgB = (b[y][x - 1] + b[y][x + 1] + b[y - 1][x] + b[y + 1][x]) / 4;

                Pixel p = pixels[y][x];
                p.setRed(clamp(avgR));
                p.setGreen(clamp(avgG));
                p.setBlue(clamp(avgB));
            }
        }
    }

    /**
     * Sharpens an image by comparing each pixel's luminance to the average luminance of its neighbors.
     *
     * @param pixels the 2D pixel array to modify
     * @param threshold the minimum luminance difference required to sharpen
     * @param degree the amount to adjust RGB values when sharpening
     * @author Amogh Bondili
     */
    public static void sharpenImage2D(Pixel[][] pixels, int threshold, int degree) {
        int h = pixels.length;
        int w = pixels[0].length;

        int[][] r = copyRed(pixels);
        int[][] g = copyGreen(pixels);
        int[][] b = copyBlue(pixels);

        for (int y = 1; y < h - 1; y++) {
            for (int x = 1; x < w - 1; x++) {

                int centerLum = luminance(r[y][x], g[y][x], b[y][x]);

                int leftLum = luminance(r[y][x - 1], g[y][x - 1], b[y][x - 1]);
                int rightLum = luminance(r[y][x + 1], g[y][x + 1], b[y][x + 1]);
                int topLum = luminance(r[y - 1][x], g[y - 1][x], b[y - 1][x]);
                int bottomLum = luminance(r[y + 1][x], g[y + 1][x], b[y + 1][x]);

                int avgNeighborLum = (leftLum + rightLum + topLum + bottomLum) / 4;

                if (Math.abs(centerLum - avgNeighborLum) > threshold) {
                    int newR = r[y][x] + (r[y][x] > avgNeighborLum ? degree : -degree);
                    int newG = g[y][x] + (g[y][x] > avgNeighborLum ? degree : -degree);
                    int newB = b[y][x] + (b[y][x] > avgNeighborLum ? degree : -degree);

                    Pixel p = pixels[y][x];
                    p.setRed(clamp(newR));
                    p.setGreen(clamp(newG));
                    p.setBlue(clamp(newB));
                }
            }
        }
    }

    // ================================================================
    // TRANSFORMS THAT CHANGE DIMENSIONS (still Pixel[][] internally)
    // ================================================================

    /**
     * Rotates an image 90 degrees counterclockwise using coordinate remapping.
     *
     * @param src the source Pixel[][] array
     * @return a new APImage containing the rotated result
     * @author Bryan Do
     */
    public static APImage rotateLeft2D(Pixel[][] src) {
        int h = src.length;
        int w = src[0].length;

        APImage out = new APImage(h, w);
        Pixel[][] dst = imageTo2DArray(out);

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = src[y][x];
                Pixel q = dst[w - 1 - x][y];
                q.setRed(p.getRed());
                q.setGreen(p.getGreen());
                q.setBlue(p.getBlue());
            }
        }
        return out;
    }

    /**
     * Rotates an image 90 degrees clockwise using coordinate remapping.
     *
     * @param src the source Pixel[][] array
     * @return a new APImage containing the rotated result
     * @author Bryan Do
     */
    public static APImage rotateRight2D(Pixel[][] src) {
        int h = src.length;
        int w = src[0].length;

        APImage out = new APImage(h, w);
        Pixel[][] dst = imageTo2DArray(out);

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = src[y][x];
                Pixel q = dst[x][h - 1 - y];
                q.setRed(p.getRed());
                q.setGreen(p.getGreen());
                q.setBlue(p.getBlue());
            }
        }
        return out;
    }

    /**
     * Rotates an image 180 degrees by mapping each pixel to its opposite location.
     *
     * @param src the source Pixel[][] array
     * @return a new APImage containing the rotated result
     * @author Bryan Do
     */
    public static APImage rotate1802D(Pixel[][] src) {
        int h = src.length;
        int w = src[0].length;

        APImage out = new APImage(w, h);
        Pixel[][] dst = imageTo2DArray(out);

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Pixel p = src[y][x];
                Pixel q = dst[h - 1 - y][w - 1 - x];
                q.setRed(p.getRed());
                q.setGreen(p.getGreen());
                q.setBlue(p.getBlue());
            }
        }
        return out;
    }

    /**
     * Shrinks an image by sampling pixels using the given factor.
     *
     * @param src the source Pixel[][] array
     * @param factor the shrink factor (must be >= 2)
     * @return a new APImage containing the shrunk result
     * @author Bryan Do
     */
    public static APImage shrink2D(Pixel[][] src, int factor) {
        int h = src.length;
        int w = src[0].length;

        int newH = h / factor;
        int newW = w / factor;

        APImage out = new APImage(newW, newH);
        Pixel[][] dst = imageTo2DArray(out);

        for (int y = 0; y < newH; y++) {
            for (int x = 0; x < newW; x++) {
                Pixel p = src[y * factor][x * factor];
                Pixel q = dst[y][x];
                q.setRed(p.getRed());
                q.setGreen(p.getGreen());
                q.setBlue(p.getBlue());
            }
        }
        return out;
    }

    /**
     * Enlarges an image by replicating pixels according to the given factor.
     *
     * @param src the source Pixel[][] array
     * @param factor the enlargement factor (must be >= 2)
     * @return a new APImage containing the enlarged result
     * @author Bryan Do
     */
    public static APImage enlarge2D(Pixel[][] src, int factor) {
        int h = src.length;
        int w = src[0].length;

        int newH = h * factor;
        int newW = w * factor;

        APImage out = new APImage(newW, newH);
        Pixel[][] dst = imageTo2DArray(out);

        for (int y = 0; y < newH; y++) {
            for (int x = 0; x < newW; x++) {
                int srcY = y / factor;
                int srcX = x / factor;

                if (srcY >= h) srcY = h - 1;
                if (srcX >= w) srcX = w - 1;

                Pixel p = src[srcY][srcX];
                Pixel q = dst[y][x];
                q.setRed(p.getRed());
                q.setGreen(p.getGreen());
                q.setBlue(p.getBlue());
            }
        }
        return out;
    }

    // ================================================================
    // SMALL MATH HELPERS
    // ================================================================

    /**
     * Clamps an integer value to the valid RGB range [0, 255].
     *
     * @param value the value to clamp
     * @return the clamped value in the range 0..255
     * @author Brian Hoang
     */
    private static int clamp(int value) {
        if (value < 0) return 0;
        if (value > 255) return 255;
        return value;
    }

    /**
     * Computes luminance from RGB using weighted coefficients.
     *
     * @param r red component
     * @param g green component
     * @param b blue component
     * @return luminance value clamped to 0..255
     * @author Brian Hoang
     */
    private static int luminance(int r, int g, int b) {
        int lum = (int) (r * 0.299 + g * 0.587 + b * 0.114);
        return clamp(lum);
    }
}
