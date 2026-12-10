package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class KeysMap {

    /* JADX INFO: renamed from: a */
    private final Map f89343a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final int f89344b;

    /* JADX INFO: renamed from: c */
    private final int f89345c;

    public KeysMap(int i3, int i4) {
        this.f89344b = i3;
        this.f89345c = i4;
    }

    /* JADX INFO: renamed from: b */
    private String m83046b(String str) {
        if (str != null) {
            return m83047c(str, this.f89345c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    /* JADX INFO: renamed from: c */
    public static String m83047c(String str, int i3) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i3 ? strTrim.substring(0, i3) : strTrim;
    }

    /* JADX INFO: renamed from: a */
    public synchronized Map m83048a() {
        return Collections.unmodifiableMap(new HashMap(this.f89343a));
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m83049d(String str, String str2) {
        String strM83046b = m83046b(str);
        if (this.f89343a.size() >= this.f89344b && !this.f89343a.containsKey(strM83046b)) {
            Logger.m82701f().m82710k("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f89344b);
            return false;
        }
        String strM83047c = m83047c(str2, this.f89345c);
        if (CommonUtils.m82776y((String) this.f89343a.get(strM83046b), strM83047c)) {
            return false;
        }
        Map map = this.f89343a;
        if (str2 == null) {
            strM83047c = "";
        }
        map.put(strM83046b, strM83047c);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m83050e(Map map) {
        try {
            int i3 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strM83046b = m83046b((String) entry.getKey());
                if (this.f89343a.size() < this.f89344b || this.f89343a.containsKey(strM83046b)) {
                    String str = (String) entry.getValue();
                    this.f89343a.put(strM83046b, str == null ? "" : m83047c(str, this.f89345c));
                } else {
                    i3++;
                }
            }
            if (i3 > 0) {
                Logger.m82701f().m82710k("Ignored " + i3 + " entries when adding custom keys. Maximum allowable: " + this.f89344b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
