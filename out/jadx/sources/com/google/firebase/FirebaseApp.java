package com.google.firebase;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.compose.animation.core.AbstractC0565k;
import androidx.core.os.UserManagerCompat;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.components.Lazy;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.events.Publisher;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.inject.Provider;
import com.google.firebase.internal.DataCollectionConfigStorage;
import com.google.firebase.provider.FirebaseInitProvider;
import com.google.firebase.tracing.ComponentMonitor;
import com.google.firebase.tracing.FirebaseTrace;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseApp {

    /* JADX INFO: renamed from: k */
    private static final Object f88752k = new Object();

    /* JADX INFO: renamed from: l */
    static final Map f88753l = new ArrayMap();

    /* JADX INFO: renamed from: a */
    private final Context f88754a;

    /* JADX INFO: renamed from: b */
    private final String f88755b;

    /* JADX INFO: renamed from: c */
    private final FirebaseOptions f88756c;

    /* JADX INFO: renamed from: d */
    private final ComponentRuntime f88757d;

    /* JADX INFO: renamed from: g */
    private final Lazy f88760g;

    /* JADX INFO: renamed from: h */
    private final Provider f88761h;

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f88758e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    private final AtomicBoolean f88759f = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    private final List f88762i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j */
    private final List f88763j = new CopyOnWriteArrayList();

    /* JADX INFO: loaded from: classes13.dex */
    @KeepForSdk
    public interface BackgroundStateChangeListener {
        void onBackgroundStateChanged(boolean z2);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @TargetApi(14)
    private static class GlobalBackgroundStateListener implements BackgroundDetector.BackgroundStateChangeListener {

        /* JADX INFO: renamed from: a */
        private static AtomicReference f88764a = new AtomicReference();

        private GlobalBackgroundStateListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m82286b(Context context) {
            if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f88764a.get() == null) {
                    GlobalBackgroundStateListener globalBackgroundStateListener = new GlobalBackgroundStateListener();
                    if (AbstractC0565k.m3758a(f88764a, null, globalBackgroundStateListener)) {
                        BackgroundDetector.initialize(application);
                        BackgroundDetector.getInstance().addListener(globalBackgroundStateListener);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z2) {
            synchronized (FirebaseApp.f88752k) {
                try {
                    for (FirebaseApp firebaseApp : new ArrayList(FirebaseApp.f88753l.values())) {
                        if (firebaseApp.f88758e.get()) {
                            firebaseApp.m82275y(z2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @TargetApi(24)
    private static class UserUnlockReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: b */
        private static AtomicReference f88765b = new AtomicReference();

        /* JADX INFO: renamed from: a */
        private final Context f88766a;

        public UserUnlockReceiver(Context context) {
            this.f88766a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m82288b(Context context) {
            if (f88765b.get() == null) {
                UserUnlockReceiver userUnlockReceiver = new UserUnlockReceiver(context);
                if (AbstractC0565k.m3758a(f88765b, null, userUnlockReceiver)) {
                    context.registerReceiver(userUnlockReceiver, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m82289c() {
            this.f88766a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (FirebaseApp.f88752k) {
                try {
                    Iterator it = FirebaseApp.f88753l.values().iterator();
                    while (it.hasNext()) {
                        ((FirebaseApp) it.next()).m82268p();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            m82289c();
        }
    }

    protected FirebaseApp(final Context context, String str, FirebaseOptions firebaseOptions) {
        this.f88754a = (Context) Preconditions.checkNotNull(context);
        this.f88755b = Preconditions.checkNotEmpty(str);
        this.f88756c = (FirebaseOptions) Preconditions.checkNotNull(firebaseOptions);
        StartupTime startupTimeM86382b = FirebaseInitProvider.m86382b();
        FirebaseTrace.m87056b("Firebase");
        FirebaseTrace.m87056b("ComponentDiscovery");
        List listM82484b = ComponentDiscovery.m82481c(context, ComponentDiscoveryService.class).m82484b();
        FirebaseTrace.m87055a();
        FirebaseTrace.m87056b("Runtime");
        ComponentRuntime.Builder builderM82510g = ComponentRuntime.m82492m(UiExecutor.INSTANCE).m82508d(listM82484b).m82507c(new FirebaseCommonRegistrar()).m82507c(new ExecutorsRegistrar()).m82506b(Component.m82451s(context, Context.class, new Class[0])).m82506b(Component.m82451s(this, FirebaseApp.class, new Class[0])).m82506b(Component.m82451s(firebaseOptions, FirebaseOptions.class, new Class[0])).m82510g(new ComponentMonitor());
        if (UserManagerCompat.m27482a(context) && FirebaseInitProvider.m86383c()) {
            builderM82510g.m82506b(Component.m82451s(startupTimeM86382b, StartupTime.class, new Class[0]));
        }
        ComponentRuntime componentRuntimeM82509e = builderM82510g.m82509e();
        this.f88757d = componentRuntimeM82509e;
        FirebaseTrace.m87055a();
        this.f88760g = new Lazy(new Provider() { // from class: com.google.firebase.a
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return this.f88784a.m82272v(context);
            }
        });
        this.f88761h = componentRuntimeM82509e.mo82473c(DefaultHeartBeatController.class);
        m82276g(new BackgroundStateChangeListener() { // from class: com.google.firebase.b
            @Override // com.google.firebase.FirebaseApp.BackgroundStateChangeListener
            public final void onBackgroundStateChanged(boolean z2) {
                this.f88922a.m82273w(z2);
            }
        });
        FirebaseTrace.m87055a();
    }

    /* JADX INFO: renamed from: i */
    private void m82266i() {
        Preconditions.checkState(!this.f88759f.get(), "FirebaseApp was deleted");
    }

    /* JADX INFO: renamed from: l */
    public static FirebaseApp m82267l() {
        FirebaseApp firebaseApp;
        synchronized (f88752k) {
            try {
                firebaseApp = (FirebaseApp) f88753l.get("[DEFAULT]");
                if (firebaseApp == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((DefaultHeartBeatController) firebaseApp.f88761h.get()).m85045l();
            } catch (Throwable th) {
                throw th;
            }
        }
        return firebaseApp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m82268p() {
        if (!UserManagerCompat.m27482a(this.f88754a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m82280m());
            UserUnlockReceiver.m82288b(this.f88754a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m82280m());
        this.f88757d.m82503p(m82284u());
        ((DefaultHeartBeatController) this.f88761h.get()).m85045l();
    }

    /* JADX INFO: renamed from: q */
    public static FirebaseApp m82269q(Context context) {
        synchronized (f88752k) {
            try {
                if (f88753l.containsKey("[DEFAULT]")) {
                    return m82267l();
                }
                FirebaseOptions firebaseOptionsM82305a = FirebaseOptions.m82305a(context);
                if (firebaseOptionsM82305a == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return m82270r(context, firebaseOptionsM82305a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static FirebaseApp m82270r(Context context, FirebaseOptions firebaseOptions) {
        return m82271s(context, firebaseOptions, "[DEFAULT]");
    }

    /* JADX INFO: renamed from: s */
    public static FirebaseApp m82271s(Context context, FirebaseOptions firebaseOptions, String str) {
        FirebaseApp firebaseApp;
        GlobalBackgroundStateListener.m82286b(context);
        String strM82274x = m82274x(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f88752k) {
            Map map = f88753l;
            Preconditions.checkState(!map.containsKey(strM82274x), "FirebaseApp name " + strM82274x + " already exists!");
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            firebaseApp = new FirebaseApp(context, strM82274x, firebaseOptions);
            map.put(strM82274x, firebaseApp);
        }
        firebaseApp.m82268p();
        return firebaseApp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public /* synthetic */ DataCollectionConfigStorage m82272v(Context context) {
        return new DataCollectionConfigStorage(context, m82282o(), (Publisher) this.f88757d.mo82471a(Publisher.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public /* synthetic */ void m82273w(boolean z2) {
        if (z2) {
            return;
        }
        ((DefaultHeartBeatController) this.f88761h.get()).m85045l();
    }

    /* JADX INFO: renamed from: x */
    private static String m82274x(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m82275y(boolean z2) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f88762i.iterator();
        while (it.hasNext()) {
            ((BackgroundStateChangeListener) it.next()).onBackgroundStateChanged(z2);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof FirebaseApp) {
            return this.f88755b.equals(((FirebaseApp) obj).m82280m());
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m82276g(BackgroundStateChangeListener backgroundStateChangeListener) {
        m82266i();
        if (this.f88758e.get() && BackgroundDetector.getInstance().isInBackground()) {
            backgroundStateChangeListener.onBackgroundStateChanged(true);
        }
        this.f88762i.add(backgroundStateChangeListener);
    }

    /* JADX INFO: renamed from: h */
    public void m82277h(FirebaseAppLifecycleListener firebaseAppLifecycleListener) {
        m82266i();
        Preconditions.checkNotNull(firebaseAppLifecycleListener);
        this.f88763j.add(firebaseAppLifecycleListener);
    }

    public int hashCode() {
        return this.f88755b.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public Object m82278j(Class cls) {
        m82266i();
        return this.f88757d.mo82471a(cls);
    }

    /* JADX INFO: renamed from: k */
    public Context m82279k() {
        m82266i();
        return this.f88754a;
    }

    /* JADX INFO: renamed from: m */
    public String m82280m() {
        m82266i();
        return this.f88755b;
    }

    /* JADX INFO: renamed from: n */
    public FirebaseOptions m82281n() {
        m82266i();
        return this.f88756c;
    }

    /* JADX INFO: renamed from: o */
    public String m82282o() {
        return Base64Utils.encodeUrlSafeNoPadding(m82280m().getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(m82281n().m82307c().getBytes(Charset.defaultCharset()));
    }

    /* JADX INFO: renamed from: t */
    public boolean m82283t() {
        m82266i();
        return ((DataCollectionConfigStorage) this.f88760g.get()).m85223b();
    }

    public String toString() {
        return Objects.toStringHelper(this).add("name", this.f88755b).add("options", this.f88756c).toString();
    }

    /* JADX INFO: renamed from: u */
    public boolean m82284u() {
        return "[DEFAULT]".equals(m82280m());
    }
}
