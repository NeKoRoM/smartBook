package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.E7 */
/* JADX INFO: loaded from: classes13.dex */
public final class C23437E7 implements ServiceComponentsInitializer {

    /* JADX INFO: renamed from: a */
    public final List f163151a = CollectionsKt.m151045q("io.appmetrica.analytics.remotepermissions.internal.RemotePermissionsModuleEntryPoint", "io.appmetrica.analytics.apphud.internal.ApphudServiceModuleEntryPoint");

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer
    public final void onCreate(@NotNull Context context) {
        C23392Cc c23392Cc = C24235ka.f165164C.f165185s;
        List list = this.f163151a;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C24542w5((String) it.next()));
        }
        Object[] array = arrayList.toArray(new C24542w5[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        C24542w5[] c24542w5Arr = (C24542w5[]) array;
        InterfaceC23367Bc[] interfaceC23367BcArr = (InterfaceC23367Bc[]) Arrays.copyOf(c24542w5Arr, c24542w5Arr.length);
        synchronized (c23392Cc) {
            CollectionsKt.m151062G(c23392Cc.f163052a, interfaceC23367BcArr);
        }
        C24235ka.f165164C.f165185s.m144020a(new C24265le(context, "io.appmetrica.analytics.modules.ads", "lsm"));
    }
}
