package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q7 */
/* JADX INFO: loaded from: classes2.dex */
public final class C22296q7 implements InterfaceC21837j3 {

    /* JADX INFO: renamed from: b */
    static final /* synthetic */ KProperty<Object>[] f157140b = {Reflection.m151771f(new MutablePropertyReference1Impl(C22296q7.class, "adEventsReceiver", "getAdEventsReceiver()Lcom/monetization/ads/base/AdEventsReceiver;", 0))};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vh1 f157141a = wh1.m142438a(null);

    @Override // com.yandex.mobile.ads.impl.InterfaceC21837j3
    /* JADX INFO: renamed from: a */
    public final void mo134130a(int i3, @Nullable Bundle bundle) {
        InterfaceC21837j3 interfaceC21837j3 = (InterfaceC21837j3) this.f157141a.getValue(this, f157140b[0]);
        if (interfaceC21837j3 != null) {
            interfaceC21837j3.mo134130a(i3, bundle);
            dl0.m135499d(Integer.valueOf(i3));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139981a(@Nullable InterfaceC21837j3 interfaceC21837j3) {
        this.f157141a.setValue(this, f157140b[0], interfaceC21837j3);
    }
}
