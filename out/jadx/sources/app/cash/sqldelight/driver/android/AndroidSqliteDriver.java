package app.cash.sqldelight.driver.android;

import android.content.Context;
import android.util.LruCache;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import androidx.sqlite.p010db.SupportSQLiteOpenHelper;
import androidx.sqlite.p010db.framework.FrameworkSQLiteOpenHelperFactory;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.Transacter;
import app.cash.sqldelight.p011db.AfterVersion;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlSchema;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001N\u0018\u00002\u00020\u0001:\u0002WXB5\b\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBe\b\u0017\u0012\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u001aJm\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0019\u0010#\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e\u0018\u00010 ¢\u0006\u0002\b\"2\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00028\u00000 ¢\u0006\u0002\b\"H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b%\u0010&J+\u0010+\u001a\u00020\u000e2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120'\"\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J+\u0010-\u001a\u00020\u000e2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120'\"\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010,J#\u0010.\u001a\u00020\u000e2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120'\"\u00020\u0012H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020100H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00104\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b4\u00105JJ\u00108\u001a\b\u0012\u0004\u0012\u00020\b002\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u00062\u0019\u0010#\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e\u0018\u00010 ¢\u0006\u0002\b\"H\u0016¢\u0006\u0004\b8\u00109Jp\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010:2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u00106\u001a\u00020\u00122\u0018\u0010<\u001a\u0014\u0012\u0004\u0012\u00020;\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000000 2\u0006\u00107\u001a\u00020\u00062\u0019\u0010#\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e\u0018\u00010 ¢\u0006\u0002\b\"H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000eH\u0016¢\u0006\u0004\b?\u0010@R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u0002010G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001b\u0010\u0005\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010K\u001a\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010OR<\u0010V\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0R0Qj\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0R`S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006Y"}, m150671d2 = {"Lapp/cash/sqldelight/driver/android/AndroidSqliteDriver;", "Lapp/cash/sqldelight/db/SqlDriver;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "openHelper", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "", "cacheSize", "", "windowSizeBytes", "<init>", "(Landroidx/sqlite/db/SupportSQLiteOpenHelper;Landroidx/sqlite/db/SupportSQLiteDatabase;ILjava/lang/Long;)V", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", "schema", "Landroid/content/Context;", "context", "", "name", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;", "factory", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "callback", "", "useNoBackupDirectory", "(Lapp/cash/sqldelight/db/SqlSchema;Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;IZLjava/lang/Long;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "identifier", "Lkotlin/Function0;", "Lapp/cash/sqldelight/driver/android/AndroidStatement;", "createStatement", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlPreparedStatement;", "Lkotlin/ExtensionFunctionType;", "binders", "result", "e", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "queryKeys", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "U1", "([Ljava/lang/String;Lapp/cash/sqldelight/Query$Listener;)V", "v1", "L1", "([Ljava/lang/String;)V", "Lapp/cash/sqldelight/db/QueryResult;", "Lapp/cash/sqldelight/Transacter$Transaction;", "t1", "()Lapp/cash/sqldelight/db/QueryResult;", "n0", "()Lapp/cash/sqldelight/Transacter$Transaction;", "sql", "parameters", "V1", "(Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "R", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "g", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "c", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Long;", "Ljava/lang/ThreadLocal;", "f", "Ljava/lang/ThreadLocal;", "transactions", "Lkotlin/Lazy;", "h", "()Landroidx/sqlite/db/SupportSQLiteDatabase;", "app/cash/sqldelight/driver/android/AndroidSqliteDriver$statements$1", "Lapp/cash/sqldelight/driver/android/AndroidSqliteDriver$statements$1;", "statements", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "i", "Ljava/util/LinkedHashMap;", "listeners", "Callback", "Transaction", "sqldelight-android-driver_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidSqliteDriver implements SqlDriver {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SupportSQLiteOpenHelper openHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int cacheSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Long windowSizeBytes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ThreadLocal transactions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy database;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final AndroidSqliteDriver$statements$1 statements;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LinkedHashMap listeners;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lapp/cash/sqldelight/driver/android/AndroidSqliteDriver$Callback;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", "schema", "", "Lapp/cash/sqldelight/db/AfterVersion;", "callbacks", "<init>", "(Lapp/cash/sqldelight/db/SqlSchema;[Lapp/cash/sqldelight/db/AfterVersion;)V", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "", "oldVersion", "newVersion", "g", "(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V", "c", "Lapp/cash/sqldelight/db/SqlSchema;", "[Lapp/cash/sqldelight/db/AfterVersion;", "sqldelight-android-driver_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static class Callback extends SupportSQLiteOpenHelper.Callback {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final SqlSchema schema;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final AfterVersion[] callbacks;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Callback(SqlSchema schema, AfterVersion... callbacks) {
            super((int) schema.getVersion());
            Intrinsics.m151744j(schema, "schema");
            Intrinsics.m151744j(callbacks, "callbacks");
            if (schema.getVersion() <= 2147483647L) {
                this.schema = schema;
                this.callbacks = callbacks;
            } else {
                throw new IllegalStateException(("Schema version is larger than Int.MAX_VALUE: " + schema.getVersion() + '.').toString());
            }
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        /* JADX INFO: renamed from: d */
        public void mo40572d(SupportSQLiteDatabase db) {
            Intrinsics.m151744j(db, "db");
            this.schema.mo42619b(new AndroidSqliteDriver(null, db, 1, null, 8, null));
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        /* JADX INFO: renamed from: g */
        public void mo40575g(SupportSQLiteDatabase db, int oldVersion, int newVersion) {
            Intrinsics.m151744j(db, "db");
            AfterVersion[] afterVersionArr = this.callbacks;
            this.schema.mo42618a(new AndroidSqliteDriver(null, db, 1, null, 8, null), oldVersion, newVersion, (AfterVersion[]) Arrays.copyOf(afterVersionArr, afterVersionArr.length));
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lapp/cash/sqldelight/driver/android/AndroidSqliteDriver$Transaction;", "Lapp/cash/sqldelight/Transacter$Transaction;", "enclosingTransaction", "<init>", "(Lapp/cash/sqldelight/driver/android/AndroidSqliteDriver;Lapp/cash/sqldelight/Transacter$Transaction;)V", "", "successful", "Lapp/cash/sqldelight/db/QueryResult;", "", "e", "(Z)Lapp/cash/sqldelight/db/QueryResult;", "i", "Lapp/cash/sqldelight/Transacter$Transaction;", "h", "()Lapp/cash/sqldelight/Transacter$Transaction;", "sqldelight-android-driver_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public final class Transaction extends Transacter.Transaction {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final Transacter.Transaction enclosingTransaction;

        public Transaction(Transacter.Transaction transaction) {
            this.enclosingTransaction = transaction;
        }

        @Override // app.cash.sqldelight.Transacter.Transaction
        /* JADX INFO: renamed from: e */
        protected QueryResult mo42599e(boolean successful) {
            if (getEnclosingTransaction() == null) {
                if (successful) {
                    AndroidSqliteDriver.this.m42669h().mo40326B();
                    AndroidSqliteDriver.this.m42669h().mo40327D();
                } else {
                    AndroidSqliteDriver.this.m42669h().mo40327D();
                }
            }
            AndroidSqliteDriver.this.transactions.set(getEnclosingTransaction());
            return QueryResult.Value.m42639b(QueryResult.INSTANCE.m42636a());
        }

        @Override // app.cash.sqldelight.Transacter.Transaction
        /* JADX INFO: renamed from: h, reason: from getter */
        protected Transacter.Transaction getEnclosingTransaction() {
            return this.enclosingTransaction;
        }
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [app.cash.sqldelight.driver.android.AndroidSqliteDriver$statements$1] */
    private AndroidSqliteDriver(SupportSQLiteOpenHelper supportSQLiteOpenHelper, final SupportSQLiteDatabase supportSQLiteDatabase, final int i3, Long l2) {
        this.openHelper = supportSQLiteOpenHelper;
        this.cacheSize = i3;
        this.windowSizeBytes = l2;
        if (!((supportSQLiteOpenHelper != null) ^ (supportSQLiteDatabase != null))) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.transactions = new ThreadLocal();
        this.database = LazyKt.m150666b(new Function0<SupportSQLiteDatabase>() { // from class: app.cash.sqldelight.driver.android.AndroidSqliteDriver$database$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SupportSQLiteDatabase invoke() {
                SupportSQLiteDatabase writableDatabase;
                SupportSQLiteOpenHelper supportSQLiteOpenHelper2 = this.f49616g.openHelper;
                if (supportSQLiteOpenHelper2 != null && (writableDatabase = supportSQLiteOpenHelper2.getWritableDatabase()) != null) {
                    return writableDatabase;
                }
                SupportSQLiteDatabase supportSQLiteDatabase2 = supportSQLiteDatabase;
                Intrinsics.m151741g(supportSQLiteDatabase2);
                return supportSQLiteDatabase2;
            }
        });
        this.statements = new LruCache<Integer, AndroidStatement>(i3) { // from class: app.cash.sqldelight.driver.android.AndroidSqliteDriver$statements$1
            /* JADX INFO: renamed from: a */
            protected void m42676a(boolean evicted, int key, AndroidStatement oldValue, AndroidStatement newValue) {
                Intrinsics.m151744j(oldValue, "oldValue");
                if (evicted) {
                    oldValue.close();
                }
            }

            @Override // android.util.LruCache
            public /* bridge */ /* synthetic */ void entryRemoved(boolean z2, Integer num, AndroidStatement androidStatement, AndroidStatement androidStatement2) {
                m42676a(z2, num.intValue(), androidStatement, androidStatement2);
            }
        };
        this.listeners = new LinkedHashMap();
    }

    /* synthetic */ AndroidSqliteDriver(SupportSQLiteOpenHelper supportSQLiteOpenHelper, SupportSQLiteDatabase supportSQLiteDatabase, int i3, Long l2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : supportSQLiteOpenHelper, (i4 & 2) != 0 ? null : supportSQLiteDatabase, i3, (i4 & 8) != 0 ? null : l2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndroidSqliteDriver(SqlSchema schema, Context context, String str, SupportSQLiteOpenHelper.Factory factory, SupportSQLiteOpenHelper.Callback callback, int i3, boolean z2, Long l2) {
        this(factory.mo40397a(SupportSQLiteOpenHelper.Configuration.INSTANCE.m40730a(context).m40727c(callback).m40728d(str).m40729e(z2).m40726b()), null, i3, l2);
        Intrinsics.m151744j(schema, "schema");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(factory, "factory");
        Intrinsics.m151744j(callback, "callback");
    }

    public /* synthetic */ AndroidSqliteDriver(SqlSchema sqlSchema, Context context, String str, SupportSQLiteOpenHelper.Factory factory, SupportSQLiteOpenHelper.Callback callback, int i3, boolean z2, Long l2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(sqlSchema, context, (i4 & 4) != 0 ? null : str, (i4 & 8) != 0 ? new FrameworkSQLiteOpenHelperFactory() : factory, (i4 & 16) != 0 ? new Callback(sqlSchema, new AfterVersion[0]) : callback, (i4 & 32) != 0 ? 20 : i3, (i4 & 64) != 0 ? false : z2, (i4 & 128) != 0 ? null : l2);
    }

    /* JADX INFO: renamed from: e */
    private final Object m42668e(Integer identifier, Function0 createStatement, Function1 binders, Function1 result) {
        AndroidStatement androidStatementRemove = identifier != null ? remove(identifier) : null;
        if (androidStatementRemove == null) {
            androidStatementRemove = (AndroidStatement) createStatement.invoke();
        }
        if (binders != null) {
            try {
                binders.invoke(androidStatementRemove);
            } finally {
                if (identifier != null) {
                    AndroidStatement androidStatementPut = put(identifier, androidStatementRemove);
                    if (androidStatementPut != null) {
                        androidStatementPut.close();
                    }
                } else {
                    androidStatementRemove.close();
                }
            }
        }
        return QueryResult.Value.m42640c(result.invoke(androidStatementRemove));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final SupportSQLiteDatabase m42669h() {
        return (SupportSQLiteDatabase) this.database.getValue();
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: L1 */
    public void mo42645L1(String... queryKeys) {
        Intrinsics.m151744j(queryKeys, "queryKeys");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.listeners) {
            try {
                for (String str : queryKeys) {
                    Set set = (Set) this.listeners.get(str);
                    if (set != null) {
                        linkedHashSet.addAll(set);
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((Query.Listener) it.next()).mo42589a();
        }
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: U1 */
    public void mo42646U1(String[] queryKeys, Query.Listener listener) {
        Intrinsics.m151744j(queryKeys, "queryKeys");
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.listeners) {
            try {
                for (String str : queryKeys) {
                    LinkedHashMap linkedHashMap = this.listeners;
                    Object linkedHashSet = linkedHashMap.get(str);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                        linkedHashMap.put(str, linkedHashSet);
                    }
                    ((Set) linkedHashSet).add(listener);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: V1 */
    public QueryResult mo42647V1(Integer identifier, final String sql, int parameters, Function1 binders) {
        Intrinsics.m151744j(sql, "sql");
        return QueryResult.Value.m42639b(m42668e(identifier, new Function0<AndroidStatement>() { // from class: app.cash.sqldelight.driver.android.AndroidSqliteDriver$execute$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AndroidStatement invoke() {
                return new AndroidPreparedStatement(this.f49618g.m42669h().mo40328E(sql));
            }
        }, binders, new Function1<AndroidStatement, Long>() { // from class: app.cash.sqldelight.driver.android.AndroidSqliteDriver$execute$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Long invoke(AndroidStatement execute) {
                Intrinsics.m151744j(execute, "$this$execute");
                return Long.valueOf(execute.execute());
            }
        }));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Unit unit;
        evictAll();
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.openHelper;
        if (supportSQLiteOpenHelper != null) {
            supportSQLiteOpenHelper.close();
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m42669h().close();
        }
    }

    /* JADX INFO: renamed from: g */
    public Object m42670g(Integer identifier, final String sql, final Function1 mapper, final int parameters, Function1 binders) {
        Intrinsics.m151744j(sql, "sql");
        Intrinsics.m151744j(mapper, "mapper");
        return m42668e(identifier, new Function0<AndroidStatement>() { // from class: app.cash.sqldelight.driver.android.AndroidSqliteDriver$executeQuery$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AndroidStatement invoke() {
                return new AndroidQuery(sql, this.m42669h(), parameters, this.windowSizeBytes);
            }
        }, binders, new Function1<AndroidStatement, Object>() { // from class: app.cash.sqldelight.driver.android.AndroidSqliteDriver$executeQuery$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AndroidStatement execute) {
                Intrinsics.m151744j(execute, "$this$execute");
                return execute.mo42656a(mapper);
            }
        });
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: n0 */
    public Transacter.Transaction mo42648n0() {
        return (Transacter.Transaction) this.transactions.get();
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: q0 */
    public /* bridge */ /* synthetic */ QueryResult mo42649q0(Integer num, String str, Function1 function1, int i3, Function1 function2) {
        return QueryResult.Value.m42639b(m42670g(num, str, function1, i3, function2));
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: t1 */
    public QueryResult mo42650t1() {
        Transacter.Transaction transaction = (Transacter.Transaction) this.transactions.get();
        Transaction transaction2 = new Transaction(transaction);
        this.transactions.set(transaction2);
        if (transaction == null) {
            m42669h().mo40340V();
        }
        return QueryResult.Value.m42639b(QueryResult.Value.m42640c(transaction2));
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: v1 */
    public void mo42651v1(String[] queryKeys, Query.Listener listener) {
        Intrinsics.m151744j(queryKeys, "queryKeys");
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.listeners) {
            try {
                for (String str : queryKeys) {
                    Set set = (Set) this.listeners.get(str);
                    if (set != null) {
                        set.remove(listener);
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
