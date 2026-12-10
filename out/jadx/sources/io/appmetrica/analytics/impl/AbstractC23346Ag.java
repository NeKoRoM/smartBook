package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ag */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC23346Ag implements InterfaceC23371Bg {

    /* JADX INFO: renamed from: a */
    @NonNull
    protected final DataSendingRestrictionController f162959a;

    public AbstractC23346Ag(@NonNull DataSendingRestrictionController dataSendingRestrictionController) {
        this.f162959a = dataSendingRestrictionController;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23371Bg
    /* JADX INFO: renamed from: a */
    public boolean mo143953a(@Nullable Boolean bool) {
        return ((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue();
    }
}
