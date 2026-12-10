package com.google.firebase.crashlytics;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponentDeferredProxy;
import com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy;
import com.google.firebase.crashlytics.internal.common.AppData;
import com.google.firebase.crashlytics.internal.common.BuildIdInfo;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.CrashlyticsAppQualitySessionsSubscriber;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.common.DataCollectionArbiter;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.settings.SettingsController;
import com.google.firebase.inject.Deferred;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseCrashlytics {

    /* JADX INFO: renamed from: a */
    final CrashlyticsCore f89098a;

    private FirebaseCrashlytics(CrashlyticsCore crashlyticsCore) {
        this.f89098a = crashlyticsCore;
    }

    /* JADX INFO: renamed from: b */
    public static FirebaseCrashlytics m82667b() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) FirebaseApp.m82267l().m82278j(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    /* JADX INFO: renamed from: c */
    static FirebaseCrashlytics m82668c(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, Deferred deferred, Deferred deferred2, Deferred deferred3, ExecutorService executorService, ExecutorService executorService2) {
        Context contextM82279k = firebaseApp.m82279k();
        String packageName = contextM82279k.getPackageName();
        Logger.m82701f().m82706g("Initializing Firebase Crashlytics " + CrashlyticsCore.m82863m() + " for " + packageName);
        CrashlyticsWorkers crashlyticsWorkers = new CrashlyticsWorkers(executorService, executorService2);
        FileStore fileStore = new FileStore(contextM82279k);
        DataCollectionArbiter dataCollectionArbiter = new DataCollectionArbiter(firebaseApp);
        IdManager idManager = new IdManager(contextM82279k, packageName, firebaseInstallationsApi, dataCollectionArbiter);
        CrashlyticsNativeComponentDeferredProxy crashlyticsNativeComponentDeferredProxy = new CrashlyticsNativeComponentDeferredProxy(deferred);
        AnalyticsDeferredProxy analyticsDeferredProxy = new AnalyticsDeferredProxy(deferred2);
        CrashlyticsAppQualitySessionsSubscriber crashlyticsAppQualitySessionsSubscriber = new CrashlyticsAppQualitySessionsSubscriber(dataCollectionArbiter, fileStore);
        FirebaseSessionsDependencies.m86792e(crashlyticsAppQualitySessionsSubscriber);
        CrashlyticsCore crashlyticsCore = new CrashlyticsCore(firebaseApp, idManager, crashlyticsNativeComponentDeferredProxy, dataCollectionArbiter, analyticsDeferredProxy.m82659e(), analyticsDeferredProxy.m82658d(), fileStore, crashlyticsAppQualitySessionsSubscriber, new RemoteConfigDeferredProxy(deferred3), crashlyticsWorkers);
        String strM82307c = firebaseApp.m82281n().m82307c();
        String strM82764m = CommonUtils.m82764m(contextM82279k);
        List<BuildIdInfo> listM82761j = CommonUtils.m82761j(contextM82279k);
        Logger.m82701f().m82702b("Mapping file ID is: " + strM82764m);
        for (BuildIdInfo buildIdInfo : listM82761j) {
            Logger.m82701f().m82702b(String.format("Build id for %s on %s: %s", buildIdInfo.m82740c(), buildIdInfo.m82738a(), buildIdInfo.m82739b()));
        }
        try {
            AppData appDataM82724a = AppData.m82724a(contextM82279k, idManager, strM82307c, strM82764m, listM82761j, new DevelopmentPlatformProvider(contextM82279k));
            Logger.m82701f().m82708i("Installer package name is: " + appDataM82724a.f89133d);
            SettingsController settingsControllerM83649l = SettingsController.m83649l(contextM82279k, strM82307c, idManager, new HttpRequestFactory(), appDataM82724a.f89135f, appDataM82724a.f89136g, fileStore, dataCollectionArbiter);
            settingsControllerM83649l.m83657o(crashlyticsWorkers).addOnFailureListener(new OnFailureListener() { // from class: com.google.firebase.crashlytics.e
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    FirebaseCrashlytics.m82669d(exc);
                }
            });
            if (crashlyticsCore.m82880z(appDataM82724a, settingsControllerM83649l)) {
                crashlyticsCore.m82875k(settingsControllerM83649l);
            }
            return new FirebaseCrashlytics(crashlyticsCore);
        } catch (PackageManager.NameNotFoundException e3) {
            Logger.m82701f().m82705e("Error retrieving app package info.", e3);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m82669d(Exception exc) {
        Logger.m82701f().m82705e("Error fetching settings.", exc);
    }

    /* JADX INFO: renamed from: e */
    public void m82670e(String str) {
        this.f89098a.m82876v(str);
    }

    /* JADX INFO: renamed from: f */
    public void m82671f(Throwable th) {
        if (th == null) {
            Logger.m82701f().m82710k("A null value was passed to recordException. Ignoring.");
        } else {
            this.f89098a.m82877w(th);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m82672g(boolean z2) {
        this.f89098a.m82872A(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: h */
    public void m82673h(String str) {
        this.f89098a.m82873B(str);
    }
}
