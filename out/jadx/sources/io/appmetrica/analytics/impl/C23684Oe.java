package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Oe */
/* JADX INFO: loaded from: classes11.dex */
public final class C23684Oe extends C24313na {
    public C23684Oe(int i3) {
        super(i3);
    }

    @Override // io.appmetrica.analytics.impl.C24313na
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int mo144436b(@Nullable C23860W c23860w) {
        if (c23860w == null) {
            return 0;
        }
        return StringUtils.getUtf8BytesLength(c23860w.f163975b) + 12;
    }
}
