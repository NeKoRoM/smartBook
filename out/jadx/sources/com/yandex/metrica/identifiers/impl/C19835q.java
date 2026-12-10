package com.yandex.metrica.identifiers.impl;

import android.os.IBinder;
import android.os.IInterface;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.q */
/* JADX INFO: loaded from: classes7.dex */
final class C19835q extends Lambda implements Function1 {

    /* JADX INFO: renamed from: g */
    public static final C19835q f144772g = new C19835q();

    C19835q() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        InterfaceC19840v c19838t;
        IBinder it = (IBinder) obj;
        Intrinsics.m151744j(it, "it");
        int i3 = AbstractBinderC19839u.f144776b;
        if (it == null) {
            c19838t = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = it.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            c19838t = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC19840v)) ? new C19838t(it) : (InterfaceC19840v) iInterfaceQueryLocalInterface;
        }
        Intrinsics.m151743i(c19838t, "OpenDeviceIdentifierService.Stub.asInterface(it)");
        return c19838t;
    }
}
