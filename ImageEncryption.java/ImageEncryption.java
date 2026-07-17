import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class ImageEncryption {

    public static void main(String[] args) {

        try {

            // Read the input image
            File input = new File("dog2.png");
            BufferedImage image = ImageIO.read(input);

            // Check if image is loaded
            if (image == null) {
                System.out.println("Error: Could not read the image file.");
                return;
            }

            int width = image.getWidth();
            int height = image.getHeight();

            int key = 50;

            // Encrypt each pixel
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {

                    int pixel = image.getRGB(x, y);

                    int alpha = (pixel >> 24) & 0xff;
                    int red = (pixel >> 16) & 0xff;
                    int green = (pixel >> 8) & 0xff;
                    int blue = pixel & 0xff;

                    red = (red + key) % 256;
                    green = (green + key) % 256;
                    blue = (blue + key) % 256;

                    int encryptedPixel =
                            (alpha << 24) |
                            (red << 16) |
                            (green << 8) |
                            blue;

                    image.setRGB(x, y, encryptedPixel);
                }
            }

            // Save encrypted image
            File output = new File("encrypted.png");
            ImageIO.write(image, "png", output);

            System.out.println("Image Encrypted Successfully!");
            System.out.println("Encrypted image saved as: encrypted.png");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}