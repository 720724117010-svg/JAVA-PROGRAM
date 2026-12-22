abstract class CloudFile {

    static final double MAX_FILE_SIZE = 1000;

    protected double fileSize;

    CloudFile(double fileSize) {
        this.fileSize = fileSize;
    }

    void validateFile() {
        if (fileSize <= MAX_FILE_SIZE && fileSize > 0) {
            System.out.println("File is Valid");
        } else {
            System.out.println("File Size Exceeded");
        }
    }

    abstract double calculateCost();

    void displayDetails() {
        System.out.println("File Size: " + fileSize + " MB");
        System.out.println("Storage Cost: Rs." + calculateCost());
    }
}

class ImageFile extends CloudFile {

    ImageFile(double fileSize) {
        super(fileSize);
    }

    @Override
    double calculateCost() {
        return fileSize * 2;
    }
}

class VideoFile extends CloudFile {

    VideoFile(double fileSize) {
        super(fileSize);
    }

    @Override
    double calculateCost() {
        return fileSize * 5;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(double fileSize) {
        super(fileSize);
    }

    @Override
    double calculateCost() {
        return fileSize * 1;
    }
}

public class Abstract9 {

    public static void main(String[] args) {

        ImageFile i1 = new ImageFile(100);
        VideoFile v1 = new VideoFile(200);
        DocumentFile d1 = new DocumentFile(50);

        System.out.println("Image File:");
        i1.validateFile();
        i1.displayDetails();

        System.out.println("\nVideo File:");
        v1.validateFile();
        v1.displayDetails();

        System.out.println("\nDocument File:");
        d1.validateFile();
        d1.displayDetails();
    }
}
