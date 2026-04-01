package cns;
import java.util.Scanner;
public class HillCipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] key = new int[3][3];
        int[][] msg = new int[3][1];
        int[][] enc = new int[3][1];
        int[][] dec = new int[3][1];
        int[][] inv = new int[3][3];
        // Input key matrix
        System.out.println("Enter 3x3 key matrix:");
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                key[i][j] = sc.nextInt();
        // Input message
        System.out.print("Enter 3-letter message: ");
        String text = sc.next().toUpperCase();
        for (int i = 0; i < 3; i++)
            msg[i][0] = text.charAt(i) - 'A';
        // -------- Encryption --------
        for (int i = 0; i < 3; i++) {
            enc[i][0] = 0;
            for (int j = 0; j < 3; j++) {
                enc[i][0] += key[i][j] * msg[j][0];
            }
            enc[i][0] = (enc[i][0] % 26 + 26) % 26;
        }
        System.out.print("Encrypted: ");
        for (int i = 0; i < 3; i++)
            System.out.print((char) (enc[i][0] + 'A'));
        // -------- Find determinant --------
        int det =
                key[0][0] * (key[1][1] * key[2][2] - key[1][2] * key[2][1])
              - key[0][1] * (key[1][0] * key[2][2] - key[1][2] * key[2][0])
              + key[0][2] * (key[1][0] * key[2][1] - key[1][1] * key[2][0]);
        det = (det % 26 + 26) % 26;
        // -------- Find inverse of determinant --------
        int detInv = -1;
        for (int i = 1; i < 26; i++) {
            if ((det * i) % 26 == 1) {
                detInv = i;
                break;
            }
        }

        if (detInv == -1) {
            System.out.println("\nKey not invertible!");
            return;
        }
        // -------- Adjoint matrix --------
        int[][] adj = new int[3][3];
        adj[0][0] =  (key[1][1]*key[2][2] - key[1][2]*key[2][1]);
        adj[0][1] = -(key[1][0]*key[2][2] - key[1][2]*key[2][0]);
        adj[0][2] =  (key[1][0]*key[2][1] - key[1][1]*key[2][0]);
        adj[1][0] = -(key[0][1]*key[2][2] - key[0][2]*key[2][1]);
        adj[1][1] =  (key[0][0]*key[2][2] - key[0][2]*key[2][0]);
        adj[1][2] = -(key[0][0]*key[2][1] - key[0][1]*key[2][0]);
        adj[2][0] =  (key[0][1]*key[1][2] - key[0][2]*key[1][1]);
        adj[2][1] = -(key[0][0]*key[1][2] - key[0][2]*key[1][0]);
        adj[2][2] =  (key[0][0]*key[1][1] - key[0][1]*key[1][0]);
        // -------- Transpose + multiply with detInv --------
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                inv[i][j] = ((adj[j][i] * detInv) % 26 + 26) % 26;
        // -------- Decryption --------
        for (int i = 0; i < 3; i++) {
            dec[i][0] = 0;
            for (int j = 0; j < 3; j++) {
                dec[i][0] += inv[i][j] * enc[j][0];
            }
            dec[i][0] = (dec[i][0] % 26 + 26) % 26;
        }
        System.out.print("\nDecrypted: ");
        for (int i = 0; i < 3; i++)
            System.out.print((char) (dec[i][0] + 'A'));

        sc.close();
    }
}
