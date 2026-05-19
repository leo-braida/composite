package com.composite;

import java.util.ArrayList;
import java.util.List;

public class Directory extends FileSystemNode {
    private List<FileSystemNode> children = new ArrayList<>();

    public Directory(String name) {
        super(name);
    }

    public void add(FileSystemNode node) {
        if (node == null) {
            throw new IllegalArgumentException("Cannot add a null node");
        }
        children.add(node);
    }

    public void remove(FileSystemNode node) {
        children.remove(node);
    }

    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemNode child : children) {
            totalSize += child.getSize();
        }
        return totalSize;
    }

    @Override
    public void printStructure(String indent) {
        System.out.print(indent + "+ Dir: " + name + System.lineSeparator());
        for (FileSystemNode child : children) {
            child.printStructure(indent + "  ");
        }
    }
}
