package org.jose4j.json.internal.json_simple;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class JSONObject extends HashMap implements Map, JSONAware, JSONStreamAware {
    /* JADX INFO: renamed from: c */
    public static String m163862c(String str) {
        return JSONValue.m163865a(str);
    }

    /* JADX INFO: renamed from: d */
    public static String m163863d(Map map) {
        StringWriter stringWriter = new StringWriter();
        try {
            m163864f(map, stringWriter);
            return stringWriter.toString();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m163864f(Map map, Writer writer) {
        if (map == null) {
            writer.write("null");
            return;
        }
        writer.write(123);
        boolean z2 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (z2) {
                z2 = false;
            } else {
                writer.write(44);
            }
            writer.write(34);
            writer.write(m163862c(String.valueOf(entry.getKey())));
            writer.write(34);
            writer.write(58);
            JSONValue.m163868d(entry.getValue(), writer);
        }
        writer.write(125);
    }

    @Override // org.jose4j.json.internal.json_simple.JSONStreamAware
    /* JADX INFO: renamed from: a */
    public void mo163860a(Writer writer) {
        m163864f(this, writer);
    }

    @Override // org.jose4j.json.internal.json_simple.JSONAware
    /* JADX INFO: renamed from: b */
    public String mo163861b() {
        return m163863d(this);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return mo163861b();
    }
}
