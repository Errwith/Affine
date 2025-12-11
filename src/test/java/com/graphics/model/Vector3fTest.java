package com.graphics.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Vector3f Tests")
class Vector3fTest {

    @Test
    @DisplayName("Default constructor creates zero vector")
    void testDefaultConstructor() {
        Vector3f v = new Vector3f();
        assertEquals(0.0f, v.x);
        assertEquals(0.0f, v.y);
        assertEquals(0.0f, v.z);
    }

    @Test
    @DisplayName("Constructor with parameters sets coordinates")
    void testConstructorWithParameters() {
        Vector3f v = new Vector3f(1.5f, 2.5f, 3.5f);
        assertEquals(1.5f, v.x);
        assertEquals(2.5f, v.y);
        assertEquals(3.5f, v.z);
    }

    @Test
    @DisplayName("Copy constructor creates independent copy")
    void testCopyConstructor() {
        Vector3f original = new Vector3f(1, 2, 3);
        Vector3f copy = new Vector3f(original);

        copy.x = 10;

        assertEquals(1, original.x);
        assertEquals(10, copy.x);
    }

    @Test
    @DisplayName("Length calculation for unit vectors")
    void testLengthUnitVector() {
        Vector3f v = new Vector3f(1, 0, 0);
        assertEquals(1.0f, v.length(), 1e-6f);
    }

    @Test
    @DisplayName("Length calculation for 3-4-5 triangle")
    void testLength345Triangle() {
        Vector3f v = new Vector3f(3, 4, 0);
        assertEquals(5.0f, v.length(), 1e-6f);
    }

    @Test
    @DisplayName("Length of zero vector")
    void testLengthZeroVector() {
        Vector3f v = new Vector3f(0, 0, 0);
        assertEquals(0.0f, v.length(), 1e-6f);
    }

    @Test
    @DisplayName("Length with negative coordinates")
    void testLengthNegativeCoordinates() {
        Vector3f v = new Vector3f(-3, -4, 0);
        assertEquals(5.0f, v.length(), 1e-6f);
    }

    @Test
    @DisplayName("Length calculation for floating point coordinates")
    void testLengthFloatingPoint() {
        Vector3f v = new Vector3f(1.5f, 2.0f, 2.5f);
        float expected = (float) Math.sqrt(1.5f * 1.5f + 2.0f * 2.0f + 2.5f * 2.5f);
        assertEquals(expected, v.length(), 1e-6f);
    }

    @Test
    @DisplayName("Normalize unit vector keeps magnitude")
    void testNormalizeUnitVector() {
        Vector3f v = new Vector3f(1, 0, 0);
        v.normalize();
        assertEquals(1.0f, v.length(), 1e-6f);
    }

    @Test
    @DisplayName("Normalize non-unit vector")
    void testNormalizeNonUnitVector() {
        Vector3f v = new Vector3f(3, 4, 0);
        v.normalize();
        assertEquals(1.0f, v.length(), 1e-6f);
        assertEquals(0.6f, v.x, 1e-6f);
        assertEquals(0.8f, v.y, 1e-6f);
    }

