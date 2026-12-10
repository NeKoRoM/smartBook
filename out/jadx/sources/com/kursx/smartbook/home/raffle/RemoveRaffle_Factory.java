package com.kursx.smartbook.home.raffle;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RemoveRaffle_Factory implements Factory<RemoveRaffle> {

    /* JADX INFO: renamed from: a */
    private final Provider f110120a;

    /* JADX INFO: renamed from: b */
    public static RemoveRaffle m103357b(RafflesRepository rafflesRepository) {
        return new RemoveRaffle(rafflesRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RemoveRaffle get() {
        return m103357b((RafflesRepository) this.f110120a.get());
    }
}
