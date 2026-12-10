package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.json.C13832nb;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public class ConfigAutoFetch {

    /* JADX INFO: renamed from: a */
    private final Set f91897a;

    /* JADX INFO: renamed from: b */
    private final HttpURLConnection f91898b;

    /* JADX INFO: renamed from: c */
    private final ConfigFetchHandler f91899c;

    /* JADX INFO: renamed from: d */
    private final ConfigCacheClient f91900d;

    /* JADX INFO: renamed from: e */
    private final ConfigUpdateListener f91901e;

    /* JADX INFO: renamed from: f */
    private final ScheduledExecutorService f91902f;

    /* JADX INFO: renamed from: g */
    private final Random f91903g = new Random();

    public ConfigAutoFetch(HttpURLConnection httpURLConnection, ConfigFetchHandler configFetchHandler, ConfigCacheClient configCacheClient, Set set, ConfigUpdateListener configUpdateListener, ScheduledExecutorService scheduledExecutorService) {
        this.f91898b = httpURLConnection;
        this.f91899c = configFetchHandler;
        this.f91900d = configCacheClient;
        this.f91897a = set;
        this.f91901e = configUpdateListener;
        this.f91902f = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: b */
    private void m86455b(final int i3, final long j3) {
        if (i3 == 0) {
            m86462k(new FirebaseRemoteConfigServerException("Unable to fetch the latest version of the template.", FirebaseRemoteConfigException.Code.CONFIG_UPDATE_NOT_FETCHED));
        } else {
            this.f91902f.schedule(new Runnable() { // from class: com.google.firebase.remoteconfig.internal.ConfigAutoFetch.1
                @Override // java.lang.Runnable
                public void run() {
                    ConfigAutoFetch.this.m86463d(i3, j3);
                }
            }, this.f91903g.nextInt(4), TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m86456c(ConfigUpdate configUpdate) {
        Iterator it = this.f91897a.iterator();
        while (it.hasNext()) {
            ((ConfigUpdateListener) it.next()).mo86386a(configUpdate);
        }
    }

    /* JADX INFO: renamed from: e */
    private static Boolean m86457e(ConfigFetchHandler.FetchResponse fetchResponse, long j3) {
        if (fetchResponse.m86531d() != null) {
            return Boolean.valueOf(fetchResponse.m86531d().m86490k() >= j3);
        }
        return Boolean.valueOf(fetchResponse.m86533f() == 1);
    }

    /* JADX INFO: renamed from: f */
    private void m86458f(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, C13832nb.f102272N));
        loop0: while (true) {
            String strM86461j = "";
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break loop0;
                }
                strM86461j = strM86461j + line;
                if (line.contains("}")) {
                    strM86461j = m86461j(strM86461j);
                    if (strM86461j.isEmpty()) {
                    }
                }
            }
            try {
                JSONObject jSONObject = new JSONObject(strM86461j);
                if (jSONObject.has("featureDisabled") && jSONObject.getBoolean("featureDisabled")) {
                    this.f91901e.mo86387b(new FirebaseRemoteConfigServerException("The server is temporarily unavailable. Try again in a few minutes.", FirebaseRemoteConfigException.Code.CONFIG_UPDATE_UNAVAILABLE));
                    break;
                } else {
                    if (m86459g()) {
                        break;
                    }
                    if (jSONObject.has("latestTemplateVersionNumber")) {
                        long jM86527r = this.f91899c.m86527r();
                        long j3 = jSONObject.getLong("latestTemplateVersionNumber");
                        if (j3 > jM86527r) {
                            m86455b(3, j3);
                        }
                    }
                }
            } catch (JSONException e3) {
                m86462k(new FirebaseRemoteConfigClientException("Unable to parse config update message.", e3.getCause(), FirebaseRemoteConfigException.Code.CONFIG_UPDATE_MESSAGE_INVALID));
                Log.e("FirebaseRemoteConfig", "Unable to parse latest config update message.", e3);
            }
        }
        bufferedReader.close();
        inputStream.close();
    }

    /* JADX INFO: renamed from: g */
    private synchronized boolean m86459g() {
        return this.f91897a.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ Task m86460h(Task task, Task task2, long j3, int i3, Task task3) throws JSONException {
        if (!task.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Failed to auto-fetch config update.", task.getException()));
        }
        if (!task2.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Failed to get activated config for auto-fetch", task2.getException()));
        }
        ConfigFetchHandler.FetchResponse fetchResponse = (ConfigFetchHandler.FetchResponse) task.getResult();
        ConfigContainer configContainerM86491a = (ConfigContainer) task2.getResult();
        if (!m86457e(fetchResponse, j3).booleanValue()) {
            Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
            m86455b(i3, j3);
            return Tasks.forResult(null);
        }
        if (fetchResponse.m86531d() == null) {
            Log.d("FirebaseRemoteConfig", "The fetch succeeded, but the backend had no updates.");
            return Tasks.forResult(null);
        }
        if (configContainerM86491a == null) {
            configContainerM86491a = ConfigContainer.m86483l().m86491a();
        }
        Set setM86485f = configContainerM86491a.m86485f(fetchResponse.m86531d());
        if (setM86485f.isEmpty()) {
            Log.d("FirebaseRemoteConfig", "Config was fetched, but no params changed.");
            return Tasks.forResult(null);
        }
        m86456c(ConfigUpdate.m86385a(setM86485f));
        return Tasks.forResult(null);
    }

    /* JADX INFO: renamed from: j */
    private String m86461j(String str) {
        int iIndexOf = str.indexOf(123);
        int iLastIndexOf = str.lastIndexOf(125);
        return (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : str.substring(iIndexOf, iLastIndexOf + 1);
    }

    /* JADX INFO: renamed from: k */
    private synchronized void m86462k(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator it = this.f91897a.iterator();
        while (it.hasNext()) {
            ((ConfigUpdateListener) it.next()).mo86387b(firebaseRemoteConfigException);
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized Task m86463d(int i3, final long j3) {
        final int i4;
        final Task taskM86526n;
        final Task taskM86473e;
        i4 = i3 - 1;
        taskM86526n = this.f91899c.m86526n(ConfigFetchHandler.FetchType.REALTIME, 3 - i4);
        taskM86473e = this.f91900d.m86473e();
        return Tasks.whenAllComplete((Task<?>[]) new Task[]{taskM86526n, taskM86473e}).continueWithTask(this.f91902f, new Continuation() { // from class: com.google.firebase.remoteconfig.internal.a
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f92016a.m86460h(taskM86526n, taskM86473e, j3, i4, task);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public void m86464i() {
        HttpURLConnection httpURLConnection = this.f91898b;
        if (httpURLConnection == null) {
            return;
        }
        try {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                m86458f(inputStream);
                inputStream.close();
            } catch (IOException e3) {
                Log.d("FirebaseRemoteConfig", "Stream was cancelled due to an exception. Retrying the connection...", e3);
            }
        } finally {
            this.f91898b.disconnect();
        }
    }
}
