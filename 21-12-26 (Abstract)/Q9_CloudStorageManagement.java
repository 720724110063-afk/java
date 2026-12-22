
abstract class CloudFile {

    final String fileName;
    double fileSize;

    static final double MAX_FILE_SIZE = 1000;

    CloudFile(String fileName, double fileSize) {
        this.fileName = fileName;
        this.fileSize = fileSize;
    }

    void validateFile() {
        if (fileSize > 0 && fileSize <= MAX_FILE_SIZE) {
            System.out.println("File is valid");
        } else {
            System.out.println("Invalid file size");
        }
    }

    abstract double calculateCost();

    void display() {
        System.out.println("File Name: " + fileName);
        System.out.println("File Size: " + fileSize + " MB");
        System.out.println("Storage Cost: Rs." + calculateCost());
    }
}

class ImageFile extends CloudFile {

    ImageFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateCost() {
        return fileSize * 2;
    }
}

class VideoFile extends CloudFile {

    VideoFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateCost() {
        return fileSize * 5;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateCost() {
        return fileSize * 1;
    }
}

class Q9_CloudStorageManagement {
    public static void main(String[] args) {

        ImageFile image = new ImageFile("Photo.jpg", 100);

        System.out.println("IMAGE FILE");
        image.validateFile();
        image.display();

        System.out.println();

        VideoFile video = new VideoFile("Movie.mp4", 200);

        System.out.println("VIDEO FILE");
        video.validateFile();
        video.display();

        System.out.println();

        DocumentFile document =
            new DocumentFile("Notes.pdf", 50);

        System.out.println("DOCUMENT FILE");
        document.validateFile();
        document.display();
    }
}
