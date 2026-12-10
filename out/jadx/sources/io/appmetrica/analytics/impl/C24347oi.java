package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.oi */
/* JADX INFO: loaded from: classes2.dex */
public final class C24347oi implements Converter {

    /* JADX INFO: renamed from: a */
    public final C23635Md f165484a;

    /* JADX INFO: renamed from: b */
    public final C23383C3 f165485b;

    /* JADX INFO: renamed from: c */
    public final C24365pa f165486c;

    /* JADX INFO: renamed from: d */
    public final C24365pa f165487d;

    public C24347oi() {
        this(new C23635Md(), new C23383C3(), new C24365pa(100), new C24365pa(1000));
    }

    public C24347oi(C23635Md c23635Md, C23383C3 c23383c3, C24365pa c24365pa, C24365pa c24365pa2) {
        this.f165484a = c23635Md;
        this.f165485b = c23383c3;
        this.f165486c = c24365pa;
        this.f165487d = c24365pa2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23806Th fromModel(@NonNull C24451si c24451si) {
        C23806Th c23806ThM144010a;
        C24337o8 c24337o8 = new C24337o8();
        C23548Im c23548ImMo144270a = this.f165486c.mo144270a(c24451si.f165708a);
        c24337o8.f165463a = StringUtils.getUTF8Bytes((String) c23548ImMo144270a.f163420a);
        List<String> list = c24451si.f165709b;
        C23806Th c23806ThM144386a = null;
        if (list != null) {
            c23806ThM144010a = this.f165485b.fromModel(list);
            c24337o8.f165464b = (C24046d8) c23806ThM144010a.f163885a;
        } else {
            c23806ThM144010a = null;
        }
        C23548Im c23548ImMo144270a2 = this.f165487d.mo144270a(c24451si.f165710c);
        c24337o8.f165465c = StringUtils.getUTF8Bytes((String) c23548ImMo144270a2.f163420a);
        Map<String, String> map = c24451si.f165711d;
        if (map != null) {
            c23806ThM144386a = this.f165484a.fromModel(map);
            c24337o8.f165466d = (C24207j8) c23806ThM144386a.f163885a;
        }
        return new C23806Th(c24337o8, new C24410r3(C24410r3.m145761b(c23548ImMo144270a, c23806ThM144010a, c23548ImMo144270a2, c23806ThM144386a)));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24451si m145634a(@NonNull C23806Th c23806Th) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
