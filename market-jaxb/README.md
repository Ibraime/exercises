# market-jaxb

Java exercise from my DAM studies (2022): **XML binding with JAXB** and a **Swing** table.

`Table.java` builds a `Market` with a list of `Product`s, writes it to `market-jaxb.xml` with a JAXB `Marshaller`, reads the file back with an `Unmarshaller` and shows the products in a sortable `JTable`. The annotations (`@XmlRootElement`, `@XmlElementWrapper`, `@XmlType(propOrder = ...)`) control the shape of the XML. It started from the vogella JAXB tutorial, hence the `com.vogella` package.

`market-jaxb.xml` is the file the program writes. `App.java` and `AppTest.java` are the empty ones from the Maven archetype.

Run it with Maven and Java 8 or newer: `mvn compile exec:java -Dexec.mainClass=com.vogella.Market.Table`.
