package com.graphics.model;

public class Vector3f {
    public float x;
    public float y;
    public float z;

    public Vector3f() {
        this(0, 0, 0);
    }

    public Vector3f(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector3f(Vector3f other) {
        this(other.x, other.y, other.z);
    }

    public float length() {
        return (float) Math.sqrt(x * x + y * y + z * z);
    }

    public void normalize() {
        float len = length();
        if (len == 0) {
            throw new IllegalArgumentException("Cannot normalize zero vector");
        }
        x /= len;
        y /= len;
        z /= len;
    }

    public float dot(Vector3f other) {
        return x * other.x + y * other.y + z * other.z;
    }

    public Vector3f cross(Vector3f other) {
        return new Vector3f(
                y * other.z - z * other.y,
                z * other.x - x * other.z,
                x * other.y - y * other.x
        );
    }

    public Vector3f add(Vector3f other) {
        return new Vector3f(x + other.x, y + other.y, z + other.z);
    }

    public Vector3f subtract(Vector3f other) {
        return new Vector3f(x - other.x, y - other.y, z - other.z);
    }

    public Vector3f multiply(float scalar) {
        return new Vector3f(x * scalar, y * scalar, z * scalar);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Vector3f)) return false;
        Vector3f other = (Vector3f) obj;
        return Float.floatToIntBits(x) == Float.floatToIntBits(other.x) &&
                Float.floatToIntBits(y) == Float.floatToIntBits(other.y) &&
                Float.floatToIntBits(z) == Float.floatToIntBits(other.z);
    }

    @Override
    public String toString() {
        return String.format("Vector3f(%.2f, %.2f, %.2f)", x, y, z);
    }
}
