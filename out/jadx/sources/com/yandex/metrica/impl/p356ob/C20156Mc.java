package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mc */
/* JADX INFO: loaded from: classes3.dex */
public class C20156Mc extends AbstractC21102wc {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mc$a */
    /* JADX INFO: loaded from: classes.dex */
    class a implements InterfaceC20206Oc {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20206Oc
        /* JADX INFO: renamed from: a */
        public long mo130706a() {
            return C20156Mc.this.f149128a.m130494c(0L);
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20206Oc
        /* JADX INFO: renamed from: a */
        public void mo130707a(long j3) {
            C20156Mc.this.f149128a.m130505h(j3);
        }
    }

    public C20156Mc(@NonNull C20779kd c20779kd, @NonNull C20053I9 c20053i9) {
        this(c20779kd, c20053i9, new C20495a2());
    }

    @VisibleForTesting
    C20156Mc(@NonNull C20779kd c20779kd, @NonNull C20053I9 c20053i9, @NonNull C20495a2 c20495a2) {
        super(c20779kd, c20053i9, c20495a2);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC21102wc
    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC20206Oc mo130794a() {
        return new a();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC21102wc
    @NonNull
    /* JADX INFO: renamed from: a */
    protected InterfaceC20672ge mo130795a(@NonNull C20645fe c20645fe) {
        return this.f149130c.m131771c(c20645fe);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC21102wc
    @NonNull
    /* JADX INFO: renamed from: b */
    protected String mo130796b() {
        return "gps";
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC21102wc
    @NonNull
    /* JADX INFO: renamed from: c */
    protected String mo130797c() {
        return "gps";
    }
}
