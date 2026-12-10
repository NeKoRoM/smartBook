package com.google.firebase.perf;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.logging.ConsoleUrlGenerator;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.ImmutableBundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes12.dex */
@Singleton
public class FirebasePerformance implements FirebasePerformanceAttributable {

    /* JADX INFO: renamed from: k */
    private static final AndroidLogger f91377k = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: b */
    private final Map f91378b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    private final ConfigResolver f91379c;

    /* JADX INFO: renamed from: d */
    private final ImmutableBundle f91380d;

    /* JADX INFO: renamed from: f */
    private Boolean f91381f;

    /* JADX INFO: renamed from: g */
    private final FirebaseApp f91382g;

    /* JADX INFO: renamed from: h */
    private final Provider f91383h;

    /* JADX INFO: renamed from: i */
    private final FirebaseInstallationsApi f91384i;

    /* JADX INFO: renamed from: j */
    private final Provider f91385j;

    /* JADX INFO: loaded from: classes7.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface HttpMethod {
    }

    FirebasePerformance(FirebaseApp firebaseApp, Provider provider, FirebaseInstallationsApi firebaseInstallationsApi, Provider provider2, RemoteConfigManager remoteConfigManager, ConfigResolver configResolver, SessionManager sessionManager) {
        this.f91381f = null;
        this.f91382g = firebaseApp;
        this.f91383h = provider;
        this.f91384i = firebaseInstallationsApi;
        this.f91385j = provider2;
        if (firebaseApp == null) {
            this.f91381f = Boolean.FALSE;
            this.f91379c = configResolver;
            this.f91380d = new ImmutableBundle(new Bundle());
            return;
        }
        TransportManager.m86041k().m86058r(firebaseApp, firebaseInstallationsApi, provider2);
        Context contextM82279k = firebaseApp.m82279k();
        ImmutableBundle immutableBundleM85597a = m85597a(contextM82279k);
        this.f91380d = immutableBundleM85597a;
        remoteConfigManager.setFirebaseRemoteConfigProvider(provider);
        this.f91379c = configResolver;
        configResolver.m85658P(immutableBundleM85597a);
        configResolver.m85657O(contextM82279k);
        sessionManager.setApplicationContext(contextM82279k);
        this.f91381f = configResolver.m85663j();
        AndroidLogger androidLogger = f91377k;
        if (androidLogger.m85777h() && m85600d()) {
            androidLogger.m85775f(String.format("Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: %s", ConsoleUrlGenerator.m85782b(firebaseApp.m82281n().m82310f(), contextM82279k.getPackageName())));
        }
    }

    /* JADX INFO: renamed from: a */
    private static ImmutableBundle m85597a(Context context) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e3) {
            Log.d("isEnabled", "No perf enable meta data found " + e3.getMessage());
            bundle = null;
        }
        return bundle != null ? new ImmutableBundle(bundle) : new ImmutableBundle();
    }

    /* JADX INFO: renamed from: c */
    public static FirebasePerformance m85598c() {
        return (FirebasePerformance) FirebaseApp.m82267l().m82278j(FirebasePerformance.class);
    }

    /* JADX INFO: renamed from: b */
    public Map m85599b() {
        return new HashMap(this.f91378b);
    }

    /* JADX INFO: renamed from: d */
    public boolean m85600d() {
        Boolean bool = this.f91381f;
        return bool != null ? bool.booleanValue() : FirebaseApp.m82267l().m82283t();
    }
}
