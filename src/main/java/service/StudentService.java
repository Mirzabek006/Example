package service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import entity.Group;
import entity.Student;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static AppUtills.AppUtills.scannerInt;
import static AppUtills.AppUtills.scannerStr;

public class StudentService {
    public static void run() throws URISyntaxException, IOException, InterruptedException {
while (true) {
    System.out.println("""
            1.studentshow
            2.studentIdshow
            3.studentadd
            4.studentupdates
            5.studentdeletes
            6.back to stdudents
            """);
    switch (scannerInt.nextInt()) {
        case 1->{
            studentshow();
        }
        case 2->{
            studentIdshow();
        }
        case 3->{
            studentadd();
        }
    }
}
    }

    private static void studentadd() throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Enter group name");
        scannerStr.nextLine();
        String groupname =scannerStr.nextLine();

         System.out.println("Enter group level");
         Integer grouplevel =scannerInt.nextInt();

            System.out.println("Enter student name: ");
            String name = scannerStr.nextLine();

            System.out.println("Enter student age: ");
            int age = scannerInt.nextInt();

            System.out.println("Enter group ID: ");
            long groupId = scannerInt.nextLong();

            // Guruh obyektini yaratamiz (faqat ID kerak bo‘lishi mumkin)
            Group group = Group.builder()
                    .name(name)
                    .level(grouplevel)
                    .build();

            // Student obyektini yaratamiz
            Student student = Student.builder()
                    .name(name)
                    .age(age)
                    .group(group)
                    .build();

            // JSON formatga o‘tkazamiz
            Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .create();
            String json = gson.toJson(student);

            // So‘rovni yuboramiz
            String url = "http://localhost:8080/api/students";
            HttpClient client = HttpClient.newBuilder()
                    .version(HttpClient.Version.HTTP_2)
                    .build();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(url))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Javobni o‘qiymiz
            String responseBody = response.body();
            Student newStudent = gson.fromJson(responseBody, Student.class);

            System.out.println("✅ Student added successfully:");
            System.out.println(newStudent);


}

    private static void studentIdshow() throws IOException, InterruptedException, URISyntaxException {
        System.out.println("Enter your student ID");
        long id = scannerInt.nextLong();
        String url = "http://localhost:8080/api/students/"+id;
  HttpClient client = HttpClient.newBuilder()
          .version(HttpClient.Version.HTTP_2)
          .build();
  HttpRequest request = HttpRequest.newBuilder()
          .uri(new URI(url))
          .build();
  HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
  Gson gson = new GsonBuilder()
          .create();
  Student student = gson.fromJson(response.body(),Student.class);
  String json = gson.toJson(student);
  System.out.println(json);

    }

    private static void studentshow() throws URISyntaxException, IOException, InterruptedException {
        String url="http://localhost:8080/api/students";
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();
        HttpRequest request=HttpRequest.newBuilder()
                .uri(new URI(url))
                .GET()
                .build();
        HttpResponse<String> response= client
                .send(request, HttpResponse.BodyHandlers.ofString());
       String body=response.body();
       Gson gson=new GsonBuilder().create();
       Student[] students=gson.fromJson(body,Student[].class);
       for(Student s:students){
           System.out.println(s.toString());
       }
    }
}
