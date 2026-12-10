package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Gd */
/* JADX INFO: loaded from: classes.dex */
public final class C23491Gd implements Converter {
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Boolean m144191a(int i3) {
        if (i3 != -1) {
            if (i3 == 0) {
                return Boolean.FALSE;
            }
            if (i3 == 1) {
                return Boolean.TRUE;
            }
        }
        return null;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Integer fromModel(@Nullable Boolean bool) {
        int i3;
        if (bool == null) {
            i3 = -1;
        } else if (Intrinsics.m151739e(bool, Boolean.TRUE)) {
            i3 = 1;
        } else {
            if (!Intrinsics.m151739e(bool, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = 0;
        }
        return Integer.valueOf(i3);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final /* bridge */ /* synthetic */ Object toModel(Object obj) {
        return m144191a(((Number) obj).intValue());
    }
}
