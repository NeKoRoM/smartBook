package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.p387io.IExecutionPolicy;
import io.appmetrica.analytics.networktasks.impl.AbstractC24687e;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes13.dex */
public class NetworkTask {

    /* JADX INFO: renamed from: a */
    private int f166269a = 1;

    /* JADX INFO: renamed from: b */
    private final Executor f166270b;

    /* JADX INFO: renamed from: c */
    private final IExecutionPolicy f166271c;

    /* JADX INFO: renamed from: d */
    private final ExponentialBackoffPolicy f166272d;

    /* JADX INFO: renamed from: e */
    private final UnderlyingNetworkTask f166273e;

    /* JADX INFO: renamed from: f */
    private final List f166274f;

    /* JADX INFO: renamed from: g */
    private final String f166275g;

    /* JADX INFO: loaded from: classes.dex */
    public enum Method {
        GET,
        POST
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface ShouldTryNextHostCondition {
        boolean shouldTryNextHost(int i3);
    }

    public NetworkTask(@NonNull Executor executor, @NonNull IExecutionPolicy iExecutionPolicy, @NonNull ExponentialBackoffPolicy exponentialBackoffPolicy, @NonNull UnderlyingNetworkTask underlyingNetworkTask, @NonNull List<ShouldTryNextHostCondition> list, @NonNull String str) {
        this.f166270b = executor;
        this.f166271c = iExecutionPolicy;
        this.f166272d = exponentialBackoffPolicy;
        this.f166273e = underlyingNetworkTask;
        this.f166274f = list;
        this.f166275g = str;
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m146050a(int i3) {
        if (!m146051a(i3)) {
            return false;
        }
        this.f166269a = i3;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x0070  */
    /* JADX INFO: renamed from: a */
    private synchronized boolean m146051a(int... iArr) {
        Boolean bool;
        Boolean bool2;
        Boolean boolValueOf;
        try {
            bool = Boolean.TRUE;
            int i3 = this.f166269a;
            for (int i4 : iArr) {
                boolean z2 = true;
                switch (AbstractC24687e.m146048a(i4)) {
                    case 0:
                        boolValueOf = null;
                        break;
                    case 1:
                        if (i3 != 1) {
                            z2 = false;
                        }
                        boolValueOf = Boolean.valueOf(z2);
                        break;
                    case 2:
                    case 6:
                        if (i3 == 2) {
                            boolValueOf = Boolean.TRUE;
                        } else if (i3 == 9) {
                            boolValueOf = Boolean.FALSE;
                        } else {
                            boolValueOf = null;
                        }
                        break;
                    case 3:
                        if (i3 == 3 || i3 == 5 || i3 == 6) {
                            boolValueOf = Boolean.TRUE;
                        } else if (i3 == 9) {
                            boolValueOf = Boolean.FALSE;
                        } else {
                            boolValueOf = null;
                        }
                        break;
                    case 4:
                    case 5:
                        if (i3 == 4) {
                            boolValueOf = Boolean.TRUE;
                        } else if (i3 == 9) {
                            boolValueOf = Boolean.FALSE;
                        } else {
                            boolValueOf = null;
                        }
                        break;
                    case 7:
                        if (i3 == 5 || i3 == 6 || i3 == 7 || i3 == 2 || i3 == 3 || i3 == 4) {
                            boolValueOf = Boolean.TRUE;
                        } else if (i3 == 9) {
                            boolValueOf = Boolean.FALSE;
                        } else {
                            boolValueOf = null;
                        }
                        break;
                    case 8:
                        if (i3 == 1) {
                            boolValueOf = null;
                        } else {
                            if (i3 == 9) {
                                z2 = false;
                            }
                            boolValueOf = Boolean.valueOf(z2);
                        }
                        break;
                    default:
                        boolValueOf = Boolean.FALSE;
                        break;
                }
                if (!Boolean.TRUE.equals(boolValueOf)) {
                    bool = boolValueOf;
                    bool2 = Boolean.TRUE;
                    bool2.equals(bool);
                }
            }
            bool2 = Boolean.TRUE;
            bool2.equals(bool);
        } catch (Throwable th) {
            throw th;
        }
        return bool2.equals(bool);
    }

    @NonNull
    public String description() {
        return this.f166273e.description();
    }

    @NonNull
    public IExecutionPolicy getConnectionExecutionPolicy() {
        return this.f166271c;
    }

    @NonNull
    public Executor getExecutor() {
        return this.f166270b;
    }

    @NonNull
    public ExponentialBackoffPolicy getExponentialBackoffPolicy() {
        return this.f166272d;
    }

    @NonNull
    public RequestDataHolder getRequestDataHolder() {
        return this.f166273e.getRequestDataHolder();
    }

    @NonNull
    public ResponseDataHolder getResponseDataHolder() {
        return this.f166273e.getResponseDataHolder();
    }

    @Nullable
    public RetryPolicyConfig getRetryPolicyConfig() {
        return this.f166273e.getRetryPolicyConfig();
    }

    @Nullable
    public SSLSocketFactory getSslSocketFactory() {
        return this.f166273e.getSslSocketFactory();
    }

    @NonNull
    public UnderlyingNetworkTask getUnderlyingTask() {
        return this.f166273e;
    }

    @Nullable
    public String getUrl() {
        return this.f166273e.getFullUrlFormer().getUrl();
    }

    @NonNull
    public String getUserAgent() {
        return this.f166275g;
    }

    public boolean onCreateNetworkTask() {
        if (m146050a(3)) {
            return this.f166273e.onCreateTask();
        }
        return false;
    }

    public boolean onPerformRequest() {
        boolean zM146050a = m146050a(4);
        if (zM146050a) {
            this.f166273e.getFullUrlFormer().incrementAttemptNumber();
            this.f166273e.getFullUrlFormer().buildAndSetFullHostUrl();
            this.f166273e.onPerformRequest();
        }
        return zM146050a;
    }

    public boolean onRequestComplete() {
        boolean zOnRequestComplete;
        boolean z2;
        synchronized (this) {
            try {
                if (m146051a(5, 6)) {
                    zOnRequestComplete = this.f166273e.onRequestComplete();
                    if (zOnRequestComplete) {
                        this.f166269a = 5;
                    } else {
                        this.f166269a = 6;
                    }
                    z2 = true;
                } else {
                    zOnRequestComplete = false;
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            this.f166273e.onPostRequestComplete(zOnRequestComplete);
        }
        return zOnRequestComplete;
    }

    public void onRequestError(@Nullable Throwable th) {
        if (m146050a(6)) {
            this.f166273e.onRequestError(th);
        }
    }

    public void onShouldNotExecute() {
        if (m146050a(7)) {
            this.f166273e.onShouldNotExecute();
        }
    }

    public boolean onTaskAdded() {
        boolean zM146050a = m146050a(2);
        if (zM146050a) {
            this.f166273e.onTaskAdded();
        }
        return zM146050a;
    }

    public void onTaskFinished() {
        int i3;
        boolean zM146050a;
        synchronized (this) {
            i3 = this.f166269a;
            zM146050a = m146050a(8);
        }
        if (zM146050a) {
            this.f166273e.onTaskFinished();
            if (i3 == 5) {
                this.f166273e.onSuccessfulTaskFinished();
            } else if (i3 == 6 || i3 == 7) {
                this.f166273e.onUnsuccessfulTaskFinished();
            }
        }
    }

    public void onTaskRemoved() {
        if (m146050a(9)) {
            this.f166273e.onTaskRemoved();
        }
    }

    public synchronized boolean shouldTryNextHost() {
        boolean zHasMoreHosts;
        boolean z2;
        int i3;
        try {
            zHasMoreHosts = this.f166273e.getFullUrlFormer().hasMoreHosts();
            int responseCode = this.f166273e.getResponseDataHolder().getResponseCode();
            Iterator it = this.f166274f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = true;
                    break;
                }
                if (!((ShouldTryNextHostCondition) it.next()).shouldTryNextHost(responseCode)) {
                    z2 = false;
                    break;
                }
            }
            i3 = this.f166269a;
        } catch (Throwable th) {
            throw th;
        }
        return i3 != 9 && i3 != 8 && zHasMoreHosts && z2;
    }
}
