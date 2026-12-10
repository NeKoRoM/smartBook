package com.json;

import com.json.sdk.utils.IronSourceStorageUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.hl */
/* JADX INFO: loaded from: classes3.dex */
public class C13557hl {

    /* JADX INFO: renamed from: a */
    private String f100591a;

    public C13557hl(String str) {
        this.f100591a = str;
    }

    /* JADX INFO: renamed from: a */
    private C14325zf m95231a() throws Exception {
        C14325zf c14325zf = new C14325zf(this.f100591a, "metadata.json");
        if (!c14325zf.exists()) {
            m95232a(c14325zf);
        }
        return c14325zf;
    }

    /* JADX INFO: renamed from: a */
    private void m95232a(C14325zf c14325zf) throws Exception {
        IronSourceStorageUtils.saveFile(new JSONObject().toString().getBytes(), c14325zf.getPath());
    }

    /* JADX INFO: renamed from: a */
    private boolean m95233a(JSONObject jSONObject) throws Exception {
        return IronSourceStorageUtils.saveFile(jSONObject.toString().getBytes(), m95231a().getPath()) != 0;
    }

    /* JADX INFO: renamed from: a */
    synchronized boolean m95234a(String str) throws Exception {
        JSONObject jSONObjectM95237b = m95237b();
        if (!jSONObjectM95237b.has(str)) {
            return true;
        }
        jSONObjectM95237b.remove(str);
        return m95233a(jSONObjectM95237b);
    }

    /* JADX INFO: renamed from: a */
    synchronized boolean m95235a(String str, JSONObject jSONObject) throws Exception {
        JSONObject jSONObjectM95237b;
        jSONObjectM95237b = m95237b();
        jSONObjectM95237b.put(str, jSONObject);
        return m95233a(jSONObjectM95237b);
    }

    /* JADX INFO: renamed from: a */
    boolean m95236a(ArrayList<C14325zf> arrayList) throws Exception {
        Iterator<C14325zf> it = arrayList.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (!m95234a(it.next().getName())) {
                z2 = false;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    synchronized JSONObject m95237b() throws Exception {
        return new JSONObject(IronSourceStorageUtils.readFile(m95231a()));
    }

    /* JADX INFO: renamed from: b */
    synchronized boolean m95238b(String str, JSONObject jSONObject) throws Exception {
        JSONObject jSONObjectM95237b;
        try {
            jSONObjectM95237b = m95237b();
            JSONObject jSONObjectOptJSONObject = jSONObjectM95237b.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectOptJSONObject.putOpt(next, jSONObject.opt(next));
                }
            } else {
                jSONObjectM95237b.putOpt(str, jSONObject);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m95233a(jSONObjectM95237b);
    }
}
