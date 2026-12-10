package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ga */
/* JADX INFO: loaded from: classes11.dex */
public final class C24128ga implements InterfaceC23657Nb {
    @Override // io.appmetrica.analytics.impl.InterfaceC23657Nb
    @Nullable
    /* JADX INFO: renamed from: a */
    public final C23893X8 mo144405a(@Nullable C24206j7 c24206j7) {
        C23893X8 c23893x8 = null;
        if ((c24206j7 != null ? c24206j7.f165083b : null) != null && c24206j7.f165084c != null) {
            c23893x8 = new C23893X8();
            c23893x8.f164117b = c24206j7.f165083b.doubleValue();
            c23893x8.f164116a = c24206j7.f165084c.doubleValue();
            Integer num = c24206j7.f165085d;
            if (num != null) {
                c23893x8.f164122g = num.intValue();
            }
            Integer num2 = c24206j7.f165086e;
            if (num2 != null) {
                c23893x8.f164120e = num2.intValue();
            }
            Integer num3 = c24206j7.f165087f;
            if (num3 != null) {
                c23893x8.f164119d = num3.intValue();
            }
            Integer num4 = c24206j7.f165088g;
            if (num4 != null) {
                c23893x8.f164121f = num4.intValue();
            }
            Long l2 = c24206j7.f165089h;
            if (l2 != null) {
                c23893x8.f164118c = TimeUnit.MILLISECONDS.toSeconds(l2.longValue());
            }
            String str = c24206j7.f165090i;
            if (str != null) {
                if (Intrinsics.m151739e(str, "gps")) {
                    c23893x8.f164123h = 1;
                } else if (Intrinsics.m151739e(str, "network")) {
                    c23893x8.f164123h = 2;
                }
            }
            String str2 = c24206j7.f165091j;
            if (str2 != null) {
                c23893x8.f164124i = str2;
            }
        }
        return c23893x8;
    }
}
