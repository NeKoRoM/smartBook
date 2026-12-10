package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ListConverter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ck */
/* JADX INFO: loaded from: classes10.dex */
public final class C23400Ck implements ListConverter {

    /* JADX INFO: renamed from: a */
    public final C23425Dk f163068a = new C23425Dk();

    @NonNull
    /* JADX INFO: renamed from: a */
    public final List<C23450Ek> m144035a(C24044d6[] c24044d6Arr) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24044d6[] fromModel(@NonNull List<C23450Ek> list) {
        C24044d6[] c24044d6Arr = new C24044d6[list.size()];
        Iterator<C23450Ek> it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c24044d6Arr[i3] = this.f163068a.fromModel(it.next());
            i3++;
        }
        return c24044d6Arr;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
