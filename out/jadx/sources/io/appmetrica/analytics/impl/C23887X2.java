package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.BatteryInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeType;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeTypeChangeListener;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.X2 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23887X2 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BatteryInfo f164098a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23911Y2 f164099b;

    public C23887X2(C23911Y2 c23911y2, BatteryInfo batteryInfo) {
        this.f164099b = c23911y2;
        this.f164098a = batteryInfo;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C23935Z2 c23935z2 = this.f164099b.f164185a;
        ChargeType chargeType = this.f164098a.chargeType;
        ChargeType chargeType2 = C23935Z2.f164234d;
        synchronized (c23935z2) {
            Iterator it = c23935z2.f164237c.iterator();
            while (it.hasNext()) {
                ((ChargeTypeChangeListener) it.next()).onChargeTypeChanged(chargeType);
            }
        }
    }
}
