package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.ConfigUpdateListenerRegistration;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class ConfigRealtimeHandler {

    /* JADX INFO: renamed from: a */
    private final Set f91971a;

    /* JADX INFO: renamed from: b */
    private final ConfigRealtimeHttpClient f91972b;

    /* JADX INFO: renamed from: c */
    private final ConfigFetchHandler f91973c;

    /* JADX INFO: renamed from: d */
    private final FirebaseApp f91974d;

    /* JADX INFO: renamed from: e */
    private final FirebaseInstallationsApi f91975e;

    /* JADX INFO: renamed from: f */
    private final ConfigCacheClient f91976f;

    /* JADX INFO: renamed from: g */
    private final Context f91977g;

    /* JADX INFO: renamed from: h */
    private final String f91978h;

    /* JADX INFO: renamed from: i */
    private final ConfigMetadataClient f91979i;

    /* JADX INFO: renamed from: j */
    private final ScheduledExecutorService f91980j;

    /* JADX INFO: loaded from: classes4.dex */
    public class ConfigUpdateListenerRegistrationInternal implements ConfigUpdateListenerRegistration {

        /* JADX INFO: renamed from: a */
        private final ConfigUpdateListener f91981a;

        public ConfigUpdateListenerRegistrationInternal(ConfigUpdateListener configUpdateListener) {
            this.f91981a = configUpdateListener;
        }

        @Override // com.google.firebase.remoteconfig.ConfigUpdateListenerRegistration
        public void remove() {
            ConfigRealtimeHandler.this.m86586d(this.f91981a);
        }
    }

    public ConfigRealtimeHandler(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, ConfigFetchHandler configFetchHandler, ConfigCacheClient configCacheClient, Context context, String str, ConfigMetadataClient configMetadataClient, ScheduledExecutorService scheduledExecutorService) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f91971a = linkedHashSet;
        this.f91972b = new ConfigRealtimeHttpClient(firebaseApp, firebaseInstallationsApi, configFetchHandler, configCacheClient, context, str, linkedHashSet, configMetadataClient, scheduledExecutorService);
        this.f91974d = firebaseApp;
        this.f91973c = configFetchHandler;
        this.f91975e = firebaseInstallationsApi;
        this.f91976f = configCacheClient;
        this.f91977g = context;
        this.f91978h = str;
        this.f91979i = configMetadataClient;
        this.f91980j = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m86585c() {
        if (!this.f91971a.isEmpty()) {
            this.f91972b.m86613C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public synchronized void m86586d(ConfigUpdateListener configUpdateListener) {
        this.f91971a.remove(configUpdateListener);
    }

    /* JADX INFO: renamed from: b */
    public synchronized ConfigUpdateListenerRegistration m86587b(ConfigUpdateListener configUpdateListener) {
        this.f91971a.add(configUpdateListener);
        m86585c();
        return new ConfigUpdateListenerRegistrationInternal(configUpdateListener);
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m86588e(boolean z2) {
        this.f91972b.m86618z(z2);
        if (!z2) {
            m86585c();
        }
    }
}
