package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC24090f implements InterfaceC24463t4 {

    /* JADX INFO: renamed from: a */
    public final Context f164759a;

    /* JADX INFO: renamed from: b */
    public final C23780Sf f164760b;

    public AbstractC24090f(@NonNull Context context, @NonNull C23780Sf c23780Sf) {
        this.f164759a = context.getApplicationContext();
        this.f164760b = c23780Sf;
        c23780Sf.m144564a(this);
        C24235ka.m145367h().m145379k().mo144075b(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24463t4
    /* JADX INFO: renamed from: a */
    public final void mo144236a() {
        this.f164760b.m144566b(this);
        C24235ka.f165164C.m145378j().mo144073a(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24463t4
    /* JADX INFO: renamed from: a */
    public final void mo144237a(@NonNull C23794T5 c23794t5, @NonNull C23409D4 c23409d4) {
        mo144526b(c23794t5, c23409d4);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final C23780Sf m145110b() {
        return this.f164760b;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo144526b(@NonNull C23794T5 c23794t5, @NonNull C23409D4 c23409d4);

    @NonNull
    /* JADX INFO: renamed from: c */
    public final Context m145111c() {
        return this.f164759a;
    }
}
