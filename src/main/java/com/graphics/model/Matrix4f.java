package com.graphics.model;
import java.util.Arrays;

public class Matrix4f {
    private float[][] m = new float[4][4];

    public Matrix4f() {
        setIdentity();
    }

    public Matrix4f(Matrix4f other) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                this.m[i][j] = other.m[i][j];
            }
        }
    }

    public void setIdentity() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                m[i][j] = (i == j) ? 1.0f : 0.0f;
            }
        }
    }

    public float get(int row, int col) {
        if (row < 0 || row > 3 || col < 0 || col > 3) {
            throw new IndexOutOfBoundsException("Matrix index out of bounds");
        }
        return m[row][col];
    }

    public void set(int row, int col, float value) {
        if (row < 0 || row > 3 || col < 0 || col > 3) {
            throw new IndexOutOfBoundsException("Matrix index out of bounds");
        }
        m[row][col] = value;
    }

    public static Matrix4f translation(float tx, float ty, float tz) {
        Matrix4f result = new Matrix4f();
        result.m[0][3] = tx;
        result.m[1][3] = ty;
        result.m[2][3] = tz;
        return result;
    }

    public static Matrix4f scale(float sx, float sy, float sz) {
        if (sx == 0 || sy == 0 || sz == 0) {
            throw new IllegalArgumentException("Scale factors cannot be zero");
        }
        Matrix4f result = new Matrix4f();
        result.m[0][0] = sx;
        result.m[1][1] = sy;
        result.m[2][2] = sz;
        return result;
    }

    public static Matrix4f rotationX(float angleRadians) {
        float cos = (float) Math.cos(angleRadians);
        float sin = (float) Math.sin(angleRadians);

        Matrix4f result = new Matrix4f();
        result.m[1][1] = cos;
        result.m[1][2] = -sin;
        result.m[2][1] = sin;
        result.m[2][2] = cos;
        return result;
    }

    public static Matrix4f rotationY(float angleRadians) {
        float cos = (float) Math.cos(angleRadians);
        float sin = (float) Math.sin(angleRadians);

        Matrix4f result = new Matrix4f();
        result.m[0][0] = cos;
        result.m[0][2] = sin;
        result.m[2][0] = -sin;
        result.m[2][2] = cos;
        return result;
    }

    public static Matrix4f rotationZ(float angleRadians) {
        float cos = (float) Math.cos(angleRadians);
        float sin = (float) Math.sin(angleRadians);

        Matrix4f result = new Matrix4f();
        result.m[0][0] = cos;
        result.m[0][1] = -sin;
        result.m[1][0] = sin;
        result.m[1][1] = cos;
        return result;
    }

    public Matrix4f multiply(Matrix4f other) {
        Matrix4f result = new Matrix4f();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                float sum = 0;
                for (int k = 0; k < 4; k++) {
                    sum += this.m[i][k] * other.m[k][j];
                }
                result.m[i][j] = sum;
            }
        }
        return result;
    }

    public Vector3f multiplyVector(Vector3f v) {
        float x = m[0][0] * v.x + m[0][1] * v.y + m[0][2] * v.z + m[0][3];
        float y = m[1][0] * v.x + m[1][1] * v.y + m[1][2] * v.z + m[1][3];
        float z = m[2][0] * v.x + m[2][1] * v.y + m[2][2] * v.z + m[2][3];
        float w = m[3][0] * v.x + m[3][1] * v.y + m[3][2] * v.z + m[3][3];

        if (w == 0) {
            throw new ArithmeticException("Homogeneous coordinate w cannot be zero");
        }

        return new Vector3f(x / w, y / w, z / w);
    }

    public float determinant() {
        float det = 0;
        for (int j = 0; j < 4; j++) {
            det += m[0][j] * cofactor(0, j);
        }
        return det;
    }

    private float cofactor(int row, int col) {
        float sign = ((row + col) % 2 == 0) ? 1 : -1;
        return sign * minor(row, col);
    }

    private float minor(int row, int col) {
        float[][] temp = new float[3][3];
        int r = 0;
        for (int i = 0; i < 4; i++) {
            if (i == row) continue;
            int c = 0;
            for (int j = 0; j < 4; j++) {
                if (j == col) continue;
                temp[r][c] = m[i][j];
                c++;
            }
            r++;
        }

        return temp[0][0] * (temp[1][1] * temp[2][2] - temp[1][2] * temp[2][1]) -
                temp[0][1] * (temp[1][0] * temp[2][2] - temp[1][2] * temp[2][0]) +
                temp[0][2] * (temp[1][0] * temp[2][1] - temp[1][1] * temp[2][0]);
    }

    public Matrix4f inverse() {
        float det = determinant();

        if (det == 0) {
            throw new ArithmeticException("Matrix is singular, cannot be inverted");
        }

        Matrix4f result = new Matrix4f();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result.m[j][i] = cofactor(i, j) / det;
            }
        }

        return result;
    }

    public Matrix4f transpose() {
        Matrix4f result = new Matrix4f();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result.m[i][j] = this.m[j][i];
            }
        }
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Matrix4f)) return false;
        Matrix4f other = (Matrix4f) obj;
        final float EPSILON = 1e-6f;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (Math.abs(this.m[i][j] - other.m[i][j]) > EPSILON) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(new float[]{
                m[0][0], m[0][1], m[0][2], m[0][3],
                m[1][0], m[1][1], m[1][2], m[1][3],
                m[2][0], m[2][1], m[2][2], m[2][3],
                m[3][0], m[3][1], m[3][2], m[3][3]
        });
    }



    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                float v = m[i][j];
                if (Math.abs(v) < 1e-6f) v = 0f;   // добавь эту нормализацию
                sb.append(String.format("%8.2f", v));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

}
