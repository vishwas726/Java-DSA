import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class ChocolaProblem {

//We are given a bar of chocolate composed of mxn square pieces. One should break the chocolate into single squares.
// Each break of a part of the chocolate is charged a cost expressed by a positive integer.
// This cost does not depend on the size of the part that is being broken but only depends
// on the line the break goes along. Let us denote the costs of breaking along consecutive vertical
// lines with x1, x2, ..., xm-1 and along horizontal lines with y1, y2, ..., yn-1.
// Compute the minimal cost of breaking the whole chocolate into single squares.

    public static void main(String[] args) {
        int n = 4, m = 6;

        Integer costVer[] = {2, 1, 3, 1, 4};
        Integer costHor[] = {4, 1, 2};

        Arrays.sort(costVer, Collections.reverseOrder());
        Arrays.sort(costHor, Collections.reverseOrder());
        int cost = 0;
        int h = 0;
        int v = 0;
        int vp = 1; //piece
        int hp = 1; //piece
        while (v < costVer.length && h < costHor.length) {

            if (costVer[v] >= costHor[h]) {

                cost += (costVer[v] * hp);
                vp++;

                v++;

            } else {

                cost += (costHor[h] * vp);

                hp++;
                h++;
            }

        }


        while (v < costVer.length) {
            cost += (costVer[v] * hp);
            vp++;

            v++;
        }
        while (h < costHor.length) {

            cost += (costHor[h] * vp);

            hp++;

            h++;

        }
        System.out.println("Min Cost : " + cost);
        System.out.println();
    }
}
