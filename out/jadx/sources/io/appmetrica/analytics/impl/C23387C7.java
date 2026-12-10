package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.clientcomponents.ClientComponentsInitializer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.C7 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23387C7 implements ClientComponentsInitializer {

    /* JADX INFO: renamed from: a */
    public final List f163051a = CollectionsKt.m151045q("io.appmetrica.analytics.adrevenue.admob.v23.internal.AdMobClientModuleEntryPoint", "io.appmetrica.analytics.adrevenue.applovin.v12.internal.AppLovinClientModuleEntryPoint", "io.appmetrica.analytics.adrevenue.fyber.v3.internal.FyberClientModuleEntryPoint", "io.appmetrica.analytics.adrevenue.ironsource.v7.internal.IronSourceClientModuleEntryPoint", "io.appmetrica.analytics.apphud.internal.ApphudClientModuleEntryPoint");

    @Override // io.appmetrica.analytics.coreapi.internal.clientcomponents.ClientComponentsInitializer
    public final void onCreate() {
        if (C24385q4.m145682i().f165550a.m144638c()) {
            C23392Cc c23392Cc = C24385q4.m145682i().f165562m;
            List list = this.f163051a;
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
        }
    }
}
