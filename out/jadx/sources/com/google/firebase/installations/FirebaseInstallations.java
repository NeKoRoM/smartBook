package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.internal.FidListener;
import com.google.firebase.installations.internal.FidListenerHandle;
import com.google.firebase.installations.local.IidStore;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import com.google.firebase.installations.remote.FirebaseInstallationServiceClient;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseInstallations implements FirebaseInstallationsApi {

    /* JADX INFO: renamed from: m */
    private static final Object f91001m = new Object();

    /* JADX INFO: renamed from: n */
    private static final ThreadFactory f91002n = new ThreadFactory() { // from class: com.google.firebase.installations.FirebaseInstallations.1

        /* JADX INFO: renamed from: b */
        private final AtomicInteger f91015b = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f91015b.getAndIncrement())));
        }
    };

    /* JADX INFO: renamed from: a */
    private final FirebaseApp f91003a;

    /* JADX INFO: renamed from: b */
    private final FirebaseInstallationServiceClient f91004b;

    /* JADX INFO: renamed from: c */
    private final PersistedInstallation f91005c;

    /* JADX INFO: renamed from: d */
    private final Utils f91006d;

    /* JADX INFO: renamed from: e */
    private final Lazy f91007e;

    /* JADX INFO: renamed from: f */
    private final RandomFidGenerator f91008f;

    /* JADX INFO: renamed from: g */
    private final Object f91009g;

    /* JADX INFO: renamed from: h */
    private final ExecutorService f91010h;

    /* JADX INFO: renamed from: i */
    private final Executor f91011i;

    /* JADX INFO: renamed from: j */
    private String f91012j;

    /* JADX INFO: renamed from: k */
    private Set f91013k;

    /* JADX INFO: renamed from: l */
    private final List f91014l;

    /* JADX INFO: renamed from: com.google.firebase.installations.FirebaseInstallations$2 */
    /* JADX INFO: loaded from: classes3.dex */
    class C120672 implements FidListenerHandle {
    }

    /* JADX INFO: renamed from: com.google.firebase.installations.FirebaseInstallations$3 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C120683 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f91016a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f91017b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            f91017b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91017b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91017b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            f91016a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f91016a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    FirebaseInstallations(final FirebaseApp firebaseApp, Provider provider, ExecutorService executorService, Executor executor) {
        this(executorService, executor, firebaseApp, new FirebaseInstallationServiceClient(firebaseApp.m82279k(), provider), new PersistedInstallation(firebaseApp), Utils.m85121c(), new Lazy(new Provider() { // from class: com.google.firebase.installations.a
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return FirebaseInstallations.m85107y(firebaseApp);
            }
        }), new RandomFidGenerator());
    }

    FirebaseInstallations(ExecutorService executorService, Executor executor, FirebaseApp firebaseApp, FirebaseInstallationServiceClient firebaseInstallationServiceClient, PersistedInstallation persistedInstallation, Utils utils, Lazy lazy, RandomFidGenerator randomFidGenerator) {
        this.f91009g = new Object();
        this.f91013k = new HashSet();
        this.f91014l = new ArrayList();
        this.f91003a = firebaseApp;
        this.f91004b = firebaseInstallationServiceClient;
        this.f91005c = persistedInstallation;
        this.f91006d = utils;
        this.f91007e = lazy;
        this.f91008f = randomFidGenerator;
        this.f91010h = executorService;
        this.f91011i = executor;
    }

    /* JADX INFO: renamed from: A */
    private String m85081A(PersistedInstallationEntry persistedInstallationEntry) {
        if ((!this.f91003a.m82280m().equals("CHIME_ANDROID_SDK") && !this.f91003a.m82284u()) || !persistedInstallationEntry.m85165m()) {
            return this.f91008f.m85120a();
        }
        String strM85153f = m85098o().m85153f();
        return TextUtils.isEmpty(strM85153f) ? this.f91008f.m85120a() : strM85153f;
    }

    /* JADX INFO: renamed from: B */
    private PersistedInstallationEntry m85082B(PersistedInstallationEntry persistedInstallationEntry) throws FirebaseInstallationsException {
        InstallationResponse installationResponseM85207d = this.f91004b.m85207d(m85110l(), persistedInstallationEntry.mo85132d(), m85112t(), m85111m(), (persistedInstallationEntry.mo85132d() == null || persistedInstallationEntry.mo85132d().length() != 11) ? null : m85098o().m85154i());
        int i3 = C120683.f91016a[installationResponseM85207d.mo85175e().ordinal()];
        if (i3 == 1) {
            return persistedInstallationEntry.m85170s(installationResponseM85207d.mo85173c(), installationResponseM85207d.mo85174d(), this.f91006d.m85126b(), installationResponseM85207d.mo85172b().mo85184c(), installationResponseM85207d.mo85172b().mo85185d());
        }
        if (i3 == 2) {
            return persistedInstallationEntry.m85168q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: C */
    private void m85083C(Exception exc) {
        synchronized (this.f91009g) {
            try {
                Iterator it = this.f91014l.iterator();
                while (it.hasNext()) {
                    if (((StateListener) it.next()).mo85115a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private void m85084D(PersistedInstallationEntry persistedInstallationEntry) {
        synchronized (this.f91009g) {
            try {
                Iterator it = this.f91014l.iterator();
                while (it.hasNext()) {
                    if (((StateListener) it.next()).mo85116b(persistedInstallationEntry)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private synchronized void m85085E(String str) {
        this.f91012j = str;
    }

    /* JADX INFO: renamed from: F */
    private synchronized void m85086F(PersistedInstallationEntry persistedInstallationEntry, PersistedInstallationEntry persistedInstallationEntry2) {
        if (this.f91013k.size() != 0 && !TextUtils.equals(persistedInstallationEntry.mo85132d(), persistedInstallationEntry2.mo85132d())) {
            Iterator it = this.f91013k.iterator();
            while (it.hasNext()) {
                ((FidListener) it.next()).m85129a(persistedInstallationEntry2.mo85132d());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private Task m85091f() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m85093h(new GetAuthTokenListener(this.f91006d, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: g */
    private Task m85092g() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m85093h(new GetIdListener(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: h */
    private void m85093h(StateListener stateListener) {
        synchronized (this.f91009g) {
            this.f91014l.add(stateListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void m85104v(boolean z2) {
        PersistedInstallationEntry persistedInstallationEntryM85082B;
        PersistedInstallationEntry persistedInstallationEntryM85101r = m85101r();
        try {
            if (persistedInstallationEntryM85101r.m85161i() || persistedInstallationEntryM85101r.m85164l()) {
                persistedInstallationEntryM85082B = m85082B(persistedInstallationEntryM85101r);
            } else {
                if (!z2 && !this.f91006d.m85128f(persistedInstallationEntryM85101r)) {
                    return;
                }
                persistedInstallationEntryM85082B = m85096k(persistedInstallationEntryM85101r);
            }
            m85103u(persistedInstallationEntryM85082B);
            m85086F(persistedInstallationEntryM85101r, persistedInstallationEntryM85082B);
            if (persistedInstallationEntryM85082B.m85163k()) {
                m85085E(persistedInstallationEntryM85082B.mo85132d());
            }
            if (persistedInstallationEntryM85082B.m85161i()) {
                m85083C(new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG));
            } else if (persistedInstallationEntryM85082B.m85162j()) {
                m85083C(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                m85084D(persistedInstallationEntryM85082B);
            }
        } catch (FirebaseInstallationsException e3) {
            m85083C(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void m85106x(final boolean z2) {
        PersistedInstallationEntry persistedInstallationEntryM85102s = m85102s();
        if (z2) {
            persistedInstallationEntryM85102s = persistedInstallationEntryM85102s.m85167p();
        }
        m85084D(persistedInstallationEntryM85102s);
        this.f91011i.execute(new Runnable() { // from class: com.google.firebase.installations.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f91036b.m85104v(z2);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    private PersistedInstallationEntry m85096k(PersistedInstallationEntry persistedInstallationEntry) throws FirebaseInstallationsException {
        TokenResult tokenResultM85208e = this.f91004b.m85208e(m85110l(), persistedInstallationEntry.mo85132d(), m85112t(), persistedInstallationEntry.mo85134f());
        int i3 = C120683.f91017b[tokenResultM85208e.mo85183b().ordinal()];
        if (i3 == 1) {
            return persistedInstallationEntry.m85166o(tokenResultM85208e.mo85184c(), tokenResultM85208e.mo85185d(), this.f91006d.m85126b());
        }
        if (i3 == 2) {
            return persistedInstallationEntry.m85168q("BAD CONFIG");
        }
        if (i3 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        m85085E(null);
        return persistedInstallationEntry.m85169r();
    }

    /* JADX INFO: renamed from: n */
    private synchronized String m85097n() {
        return this.f91012j;
    }

    /* JADX INFO: renamed from: o */
    private IidStore m85098o() {
        return (IidStore) this.f91007e.get();
    }

    /* JADX INFO: renamed from: p */
    public static FirebaseInstallations m85099p() {
        return m85100q(FirebaseApp.m82267l());
    }

    /* JADX INFO: renamed from: q */
    public static FirebaseInstallations m85100q(FirebaseApp firebaseApp) {
        Preconditions.checkArgument(firebaseApp != null, "Null is not a valid value of FirebaseApp.");
        return (FirebaseInstallations) firebaseApp.m82278j(FirebaseInstallationsApi.class);
    }

    /* JADX INFO: renamed from: r */
    private PersistedInstallationEntry m85101r() {
        PersistedInstallationEntry persistedInstallationEntryM85158d;
        synchronized (f91001m) {
            try {
                CrossProcessLock crossProcessLockM85079a = CrossProcessLock.m85079a(this.f91003a.m82279k(), "generatefid.lock");
                try {
                    persistedInstallationEntryM85158d = this.f91005c.m85158d();
                    if (crossProcessLockM85079a != null) {
                        crossProcessLockM85079a.m85080b();
                    }
                } catch (Throwable th) {
                    if (crossProcessLockM85079a != null) {
                        crossProcessLockM85079a.m85080b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return persistedInstallationEntryM85158d;
    }

    /* JADX INFO: renamed from: s */
    private PersistedInstallationEntry m85102s() {
        PersistedInstallationEntry persistedInstallationEntryM85158d;
        synchronized (f91001m) {
            try {
                CrossProcessLock crossProcessLockM85079a = CrossProcessLock.m85079a(this.f91003a.m82279k(), "generatefid.lock");
                try {
                    persistedInstallationEntryM85158d = this.f91005c.m85158d();
                    if (persistedInstallationEntryM85158d.m85162j()) {
                        persistedInstallationEntryM85158d = this.f91005c.m85157b(persistedInstallationEntryM85158d.m85171t(m85081A(persistedInstallationEntryM85158d)));
                    }
                    if (crossProcessLockM85079a != null) {
                        crossProcessLockM85079a.m85080b();
                    }
                } catch (Throwable th) {
                    if (crossProcessLockM85079a != null) {
                        crossProcessLockM85079a.m85080b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return persistedInstallationEntryM85158d;
    }

    /* JADX INFO: renamed from: u */
    private void m85103u(PersistedInstallationEntry persistedInstallationEntry) {
        synchronized (f91001m) {
            try {
                CrossProcessLock crossProcessLockM85079a = CrossProcessLock.m85079a(this.f91003a.m82279k(), "generatefid.lock");
                try {
                    this.f91005c.m85157b(persistedInstallationEntry);
                    if (crossProcessLockM85079a != null) {
                        crossProcessLockM85079a.m85080b();
                    }
                } catch (Throwable th) {
                    if (crossProcessLockM85079a != null) {
                        crossProcessLockM85079a.m85080b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public /* synthetic */ void m85105w() {
        m85106x(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static /* synthetic */ IidStore m85107y(FirebaseApp firebaseApp) {
        return new IidStore(firebaseApp);
    }

    /* JADX INFO: renamed from: z */
    private void m85108z() {
        Preconditions.checkNotEmpty(m85111m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(m85112t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(m85110l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(Utils.m85124h(m85111m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(Utils.m85123g(m85110l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    /* JADX INFO: renamed from: a */
    public Task mo85109a(final boolean z2) {
        m85108z();
        Task taskM85091f = m85091f();
        this.f91010h.execute(new Runnable() { // from class: com.google.firebase.installations.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f91034b.m85106x(z2);
            }
        });
        return taskM85091f;
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    public Task getId() {
        m85108z();
        String strM85097n = m85097n();
        if (strM85097n != null) {
            return Tasks.forResult(strM85097n);
        }
        Task taskM85092g = m85092g();
        this.f91010h.execute(new Runnable() { // from class: com.google.firebase.installations.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f91033b.m85105w();
            }
        });
        return taskM85092g;
    }

    /* JADX INFO: renamed from: l */
    String m85110l() {
        return this.f91003a.m82281n().m82306b();
    }

    /* JADX INFO: renamed from: m */
    String m85111m() {
        return this.f91003a.m82281n().m82307c();
    }

    /* JADX INFO: renamed from: t */
    String m85112t() {
        return this.f91003a.m82281n().m82310f();
    }
}
