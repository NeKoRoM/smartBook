package com.kursx.smartbook.settings;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/settings/UnnecessaryFilesMigration;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/common/files/DirectoriesManager;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "c", "Lcom/kursx/smartbook/db/dao/BooksDao;", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class UnnecessaryFilesMigration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    public UnnecessaryFilesMigration(Context context, DirectoriesManager directoriesManager, BooksDao booksDao, BookStatisticsRepository bookStatisticsRepository) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        this.context = context;
        this.directoriesManager = directoriesManager;
        this.booksDao = booksDao;
        this.bookStatisticsRepository = bookStatisticsRepository;
    }

    /* JADX INFO: renamed from: d */
    public final Object m106770d(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158454b(), new UnnecessaryFilesMigration$migrate$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
