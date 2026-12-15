package Networkinfo;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

	public class Networkinfo{

	    public static void main(String[] args) {

	        try {
	            // Get local computer information
	            InetAddress localHost = InetAddress.getLocalHost();

	            System.out.println("Local Host Name: " + localHost.getHostName());
	            System.out.println("Local IP Address: " + localHost.getHostAddress());

	            // Ask user to enter a hostname
	            Scanner input = new Scanner(System.in);

	            System.out.print("\nEnter Hostname (example: google.com): ");
	            String hostname = input.nextLine();

	            // Resolve hostname to IP address
	            InetAddress address = InetAddress.getByName(hostname);

	            System.out.println("Hostname: " + hostname);
	            System.out.println("IP Address: " + address.getHostAddress());

	            input.close();

	        } catch (UnknownHostException e) {
	            System.out.println("Error: Hostname could not be resolved.");
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }
	}