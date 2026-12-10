package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v6 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24517v6 implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23852Vf f165860a;

    public C24517v6() {
        this(new C23852Vf());
    }

    public C24517v6(C23852Vf c23852Vf) {
        this.f165860a = c23852Vf;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23990b6 fromModel(@NonNull C24491u6 c24491u6) {
        C23990b6 c23990b6FromModel = this.f165860a.fromModel(c24491u6.f165814a);
        c23990b6FromModel.f164405g = 1;
        C23963a6 c23963a6 = new C23963a6();
        c23990b6FromModel.f164406h = c23963a6;
        c23963a6.f164341a = StringUtils.correctIllFormedString(c24491u6.f165815b);
        return c23990b6FromModel;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24491u6 m145912a(@NonNull C23990b6 c23990b6) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
