package com.graphics.io;

import com.graphics.model.Model3D;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ObjReader Tests")
class ObjReaderTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Load simple OBJ file with vertices")
    void testLoadSimpleModel() throws IOException {
        Path objFile = createTempObjFile("cube.obj",
                "# Test Cube\n" +
                        "v 0 0 0\n" +
                        "v 1 0 0\n" +
                        "v 1 1 0\n" +
                        "v 0 1 0\n" +
                        "f 1 2 3\n" +
                        "f 1 3 4\n");

        Model3D model = ObjReader.loadModel(objFile.toString());

        assertEquals(4, model.getVertexCount());
        assertEquals(2, model.getFaceCount());
        assertEquals("cube.obj", model.getName());
    }

    @Test
    @DisplayName("Load model with comments and empty lines")
    void testLoadWithCommentsAndEmptyLines() throws IOException {
        Path objFile = createTempObjFile("commented.obj",
                "# This is a comment\n" +
                        "v 1 2 3\n" +
                        "\n" +
                        "# Another comment\n" +
                        "v 4 5 6\n" +
                        "v 7 8 9\n" +
                        "\n" +
                        "f 1 2 3\n");

        Model3D model = ObjReader.loadModel(objFile.toString());

        assertEquals(3, model.getVertexCount());
        assertEquals(1, model.getFaceCount());
    }


    @Test
    @DisplayName("Load model with complex face formats")
    void testLoadComplexFaceFormats() throws IOException {
        Path objFile = createTempObjFile("formats.obj",
                "v 0 0 0\n" +
                        "v 1 0 0\n" +
                        "v 1 1 0\n" +
                        "v 0 1 0\n" +
                        "f 1/1 2/2 3/3\n" +
                        "f 1//1 2//2 3//3\n");

        Model3D model = ObjReader.loadModel(objFile.toString());

        assertEquals(4, model.getVertexCount());
        assertEquals(2, model.getFaceCount());
    }

    @Test
    @DisplayName("Load model with floating point coordinates")
    void testLoadFloatingPointCoordinates() throws IOException {
        Path objFile = createTempObjFile("float.obj",
                "v 0.5 1.5 2.5\n" +
                        "v -0.5 -1.5 -2.5\n" +
                        "f 1 2 1\n");

        Model3D model = ObjReader.loadModel(objFile.toString());

        assertEquals(2, model.getVertexCount());
    }

    @Test
    @DisplayName("Load non-existent file throws exception")
    void testLoadNonExistentFile() {
        assertThrows(IOException.class,
                () -> ObjReader.loadModel("/non/existent/file.obj"));
    }

    @Test
    @DisplayName("Load file with invalid vertex format")
    void testLoadInvalidVertexFormat() throws IOException {
        Path objFile = createTempObjFile("invalid_vertex.obj",
                "v 1 2\n");

        assertThrows(IllegalArgumentException.class,
                () -> ObjReader.loadModel(objFile.toString()));
    }

    @Test
    @DisplayName("Load file with invalid number format")
    void testLoadInvalidNumberFormat() throws IOException {
        Path objFile = createTempObjFile("invalid_number.obj",
                "v abc def ghi\n");

        assertThrows(IllegalArgumentException.class,
                () -> ObjReader.loadModel(objFile.toString()));
    }

    @Test
    @DisplayName("Load file with invalid face format")
    void testLoadInvalidFaceFormat() throws IOException {
        Path objFile = createTempObjFile("invalid_face.obj",
                "v 0 0 0\n" +
                        "v 1 0 0\n" +
                        "f 1 2\n");

        assertThrows(IllegalArgumentException.class,
                () -> ObjReader.loadModel(objFile.toString()));
    }

    @Test
    @DisplayName("Load file with out-of-range vertex index")
    void testLoadOutOfRangeIndex() throws IOException {
        Path objFile = createTempObjFile("invalid_index.obj",
                "v 0 0 0\n" +
                        "v 1 0 0\n" +
                        "f 1 2 10\n");

        assertThrows(IndexOutOfBoundsException.class,
                () -> ObjReader.loadModel(objFile.toString()));
    }

    @Test
    @DisplayName("Load empty file throws exception")
    void testLoadEmptyFile() throws IOException {
        Path objFile = createTempObjFile("empty.obj", "");

        assertThrows(IllegalArgumentException.class,
                () -> ObjReader.loadModel(objFile.toString()));
    }

    @Test
    @DisplayName("Load file with only comments")
    void testLoadOnlyComments() throws IOException {
        Path objFile = createTempObjFile("comments_only.obj",
                "# Comment 1\n" +
                        "# Comment 2\n" +
                        "# Comment 3\n");

        assertThrows(IllegalArgumentException.class,
                () -> ObjReader.loadModel(objFile.toString()));
    }

    @Test
    @DisplayName("Save and reload model preserves data")
    void testSaveAndReload() throws IOException {
        Model3D original = new Model3D("TestModel");
        original.addVertex(new com.graphics.model.Vertex(
                new com.graphics.model.Vector3f(1, 2, 3)));
        original.addVertex(new com.graphics.model.Vertex(
                new com.graphics.model.Vector3f(4, 5, 6)));
        original.addFace(new com.graphics.model.Face(new int[]{0, 1, 0}));

        Path savePath = tempDir.resolve("saved.obj");
        ObjReader.saveModel(original, savePath.toString());

        Model3D loaded = ObjReader.loadModel(savePath.toString());

        assertEquals(original.getVertexCount(), loaded.getVertexCount());
        assertEquals(original.getFaceCount(), loaded.getFaceCount());
    }

    @Test
    @DisplayName("Save creates file successfully")
    void testSaveCreatesFile() throws IOException {
        Model3D model = new Model3D("TestModel");
        model.addVertex(new com.graphics.model.Vertex(
                new com.graphics.model.Vector3f(0, 0, 0)));
        model.addFace(new com.graphics.model.Face(new int[]{0}));

        Path savePath = tempDir.resolve("output.obj");
        ObjReader.saveModel(model, savePath.toString());

        assertTrue(Files.exists(savePath));
    }

    private Path createTempObjFile(String filename, String content)
            throws IOException {
        Path file = tempDir.resolve(filename);
        Files.writeString(file, content);
        return file;
    }
}
