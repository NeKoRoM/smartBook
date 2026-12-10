package androidx.work;

import android.net.Network;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes12.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a */
    private UUID f48794a;

    /* JADX INFO: renamed from: b */
    private Data f48795b;

    /* JADX INFO: renamed from: c */
    private Set f48796c;

    /* JADX INFO: renamed from: d */
    private RuntimeExtras f48797d;

    /* JADX INFO: renamed from: e */
    private int f48798e;

    /* JADX INFO: renamed from: f */
    private Executor f48799f;

    /* JADX INFO: renamed from: g */
    private TaskExecutor f48800g;

    /* JADX INFO: renamed from: h */
    private WorkerFactory f48801h;

    /* JADX INFO: renamed from: i */
    private ProgressUpdater f48802i;

    /* JADX INFO: renamed from: j */
    private ForegroundUpdater f48803j;

    /* JADX INFO: renamed from: k */
    private int f48804k;

    /* JADX INFO: loaded from: classes5.dex */
    @RestrictTo
    public static class RuntimeExtras {

        /* JADX INFO: renamed from: a */
        public List f48805a = Collections.emptyList();

        /* JADX INFO: renamed from: b */
        public List f48806b = Collections.emptyList();

        /* JADX INFO: renamed from: c */
        public Network f48807c;
    }

    public WorkerParameters(UUID uuid, Data data, Collection collection, RuntimeExtras runtimeExtras, int i3, int i4, Executor executor, TaskExecutor taskExecutor, WorkerFactory workerFactory, ProgressUpdater progressUpdater, ForegroundUpdater foregroundUpdater) {
        this.f48794a = uuid;
        this.f48795b = data;
        this.f48796c = new HashSet(collection);
        this.f48797d = runtimeExtras;
        this.f48798e = i3;
        this.f48804k = i4;
        this.f48799f = executor;
        this.f48800g = taskExecutor;
        this.f48801h = workerFactory;
        this.f48802i = progressUpdater;
        this.f48803j = foregroundUpdater;
    }

    /* JADX INFO: renamed from: a */
    public Executor m41967a() {
        return this.f48799f;
    }

    /* JADX INFO: renamed from: b */
    public ForegroundUpdater m41968b() {
        return this.f48803j;
    }

    /* JADX INFO: renamed from: c */
    public UUID m41969c() {
        return this.f48794a;
    }

    /* JADX INFO: renamed from: d */
    public Data m41970d() {
        return this.f48795b;
    }

    /* JADX INFO: renamed from: e */
    public Network m41971e() {
        return this.f48797d.f48807c;
    }

    /* JADX INFO: renamed from: f */
    public ProgressUpdater m41972f() {
        return this.f48802i;
    }

    /* JADX INFO: renamed from: g */
    public int m41973g() {
        return this.f48798e;
    }

    /* JADX INFO: renamed from: h */
    public Set m41974h() {
        return this.f48796c;
    }

    /* JADX INFO: renamed from: i */
    public TaskExecutor m41975i() {
        return this.f48800g;
    }

    /* JADX INFO: renamed from: j */
    public List m41976j() {
        return this.f48797d.f48805a;
    }

    /* JADX INFO: renamed from: k */
    public List m41977k() {
        return this.f48797d.f48806b;
    }

    /* JADX INFO: renamed from: l */
    public WorkerFactory m41978l() {
        return this.f48801h;
    }
}
