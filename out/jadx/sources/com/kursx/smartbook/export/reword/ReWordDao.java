package com.kursx.smartbook.export.reword;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.json.C13832nb;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.dao.WordCreatingException;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\nH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0011\u0010\rJ\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010!\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0096@¢\u0006\u0004\b!\u0010\"J&\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\n2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*J+\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001b0,2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b-\u0010.J\u0018\u00100\u001a\u00020(2\u0006\u0010/\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0004\u0018\u00010\u00192\u0006\u00104\u001a\u00020\u0016¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\u000e2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010>R\u0016\u0010A\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, m150671d2 = {"Lcom/kursx/smartbook/export/reword/ReWordDao;", "Lcom/kursx/smartbook/db/dao/WordsDao;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/export/reword/ReWordApi;", "reWordApi", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/export/reword/ReWordApi;)V", "", "", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "l", C13832nb.f102296q, "j", "Landroid/database/sqlite/SQLiteDatabase;", "database", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "sortAndFilters", "Landroid/database/Cursor;", CampaignEx.JSON_KEY_AD_K, "(Landroid/database/sqlite/SQLiteDatabase;Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;)Landroid/database/Cursor;", "Lcom/kursx/smartbook/shared/dto/WordCard;", "wordCard", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/shared/dto/WordCard;)Z", "language", "posIndex", "text", "i", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "word", "g", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/db/dao/WordSelector;", "wordSelector", "", "h", "(Lcom/kursx/smartbook/db/dao/WordSelector;)V", "tags", "Lkotlin/Result;", "c", "(Lcom/kursx/smartbook/shared/dto/WordCard;Ljava/util/List;)Ljava/lang/Object;", "data", "e", "(Lcom/kursx/smartbook/shared/dto/WordCard;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "()Ljava/lang/String;", "cursor", TtmlNode.TAG_P, "(Landroid/database/Cursor;)Lcom/kursx/smartbook/shared/dto/WordCard;", "", "partOfSpeech", "f", "(J)I", "a", "Landroid/content/Context;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/export/reword/ReWordApi;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "lastLanguage", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReWordDao implements WordsDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ReWordApi reWordApi;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String lastLanguage;

    public ReWordDao(Context context, Preferences prefs, ReWordApi reWordApi) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(reWordApi, "reWordApi");
        this.context = context;
        this.prefs = prefs;
        this.reWordApi = reWordApi;
        this.lastLanguage = "en";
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
            String strM102747h = ReWord.f109353a.m102747h(wordCard.getLang());
            if (strM102747h == null) {
                throw new WordCreatingException("Reword app for " + wordCard.getLang() + " not found (" + wordCard.getLang() + ")");
            }
            try {
                if (this.reWordApi.m102760g(strM102747h)) {
                    this.reWordApi.m102759f(wordCard, "smartbook", strM102747h);
                    return Result.m150685b(Boolean.TRUE);
                }
                throw new WordCreatingException(strM102747h + " category creation error");
            } catch (IllegalArgumentException e3) {
                String message = e3.getMessage();
                if (message == null || !new Regex("Unknown URL content://.*/smartbook").m157911i(message)) {
                    throw e3;
                }
                throw new WordCreatingException("Reword app for " + wordCard.getLang() + " not found (" + strM102747h + ")");
            }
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
    public final int m102763f(long partOfSpeech) {
        if (partOfSpeech == 10) {
            return 1;
        }
        if (partOfSpeech == 1) {
            return 2;
        }
        if (partOfSpeech == 100) {
            return 3;
        }
        if (partOfSpeech == 10000) {
            return 4;
        }
        if (partOfSpeech == 1000) {
            return 5;
        }
        if (partOfSpeech == 100000) {
            return 6;
        }
        if (partOfSpeech == 1000000) {
            return 7;
        }
        if (partOfSpeech == RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
            return 8;
        }
        return partOfSpeech == 100000000000L ? 9 : -1;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: g */
    public Object mo101480g(String str, String str2, Continuation continuation) {
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: h */
    public void mo101481h(WordSelector wordSelector) {
        Intrinsics.m151744j(wordSelector, "wordSelector");
        Cursor cursorM102756c = this.reWordApi.m102756c("", CollectionsKt.m151042n());
        int columnIndex = cursorM102756c.getColumnIndex("status");
        int columnIndex2 = cursorM102756c.getColumnIndex("count_reviewed");
        int columnIndex3 = cursorM102756c.getColumnIndex("count_remaining_reviews");
        boolean z2 = columnIndex != -1 && this.prefs.m104949j(KeyValue.INSTANCE.m104906f());
        if (cursorM102756c.moveToFirst()) {
            do {
                WordCard wordCardM102764p = m102764p(cursorM102756c);
                if (wordCardM102764p != null) {
                    wordSelector.mo101475e(wordCardM102764p.getText(), CollectionsKt.m151091E0(wordCardM102764p.m108680a(), ", ", null, null, 0, null, null, 62, null), wordCardM102764p.getLang(), wordCardM102764p.m108683d());
                    if (z2) {
                        ReWordApi reWordApi = this.reWordApi;
                        String lang = wordCardM102764p.getLang();
                        String text = wordCardM102764p.getText();
                        int i3 = cursorM102756c.getInt(columnIndex);
                        if (i3 == 2) {
                            int i4 = cursorM102756c.getInt(columnIndex2);
                            i3 = (i4 * 100) / (cursorM102756c.getInt(columnIndex3) + i4);
                        }
                        reWordApi.m102755a(lang, text, i3);
                    }
                }
            } while (cursorM102756c.moveToNext());
        }
        cursorM102756c.close();
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: i */
    public Object mo101482i(String str, int i3, String str2, Continuation continuation) {
        return null;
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
        ReWordApi reWordApi = this.reWordApi;
        String filter = sortAndFilters.getFilter();
        if (filter == null) {
            filter = "";
        }
        return reWordApi.m102756c(filter, sortAndFilters.getDisabledLanguages());
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: l */
    public Object mo101485l(Continuation continuation) {
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: m */
    public Object mo101486m(Continuation continuation) {
        List listM102748i = ReWord.f109353a.m102748i();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM102748i) {
            String str = (String) obj;
            if (Util.f118038a.m108593h(this.context, str, "content://" + str + ".info/app_version")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strM102749j = ReWord.f109353a.m102749j((String) it.next());
            Intrinsics.m151741g(strM102749j);
            arrayList2.add(strM102749j);
        }
        return arrayList2;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: n */
    public Object mo101487n(Continuation continuation) {
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: o, reason: from getter */
    public String getLastLanguage() {
        return this.lastLanguage;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:20:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c2  */
    /* JADX INFO: renamed from: p */
    public final WordCard m102764p(Cursor cursor) {
        int iM102763f;
        int i3;
        int i4;
        String str;
        String string;
        String string2;
        Intrinsics.m151744j(cursor, "cursor");
        String strM102744d = ReWord.f109353a.m102744d(this.prefs.m104959v());
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("word");
        int columnIndex3 = cursor.getColumnIndex("transcription");
        int columnIndex4 = cursor.getColumnIndex("context");
        int columnIndex5 = cursor.getColumnIndex("part_of_speech");
        int columnIndex6 = cursor.getColumnIndex(strM102744d);
        if (columnIndex2 == -1 || columnIndex3 == -1) {
            return null;
        }
        String string3 = cursor.getString(columnIndex2);
        Intrinsics.m151741g(string3);
        String str2 = (String) CollectionsKt.m151154x0(StringsKt.m157995O0(string3, new String[]{this.reWordApi.getDelimiter()}, false, 0, 6, null), 1);
        String str3 = str2 == null ? string3 : str2;
        if (columnIndex5 == -1) {
            if (StringsKt.m157995O0(string3, new String[]{this.reWordApi.getDelimiter()}, false, 0, 6, null).size() == 2) {
                iM102763f = ExtensionsKt.m108734f(StringUtil.f107087a, this.context, str3, (String) StringsKt.m157995O0(string3, new String[]{this.reWordApi.getDelimiter()}, false, 0, 6, null).get(0));
            } else {
                i3 = -1;
                iM102763f = 0;
            }
            if (iM102763f == i3) {
                i4 = 0;
            } else {
                i4 = iM102763f;
            }
            str = "";
            if (columnIndex4 == i3) {
                string = "";
            } else {
                string = cursor.getString(columnIndex4);
            }
            if (columnIndex6 != i3 && (string2 = cursor.getString(columnIndex6)) != null) {
                str = string2;
            }
            RewordCursor rewordCursor = (RewordCursor) cursor;
            String strM102782a = rewordCursor.m102782a();
            String string4 = rewordCursor.getString(columnIndex3);
            Intrinsics.m151743i(string4, "getString(...)");
            Intrinsics.m151741g(string);
            WordCard wordCard = new WordCard(str3, strM102782a, i4, string4, CollectionsKt.m151033e(new WordCard.Translation(str, string)));
            this.lastLanguage = wordCard.getLang();
            wordCard.m108689k(Long.valueOf(rewordCursor.getLong(columnIndex)));
            return wordCard;
        }
        iM102763f = m102763f(cursor.getLong(columnIndex5));
        i3 = -1;
        if (iM102763f == i3) {
            i4 = 0;
        } else {
            i4 = iM102763f;
        }
        str = "";
        if (columnIndex4 == i3) {
            string = "";
        } else {
            string = cursor.getString(columnIndex4);
        }
        if (columnIndex6 != i3) {
            str = string2;
        }
        RewordCursor rewordCursor2 = (RewordCursor) cursor;
        String strM102782a2 = rewordCursor2.m102782a();
        String string5 = rewordCursor2.getString(columnIndex3);
        Intrinsics.m151743i(string5, "getString(...)");
        Intrinsics.m151741g(string);
        WordCard wordCard2 = new WordCard(str3, strM102782a2, i4, string5, CollectionsKt.m151033e(new WordCard.Translation(str, string)));
        this.lastLanguage = wordCard2.getLang();
        wordCard2.m108689k(Long.valueOf(rewordCursor2.getLong(columnIndex)));
        return wordCard2;
    }
}
