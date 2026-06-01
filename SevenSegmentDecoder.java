import java.util.Scanner;

public class SevenSegmentDecoder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 3비트 입력 7-세그먼트 디코더 (Active-Low) ===");
        System.out.println("w, x, y 값을 공백으로 구분하여 입력하세요 (예: 0 1 1): ");
        
        if (scanner.hasNextInt()) {
            int w = scanner.nextInt();
            int x = scanner.nextInt();
            int y = scanner.nextInt();

            // 1. 입력값 예외 처리 (0 또는 1만 허용)
            if ((w < 0 || w > 1) || (x < 0 || x > 1) || (y < 0 || y > 1)) {
                System.out.println("오류: 입력값은 0 또는 1이어야 합니다.");
                return;
            }

            // 2. 카르노 맵으로 도출한 논리식 연산 (자바 논리 연산자 활용)
            // Active-Low이므로 결과가 0일 때 세그먼트가 켜집니다.
            int a = (((w == 0) && (x == 1) && (y == 0)) || ((w == 1) && (x == 0) && (y == 1))) ? 1 : 0;
            int b = (((x == 1) && (y == 1)) || ((w == 1) && (y == 1))) ? 1 : 0;
            int c = ((x == 1) && (y == 1)) ? 1 : 0;
            int d = w;
            int e = ((w == 0) && (x == 0) && (y == 1)) ? 1 : 0;
            int f = ((w == 0) && (x == 0) && (y == 1)) ? 1 : 0;
            int g = (w == 0) ? 1 : 0;

            // 돈케어(Don't Care) 처리: 110(6), 111(7) 입력 시 출력 제한
            if (w == 1 && x == 1) {
                System.out.println("\n[입력 " + w + x + y + "]: 미지정된 입력 조합(Don't Care)입니다.");
                return;
            }

            // 3. 콘솔 결과 출력
            System.out.println("\n[디코더 출력 신호 (Active-Low)]");
            System.out.printf("a:%d, b:%d, c:%d, d:%d, e:%d, f:%d, g:%d\n\n", a, b, c, d, e, f, g);

            System.out.println("[7-세그먼트 시각화 결과]");
            printSegment(a, b, c, d, e, f, g);
        }
        scanner.close();
    }

    // helper methods removed; use direct comparisons (w==0 / w==1) in expressions

    // 7-세그먼트 모양으로 콘솔에 그리는 메서드
    // Active-Low 조건에 따라 '0'일 때 불이 켜집니다 (화면에 기호 출력).
    private static void printSegment(int a, int b, int c, int d, int e, int f, int g) {
        String top    = (a == 0) ? " --- " : "     ";
        String middle = (g == 0) ? " --- " : "     ";
        String bottom = (d == 0) ? " --- " : "     ";

        String topLeft  = (f == 0) ? "|" : " ";
        String topRight = (b == 0) ? "|" : " ";
        String botLeft  = (e == 0) ? "|" : " ";
        String botRight = (c == 0) ? "|" : " ";

        // 7-세그먼트 외형 조립 출력
        System.out.println(top);
        System.out.println(topLeft + "   " + topRight);
        System.out.println(middle);
        System.out.println(botLeft + "   " + botRight);
        System.out.println(bottom);
    }
}