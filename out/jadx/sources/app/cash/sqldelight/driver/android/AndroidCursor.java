package app.cash.sqldelight.driver.android;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlCursor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m150671d2 = {"Lapp/cash/sqldelight/driver/android/AndroidCursor;", "Lapp/cash/sqldelight/db/SqlCursor;", "Landroid/database/Cursor;", "cursor", "", "windowSizeBytes", "<init>", "(Landroid/database/Cursor;Ljava/lang/Long;)V", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", "a", "()Ljava/lang/Object;", "", "index", "", "getString", "(I)Ljava/lang/String;", "getLong", "(I)Ljava/lang/Long;", "Landroid/database/Cursor;", "sqldelight-android-driver_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class AndroidCursor implements SqlCursor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Cursor cursor;

    public AndroidCursor(Cursor cursor, Long l2) {
        Intrinsics.m151744j(cursor, "cursor");
        this.cursor = cursor;
        if (Build.VERSION.SDK_INT < 28 || l2 == null || !(cursor instanceof AbstractWindowedCursor)) {
            return;
        }
        Api28Impl.m42677a((AbstractWindowedCursor) cursor, l2.longValue());
    }

    /* JADX INFO: renamed from: a */
    public Object m42655a() {
        return QueryResult.Value.m42640c(Boolean.valueOf(this.cursor.moveToNext()));
    }

    @Override // app.cash.sqldelight.p011db.SqlCursor
    public Long getLong(int index) {
        if (this.cursor.isNull(index)) {
            return null;
        }
        return Long.valueOf(this.cursor.getLong(index));
    }

    @Override // app.cash.sqldelight.p011db.SqlCursor
    public String getString(int index) {
        if (this.cursor.isNull(index)) {
            return null;
        }
        return this.cursor.getString(index);
    }

    @Override // app.cash.sqldelight.p011db.SqlCursor
    public /* bridge */ /* synthetic */ QueryResult next() {
        return QueryResult.Value.m42639b(m42655a());
    }
}
