package com.airbnb.lottie;

import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public class TextDelegate {

    /* JADX INFO: renamed from: a */
    private final Map f51103a;

    /* JADX INFO: renamed from: b */
    private boolean f51104b;

    /* JADX INFO: renamed from: a */
    public String m43791a(String str) {
        return str;
    }

    /* JADX INFO: renamed from: b */
    public String m43792b(String str, String str2) {
        return m43791a(str2);
    }

    /* JADX INFO: renamed from: c */
    public final String m43793c(String str, String str2) {
        if (this.f51104b && this.f51103a.containsKey(str2)) {
            return (String) this.f51103a.get(str2);
        }
        String strM43792b = m43792b(str, str2);
        if (this.f51104b) {
            this.f51103a.put(str2, strM43792b);
        }
        return strM43792b;
    }
}
