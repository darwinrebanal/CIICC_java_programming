package chapter2;

public class ForEachStatement {
 public static void main(String[] args) {
    int[] lotto = {2,4,6,8,10};
    for (int i : lotto) {
        System.out.println(i);
    }
 }
}

class LabelSample{
public static void main(String[] args) {
    
    ROW_TABLE: for(int p=1; p<=10;p++){
    COL_TABLE:  for(int o=1;o<=10;o++){
                        System.out.print((p*o) +"\t");
                }
                System.out.println("\n");
            }
        }
}

