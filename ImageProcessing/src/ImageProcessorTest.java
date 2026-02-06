import images.APImage;
import images.Pixel;

/**
 * Test class to verify all image processing operations.
 * Each test converts the APImage into Pixel[][] before calling
 * the ImageProcessor methods.
 *
 * @author Bryan Do
 * @version 2.0
 */
public class ImageProcessorTest {

    /**
     * Converts an APImage to a Pixel[][] array for testing.
     *
     * @param img the source image
     * @return a 2D pixel array
     * @author Bryan Do
     */
    private static Pixel[][] toPixels(APImage img) {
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

    public static void main(String[] args) {

        System.out.println("=================================================");
        System.out.println("     Image Processor Testing Suite");
        System.out.println("=================================================\n");

        // Load image once
        APImage testImage = new APImage("testImages/arch.jpg");
        System.out.println("✓ Image loaded: " + testImage.getWidth() + "x" + testImage.getHeight());
        testImage.draw();


        // ===============================
        // BLACK & WHITE
        // ===============================
        System.out.println("\nTest: Black and White...");
        APImage bw = testImage.clone();
        ImageProcessor.convertToBlackAndWhite2D(toPixels(bw));
        bw.draw();


        // ===============================
        // GRAYSCALE
        // ===============================
        System.out.println("\nTest: Grayscale...");
        APImage gray = testImage.clone();
        ImageProcessor.convertToGrayscale2D(toPixels(gray));
        gray.draw();


        // ===============================
        // LUMINANCE
        // ===============================
        System.out.println("\nTest: Luminance...");
        APImage lum = testImage.clone();
        ImageProcessor.convertToLuminanceGrayscale2D(toPixels(lum));
        lum.draw();


        // ===============================
        // ROTATIONS
        // ===============================
        System.out.println("\nTest: Rotate Left...");
        APImage left = ImageProcessor.rotateLeft2D(toPixels(testImage));
        left.draw();

        System.out.println("\nTest: Rotate Right...");
        APImage right = ImageProcessor.rotateRight2D(toPixels(testImage));
        right.draw();

        System.out.println("\nTest: Rotate 180...");
        APImage rot180 = ImageProcessor.rotate1802D(toPixels(testImage));
        rot180.draw();


        // ===============================
        // SEPIA
        // ===============================
        System.out.println("\nTest: Sepia...");
        APImage sepia = testImage.clone();
        ImageProcessor.applySepiaEffect2D(toPixels(sepia));
        sepia.draw();


        // ===============================
        // DARKEN / BRIGHTEN
        // ===============================
        System.out.println("\nTest: Darken...");
        APImage dark = testImage.clone();
        ImageProcessor.darkenImage2D(toPixels(dark), 50);
        dark.draw();

        System.out.println("\nTest: Brighten...");
        APImage bright = testImage.clone();
        ImageProcessor.brightenImage2D(toPixels(bright), 50);
        bright.draw();


        // ===============================
        // COLOR FILTER
        // ===============================
        System.out.println("\nTest: Color Filter...");
        APImage filter = testImage.clone();
        ImageProcessor.applyColorFilter2D(toPixels(filter), 40, 0, 0);
        filter.draw();


        // ===============================
        // POSTERIZE
        // ===============================
        System.out.println("\nTest: Posterize...");
        APImage poster = testImage.clone();
        ImageProcessor.posterizeImage2D(toPixels(poster));
        poster.draw();


        // ===============================
        // NEGATIVE
        // ===============================
        System.out.println("\nTest: Negative...");
        APImage neg = testImage.clone();
        ImageProcessor.photographicNegative2D(toPixels(neg));
        neg.draw();


        // ===============================
        // SHARPEN
        // ===============================
        System.out.println("\nTest: Sharpen...");
        APImage sharp = testImage.clone();
        ImageProcessor.sharpenImage2D(toPixels(sharp), 10, 20);
        sharp.draw();


        // ===============================
        // BLUR
        // ===============================
        System.out.println("\nTest: Blur...");
        APImage blur = testImage.clone();
        ImageProcessor.blurImage2D(toPixels(blur));
        blur.draw();


        // ===============================
        // RESIZE
        // ===============================
        System.out.println("\nTest: Shrink...");
        APImage shrink = ImageProcessor.shrink2D(toPixels(testImage), 2);
        shrink.draw();

        System.out.println("\nTest: Enlarge...");
        APImage enlarge = ImageProcessor.enlarge2D(toPixels(testImage), 2);
        enlarge.draw();


        System.out.println("\n=================================================");
        System.out.println("     All Tests Completed Successfully!");
        System.out.println("=================================================");
    }
}
