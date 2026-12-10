package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.U */
/* JADX INFO: loaded from: classes4.dex */
public final class C23812U implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C24481tm f163893a;

    public C23812U(@NonNull C24481tm c24481tm) {
        this.f163893a = c24481tm;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23788T m144631a(@NonNull C23842V5 c23842v5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23842V5 fromModel(@NonNull C23788T c23788t) {
        C23842V5 c23842v5 = new C23842V5();
        C24455sm c24455sm = c23788t.f163849a;
        if (c24455sm != null) {
            c23842v5.f163942a = this.f163893a.fromModel(c24455sm);
        }
        c23842v5.f163943b = new C24070e6[c23788t.f163850b.size()];
        Iterator it = c23788t.f163850b.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c23842v5.f163943b[i3] = this.f163893a.fromModel((C24455sm) it.next());
            i3++;
        }
        String str = c23788t.f163851c;
        if (str != null) {
            c23842v5.f163944c = str;
        }
        return c23842v5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
