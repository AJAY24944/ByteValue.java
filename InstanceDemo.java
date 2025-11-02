public class InstanceDemo {
    byte i1;
	public byte getByteValue() {
		return i1;
	}

	public static void main(String[] args) {
		InstanceDemo obj = new InstanceDemo();
		obj.i1 = 10;
        System.out.println(obj.i1);

	}
}
