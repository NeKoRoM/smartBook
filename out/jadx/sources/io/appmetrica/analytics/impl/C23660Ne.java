package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ne */
/* JADX INFO: loaded from: classes3.dex */
public final class C23660Ne implements Converter {

    /* JADX INFO: renamed from: a */
    public final C23836V f163607a;

    /* JADX INFO: renamed from: b */
    public final C23684Oe f163608b;

    public C23660Ne() {
        this(new C23836V(), new C23684Oe(30));
    }

    public C23660Ne(C23836V c23836v, C23684Oe c23684Oe) {
        this.f163607a = c23836v;
        this.f163608b = c23684Oe;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23708Pe m144406a(@NonNull C23806Th c23806Th) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23806Th fromModel(@NonNull C23708Pe c23708Pe) {
        int bytesTruncated;
        C24233k8 c24233k8 = new C24233k8();
        C23806Th c23806ThFromModel = this.f163607a.fromModel(c23708Pe.f163715a);
        c24233k8.f165158a = (C23965a8) c23806ThFromModel.f163885a;
        C23548Im c23548ImMo144270a = this.f163608b.mo144270a(c23708Pe.f163716b);
        if (AbstractC24168hn.m145266a((Collection) c23548ImMo144270a.f163420a)) {
            bytesTruncated = 0;
        } else {
            c24233k8.f165159b = new C23965a8[((List) c23548ImMo144270a.f163420a).size()];
            bytesTruncated = 0;
            for (int i3 = 0; i3 < ((List) c23548ImMo144270a.f163420a).size(); i3++) {
                C23806Th c23806ThFromModel2 = this.f163607a.fromModel((C23860W) ((List) c23548ImMo144270a.f163420a).get(i3));
                c24233k8.f165159b[i3] = (C23965a8) c23806ThFromModel2.f163885a;
                bytesTruncated += c23806ThFromModel2.f163886b.getBytesTruncated();
            }
        }
        return new C23806Th(c24233k8, new C24410r3(C24410r3.m145761b(c23806ThFromModel, c23548ImMo144270a, new C24410r3(bytesTruncated))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
