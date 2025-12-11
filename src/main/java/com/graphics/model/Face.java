package com.graphics.model;

public class Face {
    public int[] vertexIndices;

    public Face(int[] indices) {
        if (indices == null || indices.length < 1) {
            throw new IllegalArgumentException("Face must have at least 1 vertex");
        }
        this.vertexIndices = indices.clone();
    }


    public int getVertexCount() {
        return vertexIndices.length;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Face(");
        for (int i = 0; i < vertexIndices.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(vertexIndices[i]);
        }
        sb.append(")");
        return sb.toString();
    }
}
