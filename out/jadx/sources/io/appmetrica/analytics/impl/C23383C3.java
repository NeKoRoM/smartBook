package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.C3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C23383C3 implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24339oa f163034a;

    public C23383C3() {
        this(new C24339oa(20, 100));
    }

    @VisibleForTesting
    public C23383C3(@NonNull C24339oa c24339oa) {
        this.f163034a = c24339oa;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23806Th fromModel(@NonNull List<String> list) {
        C23548Im c23548ImMo144270a = this.f163034a.mo144270a((List<Object>) list);
        C24046d8 c24046d8 = new C24046d8();
        c24046d8.f164583a = StringUtils.getUTF8Bytes((List<String>) c23548ImMo144270a.f163420a);
        InterfaceC24436s3 interfaceC24436s3 = c23548ImMo144270a.f163421b;
        int i3 = ((C23359B4) interfaceC24436s3).f165631a;
        return new C23806Th(c24046d8, interfaceC24436s3);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final List<String> m144011a(@NonNull C23806Th c23806Th) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
