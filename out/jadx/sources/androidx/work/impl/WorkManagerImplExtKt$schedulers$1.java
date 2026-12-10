package androidx.work.impl;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\n¢\u0006\u0004\b\u000e\u0010\u000f"}, m150671d2 = {"Landroid/content/Context;", "<anonymous parameter 0>", "Landroidx/work/Configuration;", "<anonymous parameter 1>", "Landroidx/work/impl/utils/taskexecutor/TaskExecutor;", "<anonymous parameter 2>", "Landroidx/work/impl/WorkDatabase;", "<anonymous parameter 3>", "Landroidx/work/impl/constraints/trackers/Trackers;", "<anonymous parameter 4>", "Landroidx/work/impl/Processor;", "<anonymous parameter 5>", "", "Landroidx/work/impl/Scheduler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class WorkManagerImplExtKt$schedulers$1 extends Lambda implements Function6<Context, Configuration, TaskExecutor, WorkDatabase, Trackers, Processor, List<? extends Scheduler>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Scheduler[] f48888g;

    @Override // kotlin.jvm.functions.Function6
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final List invoke(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkDatabase workDatabase, Trackers trackers, Processor processor) {
        Intrinsics.m151744j(context, "<anonymous parameter 0>");
        Intrinsics.m151744j(configuration, "<anonymous parameter 1>");
        Intrinsics.m151744j(taskExecutor, "<anonymous parameter 2>");
        Intrinsics.m151744j(workDatabase, "<anonymous parameter 3>");
        Intrinsics.m151744j(trackers, "<anonymous parameter 4>");
        Intrinsics.m151744j(processor, "<anonymous parameter 5>");
        return ArraysKt.m151013y1(this.f48888g);
    }
}
