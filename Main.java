public class Main {
    static int scalarProduct(int[] a, int[] b) {
        return a[0]*b[0] + a[1]*b[1] + a[2]*b[2];
    }

    public static void main(String[] args) {
        Point A = new Point(0,0,0);
        Point B = new Point(3,0,0);
        Point C = new Point(0, 3, 0);
        Point D = new Point(0, 0, 3);

        Point[] P = {
                        new Point(1, 1, 1),
                        new Point(1, 1, 0),
                        new Point(1, 0, 0),
                        new Point(0, 0, 0), 
                        new Point(3, 0, 0)
                    };
        
        Vector AB = new Vector(A, B);
        Vector AD = new Vector(A, D);
        Vector AC = new Vector(A, C);
        
        Vector BC = new Vector(B, C);
        Vector BD = new Vector(B, D);
        Vector BA = new Vector(B, A);

        VectorNormal[] n = { 
                            new VectorNormal(BC, BD),
                            new VectorNormal(AC, AD),
                            new VectorNormal(AB, AD), 
                            new VectorNormal(AC, AB)
                            };

        n[0].vectorNormalDiretion(BA);
        n[1].vectorNormalDiretion(AB);
        n[2].vectorNormalDiretion(AB);
        n[3].vectorNormalDiretion(AD);

 
        int[][] s = new int[5][4];

        for (int i=0; i < 5; i++) {
            s[i][0] = scalarProduct(n[0].getArrayCoordinate(),new Vector(B,P[i]).getArrayCoordinate());
            s[i][1] = scalarProduct(n[1].getArrayCoordinate(),new Vector(A,P[i]).getArrayCoordinate());
            s[i][2] = scalarProduct(n[2].getArrayCoordinate(),new Vector(A,P[i]).getArrayCoordinate());
            s[i][3] = scalarProduct(n[3].getArrayCoordinate(),new Vector(A,P[i]).getArrayCoordinate());
        }
        boolean belongs;
        for (int i=0; i < 5; i++) {
            belongs = true;
            P[i].print();
            for(int j=0; j<4; j++) {
                if (s[i][j] > 0) {
                    belongs = false;
                }
                System.out.printf("%10d",s[i][j]);
            }
            if (belongs) {
                System.out.print(" YES");
            } else {
                System.out.print("  NO");
            }
            System.out.println("");
        }

    }
}



class VectorNormal {
    private int[] arrayCoordinate = new int[3];
    private int x1,x2,y1,y2,z1,z2;
    private int x,y,z;
    
    VectorNormal(Vector a,Vector b) {
        
        x1 = a.getArrayCoordinate()[0];
        y1 = a.getArrayCoordinate()[1];
        z1 = a.getArrayCoordinate()[2];
        
        x2 = b.getArrayCoordinate()[0];
        y2 = b.getArrayCoordinate()[1];
        z2 = b.getArrayCoordinate()[2];

        arrayCoordinate[0] = x = y1*z2 - z1*y2;
        arrayCoordinate[1] = y = -(x1*z2 - z1*x2);
        arrayCoordinate[2] = z = x1*y2 - y1*x2;
        
    }

    public int[] getArrayCoordinate() {
        return arrayCoordinate;
    }

    void vectorNormalDiretion(Vector a) { // redirects the vector
        if (Main.scalarProduct(this.getArrayCoordinate(),a.getArrayCoordinate()) > 0) {
            arrayCoordinate[0] = -x;
            arrayCoordinate[1] = -y;
            arrayCoordinate[2] = -z;
        }
    }

    void printVector() {
        for (int i : arrayCoordinate) {
            System.out.printf("%10d",i);
        }
        System.out.println("");
    }
}

class Vector {
    private int[] arrayCoordinate = new int[3];
    
    Vector(Point start, Point end) {
        for(int i=0; i < 3; i++){
            arrayCoordinate[i] = end.getСoordinates()[i] - start.getСoordinates()[i];
        }
    }

    public int[] getArrayCoordinate() {
        return arrayCoordinate;
    }

    void printVector() {
        System.out.printf("%10s%10s%10s\n","X","Y","Z");
        for (int i : arrayCoordinate) {
            System.out.printf("%10d",i);
        }
        System.out.println("");
    }
}

class Point {
    private int x;
    private int y;
    private int z;
    
    Point(int pointX,int pointY,int pointZ) {
        x = pointX;
        y = pointY;
        z = pointZ;
    }
    int[] getСoordinates() {
        int[] array = {x,y,z};
        return array;
    }
    void print() {
        System.out.printf("%d %d %d",x,y,z);
    }
}