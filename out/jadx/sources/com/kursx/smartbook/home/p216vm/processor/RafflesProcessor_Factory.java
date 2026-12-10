package com.kursx.smartbook.home.p216vm.processor;

import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.home.raffle.ParticipateRaffle;
import com.kursx.smartbook.home.raffle.ReceiveRaffles;
import com.kursx.smartbook.home.raffle.RemoveRaffle;
import com.kursx.smartbook.home.raffle.SavedRaffles;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RafflesProcessor_Factory implements Factory<RafflesProcessor> {

    /* JADX INFO: renamed from: a */
    private final Provider f110442a;

    /* JADX INFO: renamed from: b */
    private final Provider f110443b;

    /* JADX INFO: renamed from: c */
    private final Provider f110444c;

    /* JADX INFO: renamed from: d */
    private final Provider f110445d;

    /* JADX INFO: renamed from: e */
    private final Provider f110446e;

    /* JADX INFO: renamed from: f */
    private final Provider f110447f;

    /* JADX INFO: renamed from: g */
    private final Provider f110448g;

    /* JADX INFO: renamed from: h */
    private final Provider f110449h;

    /* JADX INFO: renamed from: i */
    private final Provider f110450i;

    /* JADX INFO: renamed from: j */
    private final Provider f110451j;

    /* JADX INFO: renamed from: b */
    public static RafflesProcessor m103550b(SavedRaffles savedRaffles, ParticipateRaffle participateRaffle, RemoveRaffle removeRaffle, ReceiveRaffles receiveRaffles, Preferences preferences, RemoteConfig remoteConfig, RegionManagerImpl regionManagerImpl, PurchasesChecker purchasesChecker, Router router, Profile profile) {
        return new RafflesProcessor(savedRaffles, participateRaffle, removeRaffle, receiveRaffles, preferences, remoteConfig, regionManagerImpl, purchasesChecker, router, profile);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RafflesProcessor get() {
        return m103550b((SavedRaffles) this.f110442a.get(), (ParticipateRaffle) this.f110443b.get(), (RemoveRaffle) this.f110444c.get(), (ReceiveRaffles) this.f110445d.get(), (Preferences) this.f110446e.get(), (RemoteConfig) this.f110447f.get(), (RegionManagerImpl) this.f110448g.get(), (PurchasesChecker) this.f110449h.get(), (Router) this.f110450i.get(), (Profile) this.f110451j.get());
    }
}
