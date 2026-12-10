package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.unity3d.services.UnityAdsConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes14.dex */
public class ConfigFetchHandler {

    /* JADX INFO: renamed from: j */
    public static final long f91927j = TimeUnit.HOURS.toSeconds(12);

    /* JADX INFO: renamed from: k */
    static final int[] f91928k = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: a */
    private final FirebaseInstallationsApi f91929a;

    /* JADX INFO: renamed from: b */
    private final Provider f91930b;

    /* JADX INFO: renamed from: c */
    private final Executor f91931c;

    /* JADX INFO: renamed from: d */
    private final Clock f91932d;

    /* JADX INFO: renamed from: e */
    private final Random f91933e;

    /* JADX INFO: renamed from: f */
    private final ConfigCacheClient f91934f;

    /* JADX INFO: renamed from: g */
    private final ConfigFetchHttpClient f91935g;

    /* JADX INFO: renamed from: h */
    private final ConfigMetadataClient f91936h;

    /* JADX INFO: renamed from: i */
    private final Map f91937i;

    /* JADX INFO: loaded from: classes5.dex */
    public static class FetchResponse {

        /* JADX INFO: renamed from: a */
        private final Date f91938a;

        /* JADX INFO: renamed from: b */
        private final int f91939b;

        /* JADX INFO: renamed from: c */
        private final ConfigContainer f91940c;

        /* JADX INFO: renamed from: d */
        private final String f91941d;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Status {
        }

        private FetchResponse(Date date, int i3, ConfigContainer configContainer, String str) {
            this.f91938a = date;
            this.f91939b = i3;
            this.f91940c = configContainer;
            this.f91941d = str;
        }

        /* JADX INFO: renamed from: a */
        public static FetchResponse m86528a(Date date, ConfigContainer configContainer) {
            return new FetchResponse(date, 1, configContainer, null);
        }

        /* JADX INFO: renamed from: b */
        public static FetchResponse m86529b(ConfigContainer configContainer, String str) {
            return new FetchResponse(configContainer.m86487h(), 0, configContainer, str);
        }

        /* JADX INFO: renamed from: c */
        public static FetchResponse m86530c(Date date) {
            return new FetchResponse(date, 2, null, null);
        }

        /* JADX INFO: renamed from: d */
        public ConfigContainer m86531d() {
            return this.f91940c;
        }

        /* JADX INFO: renamed from: e */
        String m86532e() {
            return this.f91941d;
        }

