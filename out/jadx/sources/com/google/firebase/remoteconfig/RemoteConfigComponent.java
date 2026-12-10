package com.google.firebase.remoteconfig;

import android.app.Application;
import android.content.Context;
import androidx.compose.animation.core.AbstractC0565k;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import com.google.firebase.remoteconfig.internal.ConfigGetParameterHandler;
import com.google.firebase.remoteconfig.internal.ConfigMetadataClient;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHandler;
import com.google.firebase.remoteconfig.internal.ConfigStorageClient;
import com.google.firebase.remoteconfig.internal.Personalization;
import com.google.firebase.remoteconfig.internal.rollouts.RolloutsStateFactory;
import com.google.firebase.remoteconfig.internal.rollouts.RolloutsStateSubscriptionsHandler;
import com.google.firebase.remoteconfig.interop.FirebaseRemoteConfigInterop;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes12.dex */
@KeepForSdk
public class RemoteConfigComponent implements FirebaseRemoteConfigInterop {

    /* JADX INFO: renamed from: j */
    private static final Clock f91869j = DefaultClock.getInstance();

    /* JADX INFO: renamed from: k */
    private static final Random f91870k = new Random();

    /* JADX INFO: renamed from: l */
    private static final Map f91871l = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Map f91872a;

    /* JADX INFO: renamed from: b */
    private final Context f91873b;

    /* JADX INFO: renamed from: c */
    private final ScheduledExecutorService f91874c;

    /* JADX INFO: renamed from: d */
    private final FirebaseApp f91875d;

    /* JADX INFO: renamed from: e */
    private final FirebaseInstallationsApi f91876e;

    /* JADX INFO: renamed from: f */
    private final FirebaseABTesting f91877f;

    /* JADX INFO: renamed from: g */
    private final Provider f91878g;

    /* JADX INFO: renamed from: h */
    private final String f91879h;

    /* JADX INFO: renamed from: i */
    private Map f91880i;

    /* JADX INFO: loaded from: classes5.dex */
    private static class GlobalBackgroundListener implements BackgroundDetector.BackgroundStateChangeListener {

        /* JADX INFO: renamed from: a */
        private static final AtomicReference f91881a = new AtomicReference();

        private GlobalBackgroundListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m86450b(Context context) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference = f91881a;
            if (atomicReference.get() == null) {
                GlobalBackgroundListener globalBackgroundListener = new GlobalBackgroundListener();
                if (AbstractC0565k.m3758a(atomicReference, null, globalBackgroundListener)) {
                    BackgroundDetector.initialize(application);
                    BackgroundDetector.getInstance().addListener(globalBackgroundListener);
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z2) {
            RemoteConfigComponent.m86441r(z2);
        }
    }

    RemoteConfigComponent(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, FirebaseABTesting firebaseABTesting, Provider provider) {
        this(context, scheduledExecutorService, firebaseApp, firebaseInstallationsApi, firebaseABTesting, provider, true);
    }

