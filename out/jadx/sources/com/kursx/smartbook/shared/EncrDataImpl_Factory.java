package com.kursx.smartbook.shared;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class EncrDataImpl_Factory implements Factory<EncrDataImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f117307a;

    /* JADX INFO: renamed from: b */
    public static EncrDataImpl m108274b(Context context) {
        return new EncrDataImpl(context);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EncrDataImpl get() {
        return m108274b((Context) this.f117307a.get());
    }
}
