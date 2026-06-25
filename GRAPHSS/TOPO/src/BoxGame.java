import java.io.*;
import java.util.*;

public class BoxGame {
    static class Cube {
        int N;
        char[][][] f;
        Cube(int n){ N = n; f = new char[6][N][N]; }
        Cube(Cube o){
            N = o.N; f = new char[6][N][N];
            for(int i=0;i<6;i++) for(int r=0;r<N;r++) System.arraycopy(o.f[i][r],0,f[i][r],0,N);
        }
        void read(BufferedReader br) throws IOException {
            for(int i=0;i<6;i++) for(int r=0;r<N;r++){
                String line = br.readLine();
                while(line!=null && line.trim().isEmpty()) line = br.readLine();
                if(line == null) break;
                String[] parts = line.trim().split("\\s+");
                for(int c=0;c<N;c++) f[i][r][c] = parts[c].charAt(0);
            }
        }
        char[][] rotR(char[][] a){ char[][] t = new char[N][N]; for(int r=0;r<N;r++) for(int c=0;c<N;c++) t[c][N-1-r]=a[r][c]; return t; }
        char[][] rotL(char[][] a){ char[][] t = new char[N][N]; for(int r=0;r<N;r++) for(int c=0;c<N;c++) t[N-1-c][r]=a[r][c]; return t; }
        char[][] inv(char[][] a){ char[][] t = new char[N][N]; for(int r=0;r<N;r++) for(int c=0;c<N;c++) t[N-1-r][N-1-c]=a[r][c]; return t; }

        void copyRowInto(int face,int row,char[] src){ for(int c=0;c<N;c++) f[face][row][c]=src[c]; }
        void copyRowFrom(int face,int row,char[] dst){ for(int c=0;c<N;c++) dst[c]=f[face][row][c]; }
        void copyColInto(int face,int col,char[] src){ for(int r=0;r<N;r++) f[face][r][col]=src[r]; }
        void copyColFrom(int face,int col,char[] dst){ for(int r=0;r<N;r++) dst[r]=f[face][r][col]; }
        char[] getCol(int face,int c){ char[] a=new char[N]; for(int i=0;i<N;i++) a[i]=f[face][i][c]; return a; }

