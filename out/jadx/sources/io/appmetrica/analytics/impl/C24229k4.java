package io.appmetrica.analytics.impl;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k4 */
/* JADX INFO: loaded from: classes.dex */
public final class C24229k4 extends AbstractC24497uc {

    /* JADX INFO: renamed from: a */
    public final C24291me f165153a;

    public C24229k4(@NonNull Context context) {
        this(new C24291me(C23939Z6.m144815a(context).m144818b()));
    }

    public C24229k4(C24291me c24291me) {
        this.f165153a = c24291me;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24497uc
    /* JADX INFO: renamed from: a */
    public final void mo145355a(int i3) {
        this.f165153a.m145476c(i3);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24497uc
    /* JADX INFO: renamed from: b */
    public final int mo145356b() {
        return (int) this.f165153a.m145465a(-1L);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24497uc
    /* JADX INFO: renamed from: c */
    public final SparseArray<InterfaceC24471tc> mo145357c() {
        return new SparseArray<>();
    }
}