        /* JADX INFO: renamed from: f */
        int m86533f() {
            return this.f91939b;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public enum FetchType {
        BASE("BASE"),
        REALTIME("REALTIME");


        /* JADX INFO: renamed from: b */
        private final String f91945b;

        FetchType(String str) {
            this.f91945b = str;
        }

        /* JADX INFO: renamed from: b */
        String m86535b() {
            return this.f91945b;
        }
    }

    public ConfigFetchHandler(FirebaseInstallationsApi firebaseInstallationsApi, Provider provider, Executor executor, Clock clock, Random random, ConfigCacheClient configCacheClient, ConfigFetchHttpClient configFetchHttpClient, ConfigMetadataClient configMetadataClient, Map map) {
        this.f91929a = firebaseInstallationsApi;
        this.f91930b = provider;
        this.f91931c = executor;
        this.f91932d = clock;
        this.f91933e = random;
        this.f91934f = configCacheClient;
        this.f91935g = configFetchHttpClient;
        this.f91936h = configMetadataClient;
        this.f91937i = map;
    }

    /* JADX INFO: renamed from: A */
    private ConfigMetadataClient.BackoffMetadata m86499A(int i3, Date date) {
        if (m86517t(i3)) {
            m86500B(date);
        }
        return this.f91936h.m86563a();
    }

    /* JADX INFO: renamed from: B */
    private void m86500B(Date date) {
        int iM86581b = this.f91936h.m86563a().m86581b() + 1;
        this.f91936h.m86573k(iM86581b, new Date(date.getTime() + m86515q(iM86581b)));
    }

    /* JADX INFO: renamed from: C */
    private void m86501C(Task task, Date date) {
        if (task.isSuccessful()) {
            this.f91936h.m86578p(date);
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            return;
        }
        if (exception instanceof FirebaseRemoteConfigFetchThrottledException) {
            this.f91936h.m86579q();
        } else {
            this.f91936h.m86577o();
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m86507f(long j3, Date date) {
        Date dateM86567e = this.f91936h.m86567e();
        if (dateM86567e.equals(ConfigMetadataClient.f91961e)) {
            return false;
        }
        return date.before(new Date(dateM86567e.getTime() + TimeUnit.SECONDS.toMillis(j3)));
    }

    /* JADX INFO: renamed from: g */
    private FirebaseRemoteConfigServerException m86508g(FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) throws FirebaseRemoteConfigClientException {
        String str;
        int iM86420a = firebaseRemoteConfigServerException.m86420a();
        if (iM86420a == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (iM86420a == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (iM86420a == 429) {
                throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (iM86420a != 500) {
                switch (iM86420a) {
                    case 502:
                    case PglCryptUtils.COMPRESS_FAILED /* 503 */:
                    case PglCryptUtils.BASE64_FAILED /* 504 */:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new FirebaseRemoteConfigServerException(firebaseRemoteConfigServerException.m86420a(), "Fetch failed: " + str, firebaseRemoteConfigServerException);
    }

    /* JADX INFO: renamed from: h */
    private String m86509h(long j3) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j3)));
    }

    /* JADX INFO: renamed from: k */
    private FetchResponse m86510k(String str, String str2, Date date, Map map) throws FirebaseRemoteConfigException {
        try {
            FetchResponse fetchResponseFetch = this.f91935g.fetch(this.f91935g.m86548d(), str, str2, m86516s(), this.f91936h.m86566d(), map, m86514p(), date);
            if (fetchResponseFetch.m86531d() != null) {
                this.f91936h.m86575m(fetchResponseFetch.m86531d().m86490k());
            }
            if (fetchResponseFetch.m86532e() != null) {
                this.f91936h.m86574l(fetchResponseFetch.m86532e());
            }
            this.f91936h.m86571i();
            return fetchResponseFetch;
        } catch (FirebaseRemoteConfigServerException e3) {
            ConfigMetadataClient.BackoffMetadata backoffMetadataM86499A = m86499A(e3.m86420a(), date);
            if (m86523z(backoffMetadataM86499A, e3.m86420a())) {
                throw new FirebaseRemoteConfigFetchThrottledException(backoffMetadataM86499A.m86580a().getTime());
            }
            throw m86508g(e3);
        }
    }

    /* JADX INFO: renamed from: l */
    private Task m86511l(String str, String str2, Date date, Map map) {
        try {
            final FetchResponse fetchResponseM86510k = m86510k(str, str2, date, map);
            return fetchResponseM86510k.m86533f() != 0 ? Tasks.forResult(fetchResponseM86510k) : this.f91934f.m86476k(fetchResponseM86510k.m86531d()).onSuccessTask(this.f91931c, new SuccessContinuation() { // from class: com.google.firebase.remoteconfig.internal.i
                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final Task then(Object obj) {
                    return ConfigFetchHandler.m86519v(fetchResponseM86510k, (ConfigContainer) obj);
                }
            });
        } catch (FirebaseRemoteConfigException e3) {
            return Tasks.forException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Task m86518u(Task task, long j3, final Map map) {
        Task taskContinueWithTask;
        final Date date = new Date(this.f91932d.currentTimeMillis());
        if (task.isSuccessful() && m86507f(j3, date)) {
            return Tasks.forResult(FetchResponse.m86530c(date));
        }
        Date dateM86513o = m86513o(date);
        if (dateM86513o != null) {
            taskContinueWithTask = Tasks.forException(new FirebaseRemoteConfigFetchThrottledException(m86509h(dateM86513o.getTime() - date.getTime()), dateM86513o.getTime()));
        } else {
            final Task id = this.f91929a.getId();
            final Task taskMo85109a = this.f91929a.mo85109a(false);
            taskContinueWithTask = Tasks.whenAllComplete((Task<?>[]) new Task[]{id, taskMo85109a}).continueWithTask(this.f91931c, new Continuation() { // from class: com.google.firebase.remoteconfig.internal.f
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task2) {
                    return this.f92029a.m86520w(id, taskMo85109a, date, map, task2);
                }
            });
        }
        return taskContinueWithTask.continueWithTask(this.f91931c, new Continuation() { // from class: com.google.firebase.remoteconfig.internal.g
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return this.f92034a.m86521x(date, task2);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    private Date m86513o(Date date) {
        Date dateM86580a = this.f91936h.m86563a().m86580a();
        if (date.before(dateM86580a)) {
            return dateM86580a;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    private Long m86514p() {
        AnalyticsConnector analyticsConnector = (AnalyticsConnector) this.f91930b.get();
        if (analyticsConnector == null) {
            return null;
        }
        return (Long) analyticsConnector.mo82356g(true).get("_fot");
    }

    /* JADX INFO: renamed from: q */
    private long m86515q(int i3) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = f91928k;
        long millis = timeUnit.toMillis(iArr[Math.min(i3, iArr.length) - 1]);
        return (millis / 2) + ((long) this.f91933e.nextInt((int) millis));
    }

    /* JADX INFO: renamed from: s */
    private Map m86516s() {
        HashMap map = new HashMap();
        AnalyticsConnector analyticsConnector = (AnalyticsConnector) this.f91930b.get();
        if (analyticsConnector == null) {
            return map;
        }
        for (Map.Entry entry : analyticsConnector.mo82356g(false).entrySet()) {
            map.put((String) entry.getKey(), entry.getValue().toString());
        }
        return map;
    }

    /* JADX INFO: renamed from: t */
    private boolean m86517t(int i3) {
        return i3 == 429 || i3 == 502 || i3 == 503 || i3 == 504;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static /* synthetic */ Task m86519v(FetchResponse fetchResponse, ConfigContainer configContainer) {
        return Tasks.forResult(fetchResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public /* synthetic */ Task m86520w(Task task, Task task2, Date date, Map map, Task task3) {
        if (task.isSuccessful()) {
            return !task2.isSuccessful() ? Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", task2.getException())) : m86511l((String) task.getResult(), ((InstallationTokenResult) task2.getResult()).mo85072b(), date, map);
        }
        return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", task.getException()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public /* synthetic */ Task m86521x(Date date, Task task) {
        m86501C(task, date);
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public /* synthetic */ Task m86522y(Map map, Task task) {
        return m86518u(task, 0L, map);
    }

    /* JADX INFO: renamed from: z */
    private boolean m86523z(ConfigMetadataClient.BackoffMetadata backoffMetadata, int i3) {
        return backoffMetadata.m86581b() > 1 || i3 == 429;
    }

    /* JADX INFO: renamed from: i */
    public Task m86524i() {
        return m86525j(this.f91936h.m86569g());
    }

    /* JADX INFO: renamed from: j */
    public Task m86525j(final long j3) {
        final HashMap map = new HashMap(this.f91937i);
        map.put("X-Firebase-RC-Fetch-Type", FetchType.BASE.m86535b() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + 1);
        return this.f91934f.m86473e().continueWithTask(this.f91931c, new Continuation() { // from class: com.google.firebase.remoteconfig.internal.h
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f92036a.m86518u(j3, map, task);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public Task m86526n(FetchType fetchType, int i3) {
        final HashMap map = new HashMap(this.f91937i);
        map.put("X-Firebase-RC-Fetch-Type", fetchType.m86535b() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + i3);
        return this.f91934f.m86473e().continueWithTask(this.f91931c, new Continuation() { // from class: com.google.firebase.remoteconfig.internal.e
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f92027a.m86522y(map, task);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public long m86527r() {
        return this.f91936h.m86568f();
    }
}
