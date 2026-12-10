package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vi */
/* JADX INFO: loaded from: classes7.dex */
public class C20386Vi {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final a f146579a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final a f146580b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vi$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f146581a;

        /* JADX INFO: renamed from: b */
        public final long f146582b;

        public a(int i3, long j3) {
            this.f146581a = i3;
            this.f146582b = j3;
        }

        public String toString() {
            return "Item{refreshEventCount=" + this.f146581a + ", refreshPeriodSeconds=" + this.f146582b + '}';
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vi$b */
    /* JADX INFO: loaded from: classes12.dex */
    public enum b {
        WIFI,
        CELL
    }

    public C20386Vi(@Nullable a aVar, @Nullable a aVar2) {
        this.f146579a = aVar;
        this.f146580b = aVar2;
    }

    public String toString() {
        return "ThrottlingConfig{cell=" + this.f146579a + ", wifi=" + this.f146580b + '}';
    }
}
