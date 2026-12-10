package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yk */
/* JADX INFO: loaded from: classes7.dex */
public class C21164yk extends AbstractC20287Rj {

    /* JADX INFO: renamed from: a */
    private int f149296a;

    /* JADX INFO: renamed from: b */
    private AbstractC20287Rj f149297b;

    @VisibleForTesting
    C21164yk(Context context, @NonNull C20416Wn c20416Wn, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        if (c20416Wn.m131578a(context, "android.hardware.telephony")) {
            this.f149297b = new C20759jk(context, interfaceExecutorC21005sn);
        } else {
            this.f149297b = new C20813lk();
        }
    }

    public C21164yk(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(context.getApplicationContext(), new C20416Wn(), interfaceExecutorC21005sn);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: a */
    public synchronized void mo131255a() {
        int i3 = this.f149296a + 1;
        this.f149296a = i3;
        if (i3 == 1) {
            this.f149297b.mo131255a();
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: a */
    public synchronized void mo131256a(InterfaceC19889Bk interfaceC19889Bk) {
        this.f149297b.mo131256a(interfaceC19889Bk);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: a */
    public void mo131257a(@NonNull C20262Qi c20262Qi) {
        this.f149297b.mo131257a(c20262Qi);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20380Vc
    /* JADX INFO: renamed from: a */
    public void mo131480a(@Nullable C20355Uc c20355Uc) {
        this.f149297b.mo131480a(c20355Uc);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: a */
    public synchronized void mo131258a(InterfaceC20412Wj interfaceC20412Wj) {
        this.f149297b.mo131258a(interfaceC20412Wj);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: a */
    public void mo131259a(boolean z2) {
        this.f149297b.mo131259a(z2);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: b */
    public synchronized void mo131260b() {
        int i3 = this.f149296a - 1;
        this.f149296a = i3;
        if (i3 == 0) {
            this.f149297b.mo131260b();
        }
    }
}
