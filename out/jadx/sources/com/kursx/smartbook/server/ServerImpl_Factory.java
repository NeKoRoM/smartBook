package com.kursx.smartbook.server;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerImpl_Factory implements Factory<ServerImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f114558a;

    /* JADX INFO: renamed from: b */
    private final Provider f114559b;

    /* JADX INFO: renamed from: c */
    private final Provider f114560c;

    /* JADX INFO: renamed from: d */
    private final Provider f114561d;

    /* JADX INFO: renamed from: e */
    private final Provider f114562e;

    /* JADX INFO: renamed from: f */
    private final Provider f114563f;

    /* JADX INFO: renamed from: g */
    private final Provider f114564g;

    /* JADX INFO: renamed from: h */
    private final Provider f114565h;

    /* JADX INFO: renamed from: i */
    private final Provider f114566i;

    /* JADX INFO: renamed from: b */
    public static ServerImpl m106108b(Context context, StringResource stringResource, NetworkManager networkManager, Preferences preferences, Backends backends, TranslatorApiProvider translatorApiProvider, AnalyticsImpl analyticsImpl, FirebaseRemoteConfig firebaseRemoteConfig, PurchasesChecker purchasesChecker) {
        return new ServerImpl(context, stringResource, networkManager, preferences, backends, translatorApiProvider, analyticsImpl, firebaseRemoteConfig, purchasesChecker);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ServerImpl get() {
        return m106108b((Context) this.f114558a.get(), (StringResource) this.f114559b.get(), (NetworkManager) this.f114560c.get(), (Preferences) this.f114561d.get(), (Backends) this.f114562e.get(), (TranslatorApiProvider) this.f114563f.get(), (AnalyticsImpl) this.f114564g.get(), (FirebaseRemoteConfig) this.f114565h.get(), (PurchasesChecker) this.f114566i.get());
    }
}
