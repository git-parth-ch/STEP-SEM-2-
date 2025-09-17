public class EarthVolume{
	public static void main (String [] args){
		double pi = 3.14;
		double earthradiuskm = 6378.00;
		double earthradiusmiles = 1.60934*(earthradiuskm);
		double earthvolumekm = 4.0/3.0*pi* Math.pow(earthradiuskm, 3);
		double earthvolumemiles = 4.0/3.0*pi*Math.pow(earthradiusmiles, 3);
		System.out.print("The volume of earth in cubic kilometers is"+ earthvolumekm +"km"+"and cubic miles is"+ earthvolumemiles+"miles");
	}
}