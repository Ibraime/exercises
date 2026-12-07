# color-change

Java exercise from my DAM studies (2022): an **object database with db4o** and a **Swing** window.

You type a colour name in English and the window changes its background to that colour, if the colour is stored in the database.

- `DataCreation.java` stores 11 `Colors` objects in the db4o file `ColorsDatabase.db4o`. Run it once first.
- `ColorWindowMain.java` is the window. It looks the colour up with a db4o native query (`Predicate<Colors>`) and shows a message if it isn't stored.
- `DataConnection.java` opens the database once and shares it (singleton).

It is an Eclipse project without a build tool. It needs the db4o 8.0 jars (`db4o-8.0.236.16058-core-java5.jar` and `db4o-8.0.236.16058-nqopt-java5.jar`) on the classpath. They are not included here.
