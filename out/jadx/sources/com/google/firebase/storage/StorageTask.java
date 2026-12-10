package com.google.firebase.storage;

import android.app.Activity;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.storage.StorageTask.ProvideError;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public abstract class StorageTask<ResultT extends ProvideError> extends ControllableTask<ResultT> {

    /* JADX INFO: renamed from: j */
    private static final HashMap f92447j;

    /* JADX INFO: renamed from: k */
    private static final HashMap f92448k;

    /* JADX INFO: renamed from: a */
    protected final Object f92449a;

    /* JADX INFO: renamed from: b */
    final TaskListenerImpl f92450b;

    /* JADX INFO: renamed from: c */
    final TaskListenerImpl f92451c;

    /* JADX INFO: renamed from: d */
    final TaskListenerImpl f92452d;

    /* JADX INFO: renamed from: e */
    final TaskListenerImpl f92453e;

    /* JADX INFO: renamed from: f */
    final TaskListenerImpl f92454f;

    /* JADX INFO: renamed from: g */
    final TaskListenerImpl f92455g;

    /* JADX INFO: renamed from: h */
    private volatile int f92456h;

    /* JADX INFO: renamed from: i */
    private ProvideError f92457i;

    /* JADX INFO: loaded from: classes.dex */
    protected interface ProvideError {
        Exception getError();
    }

    /* JADX INFO: loaded from: classes8.dex */
    public class SnapshotBase implements ProvideError {

        /* JADX INFO: renamed from: a */
        private final Exception f92458a;

        public SnapshotBase(Exception exc) {
            if (exc != null) {
                this.f92458a = exc;
                return;
            }
            if (StorageTask.this.isCanceled()) {
                this.f92458a = StorageException.m86868c(Status.RESULT_CANCELED);
            } else if (StorageTask.this.m86958u() == 64) {
                this.f92458a = StorageException.m86868c(Status.RESULT_INTERNAL_ERROR);
            } else {
                this.f92458a = null;
            }
        }

        @Override // com.google.firebase.storage.StorageTask.ProvideError
        public Exception getError() {
            return this.f92458a;
        }
    }

    static {
        HashMap map = new HashMap();
        f92447j = map;
        HashMap map2 = new HashMap();
        f92448k = map2;
        map.put(1, new HashSet(Arrays.asList(16, 256)));
        map.put(2, new HashSet(Arrays.asList(8, 32)));
        map.put(4, new HashSet(Arrays.asList(8, 32)));
        map.put(16, new HashSet(Arrays.asList(2, 256)));
        map.put(64, new HashSet(Arrays.asList(2, 256)));
        map2.put(1, new HashSet(Arrays.asList(2, 64)));
        map2.put(2, new HashSet(Arrays.asList(4, 64, 128)));
        map2.put(4, new HashSet(Arrays.asList(4, 64, 128)));
        map2.put(8, new HashSet(Arrays.asList(16, 64, 128)));
        map2.put(32, new HashSet(Arrays.asList(256, 64, 128)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public /* synthetic */ void m86920B(Continuation continuation, TaskCompletionSource taskCompletionSource, Task task) {
        try {
            Object objThen = continuation.then(this);
            if (taskCompletionSource.getTask().isComplete()) {
                return;
            }
            taskCompletionSource.setResult(objThen);
        } catch (RuntimeExecutionException e3) {
            if (e3.getCause() instanceof Exception) {
                taskCompletionSource.setException((Exception) e3.getCause());
            } else {
                taskCompletionSource.setException(e3);
            }
        } catch (Exception e4) {
            taskCompletionSource.setException(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public /* synthetic */ void m86921C(Continuation continuation, TaskCompletionSource taskCompletionSource, CancellationTokenSource cancellationTokenSource, Task task) {
        try {
            Task task2 = (Task) continuation.then(this);
            if (taskCompletionSource.getTask().isComplete()) {
                return;
            }
            if (task2 == null) {
                taskCompletionSource.setException(new NullPointerException("Continuation returned null"));
                return;
            }
            task2.addOnSuccessListener(new C12250h(taskCompletionSource));
            task2.addOnFailureListener(new C12251i(taskCompletionSource));
            Objects.requireNonNull(cancellationTokenSource);
            task2.addOnCanceledListener(new C12252j(cancellationTokenSource));
        } catch (RuntimeExecutionException e3) {
            if (e3.getCause() instanceof Exception) {
                taskCompletionSource.setException((Exception) e3.getCause());
            } else {
                taskCompletionSource.setException(e3);
            }
        } catch (Exception e4) {
            taskCompletionSource.setException(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m86922D(SuccessContinuation successContinuation, TaskCompletionSource taskCompletionSource, CancellationTokenSource cancellationTokenSource, ProvideError provideError) {
        try {
            Task taskThen = successContinuation.then(provideError);
            Objects.requireNonNull(taskCompletionSource);
            taskThen.addOnSuccessListener(new C12250h(taskCompletionSource));
            taskThen.addOnFailureListener(new C12251i(taskCompletionSource));
            Objects.requireNonNull(cancellationTokenSource);
            taskThen.addOnCanceledListener(new C12252j(cancellationTokenSource));
        } catch (RuntimeExecutionException e3) {
            if (e3.getCause() instanceof Exception) {
                taskCompletionSource.setException((Exception) e3.getCause());
            } else {
                taskCompletionSource.setException(e3);
            }
        } catch (Exception e4) {
            taskCompletionSource.setException(e4);
        }
    }

    /* JADX INFO: renamed from: P */
    private Task m86923P(Executor executor, final SuccessContinuation successContinuation) {
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        this.f92450b.m86985d(null, executor, new OnSuccessListener() { // from class: com.google.firebase.storage.g
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                StorageTask.m86922D(successContinuation, taskCompletionSource, cancellationTokenSource, (StorageTask.ProvideError) obj);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: r */
    private Task m86927r(Executor executor, final Continuation continuation) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f92452d.m86985d(null, executor, new OnCompleteListener() { // from class: com.google.firebase.storage.e
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f92521a.m86920B(continuation, taskCompletionSource, task);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: s */
    private Task m86928s(Executor executor, final Continuation continuation) {
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        this.f92452d.m86985d(null, executor, new OnCompleteListener() { // from class: com.google.firebase.storage.f
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f92524a.m86921C(continuation, taskCompletionSource, cancellationTokenSource, task);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: t */
    private ProvideError m86929t() {
        ProvideError provideError = this.f92457i;
        if (provideError != null) {
            return provideError;
        }
        if (!isComplete()) {
            return null;
        }
        if (this.f92457i == null) {
            this.f92457i = m86941N();
        }
        return this.f92457i;
    }

    /* JADX INFO: renamed from: x */
    private String m86930x(int i3) {
        if (i3 == 1) {
            return "INTERNAL_STATE_NOT_STARTED";
        }
        if (i3 == 2) {
            return "INTERNAL_STATE_QUEUED";
        }
        if (i3 == 4) {
            return "INTERNAL_STATE_IN_PROGRESS";
        }
        if (i3 == 8) {
            return "INTERNAL_STATE_PAUSING";
        }
        if (i3 == 16) {
            return "INTERNAL_STATE_PAUSED";
        }
        if (i3 == 32) {
            return "INTERNAL_STATE_CANCELING";
        }
        if (i3 == 64) {
            return "INTERNAL_STATE_FAILURE";
        }
        if (i3 != 128) {
            return i3 != 256 ? "Unknown Internal State!" : "INTERNAL_STATE_CANCELED";
        }
        return "INTERNAL_STATE_SUCCESS";
    }

    /* JADX INFO: renamed from: y */
    private String m86931y(int[] iArr) {
        if (iArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 : iArr) {
            sb.append(m86930x(i3));
            sb.append(", ");
        }
        return sb.substring(0, sb.length() - 2);
    }

    /* JADX INFO: renamed from: A */
    Object m86932A() {
        return this.f92449a;
    }

    /* JADX INFO: renamed from: E */
    protected void mo86848E() {
    }

    /* JADX INFO: renamed from: F */
    protected void m86933F() {
    }

    /* JADX INFO: renamed from: G */
    protected void m86934G() {
    }

    /* JADX INFO: renamed from: H */
    protected void mo86935H() {
    }

    /* JADX INFO: renamed from: I */
    protected void m86936I() {
    }

    /* JADX INFO: renamed from: J */
    protected void m86937J() {
    }

    /* JADX INFO: renamed from: K */
    public StorageTask m86938K(OnCompleteListener onCompleteListener) {
        Preconditions.checkNotNull(onCompleteListener);
        this.f92452d.m86982e(onCompleteListener);
        return this;
    }

    /* JADX INFO: renamed from: L */
    public StorageTask m86939L(OnPausedListener onPausedListener) {
        Preconditions.checkNotNull(onPausedListener);
        this.f92455g.m86982e(onPausedListener);
        return this;
    }

    /* JADX INFO: renamed from: M */
    public StorageTask m86940M(OnProgressListener onProgressListener) {
        Preconditions.checkNotNull(onProgressListener);
        this.f92454f.m86982e(onProgressListener);
        return this;
    }

    /* JADX INFO: renamed from: N */
    ProvideError m86941N() {
        ProvideError provideErrorMo86849O;
        synchronized (this.f92449a) {
            provideErrorMo86849O = mo86849O();
        }
        return provideErrorMo86849O;
    }

    /* JADX INFO: renamed from: O */
    abstract ProvideError mo86849O();

    /* JADX INFO: renamed from: Q */
    boolean m86942Q(int i3, boolean z2) {
        return m86943R(new int[]{i3}, z2);
    }

    /* JADX INFO: renamed from: R */
    boolean m86943R(int[] iArr, boolean z2) {
        HashMap map = z2 ? f92447j : f92448k;
        synchronized (this.f92449a) {
            try {
                for (int i3 : iArr) {
                    HashSet hashSet = (HashSet) map.get(Integer.valueOf(m86958u()));
                    if (hashSet != null && hashSet.contains(Integer.valueOf(i3))) {
                        this.f92456h = i3;
                        int i4 = this.f92456h;
                        if (i4 == 2) {
                            StorageTaskManager.m86961b().m86962a(this);
                            m86936I();
                        } else if (i4 == 4) {
                            mo86935H();
                        } else if (i4 == 16) {
                            m86934G();
                        } else if (i4 == 64) {
                            m86933F();
                        } else if (i4 == 128) {
                            m86937J();
                        } else if (i4 == 256) {
                            mo86848E();
                        }
                        this.f92450b.m86986h();
                        this.f92451c.m86986h();
                        this.f92453e.m86986h();
                        this.f92452d.m86986h();
                        this.f92455g.m86986h();
                        this.f92454f.m86986h();
                        if (Log.isLoggable("StorageTask", 3)) {
                            Log.d("StorageTask", "changed internal state to: " + m86930x(i3) + " isUser: " + z2 + " from state:" + m86930x(this.f92456h));
                        }
                        return true;
                    }
                }
                Log.w("StorageTask", "unable to change internal state to: " + m86931y(iArr) + " isUser: " + z2 + " from state:" + m86930x(this.f92456h));
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public Task continueWith(Continuation continuation) {
        return m86927r(null, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public Task continueWith(Executor executor, Continuation continuation) {
        return m86927r(executor, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public Task continueWithTask(Continuation continuation) {
        return m86928s(null, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public Task continueWithTask(Executor executor, Continuation continuation) {
        return m86928s(executor, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnCanceledListener(Activity activity, OnCanceledListener onCanceledListener) {
        Preconditions.checkNotNull(onCanceledListener);
        Preconditions.checkNotNull(activity);
        this.f92453e.m86985d(activity, null, onCanceledListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnCanceledListener(OnCanceledListener onCanceledListener) {
        Preconditions.checkNotNull(onCanceledListener);
        this.f92453e.m86985d(null, null, onCanceledListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnCanceledListener(Executor executor, OnCanceledListener onCanceledListener) {
        Preconditions.checkNotNull(onCanceledListener);
        Preconditions.checkNotNull(executor);
        this.f92453e.m86985d(null, executor, onCanceledListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnCompleteListener(Activity activity, OnCompleteListener onCompleteListener) {
        Preconditions.checkNotNull(onCompleteListener);
        Preconditions.checkNotNull(activity);
        this.f92452d.m86985d(activity, null, onCompleteListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Exception getException() {
        if (m86929t() == null) {
            return null;
        }
        return m86929t().getError();
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnCompleteListener(OnCompleteListener onCompleteListener) {
        Preconditions.checkNotNull(onCompleteListener);
        this.f92452d.m86985d(null, null, onCompleteListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnCompleteListener(Executor executor, OnCompleteListener onCompleteListener) {
        Preconditions.checkNotNull(onCompleteListener);
        Preconditions.checkNotNull(executor);
        this.f92452d.m86985d(null, executor, onCompleteListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isCanceled() {
        return m86958u() == 256;
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isComplete() {
        return (m86958u() & 448) != 0;
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isSuccessful() {
        return (m86958u() & 128) != 0;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnFailureListener(Activity activity, OnFailureListener onFailureListener) {
        Preconditions.checkNotNull(onFailureListener);
        Preconditions.checkNotNull(activity);
        this.f92451c.m86985d(activity, null, onFailureListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnFailureListener(OnFailureListener onFailureListener) {
        Preconditions.checkNotNull(onFailureListener);
        this.f92451c.m86985d(null, null, onFailureListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        Preconditions.checkNotNull(onFailureListener);
        Preconditions.checkNotNull(executor);
        this.f92451c.m86985d(null, executor, onFailureListener);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public StorageTask m86953m(OnPausedListener onPausedListener) {
        Preconditions.checkNotNull(onPausedListener);
        this.f92455g.m86985d(null, null, onPausedListener);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public StorageTask m86954n(OnProgressListener onProgressListener) {
        Preconditions.checkNotNull(onProgressListener);
        this.f92454f.m86985d(null, null, onProgressListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnSuccessListener(Activity activity, OnSuccessListener onSuccessListener) {
        Preconditions.checkNotNull(activity);
        Preconditions.checkNotNull(onSuccessListener);
        this.f92450b.m86985d(activity, null, onSuccessListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Task onSuccessTask(SuccessContinuation successContinuation) {
        return m86923P(null, successContinuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public Task onSuccessTask(Executor executor, SuccessContinuation successContinuation) {
        return m86923P(executor, successContinuation);
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnSuccessListener(OnSuccessListener onSuccessListener) {
        Preconditions.checkNotNull(onSuccessListener);
        this.f92450b.m86985d(null, null, onSuccessListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public StorageTask addOnSuccessListener(Executor executor, OnSuccessListener onSuccessListener) {
        Preconditions.checkNotNull(executor);
        Preconditions.checkNotNull(onSuccessListener);
        this.f92450b.m86985d(null, executor, onSuccessListener);
        return this;
    }

    /* JADX INFO: renamed from: u */
    int m86958u() {
        return this.f92456h;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public ProvideError getResult() {
        if (m86929t() == null) {
            throw new IllegalStateException();
        }
        Exception error = m86929t().getError();
        if (error == null) {
            return m86929t();
        }
        throw new RuntimeExecutionException(error);
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public ProvideError getResult(Class cls) throws Throwable {
        if (m86929t() == null) {
            throw new IllegalStateException();
        }
        if (cls.isInstance(m86929t().getError())) {
            throw ((Throwable) cls.cast(m86929t().getError()));
        }
        Exception error = m86929t().getError();
        if (error == null) {
            return m86929t();
        }
        throw new RuntimeExecutionException(error);
    }

    /* JADX INFO: renamed from: z */
    abstract StorageReference mo86851z();
}
