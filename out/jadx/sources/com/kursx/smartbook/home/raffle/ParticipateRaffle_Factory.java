package com.kursx.smartbook.home.raffle;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ParticipateRaffle_Factory implements Factory<ParticipateRaffle> {

    /* JADX INFO: renamed from: a */
    private final Provider f110093a;

    /* JADX INFO: renamed from: b */
    public static ParticipateRaffle m103333b(RafflesRepository rafflesRepository) {
        return new ParticipateRaffle(rafflesRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ParticipateRaffle get() {
        return m103333b((RafflesRepository) this.f110093a.get());
    }
}
