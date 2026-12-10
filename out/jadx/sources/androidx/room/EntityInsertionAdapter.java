package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00028\u0000H$¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/room/EntityInsertionAdapter;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/room/SharedSQLiteStatement;", "Landroidx/room/RoomDatabase;", "database", "<init>", "(Landroidx/room/RoomDatabase;)V", "Landroidx/sqlite/db/SupportSQLiteStatement;", "statement", "entity", "", "i", "(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V", "j", "(Ljava/lang/Object;)V", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Object;)J", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@RestrictTo
public abstract class EntityInsertionAdapter<T> extends SharedSQLiteStatement {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityInsertionAdapter(RoomDatabase database) {
        super(database);
        Intrinsics.m151744j(database, "database");
    }

    /* JADX INFO: renamed from: i */
    protected abstract void mo40404i(SupportSQLiteStatement statement, Object entity);

    /* JADX INFO: renamed from: j */
    public final void m40405j(Object entity) {
        SupportSQLiteStatement supportSQLiteStatementM40608b = m40608b();
        try {
            mo40404i(supportSQLiteStatementM40608b, entity);
            supportSQLiteStatementM40608b.mo40389u1();
        } finally {
            m40611h(supportSQLiteStatementM40608b);
        }
    }

    /* JADX INFO: renamed from: k */
    public final long m40406k(Object entity) {
        SupportSQLiteStatement supportSQLiteStatementM40608b = m40608b();
        try {
            mo40404i(supportSQLiteStatementM40608b, entity);
            return supportSQLiteStatementM40608b.mo40389u1();
        } finally {
            m40611h(supportSQLiteStatementM40608b);
        }
    }
}
