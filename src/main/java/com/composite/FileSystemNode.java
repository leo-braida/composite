package com.composite;

public abstract class FileSystemNode {
    protected String name;

    public FileSystemNode(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract int getSize();

    public abstract void printStructure(String indent);
}
