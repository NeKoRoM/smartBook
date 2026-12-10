package com.kursx.smartbook.settings;

import android.app.Activity;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.reader.BrightnessFragment;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.ReaderShitStub;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/settings/ShitStub;", "Lcom/kursx/smartbook/shared/ReaderShitStub;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/auth/UserEmailProvider;", "userEmailProvider", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/auth/UserEmailProvider;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "Landroid/app/Activity;", "activity", "", "a", "(Landroid/app/Activity;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/NetworkManager;", "c", "Lcom/kursx/smartbook/auth/UserEmailProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "e", "Lcom/kursx/smartbook/db/DatabaseHelper;", "f", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ShitStub implements ReaderShitStub {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final UserEmailProvider userEmailProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ReadingTimeRepository readingTimeRepository;

    public ShitStub(Preferences prefs, NetworkManager networkManager, UserEmailProvider userEmailProvider, BookStatisticsRepository bookStatisticsRepository, DatabaseHelper databaseHelper, ReadingTimeRepository readingTimeRepository) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(userEmailProvider, "userEmailProvider");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        this.prefs = prefs;
        this.networkManager = networkManager;
        this.userEmailProvider = userEmailProvider;
        this.bookStatisticsRepository = bookStatisticsRepository;
        this.databaseHelper = databaseHelper;
        this.readingTimeRepository = readingTimeRepository;
    }

    @Override // com.kursx.smartbook.shared.ReaderShitStub
    /* JADX INFO: renamed from: a */
    public void mo106753a(Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        BrightnessFragment.INSTANCE.m107443b(activity, this.prefs);
    }

    @Override // com.kursx.smartbook.shared.ReaderShitStub
    /* JADX INFO: renamed from: b */
    public void mo106754b() {
        User.INSTANCE.m106776c(this.readingTimeRepository, this.networkManager, this.prefs, this.userEmailProvider, this.bookStatisticsRepository, this.databaseHelper, (PsExtractor.AUDIO_STREAM & 64) != 0 ? null : null, (PsExtractor.AUDIO_STREAM & 128) != 0 ? null : null);
    }
}
