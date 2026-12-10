package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qc */
/* JADX INFO: loaded from: classes4.dex */
public final class C24393qc extends HashMap {

    /* JADX INFO: renamed from: a */
    public int f165577a;

    public C24393qc() {
        this.f165577a = 0;
    }

    public C24393qc(String str) {
        super(AbstractC23995bb.m144929d(str));
        this.f165577a = 0;
        for (String str2 : keySet()) {
            String str3 = (String) get(str2);
            this.f165577a = str2.length() + (str3 == null ? 0 : str3.length()) + this.f165577a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String put(String str, String str2) {
        if (!containsKey(str)) {
            if (str2 == null) {
                return null;
            }
            this.f165577a = str2.length() + str.length() + this.f165577a;
            return (String) super.put(str, str2);
        }
        if (str2 != null) {
            String str3 = (String) get(str);
            this.f165577a = (str2.length() - (str3 != null ? str3.length() : 0)) + this.f165577a;
            return (String) super.put(str, str2);
        }
        if (containsKey(str)) {
            String str4 = (String) get(str);
            this.f165577a -= str.length() + (str4 != null ? str4.length() : 0);
        }
        return (String) super.remove(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (containsKey(obj)) {
            String str = (String) get(obj);
            this.f165577a -= ((String) obj).length() + (str == null ? 0 : str.length());
        }
        return (String) super.remove(obj);
    }
}
