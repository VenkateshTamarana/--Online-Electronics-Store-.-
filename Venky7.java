package com.pack4;
import java.util.Scanner;
public class Venky7 
{
	static Scanner sc=new Scanner(System.in);
	int c2=0;
	public int meth1()
	{
		System.out.println("╔════════════════════════════════════════════════════════════════════════════╗\r\n"
				         + "║                                                                            ║\r\n"
				         + "║              ★  WELCOME TO VENKATESH ELECTRONICS STORE  ★                  ║\r\n"
				         + "║                                                                            ║\r\n"
				         + "╚════════════════════════════════════════════════════════════════════════════╝\r\n"
				          + "                 <<< YOUR ONE-STOP TECH DESTINATION >>>\r\n"
				+ "");
		System.out.println("                                             ");
		System.out.println("                                             ");
		System.out.println("   <== ARE U LOOKING TO BUY ANY ELECTRONICS ==>    ");
		System.out.println("1:" + " yes");
		System.out.println("2:" +" NO");
		int b=sc.nextInt();
		switch(b)
		{
		case 1:
		System.out.println("  \n please select the option to go further Details :   ");
		System.out.println("                                             ");
		break;
		case 2:
			System.out.println("********************************");
			System.out.println("    Thank you for Visiting    ");
			System.out.println("********************************");
			return 0;
		}
		System.out.println("   ");
		System.out.println("1:" + " MENU");
		int x=sc.nextInt();
		return this.meth2();
	}
	int meth2()
	{
		
		System.out.println(" \n        ****THE LIST OF MENU DETAILS****       ");
		System.out.println("\n ==>To View products by Category==>");
	    System.out.println("  press :"+ "1");
		int y=sc.nextInt();
		System.out.println("                                             ");
		System.out.println("                                             ");
		System.out.println("         **** THE LIST OF ELECTRONICS ****        ");
		System.out.println("1 :" + " REFRIGERATORS");
		System.out.println("2 :" + " TELEVISIONS");
		System.out.println("3 :" + " MOBILES");
		System.out.println("4 :" + " WASHING MACHINES");
		System.out.println("5 :" + " LAPTOPS");
		System.out.println("                                             ");
		System.out.println("                                             ");
		System.out.println("\nPlease Select The Option to view your Category");
		int c1=sc.nextInt();
		System.out.println("                                             ");
		System.out.println("you want to continue");
		System.out.println("1 :" + "yes");
		System.out.println("2 :" + "Exit to MENU");
		 int c2=sc.nextInt();
		 //return this.meth2();
		switch(c2)
		{
		case 1:
		System.out.println("   THE SELECTED OPTION:  "+ c1 );
		System.out.println("                                             ");
		System.out.println("                                             ");
		System.out.println("       ******THE LIST OF BRANDS OF TELEVISIONS*****      ");
		System.out.println("1: " + " SONY");
		System.out.println("2: " + " LG");
		System.out.println("3: " + " SAMSUNG");
		System.out.println("4: " + " TOSHIBA");
		System.out.println("                                             ");
		System.out.println("                                             ");
		break;
		case 2:
			return this.meth2();
		}
		return this.meth3();
			}
	
	
	
