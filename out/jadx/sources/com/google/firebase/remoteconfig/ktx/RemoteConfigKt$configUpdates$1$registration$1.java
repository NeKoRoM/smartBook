package com.google.firebase.remoteconfig.ktx;

import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"com/google/firebase/remoteconfig/ktx/RemoteConfigKt$configUpdates$1$registration$1", "Lcom/google/firebase/remoteconfig/ConfigUpdateListener;", "Lcom/google/firebase/remoteconfig/ConfigUpdate;", "configUpdate", "", "a", "(Lcom/google/firebase/remoteconfig/ConfigUpdate;)V", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigException;", "error", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigException;)V", "com.google.firebase-firebase-config"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class RemoteConfigKt$configUpdates$1$registration$1 implements ConfigUpdateListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ FirebaseRemoteConfig f92079a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ProducerScope f92080b;

    RemoteConfigKt$configUpdates$1$registration$1(FirebaseRemoteConfig firebaseRemoteConfig, ProducerScope producerScope) {
        this.f92079a = firebaseRemoteConfig;
        this.f92080b = producerScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m86660d(ProducerScope $this$callbackFlow, ConfigUpdate configUpdate) {
        Intrinsics.m151744j($this$callbackFlow, "$$this$callbackFlow");
        Intrinsics.m151744j(configUpdate, "$configUpdate");
        ChannelsKt.m158944w($this$callbackFlow, configUpdate);
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    /* JADX INFO: renamed from: a */
    public void mo86386a(final ConfigUpdate configUpdate) {
        Intrinsics.m151744j(configUpdate, "configUpdate");
        FirebaseRemoteConfig firebaseRemoteConfig = this.f92079a;
        final ProducerScope producerScope = this.f92080b;
        firebaseRemoteConfig.m86415x(new Runnable() { // from class: com.google.firebase.remoteconfig.ktx.a
            @Override // java.lang.Runnable
            public final void run() {
                RemoteConfigKt$configUpdates$1$registration$1.m86660d(producerScope, configUpdate);
            }
        });
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    /* JADX INFO: renamed from: b */
    public void mo86387b(FirebaseRemoteConfigException error) {
        Intrinsics.m151744j(error, "error");
        CoroutineScopeKt.m158409c(this.f92080b, "Error listening for config updates.", error);
    }
}
