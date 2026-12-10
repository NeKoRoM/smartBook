package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Z4 */
/* JADX INFO: loaded from: classes4.dex */
public class C20472Z4 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private Long f146887a;

    /* JADX INFO: renamed from: b */
    private int f146888b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private InterfaceC20216Om f146889c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Z4$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final long f146890a;

        /* JADX INFO: renamed from: b */
        public final long f146891b;

        /* JADX INFO: renamed from: c */
        public final int f146892c;

        public a(long j3, long j4, int i3) {
            this.f146890a = j3;
            this.f146892c = i3;
            this.f146891b = j4;
        }
    }

    public C20472Z4() {
        this(new C20191Nm());
    }

    public C20472Z4(@NonNull InterfaceC20216Om interfaceC20216Om) {
        this.f146889c = interfaceC20216Om;
    }

    /* JADX INFO: renamed from: a */
    public a m131710a() {
        if (this.f146887a == null) {
            this.f146887a = Long.valueOf(this.f146889c.mo130850b());
        }
        long jLongValue = this.f146887a.longValue();
        long jLongValue2 = this.f146887a.longValue();
        int i3 = this.f146888b;
        a aVar = new a(jLongValue, jLongValue2, i3);
        this.f146888b = i3 + 1;
        return aVar;
    }
}
