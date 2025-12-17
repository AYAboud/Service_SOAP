package ma.projet.acme.cxf.client;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.model.Person;
import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;

public class Client {
    public static void main(String[] args) {
        String serviceUrl = "http://localhost:8080/services/hello";
        JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
        factory.setServiceClass(HelloService.class);
        factory.setAddress(serviceUrl);

        HelloService client = (HelloService) factory.create();

        // Appel sayHello
        String greeting = client.sayHello("Aya");
        System.out.println("sayHello: " + greeting);

        // Appel findPersonById
        Person person = client.findPersonById("123");
        System.out.println("findPersonById: id=" + person.getId()
                + ", name=" + person.getName()
                + ", age=" + person.getAge());
    }
}
