package structural.composite;

public class File implements FileSystem{

    private final String name;
    private final int size;

    public File(String name, int size)
    {
        this.name = name;
        this.size = size;
    }

    @Override
    public String fileName() {
        return name;
    }

    @Override
    public int fileSize() {
        return size;
    }

    @Override
    public void print() {
        System.out.println(fileName());
    }
}
