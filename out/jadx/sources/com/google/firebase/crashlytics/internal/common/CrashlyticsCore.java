package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.metadata.LogFileManager;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.google.firebase.crashlytics.internal.stacktrace.MiddleOutFallbackStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.RemoveRepeatsStrategy;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes12.dex */
public class CrashlyticsCore {

    /* JADX INFO: renamed from: a */
    private final Context f89210a;

    /* JADX INFO: renamed from: b */
    private final FirebaseApp f89211b;

    /* JADX INFO: renamed from: c */
    private final DataCollectionArbiter f89212c;

    /* JADX INFO: renamed from: f */
    private CrashlyticsFileMarker f89215f;

    /* JADX INFO: renamed from: g */
    private CrashlyticsFileMarker f89216g;

    /* JADX INFO: renamed from: h */
    private boolean f89217h;

    /* JADX INFO: renamed from: i */
    private CrashlyticsController f89218i;

    /* JADX INFO: renamed from: j */
    private final IdManager f89219j;

    /* JADX INFO: renamed from: k */
    private final FileStore f89220k;

    /* JADX INFO: renamed from: l */
    public final BreadcrumbSource f89221l;

    /* JADX INFO: renamed from: m */
    private final AnalyticsEventLogger f89222m;

    /* JADX INFO: renamed from: n */
    private final CrashlyticsAppQualitySessionsSubscriber f89223n;

    /* JADX INFO: renamed from: o */
    private final CrashlyticsNativeComponent f89224o;

    /* JADX INFO: renamed from: p */
    private final RemoteConfigDeferredProxy f89225p;

    /* JADX INFO: renamed from: q */
    private final CrashlyticsWorkers f89226q;

    /* JADX INFO: renamed from: e */
    private final long f89214e = System.currentTimeMillis();

    /* JADX INFO: renamed from: d */
    private final OnDemandCounter f89213d = new OnDemandCounter();

    public CrashlyticsCore(FirebaseApp firebaseApp, IdManager idManager, CrashlyticsNativeComponent crashlyticsNativeComponent, DataCollectionArbiter dataCollectionArbiter, BreadcrumbSource breadcrumbSource, AnalyticsEventLogger analyticsEventLogger, FileStore fileStore, CrashlyticsAppQualitySessionsSubscriber crashlyticsAppQualitySessionsSubscriber, RemoteConfigDeferredProxy remoteConfigDeferredProxy, CrashlyticsWorkers crashlyticsWorkers) {
        this.f89211b = firebaseApp;
        this.f89212c = dataCollectionArbiter;
        this.f89210a = firebaseApp.m82279k();
        this.f89219j = idManager;
        this.f89224o = crashlyticsNativeComponent;
        this.f89221l = breadcrumbSource;
        this.f89222m = analyticsEventLogger;
        this.f89220k = fileStore;
        this.f89223n = crashlyticsAppQualitySessionsSubscriber;
        this.f89225p = remoteConfigDeferredProxy;
        this.f89226q = crashlyticsWorkers;
    }