        void perform(String ins){
            String[] p = ins.split("\\s+");
            if(p.length==2){
                char[][] tmp;
                switch(ins){
                    case "turn left":
                        tmp = f[3]; f[3] = f[4]; f[4] = f[1]; f[1] = f[5]; f[5] = tmp;
                        f[2] = rotR(f[2]); f[0] = rotL(f[0]); break;
                    case "turn right":
                        tmp = f[3]; f[3] = f[5]; f[5] = f[1]; f[1] = f[4]; f[4] = tmp;
                        f[2] = rotL(f[2]); f[0] = rotR(f[0]); break;
                    case "rotate front":
                        tmp = f[3]; f[3] = f[0]; f[0] = inv(f[1]); f[1] = inv(f[2]); f[2] = tmp;
                        f[4] = rotR(f[4]); f[5] = rotL(f[5]); break;
                    case "rotate back":
                        tmp = f[3]; f[3] = f[2]; f[2] = inv(f[1]); f[1] = inv(f[0]); f[0] = tmp;
                        f[4] = rotL(f[4]); f[5] = rotR(f[5]); break;
                    case "rotate left":
                        tmp = f[2]; f[2] = rotR(f[5]); f[5] = rotR(f[0]); f[0] = rotR(f[4]); f[4] = rotR(tmp);
                        f[3] = rotL(f[3]); f[1] = rotR(f[1]); break;
                    case "rotate right":
                        tmp = f[2]; f[2] = rotL(f[4]); f[4] = rotL(f[0]); f[0] = rotL(f[5]); f[5] = rotL(tmp);
                        f[3] = rotR(f[3]); f[1] = rotL(f[1]); break;
                }
            } else if(p.length==3){
                String face = p[0];
                int idx = Integer.parseInt(p[1]) - 1;
                String dir = p[2];
                if(dir.equals("left") || dir.equals("right")){
                    boolean L = dir.equals("left");
                    char[] tmp = new char[N];
                    if(face.equals("top")){
                        copyRowFrom(3, idx, tmp);
                        if(L){ copyRowInto(3, idx, f[5][idx]); copyRowInto(5, idx, f[1][idx]); copyRowInto(1, idx, f[4][idx]); copyRowInto(4, idx, tmp); }
                        else { copyRowInto(3, idx, f[4][idx]); copyRowInto(4, idx, f[1][idx]); copyRowInto(1, idx, f[5][idx]); copyRowInto(5, idx, tmp); }
                    } else if(face.equals("base")){
                        copyRowFrom(3, idx, tmp);
                        if(L){ copyRowInto(3, idx, f[4][idx]); copyRowInto(4, idx, f[1][idx]); copyRowInto(1, idx, f[5][idx]); copyRowInto(5, idx, tmp); }
                        else { copyRowInto(3, idx, f[5][idx]); copyRowInto(5, idx, f[1][idx]); copyRowInto(1, idx, f[4][idx]); copyRowInto(4, idx, tmp); }
                    } else if(face.equals("front")){
                        copyRowFrom(2, idx, tmp);
                        if(L){ copyRowInto(2, idx, f[5][idx]); copyRowInto(5, idx, f[0][idx]); copyRowInto(0, idx, f[4][idx]); copyRowInto(4, idx, tmp); }
                        else { copyRowInto(2, idx, f[4][idx]); copyRowInto(4, idx, f[0][idx]); copyRowInto(0, idx, f[5][idx]); copyRowInto(5, idx, tmp); }
                    } else if(face.equals("back")){
                        copyRowFrom(2, idx, tmp);
                        if(L){ copyRowInto(2, idx, f[4][idx]); copyRowInto(4, idx, f[0][idx]); copyRowInto(0, idx, f[5][idx]); copyRowInto(5, idx, tmp); }
                        else { copyRowInto(2, idx, f[5][idx]); copyRowInto(5, idx, f[0][idx]); copyRowInto(0, idx, f[4][idx]); copyRowInto(4, idx, tmp); }
                    } else if(face.equals("left")){
                        copyRowFrom(2, idx, tmp);
                        if(L){ copyRowInto(2, idx, f[3][idx]); copyRowInto(3, idx, f[0][idx]); copyRowInto(0, idx, f[1][idx]); copyRowInto(1, idx, tmp); }
                        else { copyRowInto(2, idx, f[1][idx]); copyRowInto(1, idx, f[0][idx]); copyRowInto(0, idx, f[3][idx]); copyRowInto(3, idx, tmp); }
                    } else if(face.equals("right")){
                        copyRowFrom(2, idx, tmp);
                        if(L){ copyRowInto(2, idx, f[1][idx]); copyRowInto(1, idx, f[0][idx]); copyRowInto(0, idx, f[3][idx]); copyRowInto(3, idx, tmp); }
                        else { copyRowInto(2, idx, f[3][idx]); copyRowInto(3, idx, f[0][idx]); copyRowInto(0, idx, f[1][idx]); copyRowInto(1, idx, tmp); }
                    }
                } else {
                    boolean U = dir.equals("up");
                    int c = idx;
                    char[] tmp = new char[N];
                    if(face.equals("top") || face.equals("base")){
                        if(U){ copyColFrom(3, c, tmp); copyColInto(3, c, getCol(0, c)); copyColInto(0, c, getCol(1, c)); copyColInto(1, c, getCol(2, c)); copyColInto(2, c, tmp); }
                        else { copyColFrom(3, c, tmp); copyColInto(3, c, getCol(2, c)); copyColInto(2, c, getCol(1, c)); copyColInto(1, c, getCol(0, c)); copyColInto(0, c, tmp); }
                    } else if(face.equals("front") || face.equals("back")){
                        int left = face.equals("front") ? 4 : 5;
                        int right = face.equals("front") ? 5 : 4;
                        if(U){ copyColFrom(2, c, tmp); copyColInto(2, c, getCol(left, c)); copyColInto(left, c, getCol(0, c)); copyColInto(0, c, getCol(right, c)); copyColInto(right, c, tmp); }
                        else { copyColFrom(2, c, tmp); copyColInto(2, c, getCol(right, c)); copyColInto(right, c, getCol(0, c)); copyColInto(0, c, getCol(left, c)); copyColInto(left, c, tmp); }
                    } else {
                        int front = face.equals("left") ? 3 : 1;
                        int back = face.equals("left") ? 1 : 3;
                        if(U){ copyColFrom(2, c, tmp); copyColInto(2, c, getCol(front, c)); copyColInto(front, c, getCol(0, c)); copyColInto(0, c, getCol(back, c)); copyColInto(back, c, tmp); }
                        else { copyColFrom(2, c, tmp); copyColInto(2, c, getCol(back, c)); copyColInto(back, c, getCol(0, c)); copyColInto(0, c, getCol(front, c)); copyColInto(front, c, tmp); }
                    }
                }
            }
        }
        boolean solved(){
            for(int i=0;i<6;i++){
                char ch = f[i][0][0];
                boolean ok=true;
                for(int r=0;r<N;r++){ for(int c=0;c<N;c++) if(f[i][r][c]!=ch){ ok=false; break; } if(!ok) break; }
                if(ok) return true;
            }
            return false;
        }
        boolean almost(){
            for(int i=0;i<6;i++){
                Map<Character,Integer> cnt = new HashMap<>();
                for(int r=0;r<N;r++) for(int c=0;c<N;c++) cnt.put(f[i][r][c], cnt.getOrDefault(f[i][r][c],0)+1);
                for(int v: cnt.values()) if(v == N*N - 1) return true;
            }
            return false;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String first = br.readLine();
        while(first != null && first.trim().isEmpty()) first = br.readLine();
        if(first == null) return;
        String[] sp = first.trim().split("\\s+");
        int N = Integer.parseInt(sp[0]), K = Integer.parseInt(sp[1]);
        Cube init = new Cube(N);
        init.read(br);
        List<String> ins = new ArrayList<>();
        for(int i=0;i<K;i++){
            String s = br.readLine();
            while(s!=null && s.trim().isEmpty()) s = br.readLine();
            if(s == null) break;
            ins.add(s.trim());
        }
        String extra = null; boolean faulty = false;
        for(int i=0;i<K;i++){
            Cube c = new Cube(init);
            for(int j=0;j<K;j++) if(i!=j) c.perform(ins.get(j));
            if(c.solved()){ extra = ins.get(i); break; }
        }
        if(extra == null){
            for(int i=0;i<K;i++){
                Cube c = new Cube(init);
                for(int j=0;j<K;j++) if(i!=j) c.perform(ins.get(j));
                if(c.almost()){ extra = ins.get(i); faulty = true; break; }
            }
        }
        if(extra != null){
            if(faulty) System.out.println("Faulty");
            System.out.println(extra);
        } else System.out.println("Not Possible");
    }
}