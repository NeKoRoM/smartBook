package io.appmetrica.analytics.coreutils.internal.services;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionConditionService;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionDelayedTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class FirstExecutionConditionServiceImpl implements FirstExecutionConditionService {

    /* JADX INFO: renamed from: a */
    private final ArrayList f162824a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private UtilityServiceConfiguration f162825b;

    /* JADX INFO: renamed from: c */
    final UtilityServiceProvider f162826c;

    /* JADX INFO: loaded from: classes8.dex */
    public static class FirstExecutionConditionChecker {

        /* JADX INFO: renamed from: a */
        private boolean f162827a = false;

        /* JADX INFO: renamed from: b */
        private long f162828b;

        /* JADX INFO: renamed from: c */
        private long f162829c;

        /* JADX INFO: renamed from: d */
        private long f162830d;

        /* JADX INFO: renamed from: e */
        private final FirstExecutionDelayChecker f162831e;
        public final String tag;

        public FirstExecutionConditionChecker(@Nullable UtilityServiceConfiguration utilityServiceConfiguration, @NonNull FirstExecutionDelayChecker firstExecutionDelayChecker, @NonNull String str) {
            this.f162831e = firstExecutionDelayChecker;
            this.f162829c = utilityServiceConfiguration == null ? 0L : utilityServiceConfiguration.getInitialConfigTime();
            this.f162828b = utilityServiceConfiguration != null ? utilityServiceConfiguration.getLastUpdateConfigTime() : 0L;
            this.f162830d = Long.MAX_VALUE;
            this.tag = str;
        }

        /* JADX INFO: renamed from: a */
        final void m143908a() {
            this.f162827a = true;
        }

        /* JADX INFO: renamed from: a */
        final void m143909a(long j3) {
            this.f162830d = TimeUnit.SECONDS.toMillis(j3);
        }

        /* JADX INFO: renamed from: a */
        final void m143910a(UtilityServiceConfiguration utilityServiceConfiguration) {
            this.f162829c = utilityServiceConfiguration.getInitialConfigTime();
            this.f162828b = utilityServiceConfiguration.getLastUpdateConfigTime();
        }

        /* JADX INFO: renamed from: b */
        final boolean m143911b() {
            if (this.f162827a) {
                return true;
            }
            return this.f162831e.delaySinceFirstStartupWasPassed(this.f162829c, this.f162828b, this.f162830d);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class FirstExecutionDelayChecker {
        public boolean delaySinceFirstStartupWasPassed(long j3, long j4, long j5) {
            return j4 - j3 >= j5;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class FirstExecutionHandler implements FirstExecutionDelayedTask {

        /* JADX INFO: renamed from: a */
        private final FirstExecutionConditionChecker f162832a;

        /* JADX INFO: renamed from: b */
        private final WaitForActivationDelayBarrier.ActivationBarrierHelper f162833b;

        /* JADX INFO: renamed from: c */
        private final ICommonExecutor f162834c;

        private FirstExecutionHandler(ICommonExecutor iCommonExecutor, WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, FirstExecutionConditionChecker firstExecutionConditionChecker) {
            this.f162833b = activationBarrierHelper;
            this.f162832a = firstExecutionConditionChecker;
            this.f162834c = iCommonExecutor;
        }

        /* synthetic */ FirstExecutionHandler(ICommonExecutor iCommonExecutor, WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, FirstExecutionConditionChecker firstExecutionConditionChecker, int i3) {
            this(iCommonExecutor, activationBarrierHelper, firstExecutionConditionChecker);
        }

        public boolean canExecute() {
            boolean zM143911b = this.f162832a.m143911b();
            if (zM143911b) {
                this.f162832a.m143908a();
            }
            return zM143911b;
        }

        @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionDelayedTask
        public void setInitialDelaySeconds(long j3) {
            this.f162832a.m143909a(j3);
        }

        @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionDelayedTask
        public boolean tryExecute(long j3) {
            if (!this.f162832a.m143911b()) {
                return false;
            }
            this.f162833b.subscribeIfNeeded(TimeUnit.SECONDS.toMillis(j3), this.f162834c);
            this.f162832a.m143908a();
            return true;
        }

        public void updateConfig(@NonNull UtilityServiceConfiguration utilityServiceConfiguration) {
            this.f162832a.m143910a(utilityServiceConfiguration);
        }
    }

    public FirstExecutionConditionServiceImpl(@NonNull UtilityServiceProvider utilityServiceProvider) {
        this.f162826c = utilityServiceProvider;
    }

    /* JADX INFO: renamed from: a */
    final synchronized FirstExecutionHandler m143907a(ICommonExecutor iCommonExecutor, WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, FirstExecutionConditionChecker firstExecutionConditionChecker) {
        FirstExecutionHandler firstExecutionHandler;
        firstExecutionHandler = new FirstExecutionHandler(iCommonExecutor, activationBarrierHelper, firstExecutionConditionChecker, 0);
        this.f162824a.add(firstExecutionHandler);
        return firstExecutionHandler;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionConditionService
    @NonNull
    public synchronized FirstExecutionDelayedTask createDelayedTask(@NonNull String str, @NonNull ICommonExecutor iCommonExecutor, @NonNull Runnable runnable) {
        return m143907a(iCommonExecutor, new WaitForActivationDelayBarrier.ActivationBarrierHelper(runnable, this.f162826c.getActivationBarrier()), new FirstExecutionConditionChecker(this.f162825b, new FirstExecutionDelayChecker(), str));
    }

    public void updateConfig(@NonNull UtilityServiceConfiguration utilityServiceConfiguration) {
        ArrayList arrayList;
        synchronized (this) {
            this.f162825b = utilityServiceConfiguration;
            arrayList = new ArrayList(this.f162824a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((FirstExecutionHandler) it.next()).updateConfig(utilityServiceConfiguration);
        }
    }
}
