package androidx.sqlite.p010db.framework;

import android.database.sqlite.SQLiteStatement;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteStatement;", "Landroidx/sqlite/db/framework/FrameworkSQLiteProgram;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "Landroid/database/sqlite/SQLiteStatement;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteStatement;)V", "", "execute", "()V", "", "O", "()I", "", "u1", "()J", "m0", "", "e1", "()Ljava/lang/String;", "c", "Landroid/database/sqlite/SQLiteStatement;", "sqlite-framework_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FrameworkSQLiteStatement extends FrameworkSQLiteProgram implements SupportSQLiteStatement {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SQLiteStatement delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameworkSQLiteStatement(SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.m151744j(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteStatement
    /* JADX INFO: renamed from: O */
    public int mo40383O() {
        return this.delegate.executeUpdateDelete();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteStatement
    /* JADX INFO: renamed from: e1 */
    public String mo40385e1() {
        return this.delegate.simpleQueryForString();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteStatement
    public void execute() {
        this.delegate.execute();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteStatement
    /* JADX INFO: renamed from: m0 */
    public long mo40387m0() {
        return this.delegate.simpleQueryForLong();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteStatement
    /* JADX INFO: renamed from: u1 */
    public long mo40389u1() {
        return this.delegate.executeInsert();
    }
}
