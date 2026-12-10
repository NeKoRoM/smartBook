package io.appmetrica.analytics.identifiers.impl;

import android.os.IBinder;
import android.os.IInterface;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.identifiers.impl.p */
/* JADX INFO: loaded from: classes.dex */
public final class C23323p extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C23323p f162926a = new C23323p();

    public C23323p() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        IBinder iBinder = (IBinder) obj;
        int i3 = AbstractBinderC23327t.f162930a;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.yandex.android.advid.service.YandexAdvIdInterface");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC23328u)) ? new C23326s(iBinder) : (InterfaceC23328u) iInterfaceQueryLocalInterface;
    }
}
