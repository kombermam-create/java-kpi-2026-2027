import com.google.gson.Gson;

public  class Main {

    public static void main(String[] args) {


        Person person = new Person("Ivanenko", "Ivan", 20);


        Gson gson = new Gson();


        String json = gson.toJson(person);

        System.out.println("JSON:");
        System.out.println(json);


        Person restoredPerson = gson.fromJson(json, Person.class);

        boolean result = person.equals(restoredPerson);

        System.out.println("Objects are equal: " + result);
    }
}