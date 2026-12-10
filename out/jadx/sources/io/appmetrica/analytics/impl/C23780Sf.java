package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Sf */
/* JADX INFO: loaded from: classes5.dex */
public final class C23780Sf implements InterfaceC23761Rk, InterfaceC23415Da {

    /* JADX INFO: renamed from: a */
    public final Context f163834a;

    /* JADX INFO: renamed from: b */
    public final C23937Z4 f163835b;

    /* JADX INFO: renamed from: c */
    public final C23962a5 f163836c;

    /* JADX INFO: renamed from: d */
    public final C23401Cl f163837d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23632Ma f163838e;

    public C23780Sf(@NotNull Context context, @NotNull C23937Z4 c23937z4, @NotNull C23409D4 c23409d4, @NotNull InterfaceC24150h5 interfaceC24150h5) {
        this(context, c23937z4, c23409d4, interfaceC24150h5, new C23962a5(), C23546Ik.m144266a());
    }

    public C23780Sf(@NotNull Context context, @NotNull C23937Z4 c23937z4, @NotNull C23409D4 c23409d4, @NotNull InterfaceC24150h5 interfaceC24150h5, @NotNull C23962a5 c23962a5, @NotNull C23546Ik c23546Ik) {
        this.f163834a = context;
        this.f163835b = c23937z4;
        this.f163836c = c23962a5;
        C23401Cl c23401ClM144267a = c23546Ik.m144267a(context, c23937z4, c23409d4.f163090a);
        this.f163837d = c23401ClM144267a;
        this.f163838e = interfaceC24150h5.mo144703a(context, c23937z4, c23409d4.f163091b, c23401ClM144267a);
        c23546Ik.m144268a(c23937z4, this);
    }

    @VisibleForTesting
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23937Z4 m144562a() {
        return this.f163835b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23415Da
    /* JADX INFO: renamed from: a */
    public final void mo144072a(@NotNull C23409D4 c23409d4) {
        this.f163837d.m144041a(c23409d4.f163090a);
        this.f163838e.mo143978a(c23409d4.f163091b);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23761Rk
    /* JADX INFO: renamed from: a */
    public final void mo144321a(@NotNull EnumC23594Kk enumC23594Kk, @Nullable C24139gl c24139gl) {
        ((C24123g5) this.f163838e).getClass();
    }

    /* JADX INFO: renamed from: a */
    public final void m144563a(@NotNull C23794T5 c23794t5, @NotNull C23409D4 c23409d4) {
        if (!AbstractC24442s9.f165692c.contains(EnumC23871Wa.m144697a(c23794t5.f163861d))) {
            this.f163838e.mo143978a(c23409d4.f163091b);
        }
        ((C24123g5) this.f163838e).mo144385a(c23794t5);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23761Rk
    /* JADX INFO: renamed from: a */
    public final void mo144324a(@NotNull C24139gl c24139gl) {
        this.f163838e.mo144324a(c24139gl);
    }

    /* JADX INFO: renamed from: a */
    public final void m144564a(@NotNull InterfaceC24463t4 interfaceC24463t4) {
        this.f163836c.f164339a.add(interfaceC24463t4);
    }

    @VisibleForTesting
    @NotNull
    /* JADX INFO: renamed from: b */
    public final Context m144565b() {
        return this.f163834a;
    }

    /* JADX INFO: renamed from: b */
    public final void m144566b(@NotNull InterfaceC24463t4 interfaceC24463t4) {
        this.f163836c.f164339a.remove(interfaceC24463t4);
    }
}
