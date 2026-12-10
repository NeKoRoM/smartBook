package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroidx/work/impl/utils/IdGenerator;", "", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "<init>", "(Landroidx/work/impl/WorkDatabase;)V", "", "minInclusive", "maxInclusive", "e", "(II)I", "c", "()I", "a", "Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class IdGenerator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final WorkDatabase workDatabase;

    public IdGenerator(WorkDatabase workDatabase) {
        Intrinsics.m151744j(workDatabase, "workDatabase");
        this.workDatabase = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Integer m42464d(IdGenerator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return Integer.valueOf(IdGeneratorKt.m42471d(this$0.workDatabase, "next_alarm_manager_id"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Integer m42465f(IdGenerator this$0, int i3, int i4) {
        Intrinsics.m151744j(this$0, "this$0");
        int iM42471d = IdGeneratorKt.m42471d(this$0.workDatabase, "next_job_scheduler_id");
        if (i3 > iM42471d || iM42471d > i4) {
            IdGeneratorKt.m42472e(this$0.workDatabase, "next_job_scheduler_id", i3 + 1);
        } else {
            i3 = iM42471d;
        }
        return Integer.valueOf(i3);
    }

    /* JADX INFO: renamed from: c */
    public final int m42466c() {
        Object objM40516C = this.workDatabase.m40516C(new Callable() { // from class: androidx.work.impl.utils.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return IdGenerator.m42464d(this.f49400b);
            }
        });
        Intrinsics.m151743i(objM40516C, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        return ((Number) objM40516C).intValue();
    }

    /* JADX INFO: renamed from: e */
    public final int m42467e(final int minInclusive, final int maxInclusive) {
        Object objM40516C = this.workDatabase.m40516C(new Callable() { // from class: androidx.work.impl.utils.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return IdGenerator.m42465f(this.f49401b, minInclusive, maxInclusive);
            }
        });
        Intrinsics.m151743i(objM40516C, "workDatabase.runInTransa…            id\n        })");
        return ((Number) objM40516C).intValue();
    }
}
