package com.kursx.smartbook.ads;

import androidx.fragment.app.FragmentActivity;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class IronSourceAds_Factory implements Factory<IronSourceAds> {

    /* JADX INFO: renamed from: a */
    private final Provider f105690a;

    /* JADX INFO: renamed from: b */
    private final Provider f105691b;

    /* JADX INFO: renamed from: b */
    public static IronSourceAds m100089b(FragmentActivity fragmentActivity, Ads ads) {
        return new IronSourceAds(fragmentActivity, ads);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public IronSourceAds get() {
        return m100089b((FragmentActivity) this.f105690a.get(), (Ads) this.f105691b.get());
    }
}
