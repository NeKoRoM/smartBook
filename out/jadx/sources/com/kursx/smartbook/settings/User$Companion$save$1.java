package com.kursx.smartbook.settings;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"com/kursx/smartbook/settings/User$Companion$save$1", "Lcom/google/firebase/database/ValueEventListener;", "Lcom/google/firebase/database/DataSnapshot;", "dataSnapshot", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/firebase/database/DataSnapshot;)V", "Lcom/google/firebase/database/DatabaseError;", "firebaseError", "a", "(Lcom/google/firebase/database/DatabaseError;)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class User$Companion$save$1 implements ValueEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f115544a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ BookStatisticsRepository f115545b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ DatabaseHelper f115546c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Preferences f115547d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ NetworkManager f115548e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ ReadingTimeRepository f115549f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f115550g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Runnable f115551h;

    User$Companion$save$1(String str, BookStatisticsRepository bookStatisticsRepository, DatabaseHelper databaseHelper, Preferences preferences, NetworkManager networkManager, ReadingTimeRepository readingTimeRepository, Function0 function0, Runnable runnable) {
        this.f115544a = str;
        this.f115545b = bookStatisticsRepository;
        this.f115546c = databaseHelper;
        this.f115547d = preferences;
        this.f115548e = networkManager;
        this.f115549f = readingTimeRepository;
        this.f115550g = function0;
        this.f115551h = runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m106778d(DataSnapshot dataSnapshot, String str, BookStatisticsRepository bookStatisticsRepository, DatabaseHelper databaseHelper, Preferences preferences, NetworkManager networkManager, ReadingTimeRepository readingTimeRepository, Function0 function0) {
        try {
            User user = (User) dataSnapshot.m83680e(User.class);
            if (user != null) {
                user.process(str, bookStatisticsRepository, databaseHelper, preferences, networkManager, readingTimeRepository);
            } else {
                new User().create(str, bookStatisticsRepository, databaseHelper, preferences, networkManager, readingTimeRepository);
            }
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Throwable th) {
            LoggerKt.m108356c(th, null, 2, null);
        }
    }

    @Override // com.google.firebase.database.ValueEventListener
    /* JADX INFO: renamed from: a */
    public void mo83700a(DatabaseError firebaseError) {
        Intrinsics.m151744j(firebaseError, "firebaseError");
        Runnable runnable = this.f115551h;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.google.firebase.database.ValueEventListener
    /* JADX INFO: renamed from: b */
    public void mo83701b(final DataSnapshot dataSnapshot) {
        Intrinsics.m151744j(dataSnapshot, "dataSnapshot");
        final String str = this.f115544a;
        final BookStatisticsRepository bookStatisticsRepository = this.f115545b;
        final DatabaseHelper databaseHelper = this.f115546c;
        final Preferences preferences = this.f115547d;
        final NetworkManager networkManager = this.f115548e;
        final ReadingTimeRepository readingTimeRepository = this.f115549f;
        final Function0 function0 = this.f115550g;
        new Thread(new Runnable() { // from class: com.kursx.smartbook.settings.w
            @Override // java.lang.Runnable
            public final void run() {
                User$Companion$save$1.m106778d(dataSnapshot, str, bookStatisticsRepository, databaseHelper, preferences, networkManager, readingTimeRepository, function0);
            }
        }).start();
    }
}
