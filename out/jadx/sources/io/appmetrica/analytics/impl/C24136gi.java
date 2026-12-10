package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gi */
/* JADX INFO: loaded from: classes6.dex */
public final class C24136gi implements InterfaceC24364p9 {
    @Override // io.appmetrica.analytics.impl.InterfaceC24364p9
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Integer mo145039a(@NonNull C23558J8 c23558j8) {
        EnumC23871Wa enumC23871Wa = c23558j8.f163441h;
        if (enumC23871Wa != null) {
            return (Integer) AbstractC24079ef.f164713c.get(enumC23871Wa);
        }
        Map map = AbstractC24079ef.f164711a;
        return null;
    }
}
