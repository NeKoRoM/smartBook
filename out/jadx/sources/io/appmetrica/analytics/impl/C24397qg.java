package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qg */
/* JADX INFO: loaded from: classes5.dex */
public final class C24397qg extends AbstractC24188ig {

    /* JADX INFO: renamed from: b */
    public final C24482tn f165597b;

    public C24397qg(@NonNull C24123g5 c24123g5) {
        this(c24123g5, c24123g5.m145183u());
    }

    public C24397qg(C24123g5 c24123g5, C24482tn c24482tn) {
        super(c24123g5);
        this.f165597b = c24482tn;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        C24123g5 c24123g5 = this.f165063a;
        if (this.f165597b.m145859c()) {
            return false;
        }
        if (!this.f165597b.m145860d()) {
            C24181i9 c24181i9 = c24123g5.f164851o;
            c24181i9.f165040c.m144643b(C23794T5.m144587a(c23794t5, EnumC23871Wa.EVENT_TYPE_FIRST_ACTIVATION));
        }
        C24482tn c24482tn = this.f165597b;
        synchronized (c24482tn) {
            C24508un c24508un = c24482tn.f165794a;
            c24508un.m145907a(c24508un.m145906a().put("first_event_done", true));
        }
        return false;
    }
}
