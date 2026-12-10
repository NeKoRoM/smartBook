package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.BatteryInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Y2 */
/* JADX INFO: loaded from: classes7.dex */
public final class C23911Y2 implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23935Z2 f164185a;

    public C23911Y2(C23935Z2 c23935z2) {
        this.f164185a = c23935z2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        Intent intent = (Intent) obj;
        BatteryInfo batteryInfo = this.f164185a.f164236b;
        ChargeType chargeType = batteryInfo == null ? null : batteryInfo.chargeType;
        this.f164185a.getClass();
        BatteryInfo batteryInfoM144804a = C23935Z2.m144804a(intent);
        this.f164185a.f164236b = batteryInfoM144804a;
        if (chargeType != batteryInfoM144804a.chargeType) {
            this.f164185a.f164235a.execute(new C23887X2(this, batteryInfoM144804a));
        }
    }
}
