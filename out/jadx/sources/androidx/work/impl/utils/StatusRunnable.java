package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public abstract class StatusRunnable<T> implements Runnable {

    /* JADX INFO: renamed from: b */
    private final SettableFuture f49350b;

    /* JADX INFO: renamed from: androidx.work.impl.utils.StatusRunnable$1 */
    /* JADX INFO: loaded from: classes.dex */
    class C36971 extends StatusRunnable<List<WorkInfo>> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkManagerImpl f49351c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ List f49352d;

        @Override // androidx.work.impl.utils.StatusRunnable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List mo42495a() {
            return (List) WorkSpec.f49188z.apply(this.f49351c.m42080q().mo42043L().mo42366H(this.f49352d));
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.StatusRunnable$2 */
    /* JADX INFO: loaded from: classes6.dex */
    class C36982 extends StatusRunnable<WorkInfo> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkManagerImpl f49353c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ UUID f49354d;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.impl.utils.StatusRunnable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public WorkInfo mo42495a() {
            WorkSpec.WorkInfoPojo workInfoPojoMo42390x = this.f49353c.m42080q().mo42043L().mo42390x(this.f49354d.toString());
            if (workInfoPojoMo42390x != null) {
                return workInfoPojoMo42390x.m42358e();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.StatusRunnable$3 */
    class C36993 extends StatusRunnable<List<WorkInfo>> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkManagerImpl f49355c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f49356d;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.impl.utils.StatusRunnable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List mo42495a() {
            return (List) WorkSpec.f49188z.apply(this.f49355c.m42080q().mo42043L().mo42364F(this.f49356d));
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.StatusRunnable$4 */
    /* JADX INFO: loaded from: classes2.dex */
    class C37004 extends StatusRunnable<List<WorkInfo>> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkManagerImpl f49357c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f49358d;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.impl.utils.StatusRunnable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List mo42495a() {
            return (List) WorkSpec.f49188z.apply(this.f49357c.m42080q().mo42043L().mo42376j(this.f49358d));
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.StatusRunnable$5 */
    /* JADX INFO: loaded from: classes9.dex */
    class C37015 extends StatusRunnable<List<WorkInfo>> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkManagerImpl f49359c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ WorkQuery f49360d;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.impl.utils.StatusRunnable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List mo42495a() {
            return (List) WorkSpec.f49188z.apply(this.f49359c.m42080q().mo42039H().mo42303a(RawQueries.m42492b(this.f49360d)));
        }
    }

    /* JADX INFO: renamed from: a */
    abstract Object mo42495a();

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f49350b.mo42528o(mo42495a());
        } catch (Throwable th) {
            this.f49350b.mo42529p(th);
        }
    }
}
