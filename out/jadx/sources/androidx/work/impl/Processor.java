package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.work.Configuration;
import androidx.work.ForegroundInfo;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class Processor implements ForegroundProcessor {

    /* JADX INFO: renamed from: l */
    private static final String f48824l = Logger.m41906i("Processor");

    /* JADX INFO: renamed from: b */
    private Context f48826b;

    /* JADX INFO: renamed from: c */
    private Configuration f48827c;

    /* JADX INFO: renamed from: d */
    private TaskExecutor f48828d;

    /* JADX INFO: renamed from: e */
    private WorkDatabase f48829e;

    /* JADX INFO: renamed from: g */
    private Map f48831g = new HashMap();

    /* JADX INFO: renamed from: f */
    private Map f48830f = new HashMap();

    /* JADX INFO: renamed from: i */
    private Set f48833i = new HashSet();

    /* JADX INFO: renamed from: j */
    private final List f48834j = new ArrayList();

    /* JADX INFO: renamed from: a */
    private PowerManager.WakeLock f48825a = null;

    /* JADX INFO: renamed from: k */
    private final Object f48835k = new Object();

    /* JADX INFO: renamed from: h */
    private Map f48832h = new HashMap();

    public Processor(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkDatabase workDatabase) {
        this.f48826b = context;
        this.f48827c = configuration;
        this.f48828d = taskExecutor;
        this.f48829e = workDatabase;
    }

    /* JADX INFO: renamed from: f */
    private WorkerWrapper m41987f(String str) {
        WorkerWrapper workerWrapper = (WorkerWrapper) this.f48830f.remove(str);
        boolean z2 = workerWrapper != null;
        if (!z2) {
            workerWrapper = (WorkerWrapper) this.f48831g.remove(str);
        }
        this.f48832h.remove(str);
        if (z2) {
            m41995u();
        }
        return workerWrapper;
    }

    /* JADX INFO: renamed from: h */
    private WorkerWrapper m41988h(String str) {
        WorkerWrapper workerWrapper = (WorkerWrapper) this.f48830f.get(str);
        return workerWrapper == null ? (WorkerWrapper) this.f48831g.get(str) : workerWrapper;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m41989i(String str, WorkerWrapper workerWrapper, int i3) {
        if (workerWrapper == null) {
            Logger.m41904e().mo41907a(f48824l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        workerWrapper.m42112g(i3);
        Logger.m41904e().mo41907a(f48824l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void m41990l(WorkGenerationalId workGenerationalId, boolean z2) {
        synchronized (this.f48835k) {
            try {
                Iterator it = this.f48834j.iterator();
                while (it.hasNext()) {
                    ((ExecutionListener) it.next()).mo41982d(workGenerationalId, z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ WorkSpec m41991m(ArrayList arrayList, String str) {
        arrayList.addAll(this.f48829e.mo42044M().mo42412b(str));
        return this.f48829e.mo42043L().mo42391y(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void m41992n(ListenableFuture listenableFuture, WorkerWrapper workerWrapper) {
        boolean zBooleanValue;
        try {
            zBooleanValue = ((Boolean) listenableFuture.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            zBooleanValue = true;
        }
        m41993o(workerWrapper, zBooleanValue);
    }

    /* JADX INFO: renamed from: o */
    private void m41993o(WorkerWrapper workerWrapper, boolean z2) {
        synchronized (this.f48835k) {
            try {
                WorkGenerationalId workGenerationalIdM42110d = workerWrapper.m42110d();
                String workSpecId = workGenerationalIdM42110d.getWorkSpecId();
                if (m41988h(workSpecId) == workerWrapper) {
                    m41987f(workSpecId);
                }
                Logger.m41904e().mo41907a(f48824l, getClass().getSimpleName() + " " + workSpecId + " executed; reschedule = " + z2);
                Iterator it = this.f48834j.iterator();
                while (it.hasNext()) {
                    ((ExecutionListener) it.next()).mo41982d(workGenerationalIdM42110d, z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m41994q(final WorkGenerationalId workGenerationalId, final boolean z2) {
        this.f48828d.mo42542c().execute(new Runnable() { // from class: androidx.work.impl.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f49038b.m41990l(workGenerationalId, z2);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    private void m41995u() {
        synchronized (this.f48835k) {
            try {
                if (this.f48830f.isEmpty()) {
                    try {
                        this.f48826b.startService(SystemForegroundDispatcher.m42268h(this.f48826b));
                    } catch (Throwable th) {
                        Logger.m41904e().mo41910d(f48824l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f48825a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f48825a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    /* JADX INFO: renamed from: a */
    public void mo41996a(String str, ForegroundInfo foregroundInfo) {
        synchronized (this.f48835k) {
            try {
                Logger.m41904e().mo41911f(f48824l, "Moving WorkSpec (" + str + ") to the foreground");
                WorkerWrapper workerWrapper = (WorkerWrapper) this.f48831g.remove(str);
                if (workerWrapper != null) {
                    if (this.f48825a == null) {
                        PowerManager.WakeLock wakeLockM42502b = WakeLocks.m42502b(this.f48826b, "ProcessorForegroundLck");
                        this.f48825a = wakeLockM42502b;
                        wakeLockM42502b.acquire();
                    }
                    this.f48830f.put(str, workerWrapper);
                    ContextCompat.startForegroundService(this.f48826b, SystemForegroundDispatcher.m42267g(this.f48826b, workerWrapper.m42110d(), foregroundInfo));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m41997e(ExecutionListener executionListener) {
        synchronized (this.f48835k) {
            this.f48834j.add(executionListener);
        }
    }

    /* JADX INFO: renamed from: g */
    public WorkSpec m41998g(String str) {
        synchronized (this.f48835k) {
            try {
                WorkerWrapper workerWrapperM41988h = m41988h(str);
                if (workerWrapperM41988h == null) {
                    return null;
                }
                return workerWrapperM41988h.m42111e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m41999j(String str) {
        boolean zContains;
        synchronized (this.f48835k) {
            zContains = this.f48833i.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: k */
    public boolean m42000k(String str) {
        boolean z2;
        synchronized (this.f48835k) {
            z2 = m41988h(str) != null;
        }
        return z2;
    }

    /* JADX INFO: renamed from: p */
    public void m42001p(ExecutionListener executionListener) {
        synchronized (this.f48835k) {
            this.f48834j.remove(executionListener);
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m42002r(StartStopToken startStopToken) {
        return m42003s(startStopToken, null);
    }

    /* JADX INFO: renamed from: s */
    public boolean m42003s(StartStopToken startStopToken, WorkerParameters.RuntimeExtras runtimeExtras) {
        WorkGenerationalId id = startStopToken.getId();
        final String workSpecId = id.getWorkSpecId();
        final ArrayList arrayList = new ArrayList();
        WorkSpec workSpec = (WorkSpec) this.f48829e.m40516C(new Callable() { // from class: androidx.work.impl.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f48927b.m41991m(arrayList, workSpecId);
            }
        });
        if (workSpec == null) {
            Logger.m41904e().mo41914k(f48824l, "Didn't find WorkSpec for id " + id);
            m41994q(id, false);
            return false;
        }
        synchronized (this.f48835k) {
            try {
                if (m42000k(workSpecId)) {
                    Set set = (Set) this.f48832h.get(workSpecId);
                    if (((StartStopToken) set.iterator().next()).getId().getGeneration() == id.getGeneration()) {
                        set.add(startStopToken);
                        Logger.m41904e().mo41907a(f48824l, "Work " + id + " is already enqueued for processing");
                    } else {
                        m41994q(id, false);
                    }
                    return false;
                }
                if (workSpec.getGeneration() != id.getGeneration()) {
                    m41994q(id, false);
                    return false;
                }
                final WorkerWrapper workerWrapperM42116b = new WorkerWrapper.Builder(this.f48826b, this.f48827c, this.f48828d, this, this.f48829e, workSpec, arrayList).m42117c(runtimeExtras).m42116b();
                final ListenableFuture listenableFutureM42109c = workerWrapperM42116b.m42109c();
                listenableFutureM42109c.addListener(new Runnable() { // from class: androidx.work.impl.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48930b.m41992n(listenableFutureM42109c, workerWrapperM42116b);
                    }
                }, this.f48828d.mo42542c());
                this.f48831g.put(workSpecId, workerWrapperM42116b);
                HashSet hashSet = new HashSet();
                hashSet.add(startStopToken);
                this.f48832h.put(workSpecId, hashSet);
                this.f48828d.mo42543d().execute(workerWrapperM42116b);
                Logger.m41904e().mo41907a(f48824l, getClass().getSimpleName() + ": processing " + id);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m42004t(String str, int i3) {
        WorkerWrapper workerWrapperM41987f;
        synchronized (this.f48835k) {
            Logger.m41904e().mo41907a(f48824l, "Processor cancelling " + str);
            this.f48833i.add(str);
            workerWrapperM41987f = m41987f(str);
        }
        return m41989i(str, workerWrapperM41987f, i3);
    }

    /* JADX INFO: renamed from: v */
    public boolean m42005v(StartStopToken startStopToken, int i3) {
        WorkerWrapper workerWrapperM41987f;
        String workSpecId = startStopToken.getId().getWorkSpecId();
        synchronized (this.f48835k) {
            workerWrapperM41987f = m41987f(workSpecId);
        }
        return m41989i(workSpecId, workerWrapperM41987f, i3);
    }

    /* JADX INFO: renamed from: w */
    public boolean m42006w(StartStopToken startStopToken, int i3) {
        String workSpecId = startStopToken.getId().getWorkSpecId();
        synchronized (this.f48835k) {
            try {
                if (this.f48830f.get(workSpecId) == null) {
                    Set set = (Set) this.f48832h.get(workSpecId);
                    if (set != null && set.contains(startStopToken)) {
                        return m41989i(workSpecId, m41987f(workSpecId), i3);
                    }
                    return false;
                }
                Logger.m41904e().mo41907a(f48824l, "Ignored stopWork. WorkerWrapper " + workSpecId + " is in foreground");
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
