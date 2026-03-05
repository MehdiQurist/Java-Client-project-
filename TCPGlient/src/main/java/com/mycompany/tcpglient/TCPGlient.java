package com.mycompany.tcpglient;

import com.mycompany.fileutility.FileUtility;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

public class TCPGlient {

    public static void main(String[] args) throws IOException {
        System.out.println("Hello World!");

        Socket socket = new Socket("localhost", 6789);
        OutputStream outPutStream = socket.getOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(outPutStream);

        byte[] file = FileUtility.readFromFileByByte("D:\\Admin");
        dataOutputStream.writeInt(file.length);
        dataOutputStream.write(file);
        socket.close();
        
        System.out.println("please add your information  ");

    }
}
