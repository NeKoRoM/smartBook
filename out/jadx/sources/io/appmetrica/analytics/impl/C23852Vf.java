package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Vf */
/* JADX INFO: loaded from: classes6.dex */
public final class C23852Vf implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23377Bm f163956a;

    /* JADX INFO: renamed from: b */
    public final C23812U f163957b;

    /* JADX INFO: renamed from: c */
    public final C24231k6 f163958c;

    /* JADX INFO: renamed from: d */
    public final C23400Ck f163959d;

    /* JADX INFO: renamed from: e */
    public final C23946Zd f163960e;

    /* JADX INFO: renamed from: f */
    public final C23971ae f163961f;

    public C23852Vf() {
        this(new C23377Bm(), new C23812U(new C24481tm()), new C24231k6(), new C23400Ck(), new C23946Zd(), new C23971ae());
    }

    public C23852Vf(C23377Bm c23377Bm, C23812U c23812u, C24231k6 c24231k6, C23400Ck c23400Ck, C23946Zd c23946Zd, C23971ae c23971ae) {
        this.f163956a = c23377Bm;
        this.f163957b = c23812u;
        this.f163958c = c24231k6;
        this.f163959d = c23400Ck;
        this.f163960e = c23946Zd;
        this.f163961f = c23971ae;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23828Uf m144668a(@NonNull C23990b6 c23990b6) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23990b6 fromModel(@NonNull C23828Uf c23828Uf) {
        C23990b6 c23990b6 = new C23990b6();
        c23990b6.f164404f = StringUtils.correctIllFormedString((String) WrapUtils.getOrDefault(c23828Uf.f163909a, c23990b6.f164404f));
        C23644Mm c23644Mm = c23828Uf.f163910b;
        if (c23644Mm != null) {
            C23402Cm c23402Cm = c23644Mm.f163586a;
            if (c23402Cm != null) {
                c23990b6.f164399a = this.f163956a.fromModel(c23402Cm);
            }
            C23788T c23788t = c23644Mm.f163587b;
            if (c23788t != null) {
                c23990b6.f164400b = this.f163957b.fromModel(c23788t);
            }
            List<C23450Ek> list = c23644Mm.f163588c;
            if (list != null) {
                c23990b6.f164403e = this.f163959d.fromModel(list);
            }
            c23990b6.f164401c = (String) WrapUtils.getOrDefault(c23644Mm.f163592g, c23990b6.f164401c);
            c23990b6.f164402d = this.f163958c.m144218a(c23644Mm.f163593h);
            if (!TextUtils.isEmpty(c23644Mm.f163589d)) {
                c23990b6.f164407i = this.f163960e.fromModel(c23644Mm.f163589d);
            }
            if (!TextUtils.isEmpty(c23644Mm.f163590e)) {
                c23990b6.f164408j = c23644Mm.f163590e.getBytes();
            }
            if (!AbstractC24168hn.m145267a(c23644Mm.f163591f)) {
                c23990b6.f164409k = this.f163961f.fromModel(c23644Mm.f163591f);
            }
        }
        return c23990b6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
