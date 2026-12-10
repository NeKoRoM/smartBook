package androidx.work.impl;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.p010db.SupportSQLiteOpenHelper;
import androidx.sqlite.p010db.framework.FrameworkSQLiteOpenHelperFactory;
import androidx.work.Clock;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.PreferenceDao;
import androidx.work.impl.model.RawWorkInfoDao;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@TypeConverters
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m150671d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Landroidx/work/impl/model/WorkSpecDao;", "L", "()Landroidx/work/impl/model/WorkSpecDao;", "Landroidx/work/impl/model/DependencyDao;", "F", "()Landroidx/work/impl/model/DependencyDao;", "Landroidx/work/impl/model/WorkTagDao;", "M", "()Landroidx/work/impl/model/WorkTagDao;", "Landroidx/work/impl/model/SystemIdInfoDao;", "I", "()Landroidx/work/impl/model/SystemIdInfoDao;", "Landroidx/work/impl/model/WorkNameDao;", "J", "()Landroidx/work/impl/model/WorkNameDao;", "Landroidx/work/impl/model/WorkProgressDao;", "K", "()Landroidx/work/impl/model/WorkProgressDao;", "Landroidx/work/impl/model/PreferenceDao;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Landroidx/work/impl/model/PreferenceDao;", "Landroidx/work/impl/model/RawWorkInfoDao;", "H", "()Landroidx/work/impl/model/RawWorkInfoDao;", TtmlNode.TAG_P, "Companion", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Database
@RestrictTo
public abstract class WorkDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroidx/work/impl/WorkDatabase$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "queryExecutor", "Landroidx/work/Clock;", "clock", "", "useTestDatabase", "Landroidx/work/impl/WorkDatabase;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/work/Clock;Z)Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final SupportSQLiteOpenHelper m42046c(Context context, SupportSQLiteOpenHelper.Configuration configuration) {
            Intrinsics.m151744j(context, "$context");
            Intrinsics.m151744j(configuration, "configuration");
            SupportSQLiteOpenHelper.Configuration.Builder builderM40730a = SupportSQLiteOpenHelper.Configuration.INSTANCE.m40730a(context);
            builderM40730a.m40728d(configuration.name).m40727c(configuration.callback).m40729e(true).m40725a(true);
            return new FrameworkSQLiteOpenHelperFactory().mo40397a(builderM40730a.m40726b());
        }

        /* JADX INFO: renamed from: b */
        public final WorkDatabase m42047b(final Context context, Executor queryExecutor, Clock clock, boolean useTestDatabase) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(queryExecutor, "queryExecutor");
            Intrinsics.m151744j(clock, "clock");
            return (WorkDatabase) (useTestDatabase ? Room.m40508c(context, WorkDatabase.class).m40542c() : Room.m40506a(context, WorkDatabase.class, "androidx.work.workdb").m40545f(new SupportSQLiteOpenHelper.Factory() { // from class: androidx.work.impl.f
                @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
                /* JADX INFO: renamed from: a */
                public final SupportSQLiteOpenHelper mo40397a(SupportSQLiteOpenHelper.Configuration configuration) {
                    return WorkDatabase.Companion.m42046c(context, configuration);
                }
            })).m40546g(queryExecutor).m40540a(new CleanupCallback(clock)).m40541b(Migration_1_2.f48816c).m40541b(new RescheduleMigration(context, 2, 3)).m40541b(Migration_3_4.f48817c).m40541b(Migration_4_5.f48818c).m40541b(new RescheduleMigration(context, 5, 6)).m40541b(Migration_6_7.f48819c).m40541b(Migration_7_8.f48820c).m40541b(Migration_8_9.f48821c).m40541b(new WorkMigration9To10(context)).m40541b(new RescheduleMigration(context, 10, 11)).m40541b(Migration_11_12.f48812c).m40541b(Migration_12_13.f48813c).m40541b(Migration_15_16.f48814c).m40541b(Migration_16_17.f48815c).m40544e().m40543d();
        }
    }

    /* JADX INFO: renamed from: F */
    public abstract DependencyDao mo42037F();

    /* JADX INFO: renamed from: G */
    public abstract PreferenceDao mo42038G();

    /* JADX INFO: renamed from: H */
    public abstract RawWorkInfoDao mo42039H();

    /* JADX INFO: renamed from: I */
    public abstract SystemIdInfoDao mo42040I();

    /* JADX INFO: renamed from: J */
    public abstract WorkNameDao mo42041J();

    /* JADX INFO: renamed from: K */
    public abstract WorkProgressDao mo42042K();

    /* JADX INFO: renamed from: L */
    public abstract WorkSpecDao mo42043L();

    /* JADX INFO: renamed from: M */
    public abstract WorkTagDao mo42044M();
}
