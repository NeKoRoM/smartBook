package com.mbridge.msdk.tracker.network;

import android.text.TextUtils;
import com.json.C14170v8;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C17152h {

    /* JADX INFO: renamed from: a */
    private final String f125575a;

    /* JADX INFO: renamed from: b */
    private final String f125576b;

    public C17152h(String str, String str2) {
        this.f125575a = str;
        this.f125576b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m114672a() {
        return this.f125575a;
    }

    /* JADX INFO: renamed from: b */
    public final String m114673b() {
        return this.f125576b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C17152h.class != obj.getClass()) {
            return false;
        }
        C17152h c17152h = (C17152h) obj;
        return TextUtils.equals(this.f125575a, c17152h.f125575a) && TextUtils.equals(this.f125576b, c17152h.f125576b);
    }

    public final int hashCode() {
        return (this.f125575a.hashCode() * 31) + this.f125576b.hashCode();
    }

    public final String toString() {
        return "Header[name=" + this.f125575a + ",value=" + this.f125576b + C14170v8.i.f104248e;
    }
}
