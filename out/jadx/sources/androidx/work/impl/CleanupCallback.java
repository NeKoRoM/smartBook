package androidx.work.impl;

import androidx.room.RoomDatabase;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import androidx.work.Clock;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Landroidx/work/impl/CleanupCallback;", "Landroidx/room/RoomDatabase$Callback;", "Landroidx/work/Clock;", "clock", "<init>", "(Landroidx/work/Clock;)V", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "", "c", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "a", "Landroidx/work/Clock;", "getClock", "()Landroidx/work/Clock;", "", "e", "()Ljava/lang/String;", "pruneSQL", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", "pruneDate", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CleanupCallback extends RoomDatabase.Callback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Clock clock;

    public CleanupCallback(Clock clock) {
        Intrinsics.m151744j(clock, "clock");
        this.clock = clock;
    }

    /* JADX INFO: renamed from: d */
    private final long m41980d() {
        return this.clock.currentTimeMillis() - WorkDatabaseKt.f48852a;
    }

    /* JADX INFO: renamed from: e */
    private final String m41981e() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + m41980d() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // androidx.room.RoomDatabase.Callback
    /* JADX INFO: renamed from: c */
    public void mo40549c(SupportSQLiteDatabase db) {
        Intrinsics.m151744j(db, "db");
        super.mo40549c(db);
        db.mo40354z();
        try {
            db.mo40331H(m41981e());
            db.mo40326B();
        } finally {
            db.mo40327D();
        }
    }
}
