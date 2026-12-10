package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.google.firebase.remoteconfig.interop.FirebaseRemoteConfigInterop;

/* JADX INFO: loaded from: classes10.dex */
public class RemoteConfigDeferredProxy {

    /* JADX INFO: renamed from: a */
    private final Deferred f89116a;

    public RemoteConfigDeferredProxy(Deferred deferred) {
        this.f89116a = deferred;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m82719b(CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener, Provider provider) {
        ((FirebaseRemoteConfigInterop) provider.get()).mo86442a("firebase", crashlyticsRemoteConfigListener);
        Logger.m82701f().m82702b("Registering RemoteConfig Rollouts subscriber");
    }

    /* JADX INFO: renamed from: c */
    public void m82720c(UserMetadata userMetadata) {
        if (userMetadata == null) {
            Logger.m82701f().m82710k("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener = new CrashlyticsRemoteConfigListener(userMetadata);
            this.f89116a.mo82556a(new Deferred.DeferredHandler() { // from class: com.google.firebase.crashlytics.internal.d
                @Override // com.google.firebase.inject.Deferred.DeferredHandler
                /* JADX INFO: renamed from: a */
                public final void mo82570a(Provider provider) {
                    RemoteConfigDeferredProxy.m82719b(crashlyticsRemoteConfigListener, provider);
                }
            });
        }
    }
}
