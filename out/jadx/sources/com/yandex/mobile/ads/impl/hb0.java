package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes4.dex */
public final class hb0 {

    /* JADX INFO: renamed from: a */
    private final String f153132a;

    /* JADX INFO: renamed from: b */
    private final String f153133b;

    public hb0(String str, String str2) {
        this.f153132a = str;
        this.f153133b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m136943a() {
        return this.f153132a;
    }

    /* JADX INFO: renamed from: b */
    public final String m136944b() {
        return this.f153133b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hb0.class != obj.getClass()) {
            return false;
        }
        hb0 hb0Var = (hb0) obj;
        return TextUtils.equals(this.f153132a, hb0Var.f153132a) && TextUtils.equals(this.f153133b, hb0Var.f153133b);
    }

    public final int hashCode() {
        return this.f153133b.hashCode() + (this.f153132a.hashCode() * 31);
    }

    public final String toString() {
        return "Header[name=" + this.f153132a + ",value=" + this.f153133b + C14170v8.i.f104248e;
    }
}
