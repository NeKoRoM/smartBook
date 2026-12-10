package com.kursx.smartbook.shared;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class StringResourceImpl_Factory implements Factory<StringResourceImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f117998a;

    /* JADX INFO: renamed from: b */
    public static StringResourceImpl m108512b(Context context) {
        return new StringResourceImpl(context);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public StringResourceImpl get() {
        return m108512b((Context) this.f117998a.get());
    }
}
