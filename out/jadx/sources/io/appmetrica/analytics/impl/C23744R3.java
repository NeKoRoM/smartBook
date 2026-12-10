package io.appmetrica.analytics.impl;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.R3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23744R3 extends AbstractC23677O7 {
    @Override // io.appmetrica.analytics.impl.AbstractC23677O7
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean mo143985a(@NotNull C23529I3 c23529i3, @NotNull C23529I3 c23529i4) {
        if (!AbstractC24168hn.m145267a(c23529i4.f163364a)) {
            if (AbstractC24168hn.m145267a(c23529i3.f163364a)) {
                return false;
            }
            EnumC23701P7 enumC23701P7 = c23529i3.f163365b;
            if (enumC23701P7 == EnumC23701P7.f163702c) {
                if (((Number) this.f163647a.m145616a(enumC23701P7)).intValue() < ((Number) this.f163647a.m145616a(c23529i4.f163365b)).intValue()) {
                    return false;
                }
            } else if (((Number) this.f163647a.m145616a(enumC23701P7)).intValue() <= ((Number) this.f163647a.m145616a(c23529i4.f163365b)).intValue()) {
                return false;
            }
        }
        return true;
    }
}
