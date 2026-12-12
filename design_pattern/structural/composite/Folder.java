package structural.composite;

import java.util.*;

public class Folder implements FileSystem{

    private final String name;
    private final List<FileSystem> children = new ArrayList<>();

    public Folder(String name)
    {
        this.name = name;
    }
    @Override
    public String fileName() {
        return name;
    }

    public void addItem(FileSystem item)
    {
        children.add(item);
    }

    @Override
    public int fileSize() {
        int total = 0;
        for(FileSystem a : children)
        {
            total += a.fileSize();
        }
        return total;
    }

    @Override
    public void print() {
        System.out.println(fileName());

        for (FileSystem item : children) {
            item.print();
        }
    }
}
