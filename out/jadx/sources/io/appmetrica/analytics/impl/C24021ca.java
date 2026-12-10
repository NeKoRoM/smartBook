package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ca */
/* JADX INFO: loaded from: classes8.dex */
public final class C24021ca implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final AbstractC23515Hd f164519a;

    public C24021ca() {
        this(new C23809Tk());
    }

    public C24021ca(C23809Tk c23809Tk) {
        this.f164519a = c23809Tk;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24480tl fromModel(@NonNull C24619z4 c24619z4) {
        C24480tl c24480tl = new C24480tl();
        c24480tl.f165788b = c24619z4.f166051b;
        c24480tl.f165787a = c24619z4.f166050a;
        c24480tl.f165789c = c24619z4.f166052c;
        c24480tl.f165790d = c24619z4.f166053d;
        c24480tl.f165791e = c24619z4.f166054e;
        c24480tl.f165792f = this.f164519a.m144218a(c24619z4.f166055f);
        return c24480tl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24619z4 toModel(@NonNull C24480tl c24480tl) {
        C24567x4 c24567x4 = new C24567x4();
        c24567x4.f165938d = c24480tl.f165790d;
        c24567x4.f165937c = c24480tl.f165789c;
        c24567x4.f165936b = c24480tl.f165788b;
        c24567x4.f165935a = c24480tl.f165787a;
        c24567x4.f165939e = c24480tl.f165791e;
        c24567x4.f165940f = this.f164519a.m144219a(c24480tl.f165792f);
        return new C24619z4(c24567x4);
    }
}
