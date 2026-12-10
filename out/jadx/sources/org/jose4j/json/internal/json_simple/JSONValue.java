package org.jose4j.json.internal.json_simple;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class JSONValue {
    /* JADX INFO: renamed from: a */
    public static String m163865a(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        m163866b(str, sb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    static void m163866b(String str, StringBuilder sb) {
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\f') {
                sb.append("\\f");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        sb.append("\\b");
                        break;
                    case '\t':
                        sb.append("\\t");
                        break;
                    case '\n':
                        sb.append("\\n");
                        break;
                    default:
                        if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                            sb.append(cCharAt);
                        } else {
                            String hexString = Integer.toHexString(cCharAt);
                            sb.append("\\u");
                            for (int i4 = 0; i4 < 4 - hexString.length(); i4++) {
                                sb.append('0');
                            }
                            sb.append(hexString.toUpperCase());
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m163867c(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            m163868d(obj, stringWriter);
            return stringWriter.toString();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m163868d(Object obj, Writer writer) throws IOException {
        if (obj == null) {
            writer.write("null");
            return;
        }
        if (obj instanceof String) {
            writer.write(34);
            writer.write(m163865a((String) obj));
            writer.write(34);
            return;
        }
        if (obj instanceof Double) {
            Double d3 = (Double) obj;
            if (d3.isInfinite() || d3.isNaN()) {
                writer.write("null");
                return;
            } else {
                writer.write(obj.toString());
                return;
            }
        }
        if (obj instanceof Float) {
            Float f3 = (Float) obj;
            if (f3.isInfinite() || f3.isNaN()) {
                writer.write("null");
                return;
            } else {
                writer.write(obj.toString());
                return;
            }
        }
        if (obj instanceof Number) {
            writer.write(obj.toString());
            return;
        }
        if (obj instanceof Boolean) {
            writer.write(obj.toString());
            return;
        }
        if (obj instanceof JSONStreamAware) {
            ((JSONStreamAware) obj).mo163860a(writer);
            return;
        }
        if (obj instanceof JSONAware) {
            writer.write(((JSONAware) obj).mo163861b());
            return;
        }
        if (obj instanceof Map) {
            JSONObject.m163864f((Map) obj, writer);
            return;
        }
        if (obj instanceof Collection) {
            JSONArray.m163850e((Collection) obj, writer);
            return;
        }
        if (obj instanceof byte[]) {
            JSONArray.m163851f((byte[]) obj, writer);
            return;
        }
        if (obj instanceof short[]) {
            JSONArray.m163858v((short[]) obj, writer);
            return;
        }
        if (obj instanceof int[]) {
            JSONArray.m163855p((int[]) obj, writer);
            return;
        }
        if (obj instanceof long[]) {
            JSONArray.m163856s((long[]) obj, writer);
            return;
        }
        if (obj instanceof float[]) {
            JSONArray.m163854o((float[]) obj, writer);
            return;
        }
        if (obj instanceof double[]) {
            JSONArray.m163853n((double[]) obj, writer);
            return;
        }
        if (obj instanceof boolean[]) {
            JSONArray.m163859w((boolean[]) obj, writer);
            return;
        }
        if (obj instanceof char[]) {
            JSONArray.m163852m((char[]) obj, writer);
        } else if (obj instanceof Object[]) {
            JSONArray.m163857u((Object[]) obj, writer);
        } else {
            m163868d(obj.toString(), writer);
        }
    }
}
