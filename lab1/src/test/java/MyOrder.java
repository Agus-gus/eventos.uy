package test;

import java.util.Comparator;
import java.util.List;

import org.junit.jupiter.api.ClassDescriptor;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.ClassOrdererContext;

public class MyOrder implements ClassOrderer {
	@Override
	public void orderClasses(ClassOrdererContext context) {
        List<? extends ClassDescriptor> classDescriptors = context.getClassDescriptors();
        
        classDescriptors.sort(Comparator.comparing(desc -> {
            String className = desc.getTestClass().getSimpleName();
            
            if (className.equals("cargarDatosTest")) {
                return 0;
            } else if (className.equals("EdicionDeEventoTest")) {
                return 1;
            } else if (className.equals("UsuarioSpec")) {
                return 2;
            } else {
                return 3;
            }
        }));
	}
}