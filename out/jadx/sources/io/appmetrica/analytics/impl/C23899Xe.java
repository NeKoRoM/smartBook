package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Xe */
/* JADX INFO: loaded from: classes14.dex */
public final class C23899Xe implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24339oa f164144a;

    public C23899Xe() {
        this(new C24339oa(20, 100));
    }

    @VisibleForTesting
    public C23899Xe(@NonNull C24339oa c24339oa) {
        this.f164144a = c24339oa;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23806Th fromModel(@NonNull List<String> list) {
        C23548Im c23548ImMo144270a = this.f164144a.mo144270a((List<Object>) list);
        List list2 = (List) c23548ImMo144270a.f163420a;
        C24285m8[] c24285m8Arr = new C24285m8[0];
        if (list2 != null) {
            c24285m8Arr = new C24285m8[list2.size()];
            for (int i3 = 0; i3 < list2.size(); i3++) {
                C24285m8 c24285m8 = new C24285m8();
                c24285m8Arr[i3] = c24285m8;
                c24285m8.f165316a = StringUtils.getUTF8Bytes((String) list2.get(i3));
            }
        }
        c23548ImMo144270a.f163421b.getBytesTruncated();
        return new C23806Th(c24285m8Arr, c23548ImMo144270a.f163421b);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final List<String> m144728a(@NonNull C23806Th c23806Th) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
