package project_3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class DNSResolver {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Hostname: ");
        String hostname = input.nextLine();

        try {
            InetAddress[] addresses = InetAddress.getAllByName(hostname);

            System.out.println("IP Addresses:");
            for (InetAddress address : addresses) {
                System.out.println(address.getHostAddress());
            }

        } catch (UnknownHostException e) {
            System.out.println("Error: Hostname not found!");
        }

        input.close();
    }
}
