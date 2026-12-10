package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.json.C14170v8;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.al */
/* JADX INFO: loaded from: classes4.dex */
public class C21281al implements Comparable<C21281al> {

    /* JADX INFO: renamed from: b */
    public final String f149983b;

    /* JADX INFO: renamed from: c */
    public final long f149984c;

    /* JADX INFO: renamed from: d */
    public final long f149985d;

    /* JADX INFO: renamed from: e */
    public final boolean f149986e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final File f149987f;

    /* JADX INFO: renamed from: g */
    public final long f149988g;

    public C21281al(String str, long j3, long j4, long j5, @Nullable File file) {
        this.f149983b = str;
        this.f149984c = j3;
        this.f149985d = j4;
        this.f149986e = file != null;
        this.f149987f = file;
        this.f149988g = j5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C21281al c21281al) {
        C21281al c21281al2 = c21281al;
        if (!this.f149983b.equals(c21281al2.f149983b)) {
            return this.f149983b.compareTo(c21281al2.f149983b);
        }
        long j3 = this.f149984c - c21281al2.f149984c;
        if (j3 == 0) {
            return 0;
        }
        return j3 < 0 ? -1 : 1;
    }

    public final String toString() {
        return C14170v8.i.f104246d + this.f149984c + ", " + this.f149985d + C14170v8.i.f104248e;
    }
}
