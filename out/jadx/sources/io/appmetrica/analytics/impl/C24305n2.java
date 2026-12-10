package io.appmetrica.analytics.impl;

import android.util.Pair;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n2 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24305n2 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24279m2 toModel(@NonNull C24350ol c24350ol) {
        ArrayList arrayList = new ArrayList();
        for (C24324nl c24324nl : c24350ol.f165493a) {
            String str = c24324nl.f165437a;
            C24298ml c24298ml = c24324nl.f165438b;
            arrayList.add(new Pair(str, c24298ml == null ? null : new C24253l2(c24298ml.f165359a)));
        }
        return new C24279m2(arrayList);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24350ol fromModel(@NonNull C24279m2 c24279m2) {
        C24298ml c24298ml;
        C24350ol c24350ol = new C24350ol();
        c24350ol.f165493a = new C24324nl[c24279m2.f165292a.size()];
        for (int i3 = 0; i3 < c24279m2.f165292a.size(); i3++) {
            C24324nl c24324nl = new C24324nl();
            Pair pair = (Pair) c24279m2.f165292a.get(i3);
            c24324nl.f165437a = (String) pair.first;
            if (pair.second != null) {
                c24324nl.f165438b = new C24298ml();
                C24253l2 c24253l2 = (C24253l2) pair.second;
                if (c24253l2 == null) {
                    c24298ml = null;
                } else {
                    C24298ml c24298ml2 = new C24298ml();
                    c24298ml2.f165359a = c24253l2.f165245a;
                    c24298ml = c24298ml2;
                }
                c24324nl.f165438b = c24298ml;
            }
            c24350ol.f165493a[i3] = c24324nl;
        }
        return c24350ol;
    }
}
