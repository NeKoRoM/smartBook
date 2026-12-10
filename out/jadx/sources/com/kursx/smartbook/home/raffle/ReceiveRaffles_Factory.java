package com.kursx.smartbook.home.raffle;

import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ReceiveRaffles_Factory implements Factory<ReceiveRaffles> {

    /* JADX INFO: renamed from: a */
    private final Provider f110116a;

    /* JADX INFO: renamed from: b */
    private final Provider f110117b;

    /* JADX INFO: renamed from: c */
    private final Provider f110118c;

    /* JADX INFO: renamed from: b */
    public static ReceiveRaffles m103352b(Preferences preferences, RafflesRepository rafflesRepository, Provider provider) {
        return new ReceiveRaffles(preferences, rafflesRepository, provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReceiveRaffles get() {
        return m103352b((Preferences) this.f110116a.get(), (RafflesRepository) this.f110117b.get(), this.f110118c);
    }
}
