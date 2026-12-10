package app.cash.sqldelight.driver.android;

import android.database.Cursor;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import androidx.sqlite.p010db.SupportSQLiteProgram;
import androidx.sqlite.p010db.SupportSQLiteQuery;
import app.cash.sqldelight.p011db.QueryResult;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b0\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000fH\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010)R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R(\u00100\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00190.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010/¨\u00061"}, m150671d2 = {"Lapp/cash/sqldelight/driver/android/AndroidQuery;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "Lapp/cash/sqldelight/driver/android/AndroidStatement;", "", "sql", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "", "argCount", "", "windowSizeBytes", "<init>", "(Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteDatabase;ILjava/lang/Long;)V", "index", "long", "", "c", "(ILjava/lang/Long;)V", "string", "f", "(ILjava/lang/String;)V", "", "e", "()Ljava/lang/Void;", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroidx/sqlite/db/SupportSQLiteProgram;", "statement", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/sqlite/db/SupportSQLiteProgram;)V", "toString", "()Ljava/lang/String;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "I", "g", "()I", "Ljava/lang/Long;", "", "Ljava/util/List;", "binds", "sqldelight-android-driver_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class AndroidQuery implements SupportSQLiteQuery, AndroidStatement {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String sql;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SupportSQLiteDatabase database;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int argCount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Long windowSizeBytes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List binds;

    public AndroidQuery(String sql, SupportSQLiteDatabase database, int i3, Long l2) {
        Intrinsics.m151744j(sql, "sql");
        Intrinsics.m151744j(database, "database");
        this.sql = sql;
        this.database = database;
        this.argCount = i3;
        this.windowSizeBytes = l2;
        int argCount = getArgCount();
        ArrayList arrayList = new ArrayList(argCount);
        for (int i4 = 0; i4 < argCount; i4++) {
            arrayList.add(null);
        }
        this.binds = arrayList;
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    /* JADX INFO: renamed from: a */
    public Object mo42656a(Function1 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        Cursor cursorMo40350g0 = this.database.mo40350g0(this);
        try {
            Object value = ((QueryResult) mapper.invoke(new AndroidCursor(cursorMo40350g0, this.windowSizeBytes))).getValue();
            CloseableKt.m151481a(cursorMo40350g0, null);
            return value;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorMo40350g0, th);
                throw th2;
            }
        }
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteQuery
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getSql() {
        return this.sql;
    }

    @Override // app.cash.sqldelight.p011db.SqlPreparedStatement
    /* JADX INFO: renamed from: c */
    public void mo42653c(final int index, final Long l2) {
        this.binds.set(index, new Function1<SupportSQLiteProgram, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery$bindLong$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m42662b(SupportSQLiteProgram it) {
                Intrinsics.m151744j(it, "it");
                Long l3 = l2;
                if (l3 == null) {
                    it.mo40382C0(index + 1);
                } else {
                    it.mo40388u0(index + 1, l3.longValue());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m42662b((SupportSQLiteProgram) obj);
                return Unit.f175455a;
            }
        });
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public void close() {
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteQuery
    /* JADX INFO: renamed from: d */
    public void mo40589d(SupportSQLiteProgram statement) {
        Intrinsics.m151744j(statement, "statement");
        for (Function1 function1 : this.binds) {
            Intrinsics.m151741g(function1);
            function1.invoke(statement);
        }
    }

    /* JADX INFO: renamed from: e */
    public Void m42657e() {
        throw new UnsupportedOperationException();
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public /* bridge */ /* synthetic */ long execute() {
        return ((Number) m42657e()).longValue();
    }

    @Override // app.cash.sqldelight.p011db.SqlPreparedStatement
    /* JADX INFO: renamed from: f */
    public void mo42654f(final int index, final String string) {
        this.binds.set(index, new Function1<SupportSQLiteProgram, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery$bindString$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m42663b(SupportSQLiteProgram it) {
                Intrinsics.m151744j(it, "it");
                String str = string;
                if (str == null) {
                    it.mo40382C0(index + 1);
                } else {
                    it.mo40386f(index + 1, str);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m42663b((SupportSQLiteProgram) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public int getArgCount() {
        return this.argCount;
    }

    public String toString() {
        return getSql();
    }
}
