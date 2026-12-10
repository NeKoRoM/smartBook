package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.V3 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23840V3 extends SimpleThreadSafeToggle {

    /* JADX INFO: renamed from: a */
    public final C24395qe f163938a;

    public C23840V3(@NotNull C24395qe c24395qe) {
        super(c24395qe.m145727e(), "[ClientApiTrackingStatusToggle]");
        this.f163938a = c24395qe;
    }

    /* JADX INFO: renamed from: a */
    public final void m144652a(boolean z2) {
        updateState(z2);
        this.f163938a.m145726d(z2);
    }
}
