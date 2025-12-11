package com.graphics.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Model3D Tests")
class Model3DTest {

    private Model3D model;

    @BeforeEach
    void setUp() {
        model = new Model3D("Test Model");
    }

    @Test
    @DisplayName("Add vertex to model")
    void testAddVertex() {
        Vertex v = new Vertex(new Vector3f(1, 2, 3));
        model.addVertex(v);

        assertEquals(1, model.getVertexCount());
    }

    @Test
    @DisplayName("Add null vertex throws exception")
    void testAddNullVertexThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> model.addVertex(null));
    }

    @Test
    @DisplayName("Add multiple vertices")
    void testAddMultipleVertices() {
        for (int i = 0; i < 10; i++) {
            model.addVertex(new Vertex(new Vector3f(i, i, i)));
        }

        assertEquals(10, model.getVertexCount());
    }

    @Test
    @DisplayName("Add face with valid indices")
    void testAddFaceValid() {
        model.addVertex(new Vertex(new Vector3f(0, 0, 0)));
        model.addVertex(new Vertex(new Vector3f(1, 0, 0)));
        model.addVertex(new Vertex(new Vector3f(1, 1, 0)));

        model.addFace(new Face(new int[]{0, 1, 2}));

        assertEquals(1, model.getFaceCount());
    }

    @Test
    @DisplayName("Add face with out-of-bounds index throws")
    void testAddFaceOutOfBoundsThrows() {
        model.addVertex(new Vertex(new Vector3f(0, 0, 0)));
        model.addVertex(new Vertex(new Vector3f(1, 0, 0)));

        assertThrows(IndexOutOfBoundsException.class,
                () -> model.addFace(new Face(new int[]{0, 1, 5})));
    }

    @Test
    @DisplayName("Add null face throws exception")
    void testAddNullFaceThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> model.addFace(null));
    }

    @Test
    @DisplayName("Add face with negative index throws")
    void testAddFaceNegativeIndexThrows() {
        model.addVertex(new Vertex(new Vector3f(0, 0, 0)));

        assertThrows(IndexOutOfBoundsException.class,
                () -> model.addFace(new Face(new int[]{-1, 0, 1})));
    }

    @Test
    @DisplayName("Apply translation")
    void testApplyTranslation() {
        Vertex v = new Vertex(new Vector3f(1, 2, 3));
        model.addVertex(v);

        model.translate(1, 1, 1);

        Vertex transformed = model.getVertices().get(0);
        assertEquals(2, transformed.position.x, 1e-6f);
        assertEquals(3, transformed.position.y, 1e-6f);
        assertEquals(4, transformed.position.z, 1e-6f);
    }

    @Test
    @DisplayName("Apply scaling")
    void testApplyScaling() {
        Vertex v = new Vertex(new Vector3f(2, 4, 6));
        model.addVertex(v);

        model.scale(2, 0.5f, 1);

        Vertex transformed = model.getVertices().get(0);
        assertEquals(4, transformed.position.x, 1e-6f);
        assertEquals(2, transformed.position.y, 1e-6f);
        assertEquals(6, transformed.position.z, 1e-6f);
    }

    @Test
    @DisplayName("Scale with zero factor throws")
    void testScaleZeroThrows() {
        model.addVertex(new Vertex(new Vector3f(1, 2, 3)));

        assertThrows(IllegalArgumentException.class,
                () -> model.scale(0, 1, 1));
    }

    @Test
    @DisplayName("Apply rotation X")
    void testRotateX() {
        Vertex v = new Vertex(new Vector3f(0, 1, 0));
        model.addVertex(v);

        model.rotateX((float) Math.PI / 2);

        Vertex transformed = model.getVertices().get(0);
        assertEquals(0, transformed.position.x, 1e-6f);
        assertEquals(0, transformed.position.y, 1e-6f);
        assertEquals(1, transformed.position.z, 1e-6f);
    }

    @Test
    @DisplayName("Apply rotation Y")
    void testRotateY() {
        Vertex v = new Vertex(new Vector3f(1, 0, 0));
        model.addVertex(v);

        model.rotateY((float) Math.PI / 2);

        Vertex transformed = model.getVertices().get(0);
        assertEquals(0, transformed.position.x, 1e-6f);
        assertEquals(0, transformed.position.y, 1e-6f);
        assertEquals(-1, transformed.position.z, 1e-6f);
    }

    @Test
    @DisplayName("Apply rotation Z")
    void testRotateZ() {
        Vertex v = new Vertex(new Vector3f(1, 0, 0));
        model.addVertex(v);

        model.rotateZ((float) Math.PI / 2);

        Vertex transformed = model.getVertices().get(0);
        assertEquals(0, transformed.position.x, 1e-6f);
        assertEquals(1, transformed.position.y, 1e-6f);
        assertEquals(0, transformed.position.z, 1e-6f);
    }

    @Test
    @DisplayName("Apply null transform throws")
    void testNullTransformThrows() {
        model.addVertex(new Vertex(new Vector3f(1, 2, 3)));

        assertThrows(IllegalArgumentException.class,
                () -> model.applyTransform(null));
    }

    @Test
    @DisplayName("Combined transformations")
    void testCombinedTransformations() {
        Vertex v = new Vertex(new Vector3f(1, 0, 0));
        model.addVertex(v);

        model.translate(1, 0, 0);
        model.rotateZ((float) Math.PI / 2);
        model.scale(2, 1, 1);

        Vertex transformed = model.getVertices().get(0);
        assertEquals(0, transformed.position.x, 1e-6f);
        assertEquals(2, transformed.position.y, 1e-6f);

    }

    @Test
    @DisplayName("Get vertices returns copy")
    void testGetVerticesCopy() {
        Vertex v = new Vertex(new Vector3f(1, 2, 3));
        model.addVertex(v);

        var vertices = model.getVertices();
        vertices.clear();

        assertEquals(1, model.getVertexCount());
    }

    @Test
    @DisplayName("Get faces returns copy")
    void testGetFacesCopy() {
        model.addVertex(new Vertex(new Vector3f(0, 0, 0)));
        model.addFace(new Face(new int[]{0}));

        var faces = model.getFaces();
        faces.clear();

        assertEquals(1, model.getFaceCount());
    }
}
