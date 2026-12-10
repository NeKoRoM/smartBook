package com.kursx.smartbook.home.raffle;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DeepLinkViewModel_Factory implements Factory<DeepLinkViewModel> {

    /* JADX INFO: renamed from: a */
    private final Provider f110085a;

    /* JADX INFO: renamed from: b */
    public static DeepLinkViewModel m103325b(ReceiveRaffles receiveRaffles) {
        return new DeepLinkViewModel(receiveRaffles);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DeepLinkViewModel get() {
        return m103325b((ReceiveRaffles) this.f110085a.get());
    }
}
