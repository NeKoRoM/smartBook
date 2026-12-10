package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Bm */
/* JADX INFO: loaded from: classes9.dex */
public final class C23377Bm implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23400Ck f163014a;

    public C23377Bm() {
        this(new C23400Ck());
    }

    public C23377Bm(C23400Ck c23400Ck) {
        this.f163014a = c23400Ck;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23402Cm m143997a(@NonNull C24097f6 c24097f6) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24097f6 fromModel(@NonNull C23402Cm c23402Cm) {
        C24097f6 c24097f6 = new C24097f6();
        c24097f6.f164769a = (String) WrapUtils.getOrDefault(c23402Cm.f163071a, "");
        c24097f6.f164770b = StringUtils.correctIllFormedString((String) WrapUtils.getOrDefault(c23402Cm.f163072b, ""));
        List<C23450Ek> list = c23402Cm.f163073c;
        if (list != null) {
            c24097f6.f164771c = this.f163014a.fromModel(list);
        }
        C23402Cm c23402Cm2 = c23402Cm.f163074d;
        if (c23402Cm2 != null) {
            c24097f6.f164772d = fromModel(c23402Cm2);
        }
        List list2 = c23402Cm.f163075e;
        int i3 = 0;
        if (list2 == null) {
            c24097f6.f164773e = new C24097f6[0];
        } else {
            c24097f6.f164773e = new C24097f6[list2.size()];
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                c24097f6.f164773e[i3] = fromModel((C23402Cm) it.next());
                i3++;
            }
        }
        return c24097f6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
