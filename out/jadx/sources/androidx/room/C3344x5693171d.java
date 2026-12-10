package androidx.room;

import androidx.sqlite.p010db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$inTransaction$1 */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
/* synthetic */ class C3344x5693171d extends FunctionReferenceImpl implements Function1<SupportSQLiteDatabase, Boolean> {

    /* JADX INFO: renamed from: b */
    public static final C3344x5693171d f46996b = new C3344x5693171d();

    C3344x5693171d() {
        super(1, SupportSQLiteDatabase.class, "inTransaction", "inTransaction()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SupportSQLiteDatabase p2) {
        Intrinsics.m151744j(p2, "p0");
        return Boolean.valueOf(p2.mo40341W1());
    }
}
