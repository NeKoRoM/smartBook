package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.L8 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23606L8 implements ProtobufConverter {
    /* JADX INFO: renamed from: a */
    public static C24390q9 m144345a(C23582K8 c23582k8) {
        C24390q9 c24390q9 = new C24390q9();
        c24390q9.f165576d = new int[c23582k8.f163489b.size()];
        Iterator it = c23582k8.f163489b.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c24390q9.f165576d[i3] = ((Integer) it.next()).intValue();
            i3++;
        }
        c24390q9.f165575c = c23582k8.f163491d;
        c24390q9.f165574b = c23582k8.f163490c;
        c24390q9.f165573a = c23582k8.f163488a;
        return c24390q9;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final /* bridge */ /* synthetic */ Object fromModel(Object obj) {
        return m144345a((C23582K8) obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        C24390q9 c24390q9 = (C24390q9) obj;
        return new C23582K8(c24390q9.f165573a, c24390q9.f165574b, c24390q9.f165575c, CollectionUtils.hashSetFromIntArray(c24390q9.f165576d));
    }
}
