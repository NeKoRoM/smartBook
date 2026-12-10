package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Nm */
/* JADX INFO: loaded from: classes6.dex */
public final class C23668Nm implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23377Bm f163629a;

    /* JADX INFO: renamed from: b */
    public final C23812U f163630b;

    /* JADX INFO: renamed from: c */
    public final C24231k6 f163631c;

    /* JADX INFO: renamed from: d */
    public final C23400Ck f163632d;

    /* JADX INFO: renamed from: e */
    public final C23946Zd f163633e;

    /* JADX INFO: renamed from: f */
    public final C23971ae f163634f;

    public C23668Nm() {
        this(new C23377Bm(), new C23812U(new C24481tm()), new C24231k6(), new C23400Ck(), new C23946Zd(), new C23971ae());
    }

    public C23668Nm(C23377Bm c23377Bm, C23812U c23812u, C24231k6 c24231k6, C23400Ck c23400Ck, C23946Zd c23946Zd, C23971ae c23971ae) {
        this.f163630b = c23812u;
        this.f163629a = c23377Bm;
        this.f163631c = c24231k6;
        this.f163632d = c23400Ck;
        this.f163633e = c23946Zd;
        this.f163634f = c23971ae;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23644Mm m144423a(@NonNull C23938Z5 c23938z5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23938Z5 fromModel(@NonNull C23644Mm c23644Mm) {
        C23938Z5 c23938z5 = new C23938Z5();
        C23402Cm c23402Cm = c23644Mm.f163586a;
        if (c23402Cm != null) {
            c23938z5.f164248a = this.f163629a.fromModel(c23402Cm);
        }
        C23788T c23788t = c23644Mm.f163587b;
        if (c23788t != null) {
            c23938z5.f164249b = this.f163630b.fromModel(c23788t);
        }
        List<C23450Ek> list = c23644Mm.f163588c;
        if (list != null) {
            c23938z5.f164252e = this.f163632d.fromModel(list);
        }
        String str = c23644Mm.f163592g;
        if (str != null) {
            c23938z5.f164250c = str;
        }
        c23938z5.f164251d = this.f163631c.m144218a(c23644Mm.f163593h);
        if (!TextUtils.isEmpty(c23644Mm.f163589d)) {
            c23938z5.f164255h = this.f163633e.fromModel(c23644Mm.f163589d);
        }
        if (!TextUtils.isEmpty(c23644Mm.f163590e)) {
            c23938z5.f164256i = c23644Mm.f163590e.getBytes();
        }
        if (!AbstractC24168hn.m145267a(c23644Mm.f163591f)) {
            c23938z5.f164257j = this.f163634f.fromModel(c23644Mm.f163591f);
        }
        return c23938z5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
