
package com.mycompany.tcpserver;

import com.mycompany.fileutility.FileUtility;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {

    public static void main(String[] args) throws IOException {
       
    ServerSocket serverSocket =   new ServerSocket(6789);
    
    while(true){
        System.out.println("Musteri Terefinden gonderilecek  Melumai gozleyir ...");
        Socket connection = serverSocket.accept(); 
        InputStream is = connection.getInputStream();
        DataInputStream dis = new DataInputStream (is);
        String result = ReadReguest(dis);
        System.out.println("result");
        
        
        OutputStream out = connection.getOutputStream();
        DataOutputStream dout = new DataOutputStream(out);
        WriteResponse(dout,"Server is working ");
        connection.close();
        
        
        InputStreamReader isr  = new InputStreamReader(is);
        BufferedReader  reader = new BufferedReader  (isr);   
        String msg = " ";
        String s = null;
       
        int FileLength = dis.readInt();
        byte[] fileFromClient = new byte [FileLength];
        dis.readFully(fileFromClient);
        FileUtility.readFromFileByByte("D:\\Admin");
        
       // readFromFileByByte
        
    }
      
    }   
    
    public static String  readAsByte ( ) throws IOException{
      
    ServerSocket serverSocket =   new ServerSocket(6789);
    
    while (true){
      System.out.println("Musteri Terefinden gonderilecek  Melumai gozleyir ...");
      Socket connection = serverSocket.accept();   
      InputStream is = connection.getInputStream();
      DataInputStream dis = new DataInputStream (is);
      
      
        int FileLength = dis.readInt();
        byte[] fileFromClient = new byte [FileLength];
        dis.readFully(fileFromClient);
        FileUtility.readFromFileByByte("D:\\Admin");
            }
    
    }

    
    
    
    
    public static String ReadReguest(InputStream  ins ) throws IOException {
      InputStreamReader  isr = new InputStreamReader(ins);
      BufferedReader reader = new BufferedReader(isr);
      String msg = " ";
      while(true){
      String s = reader.readLine();
      if( s == null  || s.trim().length() == 0  ){
      break;
      }else{
      msg= msg+s+"D:\\Admin";
      }
      }
      return msg; 
        
    }

    private static void WriteResponse(OutputStream out,String str) {
      
        
        } 
        
        }
        
        
