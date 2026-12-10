package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import com.json.mediationsdk.metadata.C13781a;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vf */
/* JADX INFO: loaded from: classes2.dex */
public final class C24526vf implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24347oi f165871a;

    /* JADX INFO: renamed from: b */
    public final C24365pa f165872b;

    /* JADX INFO: renamed from: c */
    public final C24365pa f165873c;

    public C24526vf() {
        this(new C24347oi(), new C24365pa(100), new C24365pa(C13781a.f101803n));
    }

    public C24526vf(C24347oi c24347oi, C24365pa c24365pa, C24365pa c24365pa2) {
        this.f165871a = c24347oi;
        this.f165872b = c24365pa;
        this.f165873c = c24365pa2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23685Of m145913a(@NonNull C23806Th c23806Th) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23806Th fromModel(@NonNull C23685Of c23685Of) {
        C23806Th c23806ThFromModel;
        C24311n8 c24311n8 = new C24311n8();
        C23548Im c23548ImMo144270a = this.f165872b.mo144270a(c23685Of.f163654a);
        c24311n8.f165394a = StringUtils.getUTF8Bytes((String) c23548ImMo144270a.f163420a);
        C23548Im c23548ImMo144270a2 = this.f165873c.mo144270a(c23685Of.f163655b);
        c24311n8.f165395b = StringUtils.getUTF8Bytes((String) c23548ImMo144270a2.f163420a);
        C24451si c24451si = c23685Of.f163656c;
        if (c24451si != null) {
            c23806ThFromModel = this.f165871a.fromModel(c24451si);
            c24311n8.f165396c = (C24337o8) c23806ThFromModel.f163885a;
        } else {
            c23806ThFromModel = null;
        }
        return new C23806Th(c24311n8, new C24410r3(C24410r3.m145761b(c23548ImMo144270a, c23548ImMo144270a2, c23806ThFromModel)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
