package com.kursx.smartbook.p211db;

import android.database.Cursor;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0010\u0010\f¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/db/PreferredLanguageUseCase;", "Lcom/kursx/smartbook/common/PreferredLanguage;", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "Lcom/kursx/smartbook/db/DatabaseHelper;", "database", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lcom/kursx/smartbook/db/dao/WordsDao;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "f", "()Ljava/lang/String;", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/dao/WordsDao;", "c", "Lcom/kursx/smartbook/db/DatabaseHelper;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/prefs/Preferences;", "", "[Ljava/lang/String;", "defaultBooks", "Lkotlin/Lazy;", "language", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class PreferredLanguageUseCase implements PreferredLanguage {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WordsDao wordsDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DatabaseHelper database;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String[] defaultBooks;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy language;

    public PreferredLanguageUseCase(WordsDao wordsDao, DatabaseHelper database, Preferences prefs) {
        Intrinsics.m151744j(wordsDao, "wordsDao");
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(prefs, "prefs");
        this.wordsDao = wordsDao;
        this.database = database;
        this.prefs = prefs;
        this.defaultBooks = new String[]{"topics_in_english.sb", "alice_in_wonderland.sb", "the_old_man_and_the_sea.sb", "hans_christian_andersen_fairy_tales.sb", "a_scandal_in_bohemia.sb", "the_mysterious_affair_at_styles.sb", "the_time_machine.sb", "the_master_and_margarita.sb", "le_petit_prince.sb", "der_process.sb", "el_ingenioso_hidalgo_don_quijote_de_la_mancha.sb", "calikusu.sb"};
        this.language = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.db.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PreferredLanguageUseCase.m101392h(this.f107916b);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private final String m101390c() {
        return (String) this.language.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final String m101391f() {
        Cursor cursorRawQuery = this.database.getWritableDatabase().rawQuery("SELECT language, count(language) as count from book WHERE filename NOT IN ('" + ArraysKt.m150946M0(this.defaultBooks, "','", null, null, 0, null, null, 62, null) + "') GROUP by language order by count desc limit 1;", null);
        try {
            String string = cursorRawQuery.moveToFirst() ? cursorRawQuery.getString(cursorRawQuery.getColumnIndex("language")) : null;
            CloseableKt.m151481a(cursorRawQuery, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final String m101392h(PreferredLanguageUseCase preferredLanguageUseCase) {
        String str = (String) CollectionsKt.m151152w0(Preferences.m104928r(preferredLanguageUseCase.prefs, SBKey.PREFERRED_LANGUAGES.f112642c, null, 2, null));
        if (str != null) {
            return str;
        }
        String strM101391f = preferredLanguageUseCase.m101391f();
        if (strM101391f != null) {
            return strM101391f;
        }
        String lastLanguage = preferredLanguageUseCase.wordsDao.getLastLanguage();
        return lastLanguage == null ? "en" : lastLanguage;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String invoke() {
        return m101390c();
    }
}
