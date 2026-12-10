package com.unity3d.scar.adapter.common.signals;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SignalsResult {

    /* JADX INFO: renamed from: a */
    private Map f131356a = new HashMap();

    /* JADX INFO: renamed from: b */
    private String f131357b = null;

    /* JADX INFO: renamed from: a */
    public void m119778a(String str, String str2) {
        this.f131356a.put(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public String m119779b() {
        return this.f131357b;
    }

    /* JADX INFO: renamed from: c */
    public Map m119780c() {
        return this.f131356a;
    }

    /* JADX INFO: renamed from: d */
    public void m119781d(String str) {
        this.f131357b = str;
    }
}
