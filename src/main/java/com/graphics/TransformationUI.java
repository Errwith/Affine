package com.graphics;
import com.graphics.io.ObjReader;
import com.graphics.model.Model3D;
import com.graphics.model.Matrix4f;

import java.io.IOException;
import java.util.Scanner;

public class TransformationUI {
    private Model3D currentModel;
    private Scanner scanner;

    public TransformationUI() {
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("=== 3D Model Affine Transformation Tool ===\n");

        while (true) {
            if (currentModel == null) {
                System.out.println("No model loaded.");
                showLoadMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private void showLoadMenu() {
        System.out.println("\n--- Load Model ---");
        System.out.println("1. Load OBJ file");
        System.out.println("2. Create test model");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":
                loadObjFile();
                break;
            case "2":
                createTestModel();
                break;
            case "0":
                System.out.println("Exiting...");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option!");
        }
    }

    private void loadObjFile() {
        System.out.print("Enter file path: ");
        String path = scanner.nextLine().trim();

        try {
            currentModel = ObjReader.loadModel(path);
            System.out.println("Model loaded successfully!");
            System.out.println(currentModel);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    private void createTestModel() {
        currentModel = new Model3D("Test Cube");
        com.graphics.model.Vector3f[] vertices = {
                new com.graphics.model.Vector3f(-1, -1, -1),
                new com.graphics.model.Vector3f(1, -1, -1),
                new com.graphics.model.Vector3f(1, 1, -1),
                new com.graphics.model.Vector3f(-1, 1, -1),
                new com.graphics.model.Vector3f(-1, -1, 1),
                new com.graphics.model.Vector3f(1, -1, 1),
                new com.graphics.model.Vector3f(1, 1, 1),
                new com.graphics.model.Vector3f(-1, 1, 1),
        };

        for (int i = 0; i < vertices.length; i++) {
            currentModel.addVertex(new com.graphics.model.Vertex(vertices[i], null, i));
        }

        int[][] faces = {
                {0, 1, 2, 3}, {4, 7, 6, 5}, {0, 4, 5, 1},
                {2, 6, 7, 3}, {0, 3, 7, 4}, {1, 5, 6, 2}
        };

        for (int[] face : faces) {
            currentModel.addFace(new com.graphics.model.Face(face));
        }

        System.out.println("Test cube created!");
        System.out.println(currentModel);
    }

    private void showMainMenu() {
        System.out.println("\n--- Transformations ---");
        System.out.println("Current model: " + currentModel.getName());
        System.out.println("1. Translate (move)");
        System.out.println("2. Scale");
        System.out.println("3. Rotate X");
        System.out.println("4. Rotate Y");
        System.out.println("5. Rotate Z");
        System.out.println("6. Combined transform");
        System.out.println("7. Save model");
        System.out.println("8. Load new model");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1": performTranslation(); break;
            case "2": performScaling(); break;
            case "3": performRotation('X'); break;
            case "4": performRotation('Y'); break;
            case "5": performRotation('Z'); break;
            case "6": performCombined(); break;
            case "7": performSave(); break;
            case "8": currentModel = null; break;
            case "0": System.exit(0); break;
            default: System.out.println("Invalid option!");
        }
    }

    private void performTranslation() {
        System.out.print("Enter translation (x y z): ");
        try {
            String[] values = scanner.nextLine().trim().split("\\s+");
            float tx = Float.parseFloat(values[0]);
            float ty = Float.parseFloat(values[1]);
            float tz = Float.parseFloat(values[2]);
            currentModel.translate(tx, ty, tz);
            System.out.println("Translation applied!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void performScaling() {
        System.out.print("Enter scale factors (sx sy sz): ");
        try {
            String[] values = scanner.nextLine().trim().split("\\s+");
            float sx = Float.parseFloat(values[0]);
            float sy = Float.parseFloat(values[1]);
            float sz = Float.parseFloat(values[2]);
            currentModel.scale(sx, sy, sz);
            System.out.println("Scaling applied!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void performRotation(char axis) {
        System.out.print("Enter rotation angle in degrees: ");
        try {
            float angleDegs = Float.parseFloat(scanner.nextLine().trim());
            float angleRads = (float) Math.toRadians(angleDegs);

            switch (axis) {
                case 'X': currentModel.rotateX(angleRads); break;
                case 'Y': currentModel.rotateY(angleRads); break;
                case 'Z': currentModel.rotateZ(angleRads); break;
            }
            System.out.println("Rotation applied!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void performCombined() {
        try {
            System.out.print("Translation (x y z): ");
            String[] trans = scanner.nextLine().trim().split("\\s+");

            System.out.print("Rotation angles (x y z in degrees): ");
            String[] rots = scanner.nextLine().trim().split("\\s+");

            System.out.print("Scale factors (sx sy sz): ");
            String[] scls = scanner.nextLine().trim().split("\\s+");

            Matrix4f combined = Matrix4f.translation(
                    Float.parseFloat(trans[0]),
                    Float.parseFloat(trans[1]),
                    Float.parseFloat(trans[2])
            );

            combined = combined.multiply(Matrix4f.rotationX(
                    (float) Math.toRadians(Float.parseFloat(rots[0]))));
            combined = combined.multiply(Matrix4f.rotationY(
                    (float) Math.toRadians(Float.parseFloat(rots[1]))));
            combined = combined.multiply(Matrix4f.rotationZ(
                    (float) Math.toRadians(Float.parseFloat(rots[2]))));

            combined = combined.multiply(Matrix4f.scale(
                    Float.parseFloat(scls[0]),
                    Float.parseFloat(scls[1]),
                    Float.parseFloat(scls[2])
            ));

            currentModel.applyTransform(combined);
            System.out.println("Combined transformation applied!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void performSave() {
        System.out.print("Enter output file path: ");
        String path = scanner.nextLine().trim();

        try {
            ObjReader.saveModel(currentModel, path);
            System.out.println("Model saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new TransformationUI().run();
    }
}

