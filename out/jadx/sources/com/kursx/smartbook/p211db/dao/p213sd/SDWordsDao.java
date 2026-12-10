package com.kursx.smartbook.p211db.dao.p213sd;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.google.gson.Gson;
import com.json.C12918ad;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.dao.InternalWordsDao;
import com.kursx.smartbook.p211db.dao.SDRelDao;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.PairWord;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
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
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 +2\u00020\u0001:\u0001UB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001a\u001a\u00020\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b$\u0010%J!\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\n¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u00100J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH\u0096@¢\u0006\u0004\b1\u00102J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001bH\u0096@¢\u0006\u0004\b3\u00102J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH\u0096@¢\u0006\u0004\b4\u00102J\u0010\u00105\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b5\u00102J\u0017\u00107\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u00172\u0006\u00109\u001a\u00020\n¢\u0006\u0004\b:\u0010;J&\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b<\u0010=J)\u0010?\u001a\u0004\u0018\u00010*2\u0006\u0010>\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\n2\u0006\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010CR\"\u0010J\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010KR\u0014\u0010M\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\bA\u0010KR\u0014\u0010N\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010KR\u0014\u0010P\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\bO\u0010KR\u0014\u0010Q\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u0010KR\u0014\u0010R\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010KR\u0014\u0010S\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010KR\u0014\u0010T\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b5\u0010K¨\u0006V"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;", "Lcom/kursx/smartbook/db/dao/InternalWordsDao;", "Landroid/content/ContentResolver;", "contentResolver", "<init>", "(Landroid/content/ContentResolver;)V", "", "", "args", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/model/EnWord;", "Lkotlin/collections/ArrayList;", "r", "([Ljava/lang/String;)Ljava/util/ArrayList;", "language", "", "posIndex", "text", "Lcom/kursx/smartbook/shared/dto/WordCard;", "i", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/db/dao/WordSelector;", "wordSelector", "", "h", "(Lcom/kursx/smartbook/db/dao/WordSelector;)V", "wordCard", "", "tags", "Lkotlin/Result;", "", "c", "(Lcom/kursx/smartbook/shared/dto/WordCard;Ljava/util/List;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/shared/dto/WordCard;)Z", "data", "e", "(Lcom/kursx/smartbook/shared/dto/WordCard;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/database/sqlite/SQLiteDatabase;", "database", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "sortAndFilters", "Landroid/database/Cursor;", CampaignEx.JSON_KEY_AD_K, "(Landroid/database/sqlite/SQLiteDatabase;Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;)Landroid/database/Cursor;", "s", "(Lcom/kursx/smartbook/db/model/EnWord;)I", "o", "()Ljava/lang/String;", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", C13832nb.f102296q, "j", "id", "a", "(I)V", "word", "t", "(Lcom/kursx/smartbook/db/model/EnWord;)V", "g", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uri", TtmlNode.TAG_P, "(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Lcom/kursx/smartbook/db/model/EnWord;", "Landroid/content/ContentResolver;", "Lcom/kursx/smartbook/db/dao/SDRelDao;", "Lcom/kursx/smartbook/db/dao/SDRelDao;", "getSdRelDao", "()Lcom/kursx/smartbook/db/dao/SDRelDao;", "setSdRelDao", "(Lcom/kursx/smartbook/db/dao/SDRelDao;)V", "sdRelDao", "Ljava/lang/String;", "translationByIdUri", "wordByTextUri", "relationUri", "f", "wordsMapUri", "deleteUri", "wordsUri", "insertUri", "updateUri", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SDWordsDao implements InternalWordsDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ContentResolver contentResolver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private SDRelDao sdRelDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String translationByIdUri;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String wordByTextUri;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String relationUri;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String wordsMapUri;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String deleteUri;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String wordsUri;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final String insertUri;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final String updateUri;

    public SDWordsDao(ContentResolver contentResolver) {
        Intrinsics.m151744j(contentResolver, "contentResolver");
        this.contentResolver = contentResolver;
        this.sdRelDao = new SDRelDao(contentResolver);
        this.translationByIdUri = "content://kurs.englishteacher/translation/id";
        this.wordByTextUri = "content://kurs.englishteacher/word/text";
        this.relationUri = "content://kurs.englishteacher/relation";
        this.wordsMapUri = "content://kurs.englishteacher/words/map";
        this.deleteUri = "content://kurs.englishteacher/delete";
        this.wordsUri = "content://kurs.englishteacher/words";
        this.insertUri = "content://kurs.englishteacher/insert/card";
        this.updateUri = "content://kurs.englishteacher/update/card";
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Cursor m101518q(SDWordsDao sDWordsDao, String str, String[] strArr, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            strArr = null;
        }
        return sDWordsDao.m101520p(str, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final ArrayList m101519r(String[] args) {
        Cursor cursorM101520p = m101520p(this.wordByTextUri, args);
        ArrayList arrayList = new ArrayList();
        if (cursorM101520p != null) {
            if (cursorM101520p.moveToFirst()) {
                do {
                    EnWord enWord = new EnWord();
                    enWord.refresh(cursorM101520p);
                    Cursor cursorM101520p2 = m101520p(this.relationUri, new String[]{String.valueOf(enWord.getId())});
                    ArrayList arrayList2 = new ArrayList();
                    if (cursorM101520p2 == null) {
                        enWord.setWordPairs(arrayList2);
                        m101522t(enWord);
                        arrayList.add(enWord);
                    } else if (cursorM101520p2.moveToFirst()) {
                        do {
                            arrayList2.add(new PairWord(cursorM101520p2));
                        } while (cursorM101520p2.moveToNext());
                        cursorM101520p2.close();
                        enWord.setWordPairs(arrayList2);
                        m101522t(enWord);
                        arrayList.add(enWord);
                    }
                } while (cursorM101520p.moveToNext());
            }
            cursorM101520p.close();
        }
        return arrayList;
    }

    @Override // com.kursx.smartbook.p211db.dao.InternalWordsDao
    /* JADX INFO: renamed from: a */
    public void mo101458a(int id) {
        try {
            this.contentResolver.delete(Uri.parse(this.deleteUri), null, new String[]{String.valueOf(id)});
        } catch (NullPointerException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: b */
    public boolean mo101477b(WordCard wordCard) {
        Intrinsics.m151744j(wordCard, "wordCard");
        ContentValues contentValues = new ContentValues();
        contentValues.put("card", new Gson().m87090v(wordCard));
        this.contentResolver.update(Uri.parse(this.updateUri), contentValues, null, null);
        return true;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: c */
    public synchronized Object mo101478c(WordCard wordCard, List tags) {
        Intrinsics.m151744j(wordCard, "wordCard");
        Intrinsics.m151744j(tags, "tags");
        try {
            Result.Companion companion = Result.INSTANCE;
            try {
                ContentValues contentValues = new ContentValues();
                String strM87090v = new Gson().m87090v(wordCard);
                Intrinsics.m151743i(strM87090v, "toJson(...)");
                String lowerCase = strM87090v.toLowerCase(Locale.ROOT);
                Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                contentValues.put("card", lowerCase);
                if (tags.isEmpty()) {
                    contentValues.put("tags", "Smart Book");
                } else {
                    contentValues.put("tags", CollectionsKt.m151091E0(tags, Word.TAGS_SPLITTER, null, null, 0, null, null, 62, null));
                }
                this.contentResolver.insert(Uri.parse(this.insertUri), contentValues);
                return Result.m150685b(Boolean.TRUE);
            } catch (IllegalArgumentException e3) {
                String strM87090v2 = new Gson().m87090v(wordCard);
                Intrinsics.m151743i(strM87090v2, "toJson(...)");
                LoggerKt.m108355b(e3, strM87090v2);
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m150685b(Boolean.FALSE);
            } catch (NullPointerException e4) {
                String strM87090v3 = new Gson().m87090v(wordCard);
                Intrinsics.m151743i(strM87090v3, "toJson(...)");
                LoggerKt.m108355b(e4, strM87090v3);
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m150685b(Boolean.FALSE);
            }
        } catch (Throwable th) {
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(th));
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.InternalWordsDao
    /* JADX INFO: renamed from: d */
    public EnWord mo101459d(int id) {
        EnWord enWord = new EnWord();
        enWord.setId(id);
        m101521s(enWord);
        return enWord;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: e */
    public Object mo101479e(WordCard wordCard, Continuation continuation) {
        SDWordsDao$delete$1 sDWordsDao$delete$1;
        SDWordsDao sDWordsDao;
        Long id;
        if (continuation instanceof SDWordsDao$delete$1) {
            sDWordsDao$delete$1 = (SDWordsDao$delete$1) continuation;
            int i3 = sDWordsDao$delete$1.f107907o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sDWordsDao$delete$1.f107907o = i3 - Integer.MIN_VALUE;
            } else {
                sDWordsDao$delete$1 = new SDWordsDao$delete$1(this, continuation);
            }
        } else {
            sDWordsDao$delete$1 = new SDWordsDao$delete$1(this, continuation);
        }
        Object objMo101482i = sDWordsDao$delete$1.f107905m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = sDWordsDao$delete$1.f107907o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101482i);
            String lang = wordCard.getLang();
            int partOfSpeechIndex = wordCard.getPartOfSpeechIndex();
            String text = wordCard.getText();
            sDWordsDao$delete$1.f107904l = this;
            sDWordsDao$delete$1.f107907o = 1;
            objMo101482i = mo101482i(lang, partOfSpeechIndex, text, sDWordsDao$delete$1);
            if (objMo101482i == objF) {
                return objF;
            }
            sDWordsDao = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sDWordsDao = (SDWordsDao) sDWordsDao$delete$1.f107904l;
            ResultKt.m150695b(objMo101482i);
        }
        WordCard wordCard2 = (WordCard) objMo101482i;
        if (wordCard2 != null && (id = wordCard2.getId()) != null) {
            sDWordsDao.mo101458a((int) id.longValue());
        }
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: g */
    public Object mo101480g(String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new SDWordsDao$getWords$2(this, str2, null), continuation);
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: h */
    public void mo101481h(WordSelector wordSelector) {
        Intrinsics.m151744j(wordSelector, "wordSelector");
        Cursor cursorM101518q = m101518q(this, this.wordsMapUri, null, 2, null);
        if (cursorM101518q != null) {
            if (cursorM101518q.moveToFirst()) {
                do {
                    int columnIndex = cursorM101518q.getColumnIndex(C12918ad.f95477p);
                    String string = columnIndex == -1 ? "en" : cursorM101518q.getString(columnIndex);
                    int columnIndex2 = cursorM101518q.getColumnIndex("part_of_speech");
                    String string2 = columnIndex2 == -1 ? "0" : cursorM101518q.getString(columnIndex2);
                    String string3 = cursorM101518q.getString(0);
                    Intrinsics.m151743i(string3, "getString(...)");
                    String string4 = cursorM101518q.getString(1);
                    Intrinsics.m151743i(string4, "getString(...)");
                    Intrinsics.m151741g(string);
                    Intrinsics.m151741g(string2);
                    wordSelector.mo101475e(string3, string4, string, string2);
                } while (cursorM101518q.moveToNext());
            }
            cursorM101518q.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: i */
    public Object mo101482i(String str, int i3, String str2, Continuation continuation) {
        SDWordsDao$findWord$1 sDWordsDao$findWord$1;
        if (continuation instanceof SDWordsDao$findWord$1) {
            sDWordsDao$findWord$1 = (SDWordsDao$findWord$1) continuation;
            int i4 = sDWordsDao$findWord$1.f107911o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sDWordsDao$findWord$1.f107911o = i4 - Integer.MIN_VALUE;
            } else {
                sDWordsDao$findWord$1 = new SDWordsDao$findWord$1(this, continuation);
            }
        } else {
            sDWordsDao$findWord$1 = new SDWordsDao$findWord$1(this, continuation);
        }
        Object objMo101480g = sDWordsDao$findWord$1.f107909m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = sDWordsDao$findWord$1.f107911o;
        if (i5 == 0) {
            ResultKt.m150695b(objMo101480g);
            sDWordsDao$findWord$1.f107908l = i3;
            sDWordsDao$findWord$1.f107911o = 1;
            objMo101480g = mo101480g(str, str2, sDWordsDao$findWord$1);
            if (objMo101480g == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = sDWordsDao$findWord$1.f107908l;
            ResultKt.m150695b(objMo101480g);
        }
        for (WordCard wordCard : (List) objMo101480g) {
            if (wordCard.getPartOfSpeechIndex() == i3) {
                return wordCard;
            }
        }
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
        String str = new String[]{"word ASC", "_id DESC", "_id ASC"}[sortAndFilters.getOrder()];
        String str2 = this.wordsUri;
        String filter = sortAndFilters.getFilter();
        if (filter == null) {
            filter = "";
        }
        return m101520p(str2, new String[]{"%" + filter + "%", str, CollectionsKt.m151091E0(sortAndFilters.getDisabledPartsOfSpeech(), StringUtils.COMMA, null, null, 0, null, null, 62, null), CollectionsKt.m151091E0(sortAndFilters.getDisabledLanguages(), "','", "'", "'", 0, null, null, 56, null)});
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: l */
    public Object mo101485l(Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorM101518q = m101518q(this, "content://kurs.englishteacher/types", null, 2, null);
        if (cursorM101518q != null) {
            try {
                if (cursorM101518q.moveToFirst()) {
                    int columnIndex = cursorM101518q.getColumnIndex("part_of_speech");
                    do {
                        arrayList.add(Boxing.m151437e(cursorM101518q.getInt(columnIndex)));
                    } while (cursorM101518q.moveToNext());
                }
                Unit unit = Unit.f175455a;
                CloseableKt.m151481a(cursorM101518q, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(cursorM101518q, th);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: m */
    public Object mo101486m(Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorM101518q = m101518q(this, "content://kurs.englishteacher/languages", null, 2, null);
        if (cursorM101518q != null) {
            try {
                if (cursorM101518q.moveToFirst()) {
                    int columnIndex = cursorM101518q.getColumnIndex(C12918ad.f95477p);
                    do {
                        arrayList.add(cursorM101518q.getString(columnIndex));
                    } while (cursorM101518q.moveToNext());
                }
                Unit unit = Unit.f175455a;
                CloseableKt.m151481a(cursorM101518q, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(cursorM101518q, th);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: n */
    public Object mo101487n(Continuation continuation) {
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: o */
    public String mo101488o() {
        return "en";
    }

    /* JADX INFO: renamed from: p */
    public final Cursor m101520p(String uri, String[] args) {
        Intrinsics.m151744j(uri, "uri");
        try {
            return this.contentResolver.query(Uri.parse(uri), null, null, args, null);
        } catch (NullPointerException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public final int m101521s(EnWord data) {
        Intrinsics.m151744j(data, "data");
        Cursor cursorM101520p = m101520p("content://kurs.englishteacher/word/id", new String[]{String.valueOf(data.getId())});
        if (cursorM101520p == null) {
            return 1;
        }
        if (cursorM101520p.moveToFirst()) {
            data.refresh(cursorM101520p);
        }
        cursorM101520p.close();
        return 1;
    }

    /* JADX INFO: renamed from: t */
    public final void m101522t(EnWord word) {
        Cursor cursorQuery;
        Intrinsics.m151744j(word, "word");
        ArrayList arrayList = new ArrayList();
        for (PairWord pairWord : word.getWordPairs()) {
            try {
                cursorQuery = this.contentResolver.query(Uri.parse(this.translationByIdUri), null, null, new String[]{String.valueOf(pairWord.getRussian().getId())}, null);
            } catch (NullPointerException e3) {
                LoggerKt.m108356c(e3, null, 2, null);
                cursorQuery = null;
            }
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    pairWord.getRussian().refresh(cursorQuery);
                    arrayList.add(pairWord.getRussian());
                }
                cursorQuery.close();
            }
        }
        word.refreshTranslationsList(this.sdRelDao, this);
    }
}
