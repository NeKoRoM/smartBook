package org.jose4j.lang;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class JsonHelp {
    /* JADX INFO: renamed from: a */
    public static String m164075a(Map map, String str) {
        return (String) map.get(str);
    }

    /* JADX INFO: renamed from: b */
    public static List m164076b(Map map, String str) {
        return (List) map.get(str);
    }

    /* JADX INFO: renamed from: c */
    public static String m164077c(Map map, String str) throws JoseException {
        Object obj = map.get(str);
        try {
            return (String) obj;
        } catch (ClassCastException unused) {
            throw new JoseException("'" + str + "' parameter was " + m164078d(obj) + " type but is required to be a String.");
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m164078d(Object obj) {
        if (obj instanceof Number) {
            return "Number";
        }
        if (obj instanceof Boolean) {
            return "Boolean";
        }
        if (obj instanceof List) {
            return "Array";
        }
        if (obj instanceof Map) {
            return "Object";
        }
        return obj instanceof String ? "String" : "unknown";
    }
}
