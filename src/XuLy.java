import java.util.Scanner;

public class XuLy {

	public static void main(String[] args) {
		// B1: Khai báo hằng số xác định tỷ giá
		// B2: Thông báo tiêu đề chương trình
		// B3: Thông báo nhập usd
		// B4: Tính số tiền USD sang VND 
		//     Công thức: usd * hằng số
		// B5: In kết quả
		
		final float tyGiaChuyenDoi = 23.500f;
		Scanner scan = new Scanner(System.in);
		System.out.println("Đổi tiền USD => VNĐ");
		System.out.print("Vui lòng nhập số USD cần đổi: ");
		float usd = Float.parseFloat(scan.nextLine());
		float soTienSauKhiChuyenDoi = usd * tyGiaChuyenDoi;
		System.out.println("Số VNĐ sau khi chuyển đổi là: " + soTienSauKhiChuyenDoi + " VNĐ");
	}
}
