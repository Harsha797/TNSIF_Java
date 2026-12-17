package org.tnsif.cg.c2tc.multipleinheritance;

interface Camera
{
	void takePhoto();
	
}

interface MusicPlayer
{
	void playMusic();
	
}

class SmartPhone implements Camera,MusicPlayer{

	@Override
	public void playMusic() {
		
		System.out.println("playing music on the smartphone");
	}

	@Override
	public void takePhoto() {
		System.out.println(" taking photo with SmartPhone");
		
	}
	
}








public class MultipleInterfaceDemo {
	
	public static void main(String[] args) {
		SmartPhone s=new SmartPhone();
		s.takePhoto();
		s.playMusic();
	}

}
