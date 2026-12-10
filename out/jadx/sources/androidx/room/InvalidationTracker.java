package androidx.room;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.p504lifecycle.LiveData;
import androidx.sqlite.p010db.SimpleSQLiteQuery;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u001c2\u00020\u0001:\u0005pqrstBX\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001d\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\b0\u0004\u0012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n\"\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J'\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n2\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0012H\u0000¢\u0006\u0004\b \u0010!J'\u0010'\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0017¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0017¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0017¢\u0006\u0004\b.\u0010,J\u000f\u00100\u001a\u00020/H\u0000¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0012H\u0016¢\u0006\u0004\b2\u0010!J#\u00104\u001a\u00020\u00122\u0012\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n\"\u00020\u0005H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000eH\u0000¢\u0006\u0004\b6\u0010\u001fJ\u000f\u00107\u001a\u00020\u0012H\u0000¢\u0006\u0004\b7\u0010!JA\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000<\"\u0004\b\u0000\u001082\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n2\u0006\u00109\u001a\u00020/2\f\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000:H\u0017¢\u0006\u0004\b=\u0010>R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010CR+\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010CR&\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010C\u001a\u0004\bD\u0010ER\"\u0010J\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010Q\u001a\u00020M8GX\u0087\u0004¢\u0006\f\n\u0004\bA\u0010N\u001a\u0004\bO\u0010PR\u0016\u0010T\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR$\u0010Z\u001a\u0004\u0018\u00010U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010V\u001a\u0004\bK\u0010W\"\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010\\R\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010_R&\u0010e\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020b0a8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b4\u0010c\u001a\u0004\bR\u0010dR\u0018\u0010h\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010gR\u0014\u0010j\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010iR\u0014\u0010k\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010iR\u001a\u0010o\u001a\u00020l8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010m\u0012\u0004\bn\u0010!¨\u0006u"}, m150671d2 = {"Landroidx/room/InvalidationTracker;", "", "Landroidx/room/RoomDatabase;", "database", "", "", "shadowTablesMap", "", "Lkotlin/jvm/JvmSuppressWildcards;", "viewTables", "", "tableNames", "<init>", "(Landroidx/room/RoomDatabase;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "", "tableId", "", "t", "(Landroidx/sqlite/db/SupportSQLiteDatabase;I)V", "s", "w", "([Ljava/lang/String;)[Ljava/lang/String;", "names", TtmlNode.TAG_P, "Landroidx/room/AutoCloser;", "autoCloser", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/room/AutoCloser;)V", CampaignEx.JSON_KEY_AD_K, "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "m", "()V", "Landroid/content/Context;", "context", "name", "Landroid/content/Intent;", "serviceIntent", "r", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Landroidx/room/InvalidationTracker$Observer;", "observer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/room/InvalidationTracker$Observer;)V", "c", "o", "", "e", "()Z", C13832nb.f102296q, "tables", "l", "([Ljava/lang/String;)V", "v", "u", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "inTransaction", "Ljava/util/concurrent/Callable;", "computeFunction", "Landroidx/lifecycle/LiveData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/LiveData;", "a", "Landroidx/room/RoomDatabase;", "g", "()Landroidx/room/RoomDatabase;", "Ljava/util/Map;", "j", "()Ljava/util/Map;", "tableIdLookup", "[Ljava/lang/String;", "getTablesNames$room_runtime_release", "()[Ljava/lang/String;", "tablesNames", "f", "Landroidx/room/AutoCloser;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "i", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRefresh", "h", "Z", "initialized", "Landroidx/sqlite/db/SupportSQLiteStatement;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "()Landroidx/sqlite/db/SupportSQLiteStatement;", "setCleanupStatement$room_runtime_release", "(Landroidx/sqlite/db/SupportSQLiteStatement;)V", "cleanupStatement", "Landroidx/room/InvalidationTracker$ObservedTableTracker;", "Landroidx/room/InvalidationTracker$ObservedTableTracker;", "observedTableTracker", "Landroidx/room/InvalidationLiveDataContainer;", "Landroidx/room/InvalidationLiveDataContainer;", "invalidationLiveDataContainer", "Landroidx/arch/core/internal/SafeIterableMap;", "Landroidx/room/InvalidationTracker$ObserverWrapper;", "Landroidx/arch/core/internal/SafeIterableMap;", "()Landroidx/arch/core/internal/SafeIterableMap;", "observerMap", "Landroidx/room/MultiInstanceInvalidationClient;", "Landroidx/room/MultiInstanceInvalidationClient;", "multiInstanceInvalidationClient", "Ljava/lang/Object;", "syncTriggersLock", "trackerLock", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "getRefreshRunnable$annotations", "refreshRunnable", "Companion", "ObservedTableTracker", "Observer", "ObserverWrapper", "WeakObserver", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class InvalidationTracker {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r */
    private static final String[] f47107r = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final RoomDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map shadowTablesMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map viewTables;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map tableIdLookup;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String[] tablesNames;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private AutoCloser autoCloser;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AtomicBoolean pendingRefresh;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private volatile boolean initialized;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private volatile SupportSQLiteStatement cleanupStatement;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ObservedTableTracker observedTableTracker;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final InvalidationLiveDataContainer invalidationLiveDataContainer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final SafeIterableMap observerMap;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private MultiInstanceInvalidationClient multiInstanceInvalidationClient;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Object syncTriggersLock;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Object trackerLock;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Runnable refreshRunnable;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, m150671d2 = {"Landroidx/room/InvalidationTracker$Companion;", "", "<init>", "()V", "", "tableName", "triggerType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "", "a", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "CREATE_TRACKING_TABLE_SQL", "Ljava/lang/String;", "INVALIDATED_COLUMN_NAME", "TABLE_ID_COLUMN_NAME", "", "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m40442a(SupportSQLiteDatabase database) {
            Intrinsics.m151744j(database, "database");
            if (database.mo40346c2()) {
                database.mo40340V();
            } else {
                database.mo40354z();
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m40443b(String tableName, String triggerType) {
            Intrinsics.m151744j(tableName, "tableName");
            Intrinsics.m151744j(triggerType, "triggerType");
            return "`room_table_modification_trigger_" + tableName + '_' + triggerType + '`';
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\r\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00020\u0006\"\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\n\u0010\u0007\u001a\u00020\u0006\"\u00020\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\"\u0010 \u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006#"}, m150671d2 = {"Landroidx/room/InvalidationTracker$ObservedTableTracker;", "", "", "tableCount", "<init>", "(I)V", "", "tableIds", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([I)Z", "c", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "a", "()[I", "", "[J", "getTableObservers", "()[J", "tableObservers", "", "[Z", "triggerStates", "[I", "triggerStateChanges", "Z", "getNeedsSync", "()Z", "setNeedsSync", "(Z)V", "needsSync", "e", "Companion", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class ObservedTableTracker {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long[] tableObservers;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean[] triggerStates;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int[] triggerStateChanges;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean needsSync;

        public ObservedTableTracker(int i3) {
            this.tableObservers = new long[i3];
            this.triggerStates = new boolean[i3];
            this.triggerStateChanges = new int[i3];
        }

        /* JADX INFO: renamed from: a */
        public final int[] m40444a() {
            synchronized (this) {
                try {
                    if (!this.needsSync) {
                        return null;
                    }
                    long[] jArr = this.tableObservers;
                    int length = jArr.length;
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < length) {
                        int i5 = i4 + 1;
                        int i6 = 1;
                        boolean z2 = jArr[i3] > 0;
                        boolean[] zArr = this.triggerStates;
                        if (z2 != zArr[i4]) {
                            int[] iArr = this.triggerStateChanges;
                            if (!z2) {
                                i6 = 2;
                            }
                            iArr[i4] = i6;
                        } else {
                            this.triggerStateChanges[i4] = 0;
                        }
                        zArr[i4] = z2;
                        i3++;
                        i4 = i5;
                    }
                    this.needsSync = false;
                    return (int[]) this.triggerStateChanges.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m40445b(int... tableIds) {
            boolean z2;
            Intrinsics.m151744j(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z2 = false;
                    for (int i3 : tableIds) {
                        long[] jArr = this.tableObservers;
                        long j3 = jArr[i3];
                        jArr[i3] = 1 + j3;
                        if (j3 == 0) {
                            this.needsSync = true;
                            z2 = true;
                        }
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z2;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m40446c(int... tableIds) {
            boolean z2;
            Intrinsics.m151744j(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z2 = false;
                    for (int i3 : tableIds) {
                        long[] jArr = this.tableObservers;
                        long j3 = jArr[i3];
                        jArr[i3] = j3 - 1;
                        if (j3 == 1) {
                            this.needsSync = true;
                            z2 = true;
                        }
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z2;
        }

        /* JADX INFO: renamed from: d */
        public final void m40447d() {
            synchronized (this) {
                Arrays.fill(this.triggerStates, false);
                this.needsSync = true;
                Unit unit = Unit.f175455a;
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H&¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Landroidx/room/InvalidationTracker$Observer;", "", "", "", "tables", "<init>", "([Ljava/lang/String;)V", "", "", "c", "(Ljava/util/Set;)V", "a", "[Ljava/lang/String;", "()[Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "isRemote", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Observer {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String[] tables;

        public Observer(String[] tables2) {
            Intrinsics.m151744j(tables2, "tables");
            this.tables = tables2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String[] getTables() {
            return this.tables;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo40449b() {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo40400c(Set tables2);
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u001c\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Landroidx/room/InvalidationTracker$ObserverWrapper;", "", "Landroidx/room/InvalidationTracker$Observer;", "observer", "", "tableIds", "", "", "tableNames", "<init>", "(Landroidx/room/InvalidationTracker$Observer;[I[Ljava/lang/String;)V", "", "", "invalidatedTablesIds", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Set;)V", "tables", "c", "([Ljava/lang/String;)V", "a", "Landroidx/room/InvalidationTracker$Observer;", "getObserver$room_runtime_release", "()Landroidx/room/InvalidationTracker$Observer;", "[I", "()[I", "[Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Set;", "singleTableSet", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class ObserverWrapper {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Observer observer;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int[] tableIds;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String[] tableNames;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Set singleTableSet;

        public ObserverWrapper(Observer observer, int[] tableIds, String[] tableNames) {
            Intrinsics.m151744j(observer, "observer");
            Intrinsics.m151744j(tableIds, "tableIds");
            Intrinsics.m151744j(tableNames, "tableNames");
            this.observer = observer;
            this.tableIds = tableIds;
            this.tableNames = tableNames;
            this.singleTableSet = !(tableNames.length == 0) ? SetsKt.m151241d(tableNames[0]) : SetsKt.m151242e();
            if (tableIds.length != tableNames.length) {
                throw new IllegalStateException("Check failed.");
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int[] getTableIds() {
            return this.tableIds;
        }

        /* JADX INFO: renamed from: b */
        public final void m40451b(Set invalidatedTablesIds) {
            Set setE;
            Intrinsics.m151744j(invalidatedTablesIds, "invalidatedTablesIds");
            int[] iArr = this.tableIds;
            int length = iArr.length;
            if (length != 0) {
                int i3 = 0;
                if (length != 1) {
                    Set setB = SetsKt.m151239b();
                    int[] iArr2 = this.tableIds;
                    int length2 = iArr2.length;
                    int i4 = 0;
                    while (i3 < length2) {
                        int i5 = i4 + 1;
                        if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i3]))) {
                            setB.add(this.tableNames[i4]);
                        }
                        i3++;
                        i4 = i5;
                    }
                    setE = SetsKt.m151238a(setB);
                } else {
                    setE = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.singleTableSet : SetsKt.m151242e();
                }
            } else {
                setE = SetsKt.m151242e();
            }
            if (setE.isEmpty()) {
                return;
            }
            this.observer.mo40400c(setE);
        }

        /* JADX INFO: renamed from: c */
        public final void m40452c(String[] tables2) {
            Set setE;
            Intrinsics.m151744j(tables2, "tables");
            int length = this.tableNames.length;
            if (length == 0) {
                setE = SetsKt.m151242e();
            } else if (length == 1) {
                int length2 = tables2.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        setE = SetsKt.m151242e();
                        break;
                    } else {
                        if (StringsKt.m157954A(tables2[i3], this.tableNames[0], true)) {
                            setE = this.singleTableSet;
                            break;
                        }
                        i3++;
                    }
                }
            } else {
                Set setB = SetsKt.m151239b();
                for (String str : tables2) {
                    for (String str2 : this.tableNames) {
                        if (StringsKt.m157954A(str2, str, true)) {
                            setB.add(str2);
                        }
                    }
                }
                setE = SetsKt.m151238a(setB);
            }
            if (setE.isEmpty()) {
                return;
            }
            this.observer.mo40400c(setE);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Landroidx/room/InvalidationTracker$WeakObserver;", "Landroidx/room/InvalidationTracker$Observer;", "Landroidx/room/InvalidationTracker;", "tracker", "delegate", "<init>", "(Landroidx/room/InvalidationTracker;Landroidx/room/InvalidationTracker$Observer;)V", "", "", "tables", "", "c", "(Ljava/util/Set;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/room/InvalidationTracker;", "getTracker", "()Landroidx/room/InvalidationTracker;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "getDelegateRef", "()Ljava/lang/ref/WeakReference;", "delegateRef", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class WeakObserver extends Observer {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final InvalidationTracker tracker;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final WeakReference delegateRef;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WeakObserver(InvalidationTracker tracker, Observer delegate) {
            super(delegate.getTables());
            Intrinsics.m151744j(tracker, "tracker");
            Intrinsics.m151744j(delegate, "delegate");
            this.tracker = tracker;
            this.delegateRef = new WeakReference(delegate);
        }

        @Override // androidx.room.InvalidationTracker.Observer
        /* JADX INFO: renamed from: c */
        public void mo40400c(Set tables2) {
            Intrinsics.m151744j(tables2, "tables");
            Observer observer = (Observer) this.delegateRef.get();
            if (observer == null) {
                this.tracker.m40437o(this);
            } else {
                observer.mo40400c(tables2);
            }
        }
    }

    public InvalidationTracker(RoomDatabase database, Map shadowTablesMap, Map viewTables, String... tableNames) {
        String lowerCase;
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(shadowTablesMap, "shadowTablesMap");
        Intrinsics.m151744j(viewTables, "viewTables");
        Intrinsics.m151744j(tableNames, "tableNames");
        this.database = database;
        this.shadowTablesMap = shadowTablesMap;
        this.viewTables = viewTables;
        this.pendingRefresh = new AtomicBoolean(false);
        this.observedTableTracker = new ObservedTableTracker(tableNames.length);
        this.invalidationLiveDataContainer = new InvalidationLiveDataContainer(database);
        this.observerMap = new SafeIterableMap();
        this.syncTriggersLock = new Object();
        this.trackerLock = new Object();
        this.tableIdLookup = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            String str = tableNames[i3];
            Locale US = Locale.US;
            Intrinsics.m151743i(US, "US");
            String lowerCase2 = str.toLowerCase(US);
            Intrinsics.m151743i(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            this.tableIdLookup.put(lowerCase2, Integer.valueOf(i3));
            String str2 = (String) this.shadowTablesMap.get(tableNames[i3]);
            if (str2 != null) {
                Intrinsics.m151743i(US, "US");
                lowerCase = str2.toLowerCase(US);
                Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i3] = lowerCase2;
        }
        this.tablesNames = strArr;
        for (Map.Entry entry : this.shadowTablesMap.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale US2 = Locale.US;
            Intrinsics.m151743i(US2, "US");
            String lowerCase3 = str3.toLowerCase(US2);
            Intrinsics.m151743i(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            if (this.tableIdLookup.containsKey(lowerCase3)) {
                String str4 = (String) entry.getKey();
                Intrinsics.m151743i(US2, "US");
                String lowerCase4 = str4.toLowerCase(US2);
                Intrinsics.m151743i(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                Map map = this.tableIdLookup;
                map.put(lowerCase4, MapsKt.m151207l(map, lowerCase3));
            }
        }
        this.refreshRunnable = new Runnable() { // from class: androidx.room.InvalidationTracker$refreshRunnable$1
            /* JADX INFO: renamed from: a */
            private final Set m40453a() {
                InvalidationTracker invalidationTracker = this.f47136b;
                Set setB = SetsKt.m151239b();
                Cursor cursorM40509B = RoomDatabase.m40509B(invalidationTracker.getDatabase(), new SimpleSQLiteQuery("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
                while (cursorM40509B.moveToNext()) {
                    try {
                        setB.add(Integer.valueOf(cursorM40509B.getInt(0)));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.m151481a(cursorM40509B, th);
                            throw th2;
                        }
                    }
                }
                Unit unit = Unit.f175455a;
                CloseableKt.m151481a(cursorM40509B, null);
                Set setA = SetsKt.m151238a(setB);
                if (!setA.isEmpty()) {
                    if (this.f47136b.getCleanupStatement() == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    SupportSQLiteStatement cleanupStatement = this.f47136b.getCleanupStatement();
                    if (cleanupStatement == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    cleanupStatement.mo40383O();
                }
                return setA;
            }

            @Override // java.lang.Runnable
            public void run() {
                Set setE;
                AutoCloser autoCloser;
                Lock lockM40527l = this.f47136b.getDatabase().m40527l();
                lockM40527l.lock();
                try {
                    try {
                        if (!this.f47136b.m40427e()) {
                            lockM40527l.unlock();
                            AutoCloser autoCloser2 = this.f47136b.autoCloser;
                            if (autoCloser2 != null) {
                                autoCloser2.m40316e();
                                return;
                            }
                            return;
                        }
                        if (!this.f47136b.getPendingRefresh().compareAndSet(true, false)) {
                            lockM40527l.unlock();
                            AutoCloser autoCloser3 = this.f47136b.autoCloser;
                            if (autoCloser3 != null) {
                                autoCloser3.m40316e();
                                return;
                            }
                            return;
                        }
                        if (this.f47136b.getDatabase().m40535t()) {
                            lockM40527l.unlock();
                            AutoCloser autoCloser4 = this.f47136b.autoCloser;
                            if (autoCloser4 != null) {
                                autoCloser4.m40316e();
                                return;
                            }
                            return;
                        }
                        SupportSQLiteDatabase writableDatabase = this.f47136b.getDatabase().m40529n().getWritableDatabase();
                        writableDatabase.mo40340V();
                        try {
                            setE = m40453a();
                            writableDatabase.mo40326B();
                            writableDatabase.mo40327D();
                            lockM40527l.unlock();
                            autoCloser = this.f47136b.autoCloser;
                            if (autoCloser != null) {
                                autoCloser.m40316e();
                            }
                            if (setE.isEmpty()) {
                                return;
                            }
                            SafeIterableMap observerMap = this.f47136b.getObserverMap();
                            InvalidationTracker invalidationTracker = this.f47136b;
                            synchronized (observerMap) {
                                try {
                                    Iterator<Map.Entry<K, V>> it = invalidationTracker.getObserverMap().iterator();
                                    while (it.hasNext()) {
                                        ((InvalidationTracker.ObserverWrapper) ((Map.Entry) it.next()).getValue()).m40451b(setE);
                                    }
                                    Unit unit = Unit.f175455a;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            writableDatabase.mo40327D();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        lockM40527l.unlock();
                        AutoCloser autoCloser5 = this.f47136b.autoCloser;
                        if (autoCloser5 != null) {
                            autoCloser5.m40316e();
                        }
                        throw th3;
                    }
                } catch (SQLiteException e3) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e3);
                    setE = SetsKt.m151242e();
                    lockM40527l.unlock();
                    autoCloser = this.f47136b.autoCloser;
                    if (autoCloser != null) {
                    }
                } catch (IllegalStateException e4) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e4);
                    setE = SetsKt.m151242e();
                    lockM40527l.unlock();
                    autoCloser = this.f47136b.autoCloser;
                    if (autoCloser != null) {
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: p */
    private final String[] m40420p(String[] names) {
        Set setB = SetsKt.m151239b();
        for (String str : names) {
            Map map = this.viewTables;
            Locale US = Locale.US;
            Intrinsics.m151743i(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                Map map2 = this.viewTables;
                Intrinsics.m151743i(US, "US");
                String lowerCase2 = str.toLowerCase(US);
                Intrinsics.m151743i(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Object obj = map2.get(lowerCase2);
                Intrinsics.m151741g(obj);
                setB.addAll((Collection) obj);
            } else {
                setB.add(str);
            }
        }
        Object[] array = SetsKt.m151238a(setB).toArray(new String[0]);
        Intrinsics.m151742h(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (String[]) array;
    }

    /* JADX INFO: renamed from: s */
    private final void m40421s(SupportSQLiteDatabase db, int tableId) {
        db.mo40331H("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + tableId + ", 0)");
        String str = this.tablesNames[tableId];
        for (String str2 : f47107r) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + INSTANCE.m40443b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + tableId + " AND invalidated = 0; END";
            Intrinsics.m151743i(str3, "StringBuilder().apply(builderAction).toString()");
            db.mo40331H(str3);
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m40422t(SupportSQLiteDatabase db, int tableId) {
        String str = this.tablesNames[tableId];
        for (String str2 : f47107r) {
            String str3 = "DROP TRIGGER IF EXISTS " + INSTANCE.m40443b(str, str2);
            Intrinsics.m151743i(str3, "StringBuilder().apply(builderAction).toString()");
            db.mo40331H(str3);
        }
    }

    /* JADX INFO: renamed from: w */
    private final String[] m40423w(String[] tableNames) {
        String[] strArrM40420p = m40420p(tableNames);
        for (String str : strArrM40420p) {
            Map map = this.tableIdLookup;
            Locale US = Locale.US;
            Intrinsics.m151743i(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!map.containsKey(lowerCase)) {
                throw new IllegalArgumentException(("There is no table with name " + str).toString());
            }
        }
        return strArrM40420p;
    }

    /* JADX INFO: renamed from: b */
    public void m40424b(Observer observer) {
        ObserverWrapper observerWrapper;
        Intrinsics.m151744j(observer, "observer");
        String[] strArrM40420p = m40420p(observer.getTables());
        ArrayList arrayList = new ArrayList(strArrM40420p.length);
        for (String str : strArrM40420p) {
            Map map = this.tableIdLookup;
            Locale US = Locale.US;
            Intrinsics.m151743i(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Integer num = (Integer) map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            arrayList.add(num);
        }
        int[] iArrN1 = CollectionsKt.m151135n1(arrayList);
        ObserverWrapper observerWrapper2 = new ObserverWrapper(observer, iArrN1, strArrM40420p);
        synchronized (this.observerMap) {
            observerWrapper = (ObserverWrapper) this.observerMap.mo1963h(observer, observerWrapper2);
        }
        if (observerWrapper == null && this.observedTableTracker.m40445b(Arrays.copyOf(iArrN1, iArrN1.length))) {
            m40440u();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m40425c(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        m40424b(new WeakObserver(this, observer));
    }

    /* JADX INFO: renamed from: d */
    public LiveData m40426d(String[] tableNames, boolean inTransaction, Callable computeFunction) {
        Intrinsics.m151744j(tableNames, "tableNames");
        Intrinsics.m151744j(computeFunction, "computeFunction");
        return this.invalidationLiveDataContainer.m40416a(m40423w(tableNames), inTransaction, computeFunction);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m40427e() {
        if (!this.database.m40539z()) {
            return false;
        }
        if (!this.initialized) {
            this.database.m40529n().getWritableDatabase();
        }
        if (this.initialized) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final SupportSQLiteStatement getCleanupStatement() {
        return this.cleanupStatement;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final RoomDatabase getDatabase() {
        return this.database;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final SafeIterableMap getObserverMap() {
        return this.observerMap;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final AtomicBoolean getPendingRefresh() {
        return this.pendingRefresh;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Map getTableIdLookup() {
        return this.tableIdLookup;
    }

    /* JADX INFO: renamed from: k */
    public final void m40433k(SupportSQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        synchronized (this.trackerLock) {
            if (this.initialized) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            database.mo40331H("PRAGMA temp_store = MEMORY;");
            database.mo40331H("PRAGMA recursive_triggers='ON';");
            database.mo40331H("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            m40441v(database);
            this.cleanupStatement = database.mo40328E("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            this.initialized = true;
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m40434l(String... tables2) {
        Intrinsics.m151744j(tables2, "tables");
        synchronized (this.observerMap) {
            try {
                for (Map.Entry entry : this.observerMap) {
                    Intrinsics.m151743i(entry, "(observer, wrapper)");
                    Observer observer = (Observer) entry.getKey();
                    ObserverWrapper observerWrapper = (ObserverWrapper) entry.getValue();
                    if (!observer.mo40449b()) {
                        observerWrapper.m40452c(tables2);
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m40435m() {
        synchronized (this.trackerLock) {
            this.initialized = false;
            this.observedTableTracker.m40447d();
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m40436n() {
        if (this.pendingRefresh.compareAndSet(false, true)) {
            AutoCloser autoCloser = this.autoCloser;
            if (autoCloser != null) {
                autoCloser.m40320j();
            }
            this.database.m40530o().execute(this.refreshRunnable);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m40437o(Observer observer) {
        ObserverWrapper observerWrapper;
        Intrinsics.m151744j(observer, "observer");
        synchronized (this.observerMap) {
            observerWrapper = (ObserverWrapper) this.observerMap.mo1964j(observer);
        }
        if (observerWrapper != null) {
            ObservedTableTracker observedTableTracker = this.observedTableTracker;
            int[] tableIds = observerWrapper.getTableIds();
            if (observedTableTracker.m40446c(Arrays.copyOf(tableIds, tableIds.length))) {
                m40440u();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m40438q(AutoCloser autoCloser) {
        Intrinsics.m151744j(autoCloser, "autoCloser");
        this.autoCloser = autoCloser;
        autoCloser.m40323m(new Runnable() { // from class: androidx.room.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f47301b.m40435m();
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public final void m40439r(Context context, String name, Intent serviceIntent) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(serviceIntent, "serviceIntent");
        this.multiInstanceInvalidationClient = new MultiInstanceInvalidationClient(context, name, serviceIntent, this, this.database.m40530o());
    }

    /* JADX INFO: renamed from: u */
    public final void m40440u() {
        if (this.database.m40539z()) {
            m40441v(this.database.m40529n().getWritableDatabase());
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m40441v(SupportSQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        if (database.mo40341W1()) {
            return;
        }
        try {
            Lock lockM40527l = this.database.m40527l();
            lockM40527l.lock();
            try {
                synchronized (this.syncTriggersLock) {
                    int[] iArrM40444a = this.observedTableTracker.m40444a();
                    if (iArrM40444a == null) {
                        lockM40527l.unlock();
                        return;
                    }
                    INSTANCE.m40442a(database);
                    try {
                        int length = iArrM40444a.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            int i5 = iArrM40444a[i3];
                            int i6 = i4 + 1;
                            if (i5 == 1) {
                                m40421s(database, i4);
                            } else if (i5 == 2) {
                                m40422t(database, i4);
                            }
                            i3++;
                            i4 = i6;
                        }
                        database.mo40326B();
                        database.mo40327D();
                        Unit unit = Unit.f175455a;
                        lockM40527l.unlock();
                    } catch (Throwable th) {
                        database.mo40327D();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                lockM40527l.unlock();
                throw th2;
            }
        } catch (SQLiteException e3) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e3);
        } catch (IllegalStateException e4) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e4);
        }
    }
}
