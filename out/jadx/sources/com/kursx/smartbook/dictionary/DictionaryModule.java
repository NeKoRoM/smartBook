package com.kursx.smartbook.dictionary;

import com.kursx.smartbook.dictionary.adapters.AnkiDictionaryAdapter;
import com.kursx.smartbook.dictionary.adapters.InternalDictionaryAdapter;
import com.kursx.smartbook.dictionary.adapters.ReWordDictionaryAdapter;
import com.kursx.smartbook.dictionary.adapters.WordCardsAdapter;
import com.kursx.smartbook.export.anki.AnkiCardsDao;
import com.kursx.smartbook.export.posibilities.AnkiPossibilities;
import com.kursx.smartbook.export.posibilities.ReWordPossibilities;
import com.kursx.smartbook.export.posibilities.SmartBookPossibilities;
import com.kursx.smartbook.export.posibilities.SmartDictionaryPossibilities;
import com.kursx.smartbook.export.reword.ReWordDao;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.SynchronizationApp;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.Module;
import dagger.hilt.InstallIn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/DictionaryModule;", "", "<init>", "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpView;", "presenter", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lcom/kursx/smartbook/export/anki/AnkiCardsDao;", "ankiCardsDao", "Lcom/kursx/smartbook/export/reword/ReWordDao;", "reWordDao", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "Lcom/kursx/smartbook/dictionary/SDSynchronization;", "sdSynchronization", "Lcom/kursx/smartbook/dictionary/adapters/WordCardsAdapter;", "a", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/export/anki/AnkiCardsDao;Lcom/kursx/smartbook/export/reword/ReWordDao;Lcom/kursx/smartbook/db/dao/WordsDao;Lcom/kursx/smartbook/dictionary/SDSynchronization;)Lcom/kursx/smartbook/dictionary/adapters/WordCardsAdapter;", "Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/dictionary/SDSynchronization;)Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Module
@InstallIn
public final class DictionaryModule {

    /* JADX INFO: renamed from: a */
    public static final DictionaryModule f108539a = new DictionaryModule();

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f108540a;

        static {
            int[] iArr = new int[SynchronizationApp.values().length];
            try {
                iArr[SynchronizationApp.ReWord.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SynchronizationApp.Anki.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SynchronizationApp.SmartDictionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f108540a = iArr;
        }
    }

    private DictionaryModule() {
    }

    /* JADX INFO: renamed from: a */
    public final WordCardsAdapter m102144a(Preferences prefs, DictionaryMvpPresenter presenter, DatabaseHelper databaseHelper, AnkiCardsDao ankiCardsDao, ReWordDao reWordDao, WordsDao wordsDao, SDSynchronization sdSynchronization) {
        WordCardsAdapter reWordDictionaryAdapter;
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(presenter, "presenter");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(ankiCardsDao, "ankiCardsDao");
        Intrinsics.m151744j(reWordDao, "reWordDao");
        Intrinsics.m151744j(wordsDao, "wordsDao");
        Intrinsics.m151744j(sdSynchronization, "sdSynchronization");
        int i3 = WhenMappings.f108540a[SynchronizationModule.f108744a.m102270a(prefs, sdSynchronization).ordinal()];
        if (i3 == 1) {
            reWordDictionaryAdapter = new ReWordDictionaryAdapter(presenter, prefs, reWordDao);
        } else {
            if (i3 != 2) {
                return new InternalDictionaryAdapter(presenter, wordsDao, databaseHelper);
            }
            reWordDictionaryAdapter = new AnkiDictionaryAdapter(presenter, ankiCardsDao, prefs);
        }
        return reWordDictionaryAdapter;
    }

    /* JADX INFO: renamed from: b */
    public final SynchronizationPossibilities m102145b(Preferences prefs, SDSynchronization sdSynchronization) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(sdSynchronization, "sdSynchronization");
        int i3 = WhenMappings.f108540a[SynchronizationModule.f108744a.m102270a(prefs, sdSynchronization).ordinal()];
        if (i3 == 1) {
            return new ReWordPossibilities();
        }
        if (i3 != 2) {
            return i3 != 3 ? new SmartBookPossibilities() : new SmartDictionaryPossibilities();
        }
        return new AnkiPossibilities();
    }
}
