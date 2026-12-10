package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.I4 */
/* JADX INFO: loaded from: classes13.dex */
public final class C23530I4 implements InterfaceC24463t4 {

    /* JADX INFO: renamed from: a */
    public final Context f163366a;

    /* JADX INFO: renamed from: b */
    public final C23602L4 f163367b;

    /* JADX INFO: renamed from: c */
    public final ResultReceiver f163368c;

    public C23530I4(@NonNull Context context, @NonNull C23602L4 c23602l4, @NonNull C23409D4 c23409d4) {
        this.f163366a = context;
        this.f163367b = c23602l4;
        this.f163368c = c23409d4.f163092c;
        c23602l4.m144320a(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24463t4
    /* JADX INFO: renamed from: a */
    public final void mo144236a() {
        this.f163367b.m144325b(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24463t4
    /* JADX INFO: renamed from: a */
    public final void mo144237a(@NonNull C23794T5 c23794t5, @NonNull C23409D4 c23409d4) {
        this.f163367b.mo143978a(c23409d4.f163091b);
        this.f163367b.m144322a(c23794t5, this);
    }

    /* JADX INFO: renamed from: a */
    public final void m144238a(@NonNull C24149h4 c24149h4) {
        ResultReceiverC23361B6.m143976a(this.f163368c, c24149h4);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final C23602L4 m144239b() {
        return this.f163367b;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final Context m144240c() {
        return this.f163366a;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: d */
    public final ResultReceiver m144241d() {
        return this.f163368c;
    }
}
