package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xk */
/* JADX INFO: loaded from: classes14.dex */
public class C20438Xk {

    /* JADX INFO: renamed from: a */
    public final int f146783a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final String f146784b;

    /* JADX INFO: renamed from: c */
    private final int f146785c = m131608a();

    public C20438Xk(int i3, @NonNull String str) {
        this.f146783a = i3;
        this.f146784b = str;
    }

    /* JADX INFO: renamed from: a */
    private int m131608a() {
        return (this.f146783a * 31) + this.f146784b.length();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20438Xk.class != obj.getClass()) {
            return false;
        }
        C20438Xk c20438Xk = (C20438Xk) obj;
        if (this.f146783a != c20438Xk.f146783a) {
            return false;
        }
        return this.f146784b.equals(c20438Xk.f146784b);
    }

    public int hashCode() {
        return this.f146785c;
    }
}