    protected RemoteConfigComponent(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, FirebaseABTesting firebaseABTesting, Provider provider, boolean z2) {
        this.f91872a = new HashMap();
        this.f91880i = new HashMap();
        this.f91873b = context;
        this.f91874c = scheduledExecutorService;
        this.f91875d = firebaseApp;
        this.f91876e = firebaseInstallationsApi;
        this.f91877f = firebaseABTesting;
        this.f91878g = provider;
        this.f91879h = firebaseApp.m82281n().m82307c();
        GlobalBackgroundListener.m86450b(context);
        if (z2) {
            Tasks.call(scheduledExecutorService, new Callable() { // from class: com.google.firebase.remoteconfig.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f91894b.m86445g();
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    private ConfigCacheClient m86433f(String str, String str2) {
        return ConfigCacheClient.m86468h(this.f91874c, ConfigStorageClient.m86619c(this.f91873b, String.format("%s_%s_%s_%s.json", "frc", this.f91879h, str, str2)));
    }

    /* JADX INFO: renamed from: j */
    private ConfigGetParameterHandler m86434j(ConfigCacheClient configCacheClient, ConfigCacheClient configCacheClient2) {
        return new ConfigGetParameterHandler(this.f91874c, configCacheClient, configCacheClient2);
    }

    /* JADX INFO: renamed from: k */
    static ConfigMetadataClient m86435k(Context context, String str, String str2) {
        return new ConfigMetadataClient(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    /* JADX INFO: renamed from: l */
    private static Personalization m86436l(FirebaseApp firebaseApp, String str, Provider provider) {
        if (m86439p(firebaseApp) && str.equals("firebase")) {
            return new Personalization(provider);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private RolloutsStateSubscriptionsHandler m86437n(ConfigCacheClient configCacheClient, ConfigCacheClient configCacheClient2) {
        return new RolloutsStateSubscriptionsHandler(configCacheClient, RolloutsStateFactory.m86632a(configCacheClient, configCacheClient2), this.f91874c);
    }

    /* JADX INFO: renamed from: o */
    private static boolean m86438o(FirebaseApp firebaseApp, String str) {
        return str.equals("firebase") && m86439p(firebaseApp);
    }

    /* JADX INFO: renamed from: p */
    private static boolean m86439p(FirebaseApp firebaseApp) {
        return firebaseApp.m82280m().equals("[DEFAULT]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static /* synthetic */ AnalyticsConnector m86440q() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static synchronized void m86441r(boolean z2) {
        Iterator it = f91871l.values().iterator();
        while (it.hasNext()) {
            ((FirebaseRemoteConfig) it.next()).m86416y(z2);
        }
    }

    @Override // com.google.firebase.remoteconfig.interop.FirebaseRemoteConfigInterop
    /* JADX INFO: renamed from: a */
    public void mo86442a(String str, RolloutsStateSubscriber rolloutsStateSubscriber) {
        m86444e(str).m86413p().m86643h(rolloutsStateSubscriber);
    }

    /* JADX INFO: renamed from: d */
    synchronized FirebaseRemoteConfig m86443d(FirebaseApp firebaseApp, String str, FirebaseInstallationsApi firebaseInstallationsApi, FirebaseABTesting firebaseABTesting, Executor executor, ConfigCacheClient configCacheClient, ConfigCacheClient configCacheClient2, ConfigCacheClient configCacheClient3, ConfigFetchHandler configFetchHandler, ConfigGetParameterHandler configGetParameterHandler, ConfigMetadataClient configMetadataClient, RolloutsStateSubscriptionsHandler rolloutsStateSubscriptionsHandler) {
        try {
            if (!this.f91872a.containsKey(str)) {
                FirebaseRemoteConfig firebaseRemoteConfig = new FirebaseRemoteConfig(this.f91873b, firebaseApp, firebaseInstallationsApi, m86438o(firebaseApp, str) ? firebaseABTesting : null, executor, configCacheClient, configCacheClient2, configCacheClient3, configFetchHandler, configGetParameterHandler, configMetadataClient, m86448m(firebaseApp, firebaseInstallationsApi, configFetchHandler, configCacheClient2, this.f91873b, str, configMetadataClient), rolloutsStateSubscriptionsHandler);
                firebaseRemoteConfig.m86403B();
                this.f91872a.put(str, firebaseRemoteConfig);
                f91871l.put(str, firebaseRemoteConfig);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (FirebaseRemoteConfig) this.f91872a.get(str);
    }

    /* JADX INFO: renamed from: e */
    public synchronized FirebaseRemoteConfig m86444e(String str) {
        ConfigCacheClient configCacheClientM86433f;
        ConfigCacheClient configCacheClientM86433f2;
        ConfigCacheClient configCacheClientM86433f3;
        ConfigMetadataClient configMetadataClientM86435k;
        ConfigGetParameterHandler configGetParameterHandlerM86434j;
        try {
            configCacheClientM86433f = m86433f(str, "fetch");
            configCacheClientM86433f2 = m86433f(str, "activate");
            configCacheClientM86433f3 = m86433f(str, "defaults");
            configMetadataClientM86435k = m86435k(this.f91873b, this.f91879h, str);
            configGetParameterHandlerM86434j = m86434j(configCacheClientM86433f2, configCacheClientM86433f3);
            final Personalization personalizationM86436l = m86436l(this.f91875d, str, this.f91878g);
            if (personalizationM86436l != null) {
                configGetParameterHandlerM86434j.m86557b(new BiConsumer() { // from class: com.google.firebase.remoteconfig.f
                    @Override // com.google.android.gms.common.util.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        personalizationM86436l.m86631a((String) obj, (ConfigContainer) obj2);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return m86443d(this.f91875d, str, this.f91876e, this.f91877f, this.f91874c, configCacheClientM86433f, configCacheClientM86433f2, configCacheClientM86433f3, m86446h(str, configCacheClientM86433f, configMetadataClientM86435k), configGetParameterHandlerM86434j, configMetadataClientM86435k, m86437n(configCacheClientM86433f2, configCacheClientM86433f3));
    }

    /* JADX INFO: renamed from: g */
    FirebaseRemoteConfig m86445g() {
        return m86444e("firebase");
    }

    /* JADX INFO: renamed from: h */
    synchronized ConfigFetchHandler m86446h(String str, ConfigCacheClient configCacheClient, ConfigMetadataClient configMetadataClient) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new ConfigFetchHandler(this.f91876e, m86439p(this.f91875d) ? this.f91878g : new Provider() { // from class: com.google.firebase.remoteconfig.h
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return RemoteConfigComponent.m86440q();
            }
        }, this.f91874c, f91869j, f91870k, configCacheClient, m86447i(this.f91875d.m82281n().m82306b(), str, configMetadataClient), configMetadataClient, this.f91880i);
    }

    /* JADX INFO: renamed from: i */
    ConfigFetchHttpClient m86447i(String str, String str2, ConfigMetadataClient configMetadataClient) {
        return new ConfigFetchHttpClient(this.f91873b, this.f91875d.m82281n().m82307c(), str, str2, configMetadataClient.m86564b(), configMetadataClient.m86564b());
    }

    /* JADX INFO: renamed from: m */
    synchronized ConfigRealtimeHandler m86448m(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, ConfigFetchHandler configFetchHandler, ConfigCacheClient configCacheClient, Context context, String str, ConfigMetadataClient configMetadataClient) {
        return new ConfigRealtimeHandler(firebaseApp, firebaseInstallationsApi, configFetchHandler, configCacheClient, context, str, configMetadataClient, this.f91874c);
    }
}
