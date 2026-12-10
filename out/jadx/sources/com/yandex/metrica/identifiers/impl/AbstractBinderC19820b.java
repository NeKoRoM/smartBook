package com.yandex.metrica.identifiers.impl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC19820b extends Binder implements InterfaceC19821c {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f144750b = 0;

    /* JADX INFO: renamed from: h0 */
    public static InterfaceC19821c m129991h0(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.yandex.android.advid.service.YandexAdvIdInterface");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC19821c)) ? new C19819a(iBinder) : (InterfaceC19821c) iInterfaceQueryLocalInterface;
    }
}
