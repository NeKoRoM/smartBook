package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gb */
/* JADX INFO: loaded from: classes4.dex */
public final class C24129gb implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24575xc f164873a;

    public C24129gb() {
        this(new C24575xc(new C23668Nm()));
    }

    public C24129gb(C24575xc c24575xc) {
        this.f164873a = c24575xc;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23644Mm m145202a(@NonNull byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final byte[] fromModel(@NonNull C23644Mm c23644Mm) {
        return MessageNano.toByteArray((MessageNano) this.f164873a.f165960a.fromModel(c23644Mm));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
