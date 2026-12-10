package com.kursx.smartbook.shared;

import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class PdfDialog_Factory implements Factory<PdfDialog> {

    /* JADX INFO: renamed from: a */
    private final Provider f117371a;

    /* JADX INFO: renamed from: b */
    private final Provider f117372b;

    /* JADX INFO: renamed from: b */
    public static PdfDialog m108381b(Router router, AnalyticsImpl analyticsImpl) {
        return new PdfDialog(router, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PdfDialog get() {
        return m108381b((Router) this.f117371a.get(), (AnalyticsImpl) this.f117372b.get());
    }
}
