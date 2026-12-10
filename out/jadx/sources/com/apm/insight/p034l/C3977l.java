package com.apm.insight.p034l;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.l.l */
/* JADX INFO: loaded from: classes14.dex */
public class C3977l {

    /* JADX INFO: renamed from: a */
    final Writer f52251a;

    /* JADX INFO: renamed from: b */
    private final List<a> f52252b = new ArrayList();

    /* JADX INFO: renamed from: com.apm.insight.l.l$a */
    /* JADX INFO: loaded from: classes4.dex */
    enum a {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL
    }

    public C3977l(Writer writer) {
        this.f52251a = writer;
    }

    /* JADX INFO: renamed from: a */
    private void m44981a(a aVar) {
        List<a> list = this.f52252b;
        list.set(list.size() - 1, aVar);
    }

    /* JADX INFO: renamed from: a */
    private void m44982a(JSONArray jSONArray) throws JSONException, IOException {
        m44990a();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            m44993a(jSONArray.get(i3));
        }
        m44995b();
    }

    /* JADX INFO: renamed from: a */
    public static void m44983a(JSONArray jSONArray, Writer writer) throws JSONException, IOException {
        new C3977l(writer).m44982a(jSONArray);
        writer.flush();
    }

    /* JADX INFO: renamed from: a */
    private void m44984a(JSONObject jSONObject) throws JSONException {
        m44996c();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            m44994a(next).m44993a(jSONObject.get(next));
        }
        m44997d();
    }

    /* JADX INFO: renamed from: a */
    public static void m44985a(JSONObject jSONObject, Writer writer) throws JSONException, IOException {
        new C3977l(writer).m44984a(jSONObject);
        writer.flush();
    }

    /* JADX INFO: renamed from: b */
    private void m44986b(String str) throws IOException {
        Writer writer;
        String str2;
        this.f52251a.write("\"");
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\f') {
                writer = this.f52251a;
                str2 = "\\f";
            } else if (cCharAt != '\r') {
                if (cCharAt == '\"' || cCharAt == '/' || cCharAt == '\\') {
                    this.f52251a.write(92);
                } else {
                    switch (cCharAt) {
                        case '\b':
                            writer = this.f52251a;
                            str2 = "\\b";
                            break;
                        case '\t':
                            writer = this.f52251a;
                            str2 = "\\t";
                            break;
                        case '\n':
                            writer = this.f52251a;
                            str2 = "\\n";
                            break;
                        default:
                            if (cCharAt <= 31) {
                                this.f52251a.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                            }
                            break;
                    }
                }
                this.f52251a.write(cCharAt);
            } else {
                writer = this.f52251a;
                str2 = "\\r";
            }
            writer.write(str2);
        }
        this.f52251a.write("\"");
    }

    /* JADX INFO: renamed from: e */
    private a m44987e() {
        List<a> list = this.f52252b;
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: f */
    private void m44988f() throws JSONException, IOException {
        a aVarM44987e = m44987e();
        if (aVarM44987e == a.NONEMPTY_OBJECT) {
            this.f52251a.write(44);
        } else if (aVarM44987e != a.EMPTY_OBJECT) {
            throw new JSONException("Nesting problem");
        }
        m44981a(a.DANGLING_KEY);
    }

    /* JADX INFO: renamed from: g */
    private void m44989g() throws JSONException, IOException {
        a aVar;
        if (this.f52252b.isEmpty()) {
            return;
        }
        a aVarM44987e = m44987e();
        if (aVarM44987e == a.EMPTY_ARRAY) {
            aVar = a.NONEMPTY_ARRAY;
        } else if (aVarM44987e == a.NONEMPTY_ARRAY) {
            this.f52251a.write(44);
            return;
        } else if (aVarM44987e != a.DANGLING_KEY) {
            if (aVarM44987e != a.NULL) {
                throw new JSONException("Nesting problem");
            }
            return;
        } else {
            this.f52251a.write(StringUtils.PROCESS_POSTFIX_DELIMITER);
            aVar = a.NONEMPTY_OBJECT;
        }
        m44981a(aVar);
    }

    /* JADX INFO: renamed from: a */
    public C3977l m44990a() {
        return m44992a(a.EMPTY_ARRAY, C14170v8.i.f104246d);
    }

    /* JADX INFO: renamed from: a */
    C3977l m44991a(a aVar, a aVar2, String str) throws IOException {
        m44987e();
        List<a> list = this.f52252b;
        list.remove(list.size() - 1);
        this.f52251a.write(str);
        return this;
    }

    /* JADX INFO: renamed from: a */
    C3977l m44992a(a aVar, String str) throws JSONException, IOException {
        m44989g();
        this.f52252b.add(aVar);
        this.f52251a.write(str);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C3977l m44993a(Object obj) throws JSONException, IOException {
        Writer writer;
        String strNumberToString;
        if (obj instanceof JSONArray) {
            m44982a((JSONArray) obj);
            return this;
        }
        if (obj instanceof JSONObject) {
            m44984a((JSONObject) obj);
            return this;
        }
        m44989g();
        if (obj == null || obj == JSONObject.NULL) {
            this.f52251a.write("null");
        } else {
            if (obj instanceof Boolean) {
                writer = this.f52251a;
                strNumberToString = String.valueOf(obj);
            } else if (obj instanceof Number) {
                writer = this.f52251a;
                strNumberToString = JSONObject.numberToString((Number) obj);
            } else {
                m44986b(obj.toString());
            }
            writer.write(strNumberToString);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C3977l m44994a(String str) throws JSONException, IOException {
        m44988f();
        m44986b(str);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C3977l m44995b() {
        return m44991a(a.EMPTY_ARRAY, a.NONEMPTY_ARRAY, C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: c */
    public C3977l m44996c() {
        return m44992a(a.EMPTY_OBJECT, "{");
    }

    /* JADX INFO: renamed from: d */
    public C3977l m44997d() {
        return m44991a(a.EMPTY_OBJECT, a.NONEMPTY_OBJECT, "}");
    }

    public String toString() {
        return "";
    }
}
