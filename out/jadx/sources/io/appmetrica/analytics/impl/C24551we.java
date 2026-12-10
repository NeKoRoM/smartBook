package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.we */
/* JADX INFO: loaded from: classes6.dex */
public final class C24551we implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23540Ie f165911a;

    /* JADX INFO: renamed from: b */
    public final C24421re f165912b;

    public C24551we() {
        this(new C23540Ie(), new C24421re());
    }

    public C24551we(C23540Ie c23540Ie, C24421re c24421re) {
        this.f165911a = c23540Ie;
        this.f165912b = c24421re;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23444Ee fromModel(@NonNull C24499ue c24499ue) {
        C23444Ee c23444Ee = new C23444Ee();
        c23444Ee.f163171a = this.f165911a.fromModel(c24499ue.f165828a);
        c23444Ee.f163172b = new C23419De[c24499ue.f165829b.size()];
        Iterator<C24473te> it = c24499ue.f165829b.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c23444Ee.f163172b[i3] = this.f165912b.fromModel(it.next());
            i3++;
        }
        return c23444Ee;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24499ue toModel(@NonNull C23444Ee c23444Ee) {
        ArrayList arrayList = new ArrayList(c23444Ee.f163172b.length);
        for (C23419De c23419De : c23444Ee.f163172b) {
            arrayList.add(this.f165912b.toModel(c23419De));
        }
        C23394Ce c23394Ce = c23444Ee.f163171a;
        return new C24499ue(c23394Ce == null ? this.f165911a.toModel(new C23394Ce()) : this.f165911a.toModel(c23394Ce), arrayList);
    }
}
