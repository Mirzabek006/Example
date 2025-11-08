package service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import entity.Group;

import javax.swing.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static AppUtills.AppUtills.scannerInt;
import static AppUtills.AppUtills.scannerStr;

public class GroupService {
    public static void run() throws URISyntaxException, IOException, InterruptedException {;
        w:while (true) {
            System.out.println("""
                    1.groupIDshow
                    2.groupshow
                    3.groupIDdelete
                    4.groupadd
                    5.gruopupdate
                    6.BACK TO
                    """);
            switch (scannerInt.nextInt()) {
                case 1->{
                   groupIDshow();
                }
                case 2->{
                    groupshow();
                }
                case 3->{
                    groupIdDelete();
                }
                case 4->{
                    groupadd();
                }
                case 5->{
                    groupupdate();
                }
            }
        }
    }

    private static void groupupdate() throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Enter group ID");
        long groupID = scannerInt.nextLong();

        System.out.println("Enter group name");
        String name =scannerStr.nextLine();

        System.out.println("Enter group level");
        int level = scannerInt.nextInt();

        Group group = Group.builder()
                .id(groupID).
                name(name).
                level(level)
                .build();
        String url="http://localhost:8080/api/groups/"+groupID;
        Gson gson = new GsonBuilder().create();
        String json = gson.toJson(group);
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();
        HttpRequest request=HttpRequest.newBuilder()
                .uri(new URI(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());
        String body=response.body();
        Group group1=gson.fromJson(body,Group.class);
        System.out.println(group1);



    }

    private static void groupadd() throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Enter group name");
        String groupName = scannerStr.nextLine();

        System.out.println("Enter group Level");
        Integer level = scannerInt.nextInt();
        Group group = Group.builder()
                .name(groupName)
                .level(level)
                .build();
        Gson gson = new GsonBuilder()
                .create();
        String json = gson.toJson(group);

       String url = "http://localhost:8080/api/groups";
       HttpClient client = HttpClient.newBuilder()
               .version(HttpClient.Version.HTTP_2)
               .build();
       HttpRequest request =HttpRequest.newBuilder()
               .uri(new URI (url))
               .header("Content-Type", "application/json")
               .POST(HttpRequest.BodyPublishers.ofString(json))
               .build();
       HttpResponse<String> response = client
               .send(request,HttpResponse.BodyHandlers.ofString());
         String responseBody = response.body();
         Group newGroup = gson.fromJson(responseBody, Group.class);
        System.out.println(newGroup);
    }

    private static void groupIdDelete() throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Enter group ID");
        long groupID = scannerInt.nextLong();
        String url = "http://localhost:8080/api/groups/" + groupID;
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .DELETE()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        int statusCode = response.statusCode();
        if (statusCode == 500) {
            System.out.println("Group delete failed");
        }else {
            System.out.println("Group delete no success");
        }
    }

    private static void groupshow() throws URISyntaxException, IOException, InterruptedException {
        String url= "http://localhost:8080/api/groups";
     HttpClient client = HttpClient.newBuilder()
             .version(HttpClient.Version.HTTP_2)
             .build();
     HttpRequest request =HttpRequest.newBuilder()
             .uri(new URI(url))
             .build();
     HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());
     String body = response.body();
        Gson gson = new GsonBuilder()
                .create();

    Group[] groups = gson.fromJson(body, Group[].class);
    for(Group group:groups){
        System.out.println(group);
    }
    }

    private static void groupIDshow() throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Enter group ID");
        int groupID = scannerInt.nextInt();
        String url= "http://localhost:8080/api/groups/"+groupID;
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();
        HttpRequest request =HttpRequest.newBuilder()
                .uri(new URI(url))
                .build();
        HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());
        String body = response.body();
        Gson gson = new GsonBuilder()
                .create();
        Group groups = gson.fromJson(body, Group.class);
        String json = gson.toJson(groups);
        System.out.println(json);


    }
}
