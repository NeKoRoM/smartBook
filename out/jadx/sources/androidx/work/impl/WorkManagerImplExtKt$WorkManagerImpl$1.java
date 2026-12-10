package androidx.work.impl;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
/* synthetic */ class WorkManagerImplExtKt$WorkManagerImpl$1 extends FunctionReferenceImpl implements Function6<Context, Configuration, TaskExecutor, WorkDatabase, Trackers, Processor, List<? extends Scheduler>> {

    /* JADX INFO: renamed from: b */
    public static final WorkManagerImplExtKt$WorkManagerImpl$1 f48887b = new WorkManagerImplExtKt$WorkManagerImpl$1();

    WorkManagerImplExtKt$WorkManagerImpl$1() {
        super(6, WorkManagerImplExtKt.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
    }

    @Override // kotlin.jvm.functions.Function6
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final List invoke(Context p2, Configuration p3, TaskExecutor p4, WorkDatabase p5, Trackers p6, Processor p7) {
        Intrinsics.m151744j(p2, "p0");
        Intrinsics.m151744j(p3, "p1");
        Intrinsics.m151744j(p4, "p2");
        Intrinsics.m151744j(p5, "p3");
        Intrinsics.m151744j(p6, "p4");
        Intrinsics.m151744j(p7, "p5");
        return WorkManagerImplExtKt.m42089b(p2, p3, p4, p5, p6, p7);
    }
}
