package com.graphics.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Matrix4f Tests")
class Matrix4fTest {

    private static final float EPSILON = 1e-6f;

    @Test
    @DisplayName("Default constructor creates identity matrix")
    void testDefaultConstructor() {
        Matrix4f m = new Matrix4f();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                float expected = (i == j) ? 1.0f : 0.0f;
                assertEquals(expected, m.get(i, j), EPSILON);
            }
        }
    }

    @Test
    @DisplayName("Copy constructor creates independent copy")
    void testCopyConstructor() {
        Matrix4f m1 = Matrix4f.translation(1, 2, 3);
        Matrix4f m2 = new Matrix4f(m1);

        m2.set(0, 3, 10);

        assertEquals(1, m1.get(0, 3), EPSILON);
        assertEquals(10, m2.get(0, 3), EPSILON);
    }

    @Test
    @DisplayName("Index out of bounds throws exception")
    void testIndexOutOfBounds() {
        Matrix4f m = new Matrix4f();
        assertThrows(IndexOutOfBoundsException.class, () -> m.get(4, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> m.get(0, -1));
    }

    @Test
    @DisplayName("Translation matrix moves vector correctly")
    void testTranslationMatrix() {
        Matrix4f t = Matrix4f.translation(2, 3, 4);
        Vector3f v = new Vector3f(1, 1, 1);
        Vector3f result = t.multiplyVector(v);

        assertEquals(3, result.x, EPSILON);
        assertEquals(4, result.y, EPSILON);
        assertEquals(5, result.z, EPSILON);
    }

    @Test
    @DisplayName("Translation with negative values")
    void testTranslationNegative() {
        Matrix4f t = Matrix4f.translation(-5, -10, -15);
        Vector3f v = new Vector3f(10, 10, 10);
        Vector3f result = t.multiplyVector(v);

        assertEquals(5, result.x, EPSILON);
        assertEquals(0, result.y, EPSILON);
        assertEquals(-5, result.z, EPSILON);
    }

    @Test
    @DisplayName("Zero translation leaves vector unchanged")
    void testTranslationZero() {
        Matrix4f t = Matrix4f.translation(0, 0, 0);
        Vector3f v = new Vector3f(5, 10, 15);
        Vector3f result = t.multiplyVector(v);

        assertEquals(v.x, result.x, EPSILON);
        assertEquals(v.y, result.y, EPSILON);
        assertEquals(v.z, result.z, EPSILON);
    }

    @Test
    @DisplayName("Scale matrix multiplies coordinates")
    void testScaleMatrix() {
        Matrix4f s = Matrix4f.scale(2, 3, 4);
        Vector3f v = new Vector3f(1, 1, 1);
        Vector3f result = s.multiplyVector(v);

        assertEquals(2, result.x, EPSILON);
        assertEquals(3, result.y, EPSILON);
        assertEquals(4, result.z, EPSILON);
    }

    @Test
    @DisplayName("Scale with fractional factors")
    void testScaleFractional() {
        Matrix4f s = Matrix4f.scale(0.5f, 0.5f, 0.5f);
        Vector3f v = new Vector3f(10, 20, 30);
        Vector3f result = s.multiplyVector(v);

        assertEquals(5, result.x, EPSILON);
        assertEquals(10, result.y, EPSILON);
        assertEquals(15, result.z, EPSILON);
    }

    @Test
    @DisplayName("Scale with negative factors")
    void testScaleNegative() {
        Matrix4f s = Matrix4f.scale(-1, 1, 1);
        Vector3f v = new Vector3f(5, 10, 15);
        Vector3f result = s.multiplyVector(v);

        assertEquals(-5, result.x, EPSILON);
        assertEquals(10, result.y, EPSILON);
        assertEquals(15, result.z, EPSILON);
    }

    @Test
    @DisplayName("Scale with zero factor throws exception")
    void testScaleZeroThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> Matrix4f.scale(0, 1, 1));
        assertThrows(IllegalArgumentException.class,
                () -> Matrix4f.scale(1, 0, 1));
        assertThrows(IllegalArgumentException.class,
                () -> Matrix4f.scale(1, 1, 0));
    }

    @Test
    @DisplayName("Rotation X by 90 degrees")
    void testRotationX90() {
        Matrix4f rx = Matrix4f.rotationX((float) Math.PI / 2);
        Vector3f v = new Vector3f(0, 1, 0);
        Vector3f result = rx.multiplyVector(v);

        assertEquals(0, result.x, EPSILON);
        assertEquals(0, result.y, EPSILON);
        assertEquals(1, result.z, EPSILON);
    }

    @Test
    @DisplayName("Rotation Y by 90 degrees")
    void testRotationY90() {
        Matrix4f ry = Matrix4f.rotationY((float) Math.PI / 2);
        Vector3f v = new Vector3f(1, 0, 0);
        Vector3f result = ry.multiplyVector(v);

        assertEquals(0, result.x, EPSILON);
        assertEquals(0, result.y, EPSILON);
        assertEquals(-1, result.z, EPSILON);
    }

    @Test
    @DisplayName("Rotation Z by 90 degrees")
    void testRotationZ90() {
        Matrix4f rz = Matrix4f.rotationZ((float) Math.PI / 2);
        Vector3f v = new Vector3f(1, 0, 0);
        Vector3f result = rz.multiplyVector(v);

        assertEquals(0, result.x, EPSILON);
        assertEquals(1, result.y, EPSILON);
        assertEquals(0, result.z, EPSILON);
    }

    @Test
    @DisplayName("Rotation by 360 degrees returns to original")
    void testRotation360() {
        Matrix4f rx = Matrix4f.rotationX((float) (2 * Math.PI));
        Vector3f v = new Vector3f(1, 2, 3);
        Vector3f result = rx.multiplyVector(v);

        assertEquals(v.x, result.x, EPSILON);
        assertEquals(v.y, result.y, EPSILON);
        assertEquals(v.z, result.z, EPSILON);
    }

    @Test
    @DisplayName("Rotation preserves vector length")
    void testRotationPreservesLength() {
        Vector3f v = new Vector3f(3, 4, 5);
        float originalLength = v.length();

        Matrix4f rx = Matrix4f.rotationX(0.5f);
        Matrix4f ry = Matrix4f.rotationY(0.3f);
        Matrix4f rz = Matrix4f.rotationZ(0.7f);

        Vector3f result = rx.multiplyVector(v);
        result = ry.multiplyVector(result);
        result = rz.multiplyVector(result);

        assertEquals(originalLength, result.length(), EPSILON);
    }

    @Test
    @DisplayName("Identity matrix multiplication returns same matrix")
    void testMultiplyIdentity() {
        Matrix4f t = Matrix4f.translation(1, 2, 3);
        Matrix4f identity = new Matrix4f();
        Matrix4f result = t.multiply(identity);

        assertEquals(t, result);
    }

    @Test
    @DisplayName("Matrix multiplication is not commutative")
    void testMultiplyNonCommutative() {
        Matrix4f t = Matrix4f.translation(1, 0, 0);
        Matrix4f s = Matrix4f.scale(2, 1, 1);

        Matrix4f ts = t.multiply(s);
        Matrix4f st = s.multiply(t);

        assertNotEquals(ts, st);
    }

    @Test
    @DisplayName("Compose transformations: translate then scale")
    void testComposedTransformations() {
        Vector3f v = new Vector3f(1, 0, 0);

        Matrix4f t = Matrix4f.translation(1, 0, 0);
        Matrix4f s = Matrix4f.scale(2, 1, 1);

        Matrix4f composed = s.multiply(t);
        Vector3f result = composed.multiplyVector(v);

        assertEquals(4, result.x, EPSILON);
        assertEquals(0, result.y, EPSILON);
        assertEquals(0, result.z, EPSILON);
    }

    @Test
    @DisplayName("Determinant of identity matrix is 1")
    void testDeterminantIdentity() {
        Matrix4f m = new Matrix4f();
        assertEquals(1, m.determinant(), EPSILON);
    }

    @Test
    @DisplayName("Determinant of translation matrix")
    void testDeterminantTranslation() {
        Matrix4f t = Matrix4f.translation(5, 10, 15);
        assertEquals(1, t.determinant(), EPSILON);
    }

    @Test
    @DisplayName("Determinant of scale matrix")
    void testDeterminantScale() {
        Matrix4f s = Matrix4f.scale(2, 3, 4);
        assertEquals(24, s.determinant(), EPSILON);
    }

    @Test
    @DisplayName("Determinant of rotation matrix is 1")
    void testDeterminantRotation() {
        Matrix4f rx = Matrix4f.rotationX(0.5f);
        assertEquals(1, rx.determinant(), EPSILON);
    }

    @Test
    @DisplayName("Inverse of identity is identity")
    void testInverseIdentity() {
        Matrix4f m = new Matrix4f();
        Matrix4f inv = m.inverse();

        assertEquals(m, inv);
    }

    @Test
    @DisplayName("M * M^-1 equals identity")
    void testMatrixTimesInverse() {
        Matrix4f t = Matrix4f.translation(3, 4, 5);
        Matrix4f inv = t.inverse();
        Matrix4f result = t.multiply(inv);

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                float expected = (i == j) ? 1.0f : 0.0f;
                assertEquals(expected, result.get(i, j), EPSILON);
            }
        }
    }

    @Test
    @DisplayName("Singular matrix inverse throws exception")
    void testSingularMatrixInverse() {
        Matrix4f m = new Matrix4f();
        m.set(0, 0, 0);
        m.set(1, 1, 0);
        m.set(2, 2, 0);

        assertThrows(ArithmeticException.class, m::inverse);
    }

    @Test
    @DisplayName("Inverse of scale matrix")
    void testInverseScale() {
        Matrix4f s = Matrix4f.scale(2, 4, 8);
        Matrix4f inv = s.inverse();

        assertEquals(0.5f, inv.get(0, 0), EPSILON);
        assertEquals(0.25f, inv.get(1, 1), EPSILON);
        assertEquals(0.125f, inv.get(2, 2), EPSILON);
    }

    @Test
    @DisplayName("Transpose of identity is identity")
    void testTransposeIdentity() {
        Matrix4f m = new Matrix4f();
        Matrix4f t = m.transpose();

        assertEquals(m, t);
    }

    @Test
    @DisplayName("Transpose swaps rows and columns")
    void testTranspose() {
        Matrix4f m = new Matrix4f();
        m.set(0, 1, 5);
        m.set(1, 0, 3);

        Matrix4f t = m.transpose();

        assertEquals(5, t.get(1, 0), EPSILON);
        assertEquals(3, t.get(0, 1), EPSILON);
    }

    @Test
    @DisplayName("Double transpose returns original")
    void testDoubleTranspose() {
        Matrix4f m = Matrix4f.translation(1, 2, 3);
        Matrix4f t = m.transpose().transpose();

        assertEquals(m, t);
    }

    @Test
    @DisplayName("Very large scale factors")
    void testLargeScaleFactors() {
        Matrix4f s = Matrix4f.scale(1e6f, 1e6f, 1e6f);
        Vector3f v = new Vector3f(1, 1, 1);
        Vector3f result = s.multiplyVector(v);

        assertEquals(1e6f, result.x, 1e4f);
    }

    @Test
    @DisplayName("Very small scale factors")
    void testSmallScaleFactors() {
        Matrix4f s = Matrix4f.scale(1e-6f, 1e-6f, 1e-6f);
        Vector3f v = new Vector3f(1, 1, 1);
        Vector3f result = s.multiplyVector(v);

        assertEquals(1e-6f, result.x, 1e-12f);
    }
}
