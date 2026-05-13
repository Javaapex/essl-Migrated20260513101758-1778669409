```java
package com.example.project.soap;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith({MockitoExtension.class, SpringExtension.class})
public class SoapClientTest {

    private SoapClient soapClient = new SoapClient();

    @Test
    public void testCallSoapValidDates() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage response = soapClient.callSoap(fromDate, toDate);

        // Assert
        assertNotNull(response);
        assertEquals("http://tempuri.org/GetTransactionsLog", response.getSOAPAction());
    }

    @Test
    public void testCallSoapNullFromDates() {
        // Act and Assert
        assertThrows(SOAPException.class, () -> soapClient.callSoap(null, "2022-01-31"));
    }

    @Test
    public void testCallSoapEmptyToDates() {
        // Act and Assert
        assertThrows(SOAPException.class, () -> soapClient.callSoap("2022-01-01", ""));
    }

    @Test
    public void testBuildRequestValidDates() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage request = soapClient.buildRequest(fromDate, toDate);

        // Assert
        assertNotNull(request);
        assertEquals("http://tempuri.org/GetTransactionsLog", request.getSOAPAction());
        assertEquals("2022-01-01 00:00:00", request.getSOAPBody().getChildElements().next().getChildElements().next().getTextContent());
        assertEquals("2022-01-31 23:59:59", request.getSOAPBody().getChildElements().next().getChildElements().next().getTextContent());
    }

    @Test
    public void testBuildRequestNullFromDates() {
        // Act and Assert
        assertThrows(SOAPException.class, () -> soapClient.buildRequest(null, "2022-01-31"));
    }

    @Test
    public void testBuildRequestEmptyToDates() {
        // Act and Assert
        assertThrows(SOAPException.class, () -> soapClient.buildRequest("2022-01-01", ""));
    }
}
```