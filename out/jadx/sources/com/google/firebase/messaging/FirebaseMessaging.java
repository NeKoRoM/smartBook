package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.datatransport.TransportFactory;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Subscriber;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: n */
    private static Store f91169n;

    /* JADX INFO: renamed from: p */
    static ScheduledExecutorService f91171p;

    /* JADX INFO: renamed from: a */
    private final FirebaseApp f91172a;

    /* JADX INFO: renamed from: b */
    private final FirebaseInstanceIdInternal f91173b;

    /* JADX INFO: renamed from: c */
    private final Context f91174c;

    /* JADX INFO: renamed from: d */
    private final GmsRpc f91175d;

    /* JADX INFO: renamed from: e */
    private final RequestDeduplicator f91176e;

    /* JADX INFO: renamed from: f */
    private final AutoInit f91177f;

    /* JADX INFO: renamed from: g */
    private final Executor f91178g;

    /* JADX INFO: renamed from: h */
    private final Executor f91179h;

    /* JADX INFO: renamed from: i */
    private final Task f91180i;

    /* JADX INFO: renamed from: j */
    private final Metadata f91181j;

    /* JADX INFO: renamed from: k */
    private boolean f91182k;

    /* JADX INFO: renamed from: l */
    private final Application.ActivityLifecycleCallbacks f91183l;

    /* JADX INFO: renamed from: m */
    private static final long f91168m = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: o */
    static Provider f91170o = new Provider() { // from class: com.google.firebase.messaging.i
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return FirebaseMessaging.m85299F();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    class AutoInit {

        /* JADX INFO: renamed from: a */
        private final Subscriber f91184a;

        /* JADX INFO: renamed from: b */
        private boolean f91185b;

        /* JADX INFO: renamed from: c */
        private EventHandler f91186c;

        /* JADX INFO: renamed from: d */
        private Boolean f91187d;

        AutoInit(Subscriber subscriber) {
            this.f91184a = subscriber;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m85333d(Event event) {
            if (m85336c()) {
                FirebaseMessaging.this.m85302J();
            }
        }

        /* JADX INFO: renamed from: e */
        private Boolean m85334e() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextM82279k = FirebaseMessaging.this.f91172a.m82279k();
            SharedPreferences sharedPreferences = contextM82279k.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextM82279k.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextM82279k.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        synchronized void m85335b() {
            try {
                if (this.f91185b) {
                    return;
                }
                Boolean boolM85334e = m85334e();
                this.f91187d = boolM85334e;
                if (boolM85334e == null) {
                    EventHandler eventHandler = new EventHandler() { // from class: com.google.firebase.messaging.s
                        @Override // com.google.firebase.events.EventHandler
                        /* JADX INFO: renamed from: a */
                        public final void mo82373a(Event event) {
                            this.f91361a.m85333d(event);
                        }
                    };
                    this.f91186c = eventHandler;
                    this.f91184a.mo82540a(DataCollectionDefaultChange.class, eventHandler);
                }
                this.f91185b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: c */
        synchronized boolean m85336c() {
            Boolean bool;
            try {
                m85335b();
                bool = this.f91187d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f91172a.m82283t();
        }
    }

    FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Subscriber subscriber, Metadata metadata, GmsRpc gmsRpc, Executor executor, Executor executor2, Executor executor3) {
        this.f91182k = false;
        f91170o = provider;
        this.f91172a = firebaseApp;
        this.f91173b = firebaseInstanceIdInternal;
        this.f91177f = new AutoInit(subscriber);
        Context contextM82279k = firebaseApp.m82279k();
        this.f91174c = contextM82279k;
        FcmLifecycleCallbacks fcmLifecycleCallbacks = new FcmLifecycleCallbacks();
        this.f91183l = fcmLifecycleCallbacks;
        this.f91181j = metadata;
        this.f91175d = gmsRpc;
        this.f91176e = new RequestDeduplicator(executor);
        this.f91178g = executor2;
        this.f91179h = executor3;
        Context contextM82279k2 = firebaseApp.m82279k();
        if (contextM82279k2 instanceof Application) {
            ((Application) contextM82279k2).registerActivityLifecycleCallbacks(fcmLifecycleCallbacks);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextM82279k2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.m85071b(new FirebaseInstanceIdInternal.NewTokenListener() { // from class: com.google.firebase.messaging.k
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f91301b.m85296C();
            }
        });
        Task taskM85503e = TopicsSubscriber.m85503e(this, metadata, gmsRpc, contextM82279k, FcmExecutors.m85290g());
        this.f91180i = taskM85503e;
        taskM85503e.addOnSuccessListener(executor2, new OnSuccessListener() { // from class: com.google.firebase.messaging.m
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f91302a.m85297D((TopicsSubscriber) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f91303b.m85298E();
            }
        });
    }

    FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi, Provider provider3, Subscriber subscriber) {
        this(firebaseApp, firebaseInstanceIdInternal, provider, provider2, firebaseInstallationsApi, provider3, subscriber, new Metadata(firebaseApp.m82279k()));
    }

    FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi, Provider provider3, Subscriber subscriber, Metadata metadata) {
        this(firebaseApp, firebaseInstanceIdInternal, provider3, subscriber, metadata, new GmsRpc(firebaseApp, metadata, provider, provider2, firebaseInstallationsApi), FcmExecutors.m85289f(), FcmExecutors.m85286c(), FcmExecutors.m85285b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public /* synthetic */ void m85294A(TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(m85325k());
        } catch (Exception e3) {
            taskCompletionSource.setException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public /* synthetic */ void m85295B(CloudMessage cloudMessage) {
        if (cloudMessage != null) {
            MessagingAnalytics.m85399y(cloudMessage.getIntent());
            m85317t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public /* synthetic */ void m85296C() {
        if (m85330w()) {
            m85302J();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public /* synthetic */ void m85297D(TopicsSubscriber topicsSubscriber) {
        if (m85330w()) {
            topicsSubscriber.m85513o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static /* synthetic */ TransportFactory m85299F() {
        return null;
    }

    /* JADX INFO: renamed from: H */
    private boolean m85300H() {
        ProxyNotificationInitializer.m85439c(this.f91174c);
        if (!ProxyNotificationInitializer.m85440d(this.f91174c)) {
            return false;
        }
        if (this.f91172a.m82278j(AnalyticsConnector.class) != null) {
            return true;
        }
        return MessagingAnalytics.m85375a() && f91170o != null;
    }

    /* JADX INFO: renamed from: I */
    private synchronized void m85301I() {
        if (!this.f91182k) {
            m85323K(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m85302J() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f91173b;
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.getToken();
        } else if (m85324L(m85329r())) {
            m85301I();
        }
    }

    @NonNull
    @Keep
    static synchronized FirebaseMessaging getInstance(@NonNull FirebaseApp firebaseApp) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) firebaseApp.m82278j(FirebaseMessaging.class);
        Preconditions.checkNotNull(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    /* JADX INFO: renamed from: n */
    public static synchronized FirebaseMessaging m85313n() {
        return getInstance(FirebaseApp.m82267l());
    }

    /* JADX INFO: renamed from: o */
    private static synchronized Store m85314o(Context context) {
        try {
            if (f91169n == null) {
                f91169n = new Store(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f91169n;
    }

    /* JADX INFO: renamed from: p */
    private String m85315p() {
        return "[DEFAULT]".equals(this.f91172a.m82280m()) ? "" : this.f91172a.m82282o();
    }

    /* JADX INFO: renamed from: s */
    public static TransportFactory m85316s() {
        return (TransportFactory) f91170o.get();
    }

    /* JADX INFO: renamed from: t */
    private void m85317t() {
        this.f91175d.m85358e().addOnSuccessListener(this.f91178g, new OnSuccessListener() { // from class: com.google.firebase.messaging.p
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f91306a.m85295B((CloudMessage) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void m85298E() {
        ProxyNotificationInitializer.m85439c(this.f91174c);
        ProxyNotificationPreferences.m85450g(this.f91174c, this.f91175d, m85300H());
        if (m85300H()) {
            m85317t();
        }
    }

    /* JADX INFO: renamed from: v */
    private void m85319v(String str) {
        if ("[DEFAULT]".equals(this.f91172a.m82280m())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f91172a.m82280m());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new FcmBroadcastProcessor(this.f91174c).m85282k(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public /* synthetic */ Task m85320y(String str, Store.Token token, String str2) {
        m85314o(this.f91174c).m85480f(m85315p(), str, str2, this.f91181j.m85404a());
        if (token == null || !str2.equals(token.f91224a)) {
            m85319v(str2);
        }
        return Tasks.forResult(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public /* synthetic */ Task m85321z(final String str, final Store.Token token) {
        return this.f91175d.m85359f().onSuccessTask(this.f91179h, new SuccessContinuation() { // from class: com.google.firebase.messaging.q
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.f91307a.m85320y(str, token, (String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: G */
    synchronized void m85322G(boolean z2) {
        this.f91182k = z2;
    }

    /* JADX INFO: renamed from: K */
    synchronized void m85323K(long j3) {
        m85326l(new SyncTask(this, Math.min(Math.max(30L, 2 * j3), f91168m)), j3);
        this.f91182k = true;
    }

    /* JADX INFO: renamed from: L */
    boolean m85324L(Store.Token token) {
        return token == null || token.m85483b(this.f91181j.m85404a());
    }

    /* JADX INFO: renamed from: k */
    String m85325k() throws IOException {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f91173b;
        if (firebaseInstanceIdInternal != null) {
            try {
                return (String) Tasks.await(firebaseInstanceIdInternal.m85070a());
            } catch (InterruptedException | ExecutionException e3) {
                throw new IOException(e3);
            }
        }
        final Store.Token tokenM85329r = m85329r();
        if (!m85324L(tokenM85329r)) {
            return tokenM85329r.f91224a;
        }
        final String strM85401c = Metadata.m85401c(this.f91172a);
        try {
            return (String) Tasks.await(this.f91176e.m85457b(strM85401c, new RequestDeduplicator.GetTokenRequest() { // from class: com.google.firebase.messaging.j
                @Override // com.google.firebase.messaging.RequestDeduplicator.GetTokenRequest
                public final Task start() {
                    return this.f91297a.m85321z(strM85401c, tokenM85329r);
                }
            }));
        } catch (InterruptedException | ExecutionException e4) {
            throw new IOException(e4);
        }
    }

    /* JADX INFO: renamed from: l */
    void m85326l(Runnable runnable, long j3) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f91171p == null) {
                    f91171p = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
                }
                f91171p.schedule(runnable, j3, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    Context m85327m() {
        return this.f91174c;
    }

    /* JADX INFO: renamed from: q */
    public Task m85328q() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f91173b;
        if (firebaseInstanceIdInternal != null) {
            return firebaseInstanceIdInternal.m85070a();
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f91178g.execute(new Runnable() { // from class: com.google.firebase.messaging.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f91304b.m85294A(taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: r */
    Store.Token m85329r() {
        return m85314o(this.f91174c).m85478d(m85315p(), Metadata.m85401c(this.f91172a));
    }

    /* JADX INFO: renamed from: w */
    public boolean m85330w() {
        return this.f91177f.m85336c();
    }

    /* JADX INFO: renamed from: x */
    boolean m85331x() {
        return this.f91181j.m85408g();
    }
}
