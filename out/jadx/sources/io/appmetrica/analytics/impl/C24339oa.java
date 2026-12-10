package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.oa */
/* JADX INFO: loaded from: classes2.dex */
public final class C24339oa extends C24313na {
    public C24339oa(int i3, int i4) {
        this(i3, new C24365pa(i4));
    }

    @VisibleForTesting
    public C24339oa(int i3, @NonNull C24365pa c24365pa) {
        super(i3, c24365pa);
    }

    /* JADX INFO: renamed from: a */
    public final int m145615a(@Nullable String str) {
        return StringUtils.getUTF8Bytes(str).length;
    }

    @Override // io.appmetrica.analytics.impl.C24313na
    /* JADX INFO: renamed from: b */
    public final int mo144436b(@Nullable Object obj) {
        return StringUtils.getUTF8Bytes((String) obj).length;
    }
}
