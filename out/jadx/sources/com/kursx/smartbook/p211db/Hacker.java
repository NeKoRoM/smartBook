package com.kursx.smartbook.p211db;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.SBResources;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/db/Hacker;", "", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Ljavax/inject/Provider;", "", "emailProvider", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Ljavax/inject/Provider;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;)V", "Lkotlin/Function0;", "", "synchronizationCallback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlinx/coroutines/CoroutineScope;", "Ljavax/inject/Provider;", "c", "Lcom/kursx/smartbook/db/DatabaseHelper;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "e", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Hacker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Provider emailProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    public Hacker(CoroutineScope applicationScope, Provider emailProvider, DatabaseHelper databaseHelper, AnalyticsImpl analytics, BookStatisticsRepository bookStatisticsRepository) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(emailProvider, "emailProvider");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        this.applicationScope = applicationScope;
        this.emailProvider = emailProvider;
        this.databaseHelper = databaseHelper;
        this.analytics = analytics;
        this.bookStatisticsRepository = bookStatisticsRepository;
    }

    /* JADX INFO: renamed from: b */
    public final void m101358b(Function0 synchronizationCallback) {
        Intrinsics.m151744j(synchronizationCallback, "synchronizationCallback");
        SBResources sBResources = SBResources.f117956a;
        if (sBResources.m108443d() == 462 || sBResources.m108442c() == 262) {
            AnalyticsImpl analyticsImpl = this.analytics;
            Bundle bundle = new Bundle();
            String str = (String) this.emailProvider.get();
            if (str != null) {
                bundle.putString("email", str);
            }
            Unit unit = Unit.f175455a;
            analyticsImpl.m108164f("PUNISHED", bundle);
            SQLiteDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
            writableDatabase.execSQL("DELETE FROM enword", null);
            writableDatabase.execSQL("DELETE FROM ruword", null);
            writableDatabase.execSQL("DELETE FROM pairword", null);
            writableDatabase.execSQL("DELETE FROM bookmark", null);
            writableDatabase.execSQL("DELETE FROM book", null);
            writableDatabase.execSQL("DELETE FROM daytime", null);
            writableDatabase.execSQL("DELETE FROM lang", null);
            BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new Hacker$checkHacker$3(this, synchronizationCallback, null), 3, null);
            sBResources.m108440a();
        }
    }
}
