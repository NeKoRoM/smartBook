package org.apache.commons.lang3;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class SerializationUtils {

    /* JADX INFO: loaded from: classes9.dex */
    static class ClassLoaderAwareObjectInputStream extends ObjectInputStream {

        /* JADX INFO: renamed from: c */
        private static final Map f185380c;

        /* JADX INFO: renamed from: b */
        private final ClassLoader f185381b;

        static {
            HashMap map = new HashMap();
            f185380c = map;
            map.put("byte", Byte.TYPE);
            map.put("short", Short.TYPE);
            map.put("int", Integer.TYPE);
            map.put("long", Long.TYPE);
            map.put("float", Float.TYPE);
            map.put("double", Double.TYPE);
            map.put("boolean", Boolean.TYPE);
            map.put("char", Character.TYPE);
            map.put("void", Void.TYPE);
        }

        @Override // java.io.ObjectInputStream
        protected Class resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException {
            String name = objectStreamClass.getName();
            try {
                try {
                    return Class.forName(name, false, this.f185381b);
                } catch (ClassNotFoundException e3) {
                    Class cls = (Class) f185380c.get(name);
                    if (cls != null) {
                        return cls;
                    }
                    throw e3;
                }
            } catch (ClassNotFoundException unused) {
                return Class.forName(name, false, Thread.currentThread().getContextClassLoader());
            }
        }
    }
}
