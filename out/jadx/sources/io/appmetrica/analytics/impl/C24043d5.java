package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C24043d5 extends AbstractC24016c5 {
    public C24043d5(@NotNull C24123g5 c24123g5) {
        super(c24123g5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24016c5
    /* JADX INFO: renamed from: b */
    public final boolean mo144965b(int i3) {
        return i3 < 113;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24016c5
    /* JADX INFO: renamed from: c */
    public final void mo144966c() {
        C24317ne c24317ne = this.f164462a.f164839c;
        try {
            C23904Xj c23904Xj = new C23904Xj(c24317ne, C23480G2.f163257g);
            Long lM144870a = c23904Xj.f164159c.m144870a(C23904Xj.f164151d);
            if (lM144870a != null) {
                c23904Xj.m144737a(C23904Xj.f164151d, Long.valueOf(TimeUnit.SECONDS.toMillis(lM144870a.longValue())));
            }
            Long lM144870a2 = c23904Xj.f164159c.m144870a(C23904Xj.f164152e);
            if (lM144870a2 != null) {
                c23904Xj.m144737a(C23904Xj.f164152e, Long.valueOf(TimeUnit.SECONDS.toMillis(lM144870a2.longValue())));
            }
        } catch (Throwable unused) {
        }
        try {
            C23904Xj c23904Xj2 = new C23904Xj(c24317ne, "foreground");
            Long lM144870a3 = c23904Xj2.f164159c.m144870a(C23904Xj.f164151d);
            if (lM144870a3 != null) {
                c23904Xj2.m144737a(C23904Xj.f164151d, Long.valueOf(TimeUnit.SECONDS.toMillis(lM144870a3.longValue())));
            }
            Long lM144870a4 = c23904Xj2.f164159c.m144870a(C23904Xj.f164152e);
            if (lM144870a4 != null) {
                c23904Xj2.m144737a(C23904Xj.f164152e, Long.valueOf(TimeUnit.SECONDS.toMillis(lM144870a4.longValue())));
            }
        } catch (Throwable unused2) {
        }
    }
}
