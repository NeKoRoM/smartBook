package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sd */
/* JADX INFO: loaded from: classes6.dex */
public class C20306Sd implements InterfaceC20356Ud {

    /* JADX INFO: renamed from: a */
    private long f146259a;

    /* JADX INFO: renamed from: b */
    private int f146260b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20331Td f146261c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final C19912Ci f146262d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20270R2 f146263e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20216Om f146264f;

    public C20306Sd(@NonNull C20331Td c20331Td, @Nullable C19912Ci c19912Ci) {
        this(c20331Td, c19912Ci, new C20270R2(), new C20191Nm());
    }

    @VisibleForTesting
    C20306Sd(@NonNull C20331Td c20331Td, @Nullable C19912Ci c19912Ci, @NonNull C20270R2 c20270r2, @NonNull InterfaceC20216Om interfaceC20216Om) {
        this.f146262d = c19912Ci;
        this.f146261c = c20331Td;
        this.f146263e = c20270r2;
        this.f146264f = interfaceC20216Om;
        m131290b();
    }

    /* JADX INFO: renamed from: b */
    private void m131290b() {
        this.f146260b = this.f146261c.m131368b();
        this.f146259a = this.f146261c.m131365a();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20356Ud
    /* JADX INFO: renamed from: a */
    public boolean mo131171a() {
        C19912Ci c19912Ci = this.f146262d;
        if (c19912Ci != null) {
            long j3 = this.f146259a;
            if (j3 != 0) {
                C20270R2 c20270r2 = this.f146263e;
                int i3 = c19912Ci.f144943b * ((1 << (this.f146260b - 1)) - 1);
                int i4 = c19912Ci.f144942a;
                if (i3 > i4) {
                    i3 = i4;
                }
                return c20270r2.m131144b(j3, i3, "last send attempt");
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m131291c() {
        this.f146260b = 1;
        this.f146259a = 0L;
        this.f146261c.m131366a(1);
        this.f146261c.m131367a(this.f146259a);
    }

    /* JADX INFO: renamed from: d */
    public void m131292d() {
        long jMo130850b = this.f146264f.mo130850b();
        this.f146259a = jMo130850b;
        this.f146260b++;
        this.f146261c.m131367a(jMo130850b);
        this.f146261c.m131366a(this.f146260b);
    }
}
