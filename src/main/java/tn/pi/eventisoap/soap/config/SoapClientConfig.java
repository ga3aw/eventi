
package tn.pi.eventi.soap.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;

@Configuration
public class SoapClientConfig {

    @Bean
    public Jaxb2Marshaller paymentMarshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();

        marshaller.setContextPath(
                "tn.pi.eventisoap.soap.contract"
        );

        return marshaller;
    }

    @Bean
    public WebServiceTemplate paymentWebServiceTemplate(
            Jaxb2Marshaller paymentMarshaller) {

        WebServiceTemplate template = new WebServiceTemplate();
        template.setMarshaller(paymentMarshaller);
        template.setUnmarshaller(paymentMarshaller);

        return template;
    }
}
