package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH$¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\b¨\u0006\u001f"}, m150671d2 = {"Landroidx/room/SharedSQLiteStatement;", "", "Landroidx/room/RoomDatabase;", "database", "<init>", "(Landroidx/room/RoomDatabase;)V", "Landroidx/sqlite/db/SupportSQLiteStatement;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/sqlite/db/SupportSQLiteStatement;", "", "canUseCached", "g", "(Z)Landroidx/sqlite/db/SupportSQLiteStatement;", "", "e", "()Ljava/lang/String;", "", "c", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "statement", "h", "(Landroidx/sqlite/db/SupportSQLiteStatement;)V", "a", "Landroidx/room/RoomDatabase;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lock", "Lkotlin/Lazy;", "f", "stmt", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@RestrictTo
public abstract class SharedSQLiteStatement {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final RoomDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AtomicBoolean lock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy stmt;

    public SharedSQLiteStatement(RoomDatabase database) {
        Intrinsics.m151744j(database, "database");
        this.database = database;
        this.lock = new AtomicBoolean(false);
        this.stmt = LazyKt.m150666b(new Function0<SupportSQLiteStatement>() { // from class: androidx.room.SharedSQLiteStatement$stmt$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SupportSQLiteStatement invoke() {
                return this.f47290g.m40605d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final SupportSQLiteStatement m40605d() {
        return this.database.m40521f(mo40610e());
    }

    /* JADX INFO: renamed from: f */
    private final SupportSQLiteStatement m40606f() {
        return (SupportSQLiteStatement) this.stmt.getValue();
    }

    /* JADX INFO: renamed from: g */
    private final SupportSQLiteStatement m40607g(boolean canUseCached) {
        return canUseCached ? m40606f() : m40605d();
    }

    /* JADX INFO: renamed from: b */
    public SupportSQLiteStatement m40608b() {
        m40609c();
        return m40607g(this.lock.compareAndSet(false, true));
    }

    /* JADX INFO: renamed from: c */
    protected void m40609c() {
        this.database.m40518c();
    }

    /* JADX INFO: renamed from: e */
    protected abstract String mo40610e();

    /* JADX INFO: renamed from: h */
    public void m40611h(SupportSQLiteStatement statement) {
        Intrinsics.m151744j(statement, "statement");
        if (statement == m40606f()) {
            this.lock.set(false);
        }
    }
}
