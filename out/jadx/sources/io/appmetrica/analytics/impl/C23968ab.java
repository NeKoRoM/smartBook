package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ab */
/* JADX INFO: loaded from: classes7.dex */
public final class C23968ab extends JSONObject {
    public C23968ab() {
    }

    public C23968ab(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: a */
    public final Long m144870a(String str) {
        try {
            return Long.valueOf(getLong(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m144871b(String str) {
        if (has(str)) {
            try {
                return getString(str);
            } catch (Throwable unused) {
            }
        }
        return "";
    }
}