	public int meth3() {
		//System.out.println("Please Select The Brand You Want");
		c2=sc.nextInt();
		System.out.println("                                             ");
		System.out.println("                                             ");
		System.out.println("         ****The Models Of   Selected Brand*****       ");
		System.out.println("1: " + " Sony Bravia 3 (4K Smart LED, Google TV)");
		System.out.println("2: " + " Sony Bravia 2 II (4K Smart LED, Google TV)");
		System.out.println("3: " + " SonyBravia9 MiniLED 4K GoogleTV");
		System.out.println("4: " + " SonyBravia2II(2025) (50″) LED 4K GoogleTV");
		System.out.println("5: " + " Sony Bravia KLV-32R202G");
		System.out.println("                  ");
		System.out.println("                  ");
		
		
	
	return this.meth4();
	}
	
	
	public int meth4()
	{
		System.out.println("Select The Model You Want");
		int c7=sc.nextInt();
		System.out.println("                 ");
		System.out.println("                 ");
		System.out.println("The Features Of The Model");
		System.out.println("                 ");
		System.out.println("                 ");
		switch(c7)
		{
		case 1:
			System.out.println("Feature	          Details\r\n "+
					 "-------           -------         "
					+ "\nSizes-->	    43, 50, 55, 65, 75, 85\r\n"
					+ "\nPicture-->	    4K HDR (HDR10/HLG/DV), XR X-Pro, XR Triluminos Pro, Motionflow XR\r\n"
					+ "\nGaming-->	    HDMI 2.1, ALLM, Auto HDR Tone Mapping; 4K@60Hz, no VRR\r\n"
					+ "\nAudio-->	    20W X-Balanced speakers, Dolby Atmos, Acoustic Multi-Audio\r\n"
					+ "\nSmart OS-->	  Google TV, 400k+ content, Chromecast, AirPlay 2, Google Assistant\r\n"
					+ "\nConnectivity-->  4× HDMI 2.1, 2× USB, Wi‑Fi, Bluetooth, Ethernet, eARC, RF\r\n"
					+ "Design----->	      Slim bezel, wedge stand, VESA mountable");
			System.out.println("\n\n\nThe Price Of Product: " + " ₹78,800");
			System.out.println("\n\n What is your choice from above prices");
			System.out.println("\n\nPress:1==> " + "If u want to continue to next process ");
			System.out.println("\n\nPress:2 ==>" + " To Go Back To Models");
			  c7=sc.nextInt();
			  switch(c7)
				{
				   case 1:
					   System.out.println("Are u willing to buy any other products");
					System.out.println("press 1:"+ "yes");
					System.out.println("press 2:"+ " No");
					int c=sc.nextInt();
					if(c==1)
					{
						return this.meth2();
					}
				   case 2:
					   System.out.println("\n\nproceed to the payment method");
					   System.out.println("\n\nWhich payment method are u intersted Sir");
					   System.out.println("\nDebitCard");
					   System.out.println("\nCreditCard");
					   System.out.println("\nUPI");
					   System.out.println("\n We can provide EMI option Sir");
				}
			  break;
		case 2:
			System.out.println("Feature               	Details\r\n"
					+"-------              --------- "
					+ "\n\nsize--->    	         43″, 50″, 55″, 65″, 75″\r\n"
					+ "\n\nDisplay--->           (Direct Backlight)\r\n"
					+ "\n\nResolution--->  	 4K Ultra HD (3840 × 2160)\r\n"
					+ "\n\nGaming--->                  HDR 	HDR10, HLG\r\n"
					+ "\n\nPicture Processor--->	 Sony X1 4K Processor\r\n"
					+ "\n\nPicture Enhancement--->	 4K X-Reality PRO (upscaling), Live Color Technology");
			System.out.println("\n\n\n📺SIZE    🔢MODELCODE      💰PRICE"
					+"1: " + "\n\n″55″	K‑55S25M2	₹75,990– ₹76,000\r\n"
					+"2: " + "\n\n″65″	K‑65S25M2	₹97,990– ₹98,000\r\n"
					+"3: "+  "\n\n″75″	K‑75S25M2	₹1,45,990– ₹1,46,000");
			System.out.println("         ");
			System.out.println("\n\n What is your choice from above prices");
			System.out.println("\nPress:A==> " + "If u want to continue to next process ");
			System.out.println("\n\nPress:B ==>" + " To Go Back To Models");
			 c7=sc.nextInt();
			 switch(c7)
				{
				   case 1:
					   System.out.println("Are u willing to buy any other products");
					System.out.println("press 1:"+ "yes");
					System.out.println("press 2:"+ " No");
					int c=sc.nextInt();
					if(c==1)
					{
						return this.meth2();
					}
				   case 2:
					   System.out.println("\n\nproceed to the payment method");
					   System.out.println("\n\nWhich payment method are u intersted Sir");
					   System.out.println("\nDebitCard");
					   System.out.println("\nCreditCard");
					   System.out.println("\nUPI");
					   System.out.println("\n We can provide EMI option Sir");
				}
			break;
		case 3:
			System.out.println("Feature	                Details\r\n"
					+ "--------              ----------           "
					+ "Display--->	           Mini-LED QLED, XR Backlight Master Drive, XR Triluminos Pro\r\n"
					+ "Brightness--->          Ultra‑bright HDR, deep blacks, minimal blooming\r\n"
					+ "Image Processing---->   Cognitive XR, top-tier upscaling\r\n"
					+ "Sound & Smart TV---->   Voice Zoom 3, Dolby Atmos compatible, Google TV\r\n"
					+ "Gaming---->	           ALLM, VRR, PS5 optimizations, slightly slower response");
			System.out.println("\n\n\n📺Size  	🔢ModelCode	💰LaunchPrice(INR)	💸DiscountedPrice(INR)\r\n"
					+"1: " + "65″	       K‑65XR90	        ₹4,17,990	₹3,89,990 – ₹4,17,990\r\n"
					+"2: " + "75″	       K‑75XR90	        ₹4,49,990	₹4,09,990 – ₹4,49,990\r\n"
					+"3: " + "85″	       K‑85XR90	        ₹5,99,990	₹5,50,000 – ₹5,99,990");
			System.out.println("         ");
			System.out.println("\n\n What is your choice from above prices");
			System.out.println("\nPress:1==> " + "If u want to continue to next process ");
			System.out.println("\n\nPress:2 ==>" + " To Go Back To Models");
			c7=sc.nextInt();
			switch(c7)
			{
			   case 1:
				   System.out.println("Are u willing to buy any other products");
				System.out.println("press 1:"+ "yes");
				System.out.println("press 2:"+ " No");
				int c=sc.nextInt();
				if(c==1)
				{
					return this.meth2();
				}
			   case 3:
				   System.out.println("\n\nproceed to the payment method");
				   System.out.println("\n\nWhich payment method are u intersted Sir");
				   System.out.println("\nDebitCard");
				   System.out.println("\nCreditCard");
				   System.out.println("\nUPI");
				   System.out.println("\n We can provide EMI option Sir");
			}
			break;
		case 4:
			System.out.println("Feature	                Details\r\n"
					+ "Display	50″ 4K UHD LED with 4K X-Reality PRO\r\n"
					+ "Processor	4K Processor X1\r\n"
					+ "HDR	HDR10, HLG\r\n"
					+ "Motion	Motionflow XR 200–240\r\n"
					+ "Sound	20 W Open Baffle, Dolby Audio/Atmos, DTS:X\r\n"
					+ "Smart OS	Google TV (Android 12) with Assistant & AirPlay 2\r\n"
					+ "Connectivity	4× HDMI 2.1, USB×2, Wi‑Fi 6E, BT 5.3");
			System.out.println("\n\n📺Size	🔢ModelCode	      💰Approx. Price\r\n"
					+ "\n\n50″	K‑50S25M2	₹59,990 – ₹63,640\r\n"
					+ "\n55″	K‑55S25M2	₹65,000 – ₹75,990");
			System.out.println("         ");
			System.out.println(" What is your choice from above prices");
			System.out.println("\nPress:A==> " + "If u want to continue to next process ");
			System.out.println("\n\nPress:B ==>" + " To Go Back To Models");
			c7=sc.nextInt();
			switch(c7)
			{
			   case 1:
				   System.out.println("Are u willing to buy any other products");
				System.out.println("press 1:"+ "yes");
				System.out.println("press 2:"+ " No");
				int c=sc.nextInt();
				if(c==1)
				{
					return this.meth2();
				}
			   case 2:
				   System.out.println("\n\nproceed to the payment method");
				   System.out.println("\n\nWhich payment method are u intersted Sir");
				   System.out.println("\nDebitCard");
				   System.out.println("\nCreditCard");
				   System.out.println("\nUPI");
				   System.out.println("\n We can provide EMI option Sir");
			}
			break;
		case 5:
			System.out.println("Feature	               Details\r\n"
					+ "Display	32″ HD Ready LED, 1366×768, Frame Dimming\r\n"
					+ "Audio	20 W dual speakers, Dolby Digital\r\n"
					+ "Ports	2× HDMI, 1× USB 2.0, audio & composite inputs\r\n"
					+ "Extras	FM radio, photo frame, multilingual UI\r\n"
					+ "Protection	X-Protection PRO (dust, humidity protection)");
			System.out.println("\n\n           📺 ProductDetails\r\n"
					+"\n\n📺Size	              🔢ModelCode	      💰Approx. Price\r\n"
					+ "\n\n32 inche             KLV‑32R202G        ₹19,894        ");
			System.out.println("         ");
			System.out.println("\nPress:1==> " + " What is your choice from above prices");
			System.out.println("\nPress:A==> " + "If u want to continue to next process ");
			System.out.println("\n\nPress:B ==>" + " To Go Back To Models");
			c7=sc.nextInt();
			
			switch(c7)
			{
			   case 1:
				   System.out.println("Are u willing to buy any other products");
				System.out.println("press 1:"+ "yes");
				System.out.println("press 2:"+ " No");
				int c=sc.nextInt();
				if(c==1)
				{
					return this.meth2();
				}
			   case 2:
	
				   System.out.println("\n\nproceed to the payment method");
				   System.out.println("\n\nWhich payment method are u intersted Sir");
				   System.out.println("\nDebitCard");
				   System.out.println("\nCreditCard");
				   System.out.println("\nUPI");
				   System.out.println("\n We can provide EMI option Sir");
			}
			break;
			}
		return this.meth3();
		}
		
		
	
		
		
	
public static void main(String[] args) {
	new Venky7().meth1();
	//new Venky7().meth2();
	//new Venky7().meth3();
	
}
}

