package logServer;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import shareLog.LogInterface;

import java.io.*;

public class LogServer implements LogInterface {
    private static final String LOG_FILE = "log.txt";

    public LogServer() {}

    @Override
    public void log(String jsonLog) throws RemoteException {
        System.out.println("Log received: " + jsonLog);
        writeToFile(jsonLog);
    }

    private void writeToFile(String logEntry) {
        try (FileWriter writer = new FileWriter(LOG_FILE, true);
             BufferedWriter buffer = new BufferedWriter(writer);
             PrintWriter out = new PrintWriter(buffer)) {

            String timestamp = new java.util.Date().toString();
            out.println("[" + timestamp + "] " + logEntry);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    

    public static void main(String[] args) {
        try {
            LogServer server = new LogServer();
            LogInterface stub = (LogInterface) UnicastRemoteObject.exportObject(server, 0);

            Registry registry = LocateRegistry.createRegistry(3244);
            registry.bind("LogService", stub);

            System.out.println("LogServer is running on port 3244...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
