module lab1 {
	requires java.desktop;
	requires jakarta.xml.bind;
	requires jakarta.xml.ws;
	requires jakarta.jws;
	
	opens logica.datatypes to com.sun.xml.bind;
	exports logica.enums to com.sun.xml.bind;
}
