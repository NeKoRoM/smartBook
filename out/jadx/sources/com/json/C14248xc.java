package com.json;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.xc */
/* JADX INFO: loaded from: classes5.dex */
public class C14248xc {

    /* JADX INFO: renamed from: b */
    public static final String f104595b = "userId";

    /* JADX INFO: renamed from: c */
    public static final String f104596c = "appKey";

    /* JADX INFO: renamed from: d */
    private static C14248xc f104597d;

    /* JADX INFO: renamed from: a */
    private JSONObject f104598a = new JSONObject();

    private C14248xc() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C14248xc m98933a() {
        try {
            if (f104597d == null) {
                f104597d = new C14248xc();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f104597d;
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m98934a(String str) {
        return this.f104598a.optString(str);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m98935a(String str, Object obj) {
        try {
            this.f104598a.put(str, obj);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m98936a(Map<String, Object> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                m98935a(str, map.get(str));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized JSONObject m98937b() {
        return this.f104598a;
    }
}
