package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Dk */
/* JADX INFO: loaded from: classes10.dex */
public final class C23425Dk implements ProtobufConverter {
    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23450Ek m144082a(@NonNull C24044d6 c24044d6) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24044d6 fromModel(@NonNull C23450Ek c23450Ek) {
        C24044d6 c24044d6 = new C24044d6();
        c24044d6.f164575a = (String) WrapUtils.getOrDefault(c23450Ek.f163202a, c24044d6.f164575a);
        c24044d6.f164576b = (String) WrapUtils.getOrDefault(c23450Ek.f163203b, c24044d6.f164576b);
        c24044d6.f164577c = ((Integer) WrapUtils.getOrDefault(c23450Ek.f163204c, Integer.valueOf(c24044d6.f164577c))).intValue();
        c24044d6.f164580f = ((Integer) WrapUtils.getOrDefault(c23450Ek.f163205d, Integer.valueOf(c24044d6.f164580f))).intValue();
        c24044d6.f164578d = (String) WrapUtils.getOrDefault(c23450Ek.f163206e, c24044d6.f164578d);
        c24044d6.f164579e = ((Boolean) WrapUtils.getOrDefault(c23450Ek.f163207f, Boolean.valueOf(c24044d6.f164579e))).booleanValue();
        return c24044d6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
