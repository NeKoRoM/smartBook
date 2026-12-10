package com.kursx.smartbook.shared;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class LanguageStorage_Factory implements Factory<LanguageStorage> {

    /* JADX INFO: renamed from: a */
    private final Provider f117353a;

    /* JADX INFO: renamed from: b */
    private final Provider f117354b;

    /* JADX INFO: renamed from: b */
    public static LanguageStorage m108352b(Context context, AnalyticsImpl analyticsImpl) {
        return new LanguageStorage(context, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LanguageStorage get() {
        return m108352b((Context) this.f117353a.get(), (AnalyticsImpl) this.f117354b.get());
    }
}
