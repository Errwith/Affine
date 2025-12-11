package com.graphics.model;

public class Vertex {
    public Vector3f position;
    public Vector3f normal;
    public int index;

    public Vertex(Vector3f position) {
        this(position, null, 0);
    }

    public Vertex(Vector3f position, Vector3f normal, int index) {
        this.position = new Vector3f(position);
        this.normal = normal != null ? new Vector3f(normal) : new Vector3f(0, 0, 1);
        this.index = index;
    }

    public Vertex(Vertex other) {
        this(other.position, other.normal, other.index);
    }

    @Override
    public String toString() {
        return String.format("Vertex(pos=%s, normal=%s)", position, normal);
    }
}
