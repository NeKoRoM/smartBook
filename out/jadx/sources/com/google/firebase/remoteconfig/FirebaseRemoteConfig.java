package com.google.firebase.remoteconfig;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.abt.AbtException;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.concurrent.FirebaseExecutors;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigGetParameterHandler;
import com.google.firebase.remoteconfig.internal.ConfigMetadataClient;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHandler;
import com.google.firebase.remoteconfig.internal.rollouts.RolloutsStateSubscriptionsHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class FirebaseRemoteConfig {

    /* JADX INFO: renamed from: n */
    public static final byte[] f91841n = new byte[0];

    /* JADX INFO: renamed from: a */
    private final Context f91842a;

    /* JADX INFO: renamed from: b */
    private final FirebaseApp f91843b;

    /* JADX INFO: renamed from: c */
    private final FirebaseABTesting f91844c;

    /* JADX INFO: renamed from: d */
    private final Executor f91845d;

    /* JADX INFO: renamed from: e */
    private final ConfigCacheClient f91846e;

    /* JADX INFO: renamed from: f */
    private final ConfigCacheClient f91847f;

    /* JADX INFO: renamed from: g */
    private final ConfigCacheClient f91848g;

    /* JADX INFO: renamed from: h */
    private final ConfigFetchHandler f91849h;

    /* JADX INFO: renamed from: i */
    private final ConfigGetParameterHandler f91850i;

    /* JADX INFO: renamed from: j */
    private final ConfigMetadataClient f91851j;

    /* JADX INFO: renamed from: k */
    private final FirebaseInstallationsApi f91852k;

    /* JADX INFO: renamed from: l */
    private final ConfigRealtimeHandler f91853l;

    /* JADX INFO: renamed from: m */
    private final RolloutsStateSubscriptionsHandler f91854m;

    FirebaseRemoteConfig(Context context, FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, FirebaseABTesting firebaseABTesting, Executor executor, ConfigCacheClient configCacheClient, ConfigCacheClient configCacheClient2, ConfigCacheClient configCacheClient3, ConfigFetchHandler configFetchHandler, ConfigGetParameterHandler configGetParameterHandler, ConfigMetadataClient configMetadataClient, ConfigRealtimeHandler configRealtimeHandler, RolloutsStateSubscriptionsHandler rolloutsStateSubscriptionsHandler) {
        this.f91842a = context;
        this.f91843b = firebaseApp;
        this.f91852k = firebaseInstallationsApi;
        this.f91844c = firebaseABTesting;
        this.f91845d = executor;
        this.f91846e = configCacheClient;
        this.f91847f = configCacheClient2;
        this.f91848g = configCacheClient3;
        this.f91849h = configFetchHandler;
        this.f91850i = configGetParameterHandler;
        this.f91851j = configMetadataClient;
        this.f91853l = configRealtimeHandler;
        this.f91854m = rolloutsStateSubscriptionsHandler;
    }

    /* JADX INFO: renamed from: A */
    private Task m86388A(Map map) {
        try {
            return this.f91848g.m86476k(ConfigContainer.m86483l().m86492b(map).m86491a()).onSuccessTask(FirebaseExecutors.m82623a(), new SuccessContinuation() { // from class: com.google.firebase.remoteconfig.a
                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final Task then(Object obj) {
                    return FirebaseRemoteConfig.m86401v((ConfigContainer) obj);
                }
            });
        } catch (JSONException e3) {
            Log.e("FirebaseRemoteConfig", "The provided defaults map could not be processed.", e3);
            return Tasks.forResult(null);
        }
    }

    /* JADX INFO: renamed from: C */
    static List m86389C(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i3);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static FirebaseRemoteConfig m86395m() {
        return m86396n(FirebaseApp.m82267l());
    }

    /* JADX INFO: renamed from: n */
    public static FirebaseRemoteConfig m86396n(FirebaseApp firebaseApp) {
        return ((RemoteConfigComponent) firebaseApp.m82278j(RemoteConfigComponent.class)).m86445g();
    }

    /* JADX INFO: renamed from: r */
    private static boolean m86397r(ConfigContainer configContainer, ConfigContainer configContainer2) {
        return configContainer2 == null || !configContainer.m86487h().equals(configContainer2.m86487h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ Task m86398s(Task task, Task task2, Task task3) {
        if (!task.isSuccessful() || task.getResult() == null) {
            return Tasks.forResult(Boolean.FALSE);
        }
        ConfigContainer configContainer = (ConfigContainer) task.getResult();
        return (!task2.isSuccessful() || m86397r(configContainer, (ConfigContainer) task2.getResult())) ? this.f91847f.m86476k(configContainer).continueWith(this.f91845d, new Continuation() { // from class: com.google.firebase.remoteconfig.e
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task4) {
                return Boolean.valueOf(this.f91892a.m86402w(task4));
            }
        }) : Tasks.forResult(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ Task m86399t(ConfigFetchHandler.FetchResponse fetchResponse) {
        return Tasks.forResult(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public /* synthetic */ Task m86400u(Void r2) {
        return m86405f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static /* synthetic */ Task m86401v(ConfigContainer configContainer) {
        return Tasks.forResult(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public boolean m86402w(Task task) {
        if (!task.isSuccessful()) {
            return false;
        }
        this.f91846e.m86472d();
        ConfigContainer configContainer = (ConfigContainer) task.getResult();
        if (configContainer == null) {
            Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            return true;
        }
        m86404D(configContainer.m86484e());
        this.f91854m.m86642g(configContainer);
        return true;
    }

    /* JADX INFO: renamed from: B */
    void m86403B() {
        this.f91847f.m86473e();
        this.f91848g.m86473e();
        this.f91846e.m86473e();
    }

    /* JADX INFO: renamed from: D */
    void m86404D(JSONArray jSONArray) {
        if (this.f91844c == null) {
            return;
        }
        try {
            this.f91844c.m82341m(m86389C(jSONArray));
        } catch (AbtException e3) {
            Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e3);
        } catch (JSONException e4) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e4);
        }
    }

    /* JADX INFO: renamed from: f */
    public Task m86405f() {
        final Task taskM86473e = this.f91846e.m86473e();
        final Task taskM86473e2 = this.f91847f.m86473e();
        return Tasks.whenAllComplete((Task<?>[]) new Task[]{taskM86473e, taskM86473e2}).continueWithTask(this.f91845d, new Continuation() { // from class: com.google.firebase.remoteconfig.c
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f91889a.m86398s(taskM86473e, taskM86473e2, task);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public ConfigUpdateListenerRegistration m86406g(ConfigUpdateListener configUpdateListener) {
        return this.f91853l.m86587b(configUpdateListener);
    }

    /* JADX INFO: renamed from: h */
    public Task m86407h() {
        return this.f91849h.m86524i().onSuccessTask(FirebaseExecutors.m82623a(), new SuccessContinuation() { // from class: com.google.firebase.remoteconfig.d
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return FirebaseRemoteConfig.m86399t((ConfigFetchHandler.FetchResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public Task m86408i() {
        return m86407h().onSuccessTask(this.f91845d, new SuccessContinuation() { // from class: com.google.firebase.remoteconfig.b
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.f91888a.m86400u((Void) obj);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public Map m86409j() {
        return this.f91850i.m86558d();
    }

    /* JADX INFO: renamed from: k */
    public boolean m86410k(String str) {
        return this.f91850i.m86559e(str);
    }

    /* JADX INFO: renamed from: l */
    public FirebaseRemoteConfigInfo m86411l() {
        return this.f91851j.m86565c();
    }

    /* JADX INFO: renamed from: o */
    public long m86412o(String str) {
        return this.f91850i.m86560h(str);
    }

    /* JADX INFO: renamed from: p */
    RolloutsStateSubscriptionsHandler m86413p() {
        return this.f91854m;
    }

    /* JADX INFO: renamed from: q */
    public String m86414q(String str) {
        return this.f91850i.m86561j(str);
    }

    /* JADX INFO: renamed from: x */
    public void m86415x(Runnable runnable) {
        this.f91845d.execute(runnable);
    }

    /* JADX INFO: renamed from: y */
    void m86416y(boolean z2) {
        this.f91853l.m86588e(z2);
    }

    /* JADX INFO: renamed from: z */
    public Task m86417z(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                map2.put((String) entry.getKey(), new String((byte[]) value));
            } else {
                map2.put((String) entry.getKey(), value.toString());
            }
        }
        return m86388A(map2);
    }
}
