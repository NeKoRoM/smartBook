package com.google.firebase.appcheck.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseException;
import com.google.firebase.appcheck.AppCheckProvider;
import com.google.firebase.appcheck.AppCheckToken;
import com.google.firebase.appcheck.FirebaseAppCheck;
import com.google.firebase.appcheck.internal.util.Clock;
import com.google.firebase.appcheck.interop.AppCheckTokenListener;
import com.google.firebase.inject.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultFirebaseAppCheck extends FirebaseAppCheck {

    /* JADX INFO: renamed from: a */
    private final FirebaseApp f88864a;

    /* JADX INFO: renamed from: b */
    private final Provider f88865b;

    /* JADX INFO: renamed from: c */
    private final List f88866c;

    /* JADX INFO: renamed from: d */
    private final List f88867d;

    /* JADX INFO: renamed from: e */
    private final StorageHelper f88868e;

    /* JADX INFO: renamed from: f */
    private final TokenRefreshManager f88869f;

    /* JADX INFO: renamed from: g */
    private final Executor f88870g;

    /* JADX INFO: renamed from: h */
    private final Executor f88871h;

    /* JADX INFO: renamed from: i */
    private final Executor f88872i;

    /* JADX INFO: renamed from: j */
    private final Task f88873j;

    /* JADX INFO: renamed from: k */
    private final Clock f88874k;

    /* JADX INFO: renamed from: l */
    private AppCheckProvider f88875l;

    /* JADX INFO: renamed from: m */
    private AppCheckToken f88876m;

    /* JADX INFO: renamed from: n */
    private Task f88877n;

    public DefaultFirebaseAppCheck(FirebaseApp firebaseApp, Provider provider, Executor executor, Executor executor2, Executor executor3, ScheduledExecutorService scheduledExecutorService) {
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotNull(provider);
        this.f88864a = firebaseApp;
        this.f88865b = provider;
        this.f88866c = new ArrayList();
        this.f88867d = new ArrayList();
        this.f88868e = new StorageHelper(firebaseApp.m82279k(), firebaseApp.m82282o());
        this.f88869f = new TokenRefreshManager(firebaseApp.m82279k(), this, executor2, scheduledExecutorService);
        this.f88870g = executor;
        this.f88871h = executor2;
        this.f88872i = executor3;
        this.f88873j = m82400o(executor3);
        this.f88874k = new Clock.DefaultClock();
    }

    /* JADX INFO: renamed from: i */
    private boolean m82394i() {
        AppCheckToken appCheckToken = this.f88876m;
        return appCheckToken != null && appCheckToken.mo82374a() - this.f88874k.currentTimeMillis() > 300000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public /* synthetic */ Task m82395j(AppCheckToken appCheckToken) {
        m82401q(appCheckToken);
        Iterator it = this.f88867d.iterator();
        while (it.hasNext()) {
            ((FirebaseAppCheck.AppCheckListener) it.next()).m82378a(appCheckToken);
        }
        DefaultAppCheckTokenResult defaultAppCheckTokenResultM82387c = DefaultAppCheckTokenResult.m82387c(appCheckToken);
        Iterator it2 = this.f88866c.iterator();
        while (it2.hasNext()) {
            ((AppCheckTokenListener) it2.next()).mo82436a(defaultAppCheckTokenResultM82387c);
        }
        return Tasks.forResult(appCheckToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Task m82396k(Task task) {
        return task.isSuccessful() ? Tasks.forResult(DefaultAppCheckTokenResult.m82387c((AppCheckToken) task.getResult())) : Tasks.forResult(DefaultAppCheckTokenResult.m82388d(new FirebaseException(task.getException().getMessage(), task.getException())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ Task m82397l(boolean z2, Task task) {
        if (!z2 && m82394i()) {
            return Tasks.forResult(DefaultAppCheckTokenResult.m82387c(this.f88876m));
        }
        if (this.f88875l == null) {
            return Tasks.forResult(DefaultAppCheckTokenResult.m82388d(new FirebaseException("No AppCheckProvider installed.")));
        }
        Task task2 = this.f88877n;
        if (task2 == null || task2.isComplete() || this.f88877n.isCanceled()) {
            this.f88877n = m82404h();
        }
        return this.f88877n.continueWithTask(this.f88871h, new Continuation() { // from class: com.google.firebase.appcheck.internal.b
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task3) {
                return DefaultFirebaseAppCheck.m82396k(task3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void m82398m(TaskCompletionSource taskCompletionSource) {
        AppCheckToken appCheckTokenM82417d = this.f88868e.m82417d();
        if (appCheckTokenM82417d != null) {
            m82405p(appCheckTokenM82417d);
        }
        taskCompletionSource.setResult(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void m82399n(AppCheckToken appCheckToken) {
        this.f88868e.m82418e(appCheckToken);
    }

    /* JADX INFO: renamed from: o */
    private Task m82400o(Executor executor) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        executor.execute(new Runnable() { // from class: com.google.firebase.appcheck.internal.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f88900b.m82398m(taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: q */
    private void m82401q(final AppCheckToken appCheckToken) {
        this.f88872i.execute(new Runnable() { // from class: com.google.firebase.appcheck.internal.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f88903b.m82399n(appCheckToken);
            }
        });
        m82405p(appCheckToken);
        this.f88869f.m82424d(appCheckToken);
    }

    @Override // com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider
    /* JADX INFO: renamed from: a */
    public Task mo82402a(final boolean z2) {
        return this.f88873j.continueWithTask(this.f88871h, new Continuation() { // from class: com.google.firebase.appcheck.internal.a
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f88898a.m82397l(z2, task);
            }
        });
    }

    @Override // com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider
    /* JADX INFO: renamed from: b */
    public void mo82403b(AppCheckTokenListener appCheckTokenListener) {
        Preconditions.checkNotNull(appCheckTokenListener);
        this.f88866c.add(appCheckTokenListener);
        this.f88869f.m82425e(this.f88866c.size() + this.f88867d.size());
        if (m82394i()) {
            appCheckTokenListener.mo82436a(DefaultAppCheckTokenResult.m82387c(this.f88876m));
        }
    }

    /* JADX INFO: renamed from: h */
    Task m82404h() {
        return this.f88875l.getToken().onSuccessTask(this.f88870g, new SuccessContinuation() { // from class: com.google.firebase.appcheck.internal.d
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.f88902a.m82395j((AppCheckToken) obj);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    void m82405p(AppCheckToken appCheckToken) {
        this.f88876m = appCheckToken;
    }
}
