package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Te */
/* JADX INFO: loaded from: classes3.dex */
public final class C23803Te implements Converter {

    /* JADX INFO: renamed from: a */
    public final C23635Md f163877a;

    /* JADX INFO: renamed from: b */
    public final C23660Ne f163878b;

    /* JADX INFO: renamed from: c */
    public final C23383C3 f163879c;

    /* JADX INFO: renamed from: d */
    public final C23899Xe f163880d;

    /* JADX INFO: renamed from: e */
    public final C24365pa f163881e;

    /* JADX INFO: renamed from: f */
    public final C24365pa f163882f;

    public C23803Te() {
        this(new C23635Md(), new C23660Ne(), new C23383C3(), new C23899Xe(), new C24365pa(100), new C24365pa(1000));
    }

    public C23803Te(C23635Md c23635Md, C23660Ne c23660Ne, C23383C3 c23383c3, C23899Xe c23899Xe, C24365pa c24365pa, C24365pa c24365pa2) {
        this.f163877a = c23635Md;
        this.f163878b = c23660Ne;
        this.f163879c = c23383c3;
        this.f163880d = c23899Xe;
        this.f163881e = c24365pa;
        this.f163882f = c24365pa2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23806Th fromModel(@NonNull C23875We c23875We) {
        C23806Th c23806ThFromModel;
        C23806Th c23806ThFromModel2;
        C23806Th c23806ThM144407a;
        C23806Th c23806ThM144407a2;
        C24259l8 c24259l8 = new C24259l8();
        C23548Im c23548ImMo144270a = this.f163881e.mo144270a(c23875We.f164077a);
        c24259l8.f165262a = StringUtils.getUTF8Bytes((String) c23548ImMo144270a.f163420a);
        C23548Im c23548ImMo144270a2 = this.f163882f.mo144270a(c23875We.f164078b);
        c24259l8.f165263b = StringUtils.getUTF8Bytes((String) c23548ImMo144270a2.f163420a);
        List<String> list = c23875We.f164079c;
        C23806Th c23806ThFromModel3 = null;
        if (list != null) {
            c23806ThFromModel = this.f163879c.fromModel(list);
            c24259l8.f165264c = (C24046d8) c23806ThFromModel.f163885a;
        } else {
            c23806ThFromModel = null;
        }
        Map<String, String> map = c23875We.f164080d;
        if (map != null) {
            c23806ThFromModel2 = this.f163877a.fromModel(map);
            c24259l8.f165265d = (C24207j8) c23806ThFromModel2.f163885a;
        } else {
            c23806ThFromModel2 = null;
        }
        C23708Pe c23708Pe = c23875We.f164081e;
        if (c23708Pe != null) {
            c23806ThM144407a = this.f163878b.fromModel(c23708Pe);
            c24259l8.f165266e = (C24233k8) c23806ThM144407a.f163885a;
        } else {
            c23806ThM144407a = null;
        }
        C23708Pe c23708Pe2 = c23875We.f164082f;
        if (c23708Pe2 != null) {
            c23806ThM144407a2 = this.f163878b.fromModel(c23708Pe2);
            c24259l8.f165267f = (C24233k8) c23806ThM144407a2.f163885a;
        } else {
            c23806ThM144407a2 = null;
        }
        List<String> list2 = c23875We.f164083g;
        if (list2 != null) {
            c23806ThFromModel3 = this.f163880d.fromModel(list2);
            c24259l8.f165268g = (C24285m8[]) c23806ThFromModel3.f163885a;
        }
        return new C23806Th(c24259l8, new C24410r3(C24410r3.m145761b(c23548ImMo144270a, c23548ImMo144270a2, c23806ThFromModel, c23806ThFromModel2, c23806ThM144407a, c23806ThM144407a2, c23806ThFromModel3)));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23875We m144627a(@NonNull C23806Th c23806Th) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
