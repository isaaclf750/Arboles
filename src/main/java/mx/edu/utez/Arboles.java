package mx.edu.utez;

public class Arboles {
        // --- definición del nodo ---
        static class TreeNode {
            char val;         // uso char para nodos etiquetados por letra/símbolo
            TreeNode left;
            TreeNode right;
            TreeNode(char v) { val = v; }
        }

        // --- recorridos (imprimen con espacios) ---
        static void preorden(TreeNode root) {
            if (root == null) return;
            System.out.print(root.val + " ");
            preorden(root.left);
            preorden(root.right);
        }
        static void inorden(TreeNode root) {
            if (root == null) return;
            inorden(root.left);
            System.out.print(root.val + " ");
            inorden(root.right);
        }
        static void postorden(TreeNode root) {
            if (root == null) return;
            postorden(root.left);
            postorden(root.right);
            System.out.print(root.val + " ");
        }

        // --- 3.1 Conteo recursivo ---
        static int countNodes(TreeNode root) {
            if (root == null) return 0;
            return 1 + countNodes(root.left) + countNodes(root.right);
        }

        // --- Pila simple propia para iterativo (sin librerías) ---
        static class SimpleStack {
            TreeNode[] data;
            int top;
            SimpleStack(int cap) {
                data = new TreeNode[cap];
                top = -1;
            }
            void push(TreeNode n) {
                if (top + 1 >= data.length) {
                    // realloc sencillo (doblar tamaño)
                    TreeNode[] tmp = new TreeNode[data.length * 2];
                    for (int i = 0; i < data.length; i++) tmp[i] = data[i];
                    data = tmp;
                }
                data[++top] = n;
            }
            TreeNode pop() {
                if (top < 0) return null;
                return data[top--];
            }
            boolean isEmpty() { return top < 0; }
        }

        // --- 3.2 Conteo iterativo usando la pila propia ---
        static int countNodesIterative(TreeNode root) {
            if (root == null) return 0;
            SimpleStack stack = new SimpleStack(16);
            stack.push(root);
            int count = 0;
            while (!stack.isEmpty()) {
                TreeNode n = stack.pop();
                count++;
                // empujar hijos (primero izquierda o derecha no importa para contar)
                if (n.left != null) stack.push(n.left);
                if (n.right != null) stack.push(n.right);
            }
            return count;
        }

        // --- Construcción desde preorden e inorden (sin usar librerías) ---
        static class Builder {
            char[] pre;
            char[] in;
            int preIndex;

            Builder(char[] pre, char[] in) {
                this.pre = pre;
                this.in = in;
                this.preIndex = 0;
            }

            TreeNode build(int inStart, int inEnd) {
                if (inStart > inEnd) return null;
                char rootVal = pre[preIndex++];
                TreeNode root = new TreeNode(rootVal);

                // buscar rootVal en in[inStart..inEnd]
                int inRootIndex = inStart;
                while (inRootIndex <= inEnd && in[inRootIndex] != rootVal) inRootIndex++;

                // si no se encuentra, hay inconsistencia; pero asumimos entrada válida
                // construir subárboles recursivamente
                root.left = build(inStart, inRootIndex - 1);
                root.right = build(inRootIndex + 1, inEnd);
                return root;
            }
        }

        // --- Funciones auxiliares para crear los árboles del punto 1 (a, b, c) ---
        static TreeNode crearArbolA() {
            // +
            //  *       /
            // a b     c d
            TreeNode plus = new TreeNode('+');
            TreeNode mul = new TreeNode('*');
            TreeNode div = new TreeNode('/');
            mul.left = new TreeNode('a');
            mul.right = new TreeNode('b');
            div.left = new TreeNode('c');
            div.right = new TreeNode('d');
            plus.left = mul;
            plus.right = div;
            return plus;
        }

