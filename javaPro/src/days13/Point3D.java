package days13;

// 상속받지 않고 x,y,z 좌표를 다루는 클래스 선언
public class Point3D {

	// 필드
	private int x;
	private int y;
	private int z;

	// 생성자
	public Point3D() {
	}

	public Point3D(int v) {
		this.x = v;
		this.y = v;
		this.z = v;
	}            

	public Point3D(int x, int y, int z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	// getter, setter
	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getZ() {
		return z;
	}

	public void setZ(int z) {
		this.z = z;
	}

	// 메서드
	public void dispPoint3D() {
		System.out.printf("> x=%d, y=%d, z=%d\n", 
				this.x, this.y, this.z);
	}

	public Point3D plusPoint3D(Point3D p) {
		this.setX(this.getX()+p.getX());
		this.setY(this.getY()+p.getY());
		this.z += p.z;
		return this;
	}

}