    /* JADX INFO: renamed from: h */
    private void m82860h() {
        try {
            this.f89217h = Boolean.TRUE.equals((Boolean) this.f89226q.common.m83005c().submit(new Callable() { // from class: com.google.firebase.crashlytics.internal.common.j
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f89302b.m82865o();
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.f89217h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void m82867q(SettingsProvider settingsProvider) {
        CrashlyticsWorkers.m83010c();
        m82879y();
        try {
            try {
                this.f89221l.mo82674a(new BreadcrumbHandler() { // from class: com.google.firebase.crashlytics.internal.common.l
                    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler
                    /* JADX INFO: renamed from: a */
                    public final void mo82722a(String str) {
                        this.f89305a.m82876v(str);
                    }
                });
                this.f89218i.m82836S();
                if (!settingsProvider.mo83654a().f89879b.f89886a) {
                    Logger.m82701f().m82702b("Collection of crash reports disabled in Crashlytics settings.");
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f89218i.m82845y(settingsProvider)) {
                    Logger.m82701f().m82710k("Previous sessions could not be finalized.");
                }
                this.f89218i.m82839V(settingsProvider.mo83655b());
                m82878x();
            } catch (Exception e3) {
                Logger.m82701f().m82705e("Crashlytics encountered a problem during asynchronous initialization.", e3);
            }
        } catch (Throwable th) {
            m82878x();
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    private void m82862l(final SettingsProvider settingsProvider) {
        Future<?> futureSubmit = this.f89226q.common.m83005c().submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f89303b.m82867q(settingsProvider);
            }
        });
        Logger.m82701f().m82702b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e3) {
            Logger.m82701f().m82705e("Crashlytics was interrupted during initialization.", e3);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e4) {
            Logger.m82701f().m82705e("Crashlytics encountered a problem during initialization.", e4);
        } catch (TimeoutException e5) {
            Logger.m82701f().m82705e("Crashlytics timed out during initialization.", e5);
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m82863m() {
        return "19.2.1";
    }

    /* JADX INFO: renamed from: n */
    static boolean m82864n(String str, boolean z2) {
        if (!z2) {
            Logger.m82701f().m82708i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public /* synthetic */ Boolean m82865o() {
        return Boolean.valueOf(this.f89218i.m82842r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void m82868r(long j3, String str) {
        this.f89218i.m82841Z(j3, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ void m82869s(final long j3, final String str) {
        this.f89226q.diskWrite.m83006f(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f89297b.m82868r(j3, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void m82870t(Throwable th) {
        this.f89218i.m82840Y(Thread.currentThread(), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void m82871u(String str) {
        this.f89218i.m82838U(str);
    }

    /* JADX INFO: renamed from: A */
    public void m82872A(Boolean bool) {
        this.f89212c.m82923h(bool);
    }

    /* JADX INFO: renamed from: B */
    public void m82873B(final String str) {
        this.f89226q.common.m83006f(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f89292b.m82871u(str);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    boolean m82874i() {
        return this.f89215f.m82883c();
    }

    /* JADX INFO: renamed from: k */
    public Task m82875k(final SettingsProvider settingsProvider) {
        return this.f89226q.common.m83006f(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f89300b.m82866p(settingsProvider);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public void m82876v(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f89214e;
        this.f89226q.common.m83006f(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f89294b.m82869s(jCurrentTimeMillis, str);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public void m82877w(final Throwable th) {
        this.f89226q.common.m83006f(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f89290b.m82870t(th);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    void m82878x() {
        CrashlyticsWorkers.m83010c();
        try {
            if (this.f89215f.m82884d()) {
                return;
            }
            Logger.m82701f().m82710k("Initialization marker file was not properly removed.");
        } catch (Exception e3) {
            Logger.m82701f().m82705e("Problem encountered deleting Crashlytics initialization marker.", e3);
        }
    }

    /* JADX INFO: renamed from: y */
    void m82879y() {
        CrashlyticsWorkers.m83010c();
        this.f89215f.m82882a();
        Logger.m82701f().m82708i("Initialization marker file was created.");
    }

    /* JADX INFO: renamed from: z */
    public boolean m82880z(AppData appData, SettingsProvider settingsProvider) {
        if (!m82864n(appData.f89131b, CommonUtils.m82760i(this.f89210a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String strM82750c = new CLSUUID().m82750c();
        try {
            this.f89216g = new CrashlyticsFileMarker("crash_marker", this.f89220k);
            this.f89215f = new CrashlyticsFileMarker("initialization_marker", this.f89220k);
            UserMetadata userMetadata = new UserMetadata(strM82750c, this.f89220k, this.f89226q);
            LogFileManager logFileManager = new LogFileManager(this.f89220k);
            MiddleOutFallbackStrategy middleOutFallbackStrategy = new MiddleOutFallbackStrategy(1024, new RemoveRepeatsStrategy(10));
            this.f89225p.m82720c(userMetadata);
            this.f89218i = new CrashlyticsController(this.f89210a, this.f89219j, this.f89212c, this.f89220k, this.f89216g, appData, userMetadata, logFileManager, SessionReportingCoordinator.m82968i(this.f89210a, this.f89219j, this.f89220k, appData, logFileManager, userMetadata, middleOutFallbackStrategy, settingsProvider, this.f89213d, this.f89223n, this.f89226q), this.f89224o, this.f89222m, this.f89223n, this.f89226q);
            boolean zM82874i = m82874i();
            m82860h();
            this.f89218i.m82844w(strM82750c, Thread.getDefaultUncaughtExceptionHandler(), settingsProvider);
            if (!zM82874i || !CommonUtils.m82755d(this.f89210a)) {
                Logger.m82701f().m82702b("Successfully configured exception handler.");
                return true;
            }
            Logger.m82701f().m82702b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            m82862l(settingsProvider);
            return false;
        } catch (Exception e3) {
            Logger.m82701f().m82705e("Crashlytics was not started due to an exception during initialization", e3);
            this.f89218i = null;
            return false;
        }
    }
}
