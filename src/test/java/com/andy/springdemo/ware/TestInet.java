package com.andy.springdemo.ware;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

/**
 * @author b50011366
 * @description: TODO TestInet
 * @date 2024/10/16 17:05
 */
public class TestInet {
    public static void main(String[] args) throws IOException {

    }

    @Test
    public void udpSend() throws IOException {
        Scanner scanner = new Scanner(System.in);
        InetAddress address = InetAddress.getLocalHost();           //地址
        DatagramSocket socket = new DatagramSocket(10086);     //发送端口
        while (true) {
            System.out.println("请输入内容");
            String str = scanner.nextLine();
            byte[] bytes = str.getBytes();
            DatagramPacket packet = new DatagramPacket(bytes, bytes.length, address, 9988);  //发送包
            socket.send(packet);
            if ("0".equals(str)) break;
        }
        socket.close();
    }

    @Test
    public void udpReceive() throws IOException {
        DatagramSocket socket = new DatagramSocket(9988);
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);
        System.out.println("开始聊天");
        while (true) {
            socket.receive(packet);//阻塞接收
            String result = new String(packet.getData(), 0, packet.getLength());
            System.out.println(packet.getSocketAddress() + ":" + result);
            if ("0".equals(result)) break;
        }
        socket.close();
    }

    @Test
    public void tcpSend() throws IOException {
        Socket socket = new Socket("127.0.0.1", 9989);
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("hello world,你好".getBytes());
        outputStream.close();
        socket.close();
    }

    @Test
    public void tcpReceive() throws IOException {
        ServerSocket serverSocket = new ServerSocket(9989);
        Socket socket = serverSocket.accept();
        InputStream inputStream = socket.getInputStream();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        int i;
        while ((i = inputStreamReader.read()) != -1) {
            System.out.print((char) i);
        }
        inputStream.close();
        serverSocket.accept();
        socket.close();
    }
}
