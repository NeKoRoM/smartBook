package com.yandex.mobile.ads.impl;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class c80 {

    /* JADX INFO: renamed from: a */
    private final SparseBooleanArray f150835a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c80$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C21394a {

        /* JADX INFO: renamed from: a */
        private final SparseBooleanArray f150836a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b */
        private boolean f150837b;

        /* JADX INFO: renamed from: a */
        public final C21394a m134742a(int i3) {
            if (this.f150837b) {
                throw new IllegalStateException();
            }
            this.f150836a.append(i3, true);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final c80 m134743a() {
            if (this.f150837b) {
                throw new IllegalStateException();
            }
            this.f150837b = true;
            return new c80(this.f150836a);
        }

        /* JADX INFO: renamed from: a */
        public final void m134744a(c80 c80Var) {
            for (int i3 = 0; i3 < c80Var.f150835a.size(); i3++) {
                m134742a(c80Var.m134741b(i3));
            }
        }
    }

    private c80(SparseBooleanArray sparseBooleanArray) {
        this.f150835a = sparseBooleanArray;
    }

    /* JADX INFO: renamed from: a */
    public final int m134739a() {
        return this.f150835a.size();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134740a(int i3) {
        return this.f150835a.get(i3);
    }

    /* JADX INFO: renamed from: b */
    public final int m134741b(int i3) {
        C21988le.m138529a(i3, this.f150835a.size());
        return this.f150835a.keyAt(i3);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c80)) {
            return false;
        }
        c80 c80Var = (c80) obj;
        if (u12.f159069a >= 24) {
            return this.f150835a.equals(c80Var.f150835a);
        }
        if (this.f150835a.size() != c80Var.f150835a.size()) {
            return false;
        }
        for (int i3 = 0; i3 < this.f150835a.size(); i3++) {
            if (m134741b(i3) != c80Var.m134741b(i3)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        if (u12.f159069a >= 24) {
            return this.f150835a.hashCode();
        }
        int size = this.f150835a.size();
        for (int i3 = 0; i3 < this.f150835a.size(); i3++) {
            size = (size * 31) + m134741b(i3);
        }
        return size;
    }
}
