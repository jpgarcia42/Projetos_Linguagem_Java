package rlc;
	

public class Inserção {
	public float ZiM;
	public void setZIM (String zimf) {
		Float M = Float.valueOf(zimf).floatValue();
		this.ZiM = M;
	}
	public float getZIM() {
		return this.ZiM;
	}
	public float ZrE;
	public void setZRE (String zref) {
		Float N = Float.valueOf(zref).floatValue();
		this.ZrE = N;
	}
	public float getZRE() {
		return this.ZrE;
	}
	
	public float Soma (float ZrE, float ZiM) {
		return (ZrE + ZiM);
	}
}