    @Test
    @DisplayName("Normalize zero vector throws exception")
    void testNormalizeZeroVectorThrows() {
        Vector3f v = new Vector3f(0, 0, 0);
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                v::normalize
        );
        assertTrue(exception.getMessage().contains("zero"));
    }

    @Test
    @DisplayName("Normalize negative coordinates")
    void testNormalizeNegativeCoordinates() {
        Vector3f v = new Vector3f(-3, -4, 0);
        v.normalize();
        assertEquals(1.0f, v.length(), 1e-6f);
        assertEquals(-0.6f, v.x, 1e-6f);
        assertEquals(-0.8f, v.y, 1e-6f);
    }

    @Test
    @DisplayName("Normalize very small vector")
    void testNormalizeSmallVector() {
        Vector3f v = new Vector3f(1e-10f, 1e-10f, 1e-10f);
        v.normalize();
        assertEquals(1.0f, v.length(), 1e-6f);
    }

    @Test
    @DisplayName("Dot product of orthogonal vectors equals zero")
    void testDotProductOrthogonal() {
        Vector3f v1 = new Vector3f(1, 0, 0);
        Vector3f v2 = new Vector3f(0, 1, 0);
        assertEquals(0.0f, v1.dot(v2), 1e-6f);
    }

    @Test
    @DisplayName("Dot product of parallel vectors")
    void testDotProductParallel() {
        Vector3f v1 = new Vector3f(1, 2, 3);
        Vector3f v2 = new Vector3f(2, 4, 6);
        assertEquals(28.0f, v1.dot(v2), 1e-6f);
    }

    @Test
    @DisplayName("Dot product with zero vector")
    void testDotProductWithZero() {
        Vector3f v1 = new Vector3f(5, 10, 15);
        Vector3f v2 = new Vector3f(0, 0, 0);
        assertEquals(0.0f, v1.dot(v2), 1e-6f);
    }

    @Test
    @DisplayName("Dot product is commutative")
    void testDotProductCommutative() {
        Vector3f v1 = new Vector3f(1.5f, 2.5f, 3.5f);
        Vector3f v2 = new Vector3f(4.5f, 5.5f, 6.5f);
        assertEquals(v1.dot(v2), v2.dot(v1), 1e-6f);
    }

    @Test
    @DisplayName("Cross product of perpendicular unit vectors")
    void testCrossProductUnit() {
        Vector3f v1 = new Vector3f(1, 0, 0);
        Vector3f v2 = new Vector3f(0, 1, 0);
        Vector3f result = v1.cross(v2);

        assertEquals(0, result.x, 1e-6f);
        assertEquals(0, result.y, 1e-6f);
        assertEquals(1, result.z, 1e-6f);
    }

    @Test
    @DisplayName("Cross product is anti-commutative")
    void testCrossProductAntiCommutative() {
        Vector3f v1 = new Vector3f(1, 2, 3);
        Vector3f v2 = new Vector3f(4, 5, 6);
        Vector3f cross1 = v1.cross(v2);
        Vector3f cross2 = v2.cross(v1);

        assertEquals(-cross1.x, cross2.x, 1e-6f);
        assertEquals(-cross1.y, cross2.y, 1e-6f);
        assertEquals(-cross1.z, cross2.z, 1e-6f);
    }

    @Test
    @DisplayName("Cross product with parallel vectors")
    void testCrossProductParallel() {
        Vector3f v1 = new Vector3f(1, 2, 3);
        Vector3f v2 = new Vector3f(2, 4, 6);
        Vector3f result = v1.cross(v2);

        assertEquals(0, result.x, 1e-6f);
        assertEquals(0, result.y, 1e-6f);
        assertEquals(0, result.z, 1e-6f);
    }

    @Test
    @DisplayName("Vector addition")
    void testAddition() {
        Vector3f v1 = new Vector3f(1, 2, 3);
        Vector3f v2 = new Vector3f(4, 5, 6);
        Vector3f result = v1.add(v2);

        assertEquals(5, result.x);
        assertEquals(7, result.y);
        assertEquals(9, result.z);
    }

    @Test
    @DisplayName("Vector subtraction")
    void testSubtraction() {
        Vector3f v1 = new Vector3f(5, 7, 9);
        Vector3f v2 = new Vector3f(1, 2, 3);
        Vector3f result = v1.subtract(v2);

        assertEquals(4, result.x);
        assertEquals(5, result.y);
        assertEquals(6, result.z);
    }

    @Test
    @DisplayName("Addition with zero vector")
    void testAdditionZeroVector() {
        Vector3f v = new Vector3f(1, 2, 3);
        Vector3f result = v.add(new Vector3f());

        assertEquals(v.x, result.x);
        assertEquals(v.y, result.y);
        assertEquals(v.z, result.z);
    }

    @Test
    @DisplayName("Multiply vector by positive scalar")
    void testMultiplyPositive() {
        Vector3f v = new Vector3f(1, 2, 3);
        Vector3f result = v.multiply(2);

        assertEquals(2, result.x);
        assertEquals(4, result.y);
        assertEquals(6, result.z);
    }

    @Test
    @DisplayName("Multiply vector by negative scalar")
    void testMultiplyNegative() {
        Vector3f v = new Vector3f(1, 2, 3);
        Vector3f result = v.multiply(-1);

        assertEquals(-1, result.x);
        assertEquals(-2, result.y);
        assertEquals(-3, result.z);
    }

    @Test
    @DisplayName("Multiply vector by zero")
    void testMultiplyZero() {
        Vector3f v = new Vector3f(1, 2, 3);
        Vector3f result = v.multiply(0);

        assertEquals(0, result.x);
        assertEquals(0, result.y);
        assertEquals(0, result.z);
    }

    @Test
    @DisplayName("Multiply by fractional scalar")
    void testMultiplyFractional() {
        Vector3f v = new Vector3f(2, 4, 6);
        Vector3f result = v.multiply(0.5f);

        assertEquals(1, result.x, 1e-6f);
        assertEquals(2, result.y, 1e-6f);
        assertEquals(3, result.z, 1e-6f);
    }

    @Test
    @DisplayName("Vectors with same coordinates are equal")
    void testEquality() {
        Vector3f v1 = new Vector3f(1, 2, 3);
        Vector3f v2 = new Vector3f(1, 2, 3);
        assertEquals(v1, v2);
    }

    @Test
    @DisplayName("Vectors with different coordinates are not equal")
    void testInequality() {
        Vector3f v1 = new Vector3f(1, 2, 3);
        Vector3f v2 = new Vector3f(1, 2, 4);
        assertNotEquals(v1, v2);
    }

    @Test
    @DisplayName("Vector not equal to other types")
    void testEqualityOtherType() {
        Vector3f v = new Vector3f(1, 2, 3);
        assertNotEquals(v, "not a vector");
    }
}
