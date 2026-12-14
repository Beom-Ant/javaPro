package days13;

import days12.Point;

public class Point3DSub extends Point {

	// 필드 x, y
	private int z;

	// 생성자
	public Point3DSub() {
	}

	public Point3DSub(int v) {
		super(v);
		this.z = v;
	}            

	public Point3DSub(int x, int y, int z) {
		super(x,y);
		this.z = z;
	}

	// getter, setter
	public int getZ() {
		return z;
	}

	public void setZ(int z) {
		this.z = z;
	}

	// 메서드
	public void dispPoint3D() {
		super.dispPoint();
		System.out.printf("z=%d\n", this.z);
//		System.out.printf("> x=%d, y=%d, z=%d\n", 
//				this.getX(), this.getY(), this.z);
	}

	public Point3DSub plusPoint3D(Point3DSub p) {
		this.setX(this.getX()+p.getX());
		this.setY(this.getY()+p.getY());
		this.z += p.z;
		return this;
	}


}
