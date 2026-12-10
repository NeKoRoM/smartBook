package org.jose4j.json.internal.json_simple;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collection;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes10.dex */
public class JSONArray extends ArrayList implements JSONAware, JSONStreamAware {
    /* JADX INFO: renamed from: d */
    public static String m163849d(Collection collection) {
        StringWriter stringWriter = new StringWriter();
        try {
            m163850e(collection, stringWriter);
            return stringWriter.toString();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m163850e(Collection collection, Writer writer) throws IOException {
        if (collection == null) {
            writer.write("null");
            return;
        }
        writer.write(91);
        boolean z2 = true;
        for (Object obj : collection) {
            if (z2) {
                z2 = false;
            } else {
                writer.write(44);
            }
            if (obj == null) {
                writer.write("null");
            } else {
                JSONValue.m163868d(obj, writer);
            }
        }
        writer.write(93);
    }

    /* JADX INFO: renamed from: f */
    public static void m163851f(byte[] bArr, Writer writer) throws IOException {
        if (bArr == null) {
            writer.write("null");
            return;
        }
        if (bArr.length == 0) {
            writer.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write(C14170v8.i.f104246d);
        writer.write(String.valueOf((int) bArr[0]));
        for (int i3 = 1; i3 < bArr.length; i3++) {
            writer.write(StringUtils.COMMA);
            writer.write(String.valueOf((int) bArr[i3]));
        }
        writer.write(C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: m */
    public static void m163852m(char[] cArr, Writer writer) throws IOException {
        if (cArr == null) {
            writer.write("null");
            return;
        }
        if (cArr.length == 0) {
            writer.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write("[\"");
        writer.write(JSONValue.m163865a(String.valueOf(cArr[0])));
        for (int i3 = 1; i3 < cArr.length; i3++) {
            writer.write("\",\"");
            writer.write(JSONValue.m163865a(String.valueOf(cArr[i3])));
        }
        writer.write("\"]");
    }

    /* JADX INFO: renamed from: n */
    public static void m163853n(double[] dArr, Writer writer) throws IOException {
        if (dArr == null) {
            writer.write("null");
            return;
        }
        if (dArr.length == 0) {
            writer.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write(C14170v8.i.f104246d);
        writer.write(String.valueOf(dArr[0]));
        for (int i3 = 1; i3 < dArr.length; i3++) {
            writer.write(StringUtils.COMMA);
            writer.write(String.valueOf(dArr[i3]));
        }
        writer.write(C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: o */
    public static void m163854o(float[] fArr, Writer writer) throws IOException {
        if (fArr == null) {
            writer.write("null");
            return;
        }
        if (fArr.length == 0) {
            writer.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write(C14170v8.i.f104246d);
        writer.write(String.valueOf(fArr[0]));
        for (int i3 = 1; i3 < fArr.length; i3++) {
            writer.write(StringUtils.COMMA);
            writer.write(String.valueOf(fArr[i3]));
        }
        writer.write(C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: p */
    public static void m163855p(int[] iArr, Writer writer) throws IOException {
        if (iArr == null) {
            writer.write("null");
            return;
        }
        if (iArr.length == 0) {
            writer.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write(C14170v8.i.f104246d);
        writer.write(String.valueOf(iArr[0]));
        for (int i3 = 1; i3 < iArr.length; i3++) {
            writer.write(StringUtils.COMMA);
            writer.write(String.valueOf(iArr[i3]));
        }
        writer.write(C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: s */
    public static void m163856s(long[] jArr, Writer writer) throws IOException {
        if (jArr == null) {
            writer.write("null");
            return;
        }
        if (jArr.length == 0) {
            writer.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write(C14170v8.i.f104246d);
        writer.write(String.valueOf(jArr[0]));
        for (int i3 = 1; i3 < jArr.length; i3++) {
            writer.write(StringUtils.COMMA);
            writer.write(String.valueOf(jArr[i3]));
        }
        writer.write(C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: u */
    public static void m163857u(Object[] objArr, Writer writer) throws IOException {
        if (objArr == null) {
            writer.write("null");
            return;
        }
        if (objArr.length == 0) {
            writer.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write(C14170v8.i.f104246d);
        JSONValue.m163868d(objArr[0], writer);
        for (int i3 = 1; i3 < objArr.length; i3++) {
            writer.write(StringUtils.COMMA);
            JSONValue.m163868d(objArr[i3], writer);
        }
        writer.write(C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: v */
    public static void m163858v(short[] sArr, Writer writer) throws IOException {
        if (sArr == null) {
            writer.write("null");
            return;
        }
        if (sArr.length == 0) {
            writer.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write(C14170v8.i.f104246d);
        writer.write(String.valueOf((int) sArr[0]));
        for (int i3 = 1; i3 < sArr.length; i3++) {
            writer.write(StringUtils.COMMA);
            writer.write(String.valueOf((int) sArr[i3]));
        }
        writer.write(C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: w */
    public static void m163859w(boolean[] zArr, Writer writer) throws IOException {
        if (zArr == null) {
            writer.write("null");
            return;
        }
        if (zArr.length == 0) {
            writer.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write(C14170v8.i.f104246d);
        writer.write(String.valueOf(zArr[0]));
        for (int i3 = 1; i3 < zArr.length; i3++) {
            writer.write(StringUtils.COMMA);
            writer.write(String.valueOf(zArr[i3]));
        }
        writer.write(C14170v8.i.f104248e);
    }

    @Override // org.jose4j.json.internal.json_simple.JSONStreamAware
    /* JADX INFO: renamed from: a */
    public void mo163860a(Writer writer) throws IOException {
        m163850e(this, writer);
    }

    @Override // org.jose4j.json.internal.json_simple.JSONAware
    /* JADX INFO: renamed from: b */
    public String mo163861b() {
        return m163849d(this);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return mo163861b();
    }
}
