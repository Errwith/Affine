package com.graphics.model;

import java.util.ArrayList;
import java.util.List;

public class Model3D {
    private List<Vertex> vertices;
    private List<Face> faces;
    private String name;

    public Model3D() {
        this("Unnamed Model");
    }

    public Model3D(String name) {
        this.name = name;
        this.vertices = new ArrayList<>();
        this.faces = new ArrayList<>();
    }

    public void addVertex(Vertex vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex cannot be null");
        }
        vertices.add(new Vertex(vertex));
    }

    public void addFace(Face face) {
        if (face == null) {
            throw new IllegalArgumentException("Face cannot be null");
        }
        for (int index : face.vertexIndices) {
            if (index < 0 || index >= vertices.size()) {
                throw new IndexOutOfBoundsException(
                        "Face references invalid vertex index: " + index);
            }
        }
        faces.add(face);
    }

    public void applyTransform(Matrix4f transform) {
        if (transform == null) {
            throw new IllegalArgumentException("Transform matrix cannot be null");
        }

        for (Vertex vertex : vertices) {
            vertex.position = transform.multiplyVector(vertex.position);
        }
    }

    public void translate(float tx, float ty, float tz) {
        Matrix4f translation = Matrix4f.translation(tx, ty, tz);
        applyTransform(translation);
    }

    public void scale(float sx, float sy, float sz) {
        Matrix4f scaling = Matrix4f.scale(sx, sy, sz);
        applyTransform(scaling);
    }

    public void rotateX(float angleRadians) {
        Matrix4f rotation = Matrix4f.rotationX(angleRadians);
        applyTransform(rotation);
    }

    public void rotateY(float angleRadians) {
        Matrix4f rotation = Matrix4f.rotationY(angleRadians);
        applyTransform(rotation);
    }

    public void rotateZ(float angleRadians) {
        Matrix4f rotation = Matrix4f.rotationZ(angleRadians);
        applyTransform(rotation);
    }

    public List<Vertex> getVertices() {
        return new ArrayList<>(vertices);
    }

    public List<Face> getFaces() {
        return new ArrayList<>(faces);
    }

    public String getName() {
        return name;
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getFaceCount() {
        return faces.size();
    }

    @Override
    public String toString() {
        return String.format("Model3D('%s', vertices=%d, faces=%d)",
                name, vertices.size(), faces.size());
    }
}
