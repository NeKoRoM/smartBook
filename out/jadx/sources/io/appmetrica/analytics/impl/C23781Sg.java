package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Sg */
/* JADX INFO: loaded from: classes9.dex */
public final class C23781Sg extends AbstractC23346Ag {
    public C23781Sg(C23436E6 c23436e6) {
        super(c23436e6);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23346Ag, io.appmetrica.analytics.impl.InterfaceC23371Bg
    /* JADX INFO: renamed from: a */
    public final boolean mo143953a(@Nullable Boolean bool) {
        return !this.f162959a.isRestrictedForReporter() && ((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue();
    }
}
