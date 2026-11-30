/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Client;
import java.io.*;
import java.net.*;
/**
 *
 * @author user
 */
public class Client {

	/** One shared reader for System.in. A new reader per question loses buffered input. */
	static final BufferedReader INPUT = new BufferedReader(new InputStreamReader(System.in));
    
static boolean setSendData;
	static boolean hasToken;

	public static void main(String arg[]) throws Exception {
		InetAddress inetAddress;
		String str = "";
		TokenClient12 tkcl, tkser;

		while (true) {
			inetAddress = InetAddress.getLocalHost();
			tkcl = new TokenClient12(inetAddress);
			tkser = new TokenClient12(inetAddress);
			tkcl.setSendPort(9004);
			tkcl.setRecPort(8002);
			inetAddress = InetAddress.getLocalHost();
			tkser.setSendPort(9000);

			if (tkcl.hasToken == true) {

				System.out.println("Do you want to enter the Data? YES/NO");
				str = INPUT.readLine();
				if (str == null) {
					System.out.println("Input closed, stopping.");
					return;
				}
				if (str.equalsIgnoreCase("yes")) {
					System.out.println("ready to send");
					tkser.setSendData = true;
					tkser.sendData();
					tkser.setSendData = false;
				} else if (str.equalsIgnoreCase("no")) {
					System.out.println("i m in else");
					tkcl.sendData();
					tkcl.recData();
					System.out.println("i m leaving else");
				}
			} else {
				System.out.println("ENTERING RECEIVING MODE...");
				tkcl.recData();
			}
		}
	}

}
