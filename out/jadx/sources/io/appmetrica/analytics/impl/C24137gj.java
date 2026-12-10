package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gj */
/* JADX INFO: loaded from: classes2.dex */
public final class C24137gj extends AbstractC23346Ag {
    public C24137gj(@NonNull C23436E6 c23436e6) {
        super(c23436e6);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23346Ag, io.appmetrica.analytics.impl.InterfaceC23371Bg
    /* JADX INFO: renamed from: a */
    public final boolean mo143953a(@Nullable Boolean bool) {
        return !this.f162959a.isRestrictedForSdk() && ((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue();
    }
}
