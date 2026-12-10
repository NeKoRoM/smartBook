package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ListenableWorker {

    @NonNull
    private Context mAppContext;
    private volatile int mStopReason = -256;
    private boolean mUsed;

    @NonNull
    private WorkerParameters mWorkerParams;

    /* JADX INFO: loaded from: classes5.dex */
    public static abstract class Result {

        /* JADX INFO: loaded from: classes10.dex */
        @RestrictTo
        public static final class Failure extends Result {

            /* JADX INFO: renamed from: a */
            private final Data f48724a;

            public Failure() {
                this(Data.f48697c);
            }

            public Failure(Data data) {
                this.f48724a = data;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || Failure.class != obj.getClass()) {
                    return false;
                }
                return this.f48724a.equals(((Failure) obj).f48724a);
            }

            /* JADX INFO: renamed from: f */
            public Data m41902f() {
                return this.f48724a;
            }

            public int hashCode() {
                return (Failure.class.getName().hashCode() * 31) + this.f48724a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f48724a + '}';
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @RestrictTo
        public static final class Retry extends Result {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && Retry.class == obj.getClass();
            }

            public int hashCode() {
                return Retry.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @RestrictTo
        public static final class Success extends Result {

            /* JADX INFO: renamed from: a */
            private final Data f48725a;

            public Success() {
                this(Data.f48697c);
            }

            public Success(Data data) {
                this.f48725a = data;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || Success.class != obj.getClass()) {
                    return false;
                }
                return this.f48725a.equals(((Success) obj).f48725a);
            }

            /* JADX INFO: renamed from: f */
            public Data m41903f() {
                return this.f48725a;
            }

            public int hashCode() {
                return (Success.class.getName().hashCode() * 31) + this.f48725a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f48725a + '}';
            }
        }

        Result() {
        }

        /* JADX INFO: renamed from: a */
        public static Result m41897a() {
            return new Failure();
        }

        /* JADX INFO: renamed from: b */
        public static Result m41898b(Data data) {
            return new Failure(data);
        }

        /* JADX INFO: renamed from: c */
        public static Result m41899c() {
            return new Retry();
        }

        /* JADX INFO: renamed from: d */
        public static Result m41900d() {
            return new Success();
        }

        /* JADX INFO: renamed from: e */
        public static Result m41901e(Data data) {
            return new Success(data);
        }
    }

    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    @NonNull
    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    @NonNull
    @RestrictTo
    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.m41967a();
    }

    public ListenableFuture getForegroundInfoAsync() {
        SettableFuture settableFutureM42539s = SettableFuture.m42539s();
        settableFutureM42539s.mo42529p(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return settableFutureM42539s;
    }

    @NonNull
    public final UUID getId() {
        return this.mWorkerParams.m41969c();
    }

    @NonNull
    public final Data getInputData() {
        return this.mWorkerParams.m41970d();
    }

    @Nullable
    @RequiresApi
    public final Network getNetwork() {
        return this.mWorkerParams.m41971e();
    }

    @IntRange
    public final int getRunAttemptCount() {
        return this.mWorkerParams.m41973g();
    }

    @RequiresApi
    public final int getStopReason() {
        return this.mStopReason;
    }

    @NonNull
    public final Set<String> getTags() {
        return this.mWorkerParams.m41974h();
    }

    @NonNull
    @RestrictTo
    public TaskExecutor getTaskExecutor() {
        return this.mWorkerParams.m41975i();
    }

    @NonNull
    @RequiresApi
    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.m41976j();
    }

    @NonNull
    @RequiresApi
    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.m41977k();
    }

    @NonNull
    @RestrictTo
    public WorkerFactory getWorkerFactory() {
        return this.mWorkerParams.m41978l();
    }

    public final boolean isStopped() {
        return this.mStopReason != -256;
    }

    @RestrictTo
    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    @NonNull
    public final ListenableFuture<Void> setForegroundAsync(@NonNull ForegroundInfo foregroundInfo) {
        return this.mWorkerParams.m41968b().mo41891a(getApplicationContext(), getId(), foregroundInfo);
    }

    @NonNull
    public ListenableFuture<Void> setProgressAsync(@NonNull Data data) {
        return this.mWorkerParams.m41972f().mo41930a(getApplicationContext(), getId(), data);
    }

    @RestrictTo
    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract ListenableFuture startWork();

    @RestrictTo
    public final void stop(int i3) {
        this.mStopReason = i3;
        onStopped();
    }
}
