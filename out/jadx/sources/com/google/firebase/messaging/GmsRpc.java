package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC3173e;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.platforminfo.UserAgentPublisher;
import com.json.C12918ad;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes14.dex */
class GmsRpc {

    /* JADX INFO: renamed from: a */
    private final FirebaseApp f91191a;

    /* JADX INFO: renamed from: b */
    private final Metadata f91192b;

    /* JADX INFO: renamed from: c */
    private final Rpc f91193c;

    /* JADX INFO: renamed from: d */
    private final Provider f91194d;

    /* JADX INFO: renamed from: e */
    private final Provider f91195e;

    /* JADX INFO: renamed from: f */
    private final FirebaseInstallationsApi f91196f;

    GmsRpc(FirebaseApp firebaseApp, Metadata metadata, Rpc rpc, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi) {
        this.f91191a = firebaseApp;
        this.f91192b = metadata;
        this.f91193c = rpc;
        this.f91194d = provider;
        this.f91195e = provider2;
        this.f91196f = firebaseInstallationsApi;
    }

    GmsRpc(FirebaseApp firebaseApp, Metadata metadata, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi) {
        this(firebaseApp, metadata, new Rpc(firebaseApp.m82279k()), provider, provider2, firebaseInstallationsApi);
    }

    /* JADX INFO: renamed from: b */
    private static String m85350b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    /* JADX INFO: renamed from: c */
    private Task m85351c(Task task) {
        return task.continueWith(new ExecutorC3173e(), new Continuation() { // from class: com.google.firebase.messaging.u
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return this.f91368a.m85355i(task2);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private String m85352d() {
        try {
            return m85350b(MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(this.f91191a.m82280m().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    /* JADX INFO: renamed from: g */
    private String m85353g(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    /* JADX INFO: renamed from: h */
    static boolean m85354h(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ String m85355i(Task task) {
        return m85353g((Bundle) task.getResult(IOException.class));
    }

    /* JADX INFO: renamed from: j */
    private void m85356j(String str, String str2, Bundle bundle) {
        HeartBeatInfo.HeartBeat heartBeatMo85043a;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f91191a.m82281n().m82307c());
        bundle.putString("gmsv", Integer.toString(this.f91192b.m85406d()));
        bundle.putString(C12918ad.f95497z, Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f91192b.m85404a());
        bundle.putString("app_ver_name", this.f91192b.m85405b());
        bundle.putString("firebase-app-name-hash", m85352d());
        try {
            String strMo85072b = ((InstallationTokenResult) Tasks.await(this.f91196f.mo85109a(false))).mo85072b();
            if (TextUtils.isEmpty(strMo85072b)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strMo85072b);
            }
        } catch (InterruptedException e3) {
            e = e3;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e4) {
            e = e4;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(this.f91196f.getId()));
        bundle.putString("cliv", "fcm-24.1.0");
        HeartBeatInfo heartBeatInfo = (HeartBeatInfo) this.f91195e.get();
        UserAgentPublisher userAgentPublisher = (UserAgentPublisher) this.f91194d.get();
        if (heartBeatInfo == null || userAgentPublisher == null || (heartBeatMo85043a = heartBeatInfo.mo85043a("fire-iid")) == HeartBeatInfo.HeartBeat.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatMo85043a.m85048b()));
        bundle.putString("Firebase-Client", userAgentPublisher.getUserAgent());
    }

    /* JADX INFO: renamed from: l */
    private Task m85357l(String str, String str2, Bundle bundle) {
        try {
            m85356j(str, str2, bundle);
            return this.f91193c.send(bundle);
        } catch (InterruptedException | ExecutionException e3) {
            return Tasks.forException(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    Task m85358e() {
        return this.f91193c.getProxiedNotificationData();
    }

    /* JADX INFO: renamed from: f */
    Task m85359f() {
        return m85351c(m85357l(Metadata.m85401c(this.f91191a), "*", new Bundle()));
    }

    /* JADX INFO: renamed from: k */
    Task m85360k(boolean z2) {
        return this.f91193c.setRetainProxiedNotifications(z2);
    }

    /* JADX INFO: renamed from: m */
    Task m85361m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return m85351c(m85357l(str, "/topics/" + str2, bundle));
    }

    /* JADX INFO: renamed from: n */
    Task m85362n(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return m85351c(m85357l(str, "/topics/" + str2, bundle));
    }
}
