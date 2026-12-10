package com.yandex.metrica.identifiers.impl;

import android.os.IBinder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.n */
/* JADX INFO: loaded from: classes2.dex */
final class C19832n extends Lambda implements Function1 {

    /* JADX INFO: renamed from: g */
    public static final C19832n f144769g = new C19832n();

    C19832n() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        IBinder it = (IBinder) obj;
        Intrinsics.m151744j(it, "it");
        InterfaceC19821c interfaceC19821cM129991h0 = AbstractBinderC19820b.m129991h0(it);
        Intrinsics.m151743i(interfaceC19821cM129991h0, "YandexAdvIdInterface.Stub.asInterface(it)");
        return interfaceC19821cM129991h0;
    }
}
