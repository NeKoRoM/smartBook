package com.kursx.smartbook.sharing;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class SharingFragment_MembersInjector implements MembersInjector<SharingFragment> {
    /* JADX INFO: renamed from: a */
    public static void m109091a(SharingFragment sharingFragment, AnalyticsImpl analyticsImpl) {
        sharingFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m109092b(SharingFragment sharingFragment, Api api) {
        sharingFragment.api = api;
    }

    /* JADX INFO: renamed from: c */
    public static void m109093c(SharingFragment sharingFragment, Backends backends) {
        sharingFragment.backends = backends;
    }

    /* JADX INFO: renamed from: d */
    public static void m109094d(SharingFragment sharingFragment, EncrDataImpl encrDataImpl) {
        sharingFragment.encrData = encrDataImpl;
    }

    /* JADX INFO: renamed from: e */
    public static void m109095e(SharingFragment sharingFragment, Preferences preferences) {
        sharingFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: f */
    public static void m109096f(SharingFragment sharingFragment, Profile profile) {
        sharingFragment.profile = profile;
    }

    /* JADX INFO: renamed from: g */
    public static void m109097g(SharingFragment sharingFragment, PurchasesChecker purchasesChecker) {
        sharingFragment.purchaseChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: h */
    public static void m109098h(SharingFragment sharingFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        sharingFragment.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: i */
    public static void m109099i(SharingFragment sharingFragment, Server server) {
        sharingFragment.com.ironsource.zk.a java.lang.String = server;
    }
}
