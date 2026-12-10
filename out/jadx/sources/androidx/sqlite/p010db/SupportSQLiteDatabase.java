package androidx.sqlite.p010db;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import com.json.C13832nb;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.Closeable;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH'¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010%\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J5\u0010+\u001a\u00020!2\u0006\u0010 \u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u00022\u0012\u0010*\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010)\u0018\u00010(H&¢\u0006\u0004\b+\u0010,JE\u0010-\u001a\u00020!2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010'\u001a\u0004\u0018\u00010\u00022\u0012\u0010*\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010)\u0018\u00010(H&¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b/\u00100J)\u00102\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u00101\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010)0(H&¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\r2\u0006\u00104\u001a\u00020!H&¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00072\u0006\u00108\u001a\u000207H&¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00072\u0006\u0010;\u001a\u00020!H&¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\rH'¢\u0006\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u000fR\u001c\u0010F\u001a\u00020!8&@&X¦\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010=R\u0014\u0010I\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u001c\u0010M\u001a\u00020\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010H\"\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u000fR\u0014\u0010P\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u000fR\u0016\u0010S\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020\r8gX¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\u000fR(\u0010Z\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020W\u0018\u00010V8fX¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0014\u0010\\\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006]À\u0006\u0001"}, m150671d2 = {"Landroidx/sqlite/db/SupportSQLiteDatabase;", "Ljava/io/Closeable;", "", "sql", "Landroidx/sqlite/db/SupportSQLiteStatement;", "E", "(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteStatement;", "", "z", "()V", "V", "D", "B", "", "W1", "()Z", "P1", "", "numBytes", "c1", "(J)J", "query", "Landroid/database/Cursor;", "Q1", "(Ljava/lang/String;)Landroid/database/Cursor;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "g0", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "S", "(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", C13832nb.f102275Q, "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "A0", "(Ljava/lang/String;ILandroid/content/ContentValues;)J", "whereClause", "", "", "whereArgs", "L", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I", "M1", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "H", "(Ljava/lang/String;)V", "bindArgs", "a1", "(Ljava/lang/String;[Ljava/lang/Object;)V", "newVersion", "d0", "(I)Z", "Ljava/util/Locale;", CommonUrlParts.LOCALE, "l1", "(Ljava/util/Locale;)V", "cacheSize", "d2", "(I)V", "enabled", "t0", "(Z)V", "a0", "isDbLockedByCurrentThread", MobileAdsBridge.versionMethodName, "()I", "z1", "version", "v0", "()J", "maximumSize", "I", "e2", "(J)V", "pageSize", "G1", "isReadOnly", "isOpen", "F", "()Ljava/lang/String;", "path", "c2", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "N", "()Ljava/util/List;", "attachedDbs", "Q0", "isDatabaseIntegrityOk", "sqlite_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface SupportSQLiteDatabase extends Closeable {
    /* JADX INFO: renamed from: A0 */
    long mo40325A0(String table, int conflictAlgorithm, ContentValues values);

    /* JADX INFO: renamed from: B */
    void mo40326B();

    /* JADX INFO: renamed from: D */
    void mo40327D();

    /* JADX INFO: renamed from: E */
    SupportSQLiteStatement mo40328E(String sql);

    /* JADX INFO: renamed from: F */
    String mo40329F();

    /* JADX INFO: renamed from: G1 */
    boolean mo40330G1();

    /* JADX INFO: renamed from: H */
    void mo40331H(String sql);

    /* JADX INFO: renamed from: I */
    long mo40332I();

    /* JADX INFO: renamed from: L */
    int mo40333L(String table, String whereClause, Object[] whereArgs);

    /* JADX INFO: renamed from: M1 */
    int mo40334M1(String table, int conflictAlgorithm, ContentValues values, String whereClause, Object[] whereArgs);

    /* JADX INFO: renamed from: N */
    List mo40335N();

    /* JADX INFO: renamed from: P1 */
    boolean mo40336P1();

    /* JADX INFO: renamed from: Q0 */
    boolean mo40337Q0();

    /* JADX INFO: renamed from: Q1 */
    Cursor mo40338Q1(String query);

    /* JADX INFO: renamed from: S */
    Cursor mo40339S(SupportSQLiteQuery query, CancellationSignal cancellationSignal);

    /* JADX INFO: renamed from: V */
    void mo40340V();

    /* JADX INFO: renamed from: W1 */
    boolean mo40341W1();

    /* JADX INFO: renamed from: a0 */
    boolean mo40343a0();

    /* JADX INFO: renamed from: a1 */
    void mo40344a1(String sql, Object[] bindArgs);

    /* JADX INFO: renamed from: c1 */
    long mo40345c1(long numBytes);

    /* JADX INFO: renamed from: c2 */
    boolean mo40346c2();

    /* JADX INFO: renamed from: d0 */
    boolean mo40347d0(int newVersion);

    /* JADX INFO: renamed from: d2 */
    void mo40348d2(int cacheSize);

    /* JADX INFO: renamed from: e2 */
    void mo40349e2(long j3);

    /* JADX INFO: renamed from: g0 */
    Cursor mo40350g0(SupportSQLiteQuery query);

    int getVersion();

    boolean isOpen();

    /* JADX INFO: renamed from: l1 */
    void mo40351l1(Locale locale);

    /* JADX INFO: renamed from: t0 */
    void mo40352t0(boolean enabled);

    /* JADX INFO: renamed from: v0 */
    long mo40353v0();

    /* JADX INFO: renamed from: z */
    void mo40354z();

    /* JADX INFO: renamed from: z1 */
    void mo40355z1(int i3);
}
