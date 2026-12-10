package com.google.firebase.crashlytics;

import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.remoteconfig.interop.FirebaseRemoteConfigInterop;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.api.SessionSubscriber;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes13.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a */
    private final Qualified f89096a = Qualified.m82562a(Background.class, ExecutorService.class);

    /* JADX INFO: renamed from: b */
    private final Qualified f89097b = Qualified.m82562a(Blocking.class, ExecutorService.class);

    static {
        FirebaseSessionsDependencies.m86790a(SessionSubscriber.Name.CRASHLYTICS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public FirebaseCrashlytics m82665b(ComponentContainer componentContainer) {
        CrashlyticsWorkers.m83013f(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        FirebaseCrashlytics firebaseCrashlyticsM82668c = FirebaseCrashlytics.m82668c((FirebaseApp) componentContainer.mo82471a(FirebaseApp.class), (FirebaseInstallationsApi) componentContainer.mo82471a(FirebaseInstallationsApi.class), componentContainer.mo82479i(CrashlyticsNativeComponent.class), componentContainer.mo82479i(AnalyticsConnector.class), componentContainer.mo82479i(FirebaseRemoteConfigInterop.class), (ExecutorService) componentContainer.mo82478h(this.f89096a), (ExecutorService) componentContainer.mo82478h(this.f89097b));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            Logger.m82701f().m82702b("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return firebaseCrashlyticsM82668c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(Component.m82445e(FirebaseCrashlytics.class).m82470h("fire-cls").m82465b(Dependency.m82528l(FirebaseApp.class)).m82465b(Dependency.m82528l(FirebaseInstallationsApi.class)).m82465b(Dependency.m82527k(this.f89096a)).m82465b(Dependency.m82527k(this.f89097b)).m82465b(Dependency.m82522a(CrashlyticsNativeComponent.class)).m82465b(Dependency.m82522a(AnalyticsConnector.class)).m82465b(Dependency.m82522a(FirebaseRemoteConfigInterop.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.crashlytics.d
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return this.f89102a.m82665b(componentContainer);
            }
        }).m82468e().m82467d(), LibraryVersionComponent.m86378b("fire-cls", "19.2.1"));
    }
}