        static TreeNode crearArbolB() {
            // +
            //  +   d
            // + c
            // a b
            TreeNode plus1 = new TreeNode('+');
            TreeNode plus2 = new TreeNode('+');
            TreeNode plus3 = new TreeNode('+');
            plus3.left = new TreeNode('a');
            plus3.right = new TreeNode('b');
            plus2.left = plus3;
            plus2.right = new TreeNode('c');
            plus1.left = plus2;
            plus1.right = new TreeNode('d');
            return plus1;
        }

        static TreeNode crearArbolC() {
            // Estructura interpretada de la figura c:
            //        /
            //      /   \
            //     +     *
            //    / \   / \
            //   -  +  +   *
            //  /  / \  \ / \
            // a  x  y  b c  d

            TreeNode slash = new TreeNode('/');
            // izquierda
            TreeNode plusL = new TreeNode('+');
            TreeNode minus = new TreeNode('-');
            minus.left = new TreeNode('a');         // '-' -> a
            TreeNode plusL_right = new TreeNode('+');
            plusL_right.left = new TreeNode('x');  // x
            plusL_right.right = new TreeNode('y'); // y
            plusL.left = minus;
            plusL.right = plusL_right;

            // derecha
            TreeNode starR = new TreeNode('*');
            TreeNode plusR_left = new TreeNode('+');
            plusR_left.left = new TreeNode('b');   // + tiene hijo b (según figura, unario)
            TreeNode starR_right = new TreeNode('*');
            starR_right.left = new TreeNode('c');
            starR_right.right = new TreeNode('d');

            starR.left = plusR_left;
            starR.right = starR_right;

            slash.left = plusL;
            slash.right = starR;
            return slash;
        }

        // --- Main: demostración y verificación ---
        public static void main(String[] args) {
            System.out.println("=== Punto 1: recorridos de los 3 árboles ===\n");

            TreeNode A = crearArbolA();
            System.out.println("Árbol a) Preorden: ");
            preorden(A); System.out.println();
            System.out.println("Árbol a) Inorden: ");
            inorden(A); System.out.println();
            System.out.println("Árbol a) Postorden: ");
            postorden(A); System.out.println("\n");

            TreeNode B = crearArbolB();
            System.out.println("Árbol b) Preorden: ");
            preorden(B); System.out.println();
            System.out.println("Árbol b) Inorden: ");
            inorden(B); System.out.println();
            System.out.println("Árbol b) Postorden: ");
            postorden(B); System.out.println("\n");

            TreeNode C = crearArbolC();
            System.out.println("Árbol c) Preorden: ");
            preorden(C); System.out.println();
            System.out.println("Árbol c) Inorden: ");
            inorden(C); System.out.println();
            System.out.println("Árbol c) Postorden: ");
            postorden(C); System.out.println("\n");

            System.out.println("=== Punto 2: reconstrucción desde preorden e inorden ===\n");
            char[] pre = new char[] {'A','D','F','G','H','K','L','P','Q','R','W','Z'};
            char[] in  = new char[] {'G','F','H','K','D','L','A','W','R','Q','P','Z'};
            Builder b = new Builder(pre, in);
            TreeNode rootRecon = b.build(0, in.length - 1);

            System.out.println("Árbol reconstruido - Preorden (debe coincidir):");
            preorden(rootRecon); System.out.println();
            System.out.println("Árbol reconstruido - Inorden (debe coincidir):");
            inorden(rootRecon); System.out.println();
            System.out.println("Árbol reconstruido - Postorden (salida para verificar):");
            postorden(rootRecon); System.out.println("\n");

            System.out.println("=== Punto 3: conteo de nodos ===\n");
            System.out.println("Nodos en árbol a) recursivo: " + countNodes(A));
            System.out.println("Nodos en árbol a) iterativo: " + countNodesIterative(A));
            System.out.println("Nodos en árbol b) recursivo: " + countNodes(B));
            System.out.println("Nodos en árbol b) iterativo: " + countNodesIterative(B));
            System.out.println("Nodos en árbol c) recursivo: " + countNodes(C));
            System.out.println("Nodos en árbol c) iterativo: " + countNodesIterative(C));
            System.out.println("Nodos en árbol reconstruido recursivo: " + countNodes(rootRecon));
        }
    }


