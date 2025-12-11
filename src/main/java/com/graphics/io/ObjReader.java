package com.graphics.io;

import com.graphics.model.Model3D;
import com.graphics.model.Vertex;
import com.graphics.model.Face;
import com.graphics.model.Vector3f;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ObjReader {

    public static Model3D loadModel(String filePath) throws IOException {
        Path path = new File(filePath).toPath();
        if (!Files.exists(path)) {
            throw new FileNotFoundException("File not found: " + filePath);
        }

        Model3D model = new Model3D(new File(filePath).getName());
        List<Vector3f> tempVertices = new ArrayList<>();
        List<int[]> tempFaces = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] parts = line.split("\\s+");
                if (parts.length == 0) continue;

                try {
                    switch (parts[0]) {
                        case "v":
                            if (parts.length < 4) {
                                throw new IllegalArgumentException(
                                        "Invalid vertex at line " + lineNumber);
                            }
                            float x = Float.parseFloat(parts[1].replace(',', '.'));
                            float y = Float.parseFloat(parts[2].replace(',', '.'));
                            float z = Float.parseFloat(parts[3].replace(',', '.'));
                            tempVertices.add(new Vector3f(x, y, z));
                            break;

                        case "f":
                            if (parts.length < 4) {
                                throw new IllegalArgumentException(
                                        "Invalid face at line " + lineNumber);
                            }
                            int[] indices = new int[parts.length - 1];
                            for (int i = 1; i < parts.length; i++) {
                                String[] vertexParts = parts[i].split("/");
                                int vertexIndex = Integer.parseInt(vertexParts[0]) - 1;
                                indices[i - 1] = vertexIndex;
                            }
                            tempFaces.add(indices);
                            break;
                    }
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(
                            "Invalid number format at line " + lineNumber + ": " + e.getMessage());
                }
            }

            // ШАГ 1: добавляем все вершины в модель
            for (int i = 0; i < tempVertices.size(); i++) {
                model.addVertex(new Vertex(tempVertices.get(i), null, i));
            }

            // ШАГ 2: теперь добавляем грани (вершины уже в модели)
            for (int[] indices : tempFaces) {
                // проверяем, что все индексы валидны
                for (int idx : indices) {
                    if (idx < 0 || idx >= tempVertices.size()) {
                        throw new IndexOutOfBoundsException(
                                "Face references invalid vertex index: " + idx);
                    }
                }
                model.addFace(new Face(indices));
            }

            if (model.getVertexCount() == 0) {
                throw new IllegalArgumentException("OBJ file contains no vertices");
            }
        }

        return model;
    }

    public static void saveModel(Model3D model, String filePath) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("# OBJ file generated from Model3D");
            writer.println("# Vertices: " + model.getVertexCount());
            writer.println("# Faces: " + model.getFaceCount());
            writer.println();

            for (Vertex vertex : model.getVertices()) {
                writer.printf("v %.6f %.6f %.6f%n",
                        vertex.position.x, vertex.position.y, vertex.position.z);
            }

            writer.println();

            for (Face face : model.getFaces()) {
                writer.print("f");
                for (int index : face.vertexIndices) {
                    writer.print(" " + (index + 1));
                }
                writer.println();
            }
        }
    }
}
