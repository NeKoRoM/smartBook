package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.deser.Deserializers;
import com.fasterxml.jackson.databind.ser.Serializers;
import com.fasterxml.jackson.databind.ser.std.DateSerializer;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class OptionalHandlerFactory implements Serializable {

    /* JADX INFO: renamed from: d */
    private static final Class f70795d;

    /* JADX INFO: renamed from: f */
    private static final Class f70796f;

    /* JADX INFO: renamed from: g */
    private static final Java7Handlers f70797g;

    /* JADX INFO: renamed from: h */
    public static final OptionalHandlerFactory f70798h;

    /* JADX INFO: renamed from: b */
    private final Map f70799b;

    /* JADX INFO: renamed from: c */
    private final Map f70800c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:13:0x0007
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            r0 = 0
            java.lang.Class<org.w3c.dom.Node> r1 = org.w3c.dom.Node.class
            java.lang.Class<org.w3c.dom.Document> r2 = org.w3c.dom.Document.class
            goto L8
        L6:
            r1 = r0
        L7:
            r2 = r0
        L8:
            com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.f70795d = r1
            com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.f70796f = r2
            com.fasterxml.jackson.databind.ext.Java7Handlers r0 = com.fasterxml.jackson.databind.ext.Java7Handlers.m64385c()     // Catch: java.lang.Throwable -> L10
        L10:
            com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.f70797g = r0
            com.fasterxml.jackson.databind.ext.OptionalHandlerFactory r0 = new com.fasterxml.jackson.databind.ext.OptionalHandlerFactory
            r0.<init>()
            com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.f70798h = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.<clinit>():void");
    }

    protected OptionalHandlerFactory() {
        HashMap map = new HashMap();
        this.f70799b = map;
        map.put("java.sql.Date", "com.fasterxml.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer");
        map.put("java.sql.Timestamp", "com.fasterxml.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer");
        HashMap map2 = new HashMap();
        this.f70800c = map2;
        map2.put("java.sql.Timestamp", DateSerializer.f71319h);
        map2.put("java.sql.Date", "com.fasterxml.jackson.databind.ser.std.SqlDateSerializer");
        map2.put("java.sql.Time", "com.fasterxml.jackson.databind.ser.std.SqlTimeSerializer");
        map2.put("java.sql.Blob", "com.fasterxml.jackson.databind.ext.SqlBlobSerializer");
        map2.put("javax.sql.rowset.serial.SerialBlob", "com.fasterxml.jackson.databind.ext.SqlBlobSerializer");
    }

    /* JADX INFO: renamed from: a */
    private boolean m64395a(Class cls, Class cls2) {
        return cls2 != null && cls2.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: d */
    private boolean m64396d(Class cls, String str) {
        do {
            cls = cls.getSuperclass();
            if (cls == null || cls == Object.class) {
                return false;
            }
        } while (!cls.getName().startsWith(str));
        return true;
    }

    /* JADX INFO: renamed from: e */
    private Object m64397e(Class cls, JavaType javaType) {
        try {
            return ClassUtil.m65530l(cls, false);
        } catch (Throwable th) {
            throw new IllegalStateException("Failed to create instance of `" + cls.getName() + "` for handling values of type " + ClassUtil.m65488G(javaType) + ", problem: (" + th.getClass().getName() + ") " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    private Object m64398f(String str, JavaType javaType) {
        try {
            return m64397e(Class.forName(str), javaType);
        } catch (Throwable th) {
            throw new IllegalStateException("Failed to find class `" + str + "` for handling values of type " + ClassUtil.m65488G(javaType) + ", problem: (" + th.getClass().getName() + ") " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public JsonDeserializer m64399b(JavaType javaType, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        Object objM64398f;
        JsonDeserializer jsonDeserializerMo64386a;
        Class clsM63133s = javaType.m63133s();
        Java7Handlers java7Handlers = f70797g;
        if (java7Handlers != null && (jsonDeserializerMo64386a = java7Handlers.mo64386a(clsM63133s)) != null) {
            return jsonDeserializerMo64386a;
        }
        if (m64395a(clsM63133s, f70795d)) {
            return (JsonDeserializer) m64398f("com.fasterxml.jackson.databind.ext.DOMDeserializer$NodeDeserializer", javaType);
        }
        if (m64395a(clsM63133s, f70796f)) {
            return (JsonDeserializer) m64398f("com.fasterxml.jackson.databind.ext.DOMDeserializer$DocumentDeserializer", javaType);
        }
        String name = clsM63133s.getName();
        String str = (String) this.f70799b.get(name);
        if (str != null) {
            return (JsonDeserializer) m64398f(str, javaType);
        }
        if ((name.startsWith("javax.xml.") || m64396d(clsM63133s, "javax.xml.")) && (objM64398f = m64398f("com.fasterxml.jackson.databind.ext.CoreXMLDeserializers", javaType)) != null) {
            return ((Deserializers) objM64398f).mo63816a(javaType, deserializationConfig, beanDescription);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public JsonSerializer m64400c(SerializationConfig serializationConfig, JavaType javaType, BeanDescription beanDescription) {
        Object objM64398f;
        JsonSerializer jsonSerializerMo64387b;
        Class clsM63133s = javaType.m63133s();
        if (m64395a(clsM63133s, f70795d)) {
            return (JsonSerializer) m64398f("com.fasterxml.jackson.databind.ext.DOMSerializer", javaType);
        }
        Java7Handlers java7Handlers = f70797g;
        if (java7Handlers != null && (jsonSerializerMo64387b = java7Handlers.mo64387b(clsM63133s)) != null) {
            return jsonSerializerMo64387b;
        }
        String name = clsM63133s.getName();
        Object obj = this.f70800c.get(name);
        if (obj != null) {
            return obj instanceof JsonSerializer ? (JsonSerializer) obj : (JsonSerializer) m64398f((String) obj, javaType);
        }
        if ((name.startsWith("javax.xml.") || m64396d(clsM63133s, "javax.xml.")) && (objM64398f = m64398f("com.fasterxml.jackson.databind.ext.CoreXMLSerializers", javaType)) != null) {
            return ((Serializers) objM64398f).mo64374b(serializationConfig, javaType, beanDescription);
        }
        return null;
    }
}
