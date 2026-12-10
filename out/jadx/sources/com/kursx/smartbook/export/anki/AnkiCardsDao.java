package com.kursx.smartbook.export.anki;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.dao.WordCreatingException;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\nH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0011\u0010\rJ!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J*\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b \u0010!J&\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\n2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010)J+\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u0010*\u001a\u00020\u001c2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020-2\u0006\u0010*\u001a\u00020\u001cH\u0016¢\u0006\u0004\b0\u00101J\u0018\u00103\u001a\u00020'2\u0006\u00102\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u00106R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, m150671d2 = {"Lcom/kursx/smartbook/export/anki/AnkiCardsDao;", "Lcom/kursx/smartbook/db/dao/WordsDao;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "helper", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/export/anki/AnkiApi;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "l", C13832nb.f102296q, "j", "Landroid/database/sqlite/SQLiteDatabase;", "database", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "sortAndFilters", "Landroid/database/Cursor;", CampaignEx.JSON_KEY_AD_K, "(Landroid/database/sqlite/SQLiteDatabase;Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;)Landroid/database/Cursor;", "language", "posIndex", "text", "Lcom/kursx/smartbook/shared/dto/WordCard;", "i", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cursor", "f", "(Landroid/database/Cursor;)Lcom/kursx/smartbook/shared/dto/WordCard;", "word", "g", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/db/dao/WordSelector;", "wordSelector", "", "h", "(Lcom/kursx/smartbook/db/dao/WordSelector;)V", "wordCard", "tags", "Lkotlin/Result;", "", "c", "(Lcom/kursx/smartbook/shared/dto/WordCard;Ljava/util/List;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/shared/dto/WordCard;)Z", "data", "e", "(Lcom/kursx/smartbook/shared/dto/WordCard;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "()Ljava/lang/String;", "a", "Landroid/content/Context;", TtmlNode.TAG_P, "()Landroid/content/Context;", "Lcom/kursx/smartbook/export/anki/AnkiApi;", CampaignEx.JSON_KEY_AD_Q, "()Lcom/kursx/smartbook/export/anki/AnkiApi;", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnkiCardsDao implements WordsDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AnkiApi helper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    public AnkiCardsDao(Context context, AnkiApi helper, Preferences prefs) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(helper, "helper");
        Intrinsics.m151744j(prefs, "prefs");
        this.context = context;
        this.helper = helper;
        this.prefs = prefs;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: b */
    public boolean mo101477b(WordCard wordCard) {
        Intrinsics.m151744j(wordCard, "wordCard");
        return false;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: c */
    public Object mo101478c(WordCard wordCard, List tags) {
        Intrinsics.m151744j(wordCard, "wordCard");
        Intrinsics.m151744j(tags, "tags");
        try {
            Result.Companion companion = Result.INSTANCE;
            Long lM102678k = this.helper.m102678k();
            if (lM102678k == null) {
                throw new WordCreatingException("Deck not found");
            }
            long jLongValue = lM102678k.longValue();
            Object objM102686s = this.helper.m102686s();
            Throwable thM150688e = Result.m150688e(objM102686s);
            if (thM150688e != null) {
                throw new WordCreatingException(this.helper.m102680m(thM150688e));
            }
            if (Result.m150690g(objM102686s)) {
                objM102686s = null;
            }
            Intrinsics.m151741g(objM102686s);
            this.helper.m102684q(((Number) objM102686s).longValue(), jLongValue, wordCard, tags, this.helper.m102672d());
            return Result.m150685b(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(th));
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: e */
    public Object mo101479e(WordCard wordCard, Continuation continuation) {
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: f */
    public final WordCard m102691f(Cursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        DeckType deckTypeM102672d = this.helper.m102672d();
        ArrayList arrayList = new ArrayList();
        int columnCount = cursor.getColumnCount();
        for (int i3 = 0; i3 < columnCount; i3++) {
            arrayList.add(cursor.getString(i3));
        }
        int columnIndex = cursor.getColumnIndex("flds");
        int columnIndex2 = cursor.getColumnIndex("tags");
        if (columnIndex == -1 || columnIndex2 == -1) {
            return null;
        }
        String string = cursor.getString(columnIndex);
        Intrinsics.m151743i(string, "getString(...)");
        List listO0 = StringsKt.m157995O0(string, new String[]{this.helper.getDelimiter()}, false, 0, 6, null);
        String string2 = cursor.getString(columnIndex2);
        Intrinsics.m151743i(string2, "getString(...)");
        return deckTypeM102672d.m102708d(this.context, listO0, StringsKt.m157995O0(string2, new String[]{" "}, false, 0, 6, null), getLastLanguage());
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: g */
    public Object mo101480g(String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new AnkiCardsDao$getWords$2(this, str2, null), continuation);
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: h */
    public void mo101481h(WordSelector wordSelector) {
        Object objM150685b;
        Intrinsics.m151744j(wordSelector, "wordSelector");
        Object objM102686s = this.helper.m102686s();
        if (Result.m150690g(objM102686s)) {
            objM102686s = null;
        }
        Long l2 = (Long) objM102686s;
        if (l2 != null) {
            try {
                objM150685b = Result.m150685b(this.helper.m102674g(this.context, l2.longValue()));
            } catch (Throwable th) {
                Result.Companion companion = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            Cursor cursor = (Cursor) (Result.m150690g(objM150685b) ? null : objM150685b);
            if (cursor == null) {
                return;
            }
            while (cursor.moveToNext()) {
                WordCard wordCardM102691f = m102691f(cursor);
                if (wordCardM102691f != null) {
                    wordSelector.mo101475e(wordCardM102691f.getText(), CollectionsKt.m151091E0(wordCardM102691f.m108680a(), ", ", null, null, 0, null, null, 62, null), wordCardM102691f.getLang(), wordCardM102691f.m108683d());
                }
            }
            cursor.close();
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: i */
    public Object mo101482i(String str, int i3, String str2, Continuation continuation) {
        Object objM102686s = this.helper.m102686s();
        WordCard wordCardM102691f = null;
        if (Result.m150690g(objM102686s)) {
            objM102686s = null;
        }
        Long l2 = (Long) objM102686s;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            AnkiApi ankiApi = this.helper;
            Context context = this.context;
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            Cursor cursorM102676i = ankiApi.m102676i(context, lowerCase, Word.INSTANCE.getParts()[i3], jLongValue);
            if (cursorM102676i == null) {
                return null;
            }
            while (cursorM102676i.moveToFirst()) {
                wordCardM102691f = m102691f(cursorM102676i);
            }
            cursorM102676i.close();
        }
        return wordCardM102691f;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: j */
    public Object mo101483j(Continuation continuation) {
        return DateTime.f117260a.m108202b(new Date());
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: k */
    public Cursor mo101484k(SQLiteDatabase database, DictionaryOrderAndFiltersDto sortAndFilters) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(sortAndFilters, "sortAndFilters");
        Object objM102686s = this.helper.m102686s();
        if (Result.m150690g(objM102686s)) {
            objM102686s = null;
        }
        Long l2 = (Long) objM102686s;
        if (l2 == null) {
            throw new IllegalStateException("Model not found");
        }
        long jLongValue = l2.longValue();
        String filter = sortAndFilters.getFilter();
        if (filter == null || filter.length() == 0) {
            return this.helper.m102674g(this.context, jLongValue);
        }
        AnkiApi ankiApi = this.helper;
        Context context = this.context;
        String filter2 = sortAndFilters.getFilter();
        if (filter2 == null) {
            filter2 = "";
        }
        return ankiApi.m102677j(context, filter2, jLongValue);
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: l */
    public Object mo101485l(Continuation continuation) {
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: m */
    public Object mo101486m(Continuation continuation) {
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: n */
    public Object mo101487n(Continuation continuation) {
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: o */
    public String getLastLanguage() {
        return "en";
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final AnkiApi getHelper() {
        return this.helper;
    }
}
