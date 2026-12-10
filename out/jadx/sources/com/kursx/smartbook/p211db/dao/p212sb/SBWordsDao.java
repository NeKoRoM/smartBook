package com.kursx.smartbook.p211db.dao.p212sb;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.json.C12918ad;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.dao.InternalWordsDao;
import com.kursx.smartbook.p211db.dao.SBRelDao;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.PairWord;
import com.kursx.smartbook.p211db.model.RuWord;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\b0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018JM\u0010#\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u0004\u0018\u00010\u000b2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010*J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0096@¢\u0006\u0004\b+\u0010,J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001b0\bH\u0096@¢\u0006\u0004\b-\u0010,J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0096@¢\u0006\u0004\b.\u0010,J\u0010\u0010/\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b/\u0010,J\u0019\u00101\u001a\u0004\u0018\u00010\u000b2\u0006\u00100\u001a\u00020\u001bH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u001bH\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0012H\u0016¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b7\u00108J+\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<2\u0006\u0010:\u001a\u0002092\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0016¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b@\u00108J\u0015\u0010B\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\u000b¢\u0006\u0004\bB\u00108J\u0017\u0010C\u001a\u00020=2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\bC\u0010DJ\u0018\u0010E\u001a\u00020\u00122\u0006\u0010\f\u001a\u000209H\u0096@¢\u0006\u0004\bE\u0010FJ*\u0010G\u001a\u0004\u0018\u0001092\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u0006H\u0096@¢\u0006\u0004\bG\u0010HJ\u0013\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u001b¢\u0006\u0004\bK\u0010LJ\u0015\u0010N\u001a\u00020\u00122\u0006\u0010M\u001a\u00020\u000b¢\u0006\u0004\bN\u00108J\u0015\u0010O\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010S\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ&\u0010U\u001a\b\u0012\u0004\u0012\u0002090\b2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u0006H\u0096@¢\u0006\u0004\bU\u0010VR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010^\u001a\u00020Z8\u0006¢\u0006\f\n\u0004\bC\u0010[\u001a\u0004\b\\\u0010]R\"\u0010e\u001a\u00020_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010d¨\u0006f"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "Lcom/kursx/smartbook/db/dao/InternalWordsDao;", "Landroid/database/sqlite/SQLiteDatabase;", "database", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "query", "", "C", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/kursx/smartbook/db/model/EnWord;", "data", "Landroid/content/ContentValues;", CampaignEx.JSON_KEY_AD_Q, "(Lcom/kursx/smartbook/db/model/EnWord;)Landroid/content/ContentValues;", "Lcom/kursx/smartbook/db/dao/WordSelector;", "wordSelector", "", "h", "(Lcom/kursx/smartbook/db/dao/WordSelector;)V", "", "selectionArgs", "E", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;", "Landroid/database/Cursor;", "cursor", "", "idIndex", "posIndex", "wordIndex", "addedIndex", "tagsIndex", "langIndex", "transcriptionIndex", "z", "(Landroid/database/Cursor;IIIIIII)Lcom/kursx/smartbook/db/model/EnWord;", "language", "text", "A", "(Ljava/lang/String;Ljava/lang/String;I)Lcom/kursx/smartbook/db/model/EnWord;", "o", "()Ljava/lang/String;", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", C13832nb.f102296q, "j", "id", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Lcom/kursx/smartbook/db/model/EnWord;", "a", "(I)V", "t", "()V", "s", "(Lcom/kursx/smartbook/db/model/EnWord;)V", "Lcom/kursx/smartbook/shared/dto/WordCard;", "wordCard", "tags", "Lkotlin/Result;", "", "c", "(Lcom/kursx/smartbook/shared/dto/WordCard;Ljava/util/List;)Ljava/lang/Object;", "r", "enWord", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/shared/dto/WordCard;)Z", "e", "(Lcom/kursx/smartbook/shared/dto/WordCard;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "()Ljava/util/List;", "H", "()I", "word", "D", "x", "(Landroid/database/sqlite/SQLiteDatabase;)Landroid/database/Cursor;", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "sortAndFilters", CampaignEx.JSON_KEY_AD_K, "(Landroid/database/sqlite/SQLiteDatabase;Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;)Landroid/database/Cursor;", "g", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/database/sqlite/SQLiteDatabase;", "u", "()Landroid/database/sqlite/SQLiteDatabase;", "Lcom/kursx/smartbook/db/dao/sb/SBRuDao;", "Lcom/kursx/smartbook/db/dao/sb/SBRuDao;", "w", "()Lcom/kursx/smartbook/db/dao/sb/SBRuDao;", "ruDao", "Lcom/kursx/smartbook/db/dao/SBRelDao;", "Lcom/kursx/smartbook/db/dao/SBRelDao;", "v", "()Lcom/kursx/smartbook/db/dao/SBRelDao;", "setRelDao", "(Lcom/kursx/smartbook/db/dao/SBRelDao;)V", "relDao", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SBWordsDao implements InternalWordsDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SQLiteDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SBRuDao ruDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private SBRelDao relDao;

    public SBWordsDao(SQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        this.database = database;
        this.ruDao = new SBRuDao(database);
        this.relDao = new SBRelDao(database);
    }

    /* JADX INFO: renamed from: C */
    private final List m101496C(String query) {
        Cursor cursorRawQuery = this.database.rawQuery(query, null);
        try {
            ArrayList arrayList = new ArrayList();
            if (cursorRawQuery.moveToFirst()) {
                do {
                    IntRange intRangeU = RangesKt.m151920u(0, cursorRawQuery.getColumnCount());
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(intRangeU, 10));
                    Iterator<Integer> it = intRangeU.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(cursorRawQuery.getString(((IntIterator) it).mo2657a()));
                    }
                    arrayList.add(arrayList2);
                } while (cursorRawQuery.moveToNext());
            }
            CloseableKt.m151481a(cursorRawQuery, null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ List m101497F(SBWordsDao sBWordsDao, String str, String[] strArr, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            strArr = null;
        }
        return sBWordsDao.m101506E(str, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final EnWord m101498G(SBWordsDao sBWordsDao, Cursor cursor, int i3, int i4, int i5, int i6, int i7, int i8, int i9, Cursor map) {
        Intrinsics.m151744j(map, "$this$map");
        Intrinsics.m151741g(cursor);
        return sBWordsDao.m101516z(cursor, i3, i4, i5, i6, i7, i8, i9);
    }

    /* JADX INFO: renamed from: q */
    private final ContentValues m101501q(EnWord data) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("word", data.getWord());
        contentValues.put("part_of_speech", Integer.valueOf(data.getPartOfSpeechIndex()));
        contentValues.put("tags", data.getTags());
        contentValues.put("en_transcription", data.getTranscription());
        contentValues.put(C12918ad.f95477p, data.getLang());
        contentValues.put("added", data.getAdded());
        return contentValues;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final CharSequence m101502y(String it) {
        Intrinsics.m151744j(it, "it");
        return "enword.tags != '" + it + "' AND enword.tags NOT LIKE '" + it + ";%' AND enword.tags NOT LIKE '%;" + it + ";%' AND enword.tags NOT LIKE '%;" + it + "'";
    }

    /* JADX INFO: renamed from: A */
    public final EnWord m101503A(String language, String text, int posIndex) {
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(text, "text");
        try {
            String lowerCase = text.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            EnWord enWord = (EnWord) CollectionsKt.m151152w0(m101506E("SELECT * FROM enword WHERE lang = ? AND word = ? AND part_of_speech = ? LIMIT 1;", new String[]{language, lowerCase, String.valueOf(posIndex)}));
            if (enWord == null) {
                return null;
            }
            Iterator<PairWord> it = enWord.getWordPairs().iterator();
            while (it.hasNext()) {
                this.ruDao.m101495e(it.next().getRussian());
            }
            return enWord;
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: B */
    public final List m101504B() {
        try {
            List listM101497F = m101497F(this, "SELECT * FROM enword;", null, 2, null);
            Iterator it = listM101497F.iterator();
            while (it.hasNext()) {
                m101505D((EnWord) it.next());
            }
            return listM101497F;
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m101505D(EnWord word) {
        Intrinsics.m151744j(word, "word");
        Iterator<PairWord> it = word.getWordPairs().iterator();
        while (it.hasNext()) {
            this.ruDao.m101495e(it.next().getRussian());
        }
        word.refreshTranslationsList(this.relDao, this);
    }

    /* JADX INFO: renamed from: E */
    public final List m101506E(String query, String[] selectionArgs) {
        Intrinsics.m151744j(query, "query");
        final Cursor cursorRawQuery = this.database.rawQuery(query, selectionArgs);
        try {
            final int columnIndex = cursorRawQuery.getColumnIndex(BaseEntity.f107935ID);
            final int columnIndex2 = cursorRawQuery.getColumnIndex("part_of_speech");
            final int columnIndex3 = cursorRawQuery.getColumnIndex("word");
            final int columnIndex4 = cursorRawQuery.getColumnIndex("added");
            final int columnIndex5 = cursorRawQuery.getColumnIndex("tags");
            final int columnIndex6 = cursorRawQuery.getColumnIndex(C12918ad.f95477p);
            final int columnIndex7 = cursorRawQuery.getColumnIndex("en_transcription");
            Intrinsics.m151741g(cursorRawQuery);
            List listM108737i = ExtensionsKt.m108737i(cursorRawQuery, new Function1() { // from class: com.kursx.smartbook.db.dao.sb.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SBWordsDao.m101498G(this.f107884b, cursorRawQuery, columnIndex, columnIndex2, columnIndex3, columnIndex4, columnIndex5, columnIndex6, columnIndex7, (Cursor) obj);
                }
            });
            CloseableKt.m151481a(cursorRawQuery, null);
            return listM108737i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final int m101507H() {
        String str;
        try {
            List list = (List) CollectionsKt.m151152w0(m101496C("SELECT COUNT(*) FROM enword"));
            if (list == null || (str = (String) CollectionsKt.m151152w0(list)) == null) {
                return 0;
            }
            return Integer.parseInt(str);
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return 0;
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m101508I(EnWord enWord) {
        Intrinsics.m151744j(enWord, "enWord");
        this.database.update("enword", m101501q(enWord), "_id = ?", new String[]{String.valueOf(enWord.getId())});
    }

    @Override // com.kursx.smartbook.p211db.dao.InternalWordsDao
    /* JADX INFO: renamed from: a */
    public void mo101458a(int id) {
        this.database.execSQL("DELETE FROM enword WHERE _id = " + id + Word.TAGS_SPLITTER);
        m101511t();
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: b */
    public boolean mo101477b(WordCard wordCard) {
        EnWord enWordM101503A;
        Intrinsics.m151744j(wordCard, "wordCard");
        Long id = wordCard.getId();
        if ((id == null || (enWordM101503A = mo101459d((int) id.longValue())) == null) && (enWordM101503A = m101503A(wordCard.getLang(), wordCard.getText(), wordCard.getPartOfSpeechIndex())) == null) {
            return false;
        }
        String text = wordCard.getText();
        int partOfSpeechIndex = wordCard.getPartOfSpeechIndex();
        String tags = enWordM101503A.getTags();
        List listO0 = tags != null ? StringsKt.m157995O0(tags, new String[]{Word.TAGS_SPLITTER}, false, 0, 6, null) : null;
        if (listO0 == null) {
            listO0 = CollectionsKt.m151042n();
        }
        EnWord enWord = new EnWord(text, partOfSpeechIndex, listO0, wordCard.getTranscription(), wordCard.getLang());
        enWord.setId(enWordM101503A.getId());
        m101508I(enWord);
        for (PairWord pairWord : enWordM101503A.getWordPairs()) {
            this.ruDao.m101493c(pairWord.getRussian());
            this.relDao.m101470d(pairWord);
        }
        for (WordCard.Translation translation : wordCard.getTranslations()) {
            String text2 = translation.getText();
            int partOfSpeechIndex2 = wordCard.getPartOfSpeechIndex();
            String tags2 = enWordM101503A.getTags();
            List listO1 = tags2 != null ? StringsKt.m157995O0(tags2, new String[]{Word.TAGS_SPLITTER}, false, 0, 6, null) : null;
            if (listO1 == null) {
                listO1 = CollectionsKt.m151042n();
            }
            RuWord ruWord = new RuWord(text2, partOfSpeechIndex2, listO1);
            this.ruDao.m101492b(ruWord);
            this.relDao.m101469c(new PairWord(enWord, ruWord, translation.getContext()));
        }
        return true;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: c */
    public Object mo101478c(WordCard wordCard, List tags) {
        Intrinsics.m151744j(wordCard, "wordCard");
        Intrinsics.m151744j(tags, "tags");
        try {
            Result.Companion companion = Result.INSTANCE;
            EnWord enWordM101503A = m101503A(wordCard.getLang(), wordCard.getText(), wordCard.getPartOfSpeechIndex());
            if (enWordM101503A == null) {
                String lowerCase = wordCard.getText().toLowerCase(Locale.ROOT);
                Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                enWordM101503A = new EnWord(lowerCase, wordCard.getPartOfSpeechIndex(), tags, wordCard.getTranscription(), wordCard.getLang());
                m101509r(enWordM101503A);
            }
            for (WordCard.Translation translation : wordCard.getTranslations()) {
                RuWord ruWord = new RuWord(translation.getText(), wordCard.getPartOfSpeechIndex(), tags);
                this.ruDao.m101492b(ruWord);
                this.relDao.m101469c(new PairWord(enWordM101503A, ruWord, translation.getContext()));
            }
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m150685b(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(th));
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.InternalWordsDao
    /* JADX INFO: renamed from: d */
    public EnWord mo101459d(int id) {
        try {
            EnWord enWord = (EnWord) CollectionsKt.m151152w0(m101497F(this, "SELECT * FROM enword WHERE _id = " + id + Word.TAGS_SPLITTER, null, 2, null));
            if (enWord != null) {
                m101505D(enWord);
            }
            return enWord;
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return null;
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: e */
    public Object mo101479e(WordCard wordCard, Continuation continuation) {
        EnWord enWordM101503A = m101503A(wordCard.getLang(), wordCard.getText(), wordCard.getPartOfSpeechIndex());
        if (enWordM101503A != null) {
            m101510s(enWordM101503A);
        }
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: g */
    public Object mo101480g(String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new SBWordsDao$getWords$2(this, str, str2, null), continuation);
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: h */
    public void mo101481h(WordSelector wordSelector) {
        Intrinsics.m151744j(wordSelector, "wordSelector");
        try {
            for (List list : m101496C("SELECT \n    enword.word AS word,\n    group_concat(ruword.word, ', ') AS translation,\n    enword.lang AS lang,\n    enword.part_of_speech AS part_of_speech\nFROM enword JOIN pairword \n    ON enword._id = pairword.english \n        JOIN ruword \n            ON pairword.russian = ruword._id\nGROUP by enword.word, enword.lang;")) {
                wordSelector.mo101475e((String) list.get(0), (String) list.get(1), (String) list.get(2), (String) list.get(3));
            }
        } catch (SQLException e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: i */
    public Object mo101482i(String str, int i3, String str2, Continuation continuation) {
        EnWord enWordM101503A = m101503A(str, str2, i3);
        if (enWordM101503A != null) {
            return enWordM101503A.toWordCard();
        }
        return null;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: j */
    public Object mo101483j(Continuation continuation) {
        String str;
        String str2 = null;
        try {
            List list = (List) CollectionsKt.m151152w0(m101496C("SELECT MIN(added) FROM enword WHERE added IS NOT NULL"));
            if (list != null && (str = (String) CollectionsKt.m151152w0(list)) != null) {
                str2 = (String) StringsKt.m157995O0(str, new String[]{" "}, false, 0, 6, null).get(0);
            }
        } catch (NullPointerException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
        return str2 == null ? DateTime.f117260a.m108212m() : str2;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: k */
    public Cursor mo101484k(SQLiteDatabase database, DictionaryOrderAndFiltersDto sortAndFilters) {
        Collection collectionN;
        Collection collectionN2;
        String str;
        String str2;
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(sortAndFilters, "sortAndFilters");
        String str3 = new String[]{"enword.word ASC", "enword.added DESC", "enword.added ASC"}[sortAndFilters.getOrder()];
        String strE0 = CollectionsKt.m151091E0(sortAndFilters.getDisabledLanguages(), "','", "'", "'", 0, null, null, 56, null);
        HashSet disabledBooks = sortAndFilters.getDisabledBooks();
        if (disabledBooks != null) {
            collectionN = new ArrayList(CollectionsKt.m151055y(disabledBooks, 10));
            Iterator it = disabledBooks.iterator();
            while (it.hasNext()) {
                collectionN.add(StringExtensionsKt.m108762a((String) it.next()));
            }
        } else {
            collectionN = CollectionsKt.m151042n();
        }
        Collection collection = collectionN;
        HashSet disabledChapters = sortAndFilters.getDisabledChapters();
        if (disabledChapters != null) {
            collectionN2 = new ArrayList(CollectionsKt.m151055y(disabledChapters, 10));
            Iterator it2 = disabledChapters.iterator();
            while (it2.hasNext()) {
                collectionN2.add(StringExtensionsKt.m108762a((String) it2.next()));
            }
        } else {
            collectionN2 = CollectionsKt.m151042n();
        }
        String strE1 = CollectionsKt.m151091E0(CollectionsKt.m151106T0(collection, collectionN2), " AND ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.db.dao.sb.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SBWordsDao.m101502y((String) obj);
            }
        }, 30, null);
        String str4 = null;
        if (strE1.length() == 0) {
            strE1 = null;
        }
        if (strE1 != null) {
            str = "AND (enword.tags IS NULL  OR (" + strE1 + ")) ";
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        String strE2 = CollectionsKt.m151091E0(sortAndFilters.getDisabledPartsOfSpeech(), StringUtils.COMMA, null, null, 0, null, null, 62, null);
        if (strE2.length() == 0) {
            strE2 = null;
        }
        if (strE2 != null) {
            str2 = "AND enword.part_of_speech NOT IN (" + strE2 + ") ";
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        String dateFrom = sortAndFilters.getDateFrom();
        if (dateFrom != null) {
            str4 = dateFrom + " 00:00:00";
        }
        if (str4 == null) {
            str4 = "";
        }
        String str5 = "SELECT enword._id AS _id, enword.word AS word, enword.part_of_speech AS part_of_speech, group_concat(ruword.word) AS translation, enword.added AS added,enword.lang AS lang FROM enword JOIN pairword ON enword._id = pairword.english JOIN ruword ON pairword.russian = ruword._id WHERE (enword.word LIKE ? OR ruword.word LIKE ?) " + str2 + " AND enword.lang NOT IN (" + strE0 + ") " + str + " AND (enword.added IS NULL OR enword.added >= '" + str4 + "') GROUP BY pairword.english ORDER BY " + str3;
        String filter = sortAndFilters.getFilter();
        String str6 = "%" + (filter != null ? filter : "") + "%";
        Cursor cursorRawQuery = database.rawQuery(str5, new String[]{str6, str6});
        Intrinsics.m151743i(cursorRawQuery, "rawQuery(...)");
        return cursorRawQuery;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: l */
    public Object mo101485l(Continuation continuation) {
        List listM101496C = m101496C("SELECT DISTINCT part_of_speech FROM enword");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM101496C, 10));
        Iterator it = listM101496C.iterator();
        while (it.hasNext()) {
            arrayList.add(Boxing.m151437e(Integer.parseInt((String) ((List) it.next()).get(0))));
        }
        return arrayList;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: m */
    public Object mo101486m(Continuation continuation) {
        List listM101496C = m101496C("SELECT DISTINCT lang FROM enword");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM101496C, 10));
        Iterator it = listM101496C.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((List) it.next()).get(0));
        }
        return arrayList;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: n */
    public Object mo101487n(Continuation continuation) {
        List listM101496C = m101496C("SELECT DISTINCT tags FROM enword WHERE tags IS NOT NULL");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM101496C, 10));
        Iterator it = listM101496C.iterator();
        while (it.hasNext()) {
            arrayList.add(((String) ((List) it.next()).get(0)).toString());
        }
        return arrayList;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordsDao
    /* JADX INFO: renamed from: o */
    public String getLastLanguage() {
        String str;
        List list = (List) CollectionsKt.m151152w0(m101496C("SELECT lang, count(lang) as count from enword GROUP by lang order by count desc limit 1;"));
        return (list == null || (str = (String) CollectionsKt.m151152w0(list)) == null) ? "en" : str;
    }

    /* JADX INFO: renamed from: r */
    public final void m101509r(EnWord data) {
        Intrinsics.m151744j(data, "data");
        try {
            data.setId((int) this.database.insert("enword", null, m101501q(data)));
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m101510s(EnWord data) {
        Intrinsics.m151744j(data, "data");
        this.database.execSQL("DELETE FROM enword WHERE _id = " + data.getId() + Word.TAGS_SPLITTER);
        this.relDao.mo101465a(this);
    }

    /* JADX INFO: renamed from: t */
    public void m101511t() {
        this.relDao.mo101465a(this);
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final SQLiteDatabase getDatabase() {
        return this.database;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final SBRelDao getRelDao() {
        return this.relDao;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final SBRuDao getRuDao() {
        return this.ruDao;
    }

    /* JADX INFO: renamed from: x */
    public final Cursor m101515x(SQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        Cursor cursorRawQuery = database.rawQuery("SELECT enword._id AS _id, enword.word AS word, enword.part_of_speech AS part_of_speech, group_concat(ruword.word) AS translation, enword.added AS added,enword.lang AS lang FROM enword JOIN pairword ON enword._id = pairword.english JOIN ruword ON pairword.russian = ruword._id GROUP BY pairword.english ORDER BY word", null);
        Intrinsics.m151743i(cursorRawQuery, "rawQuery(...)");
        return cursorRawQuery;
    }

    /* JADX INFO: renamed from: z */
    public final EnWord m101516z(Cursor cursor, int idIndex, int posIndex, int wordIndex, int addedIndex, int tagsIndex, int langIndex, int transcriptionIndex) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(wordIndex);
        Intrinsics.m151743i(string, "getString(...)");
        int i3 = cursor.getInt(posIndex);
        String string2 = cursor.getString(tagsIndex);
        List listO0 = string2 != null ? StringsKt.m157995O0(string2, new String[]{Word.TAGS_SPLITTER}, false, 0, 6, null) : null;
        if (listO0 == null) {
            listO0 = CollectionsKt.m151042n();
        }
        String string3 = cursor.getString(transcriptionIndex);
        Intrinsics.m151743i(string3, "getString(...)");
        String string4 = cursor.getString(langIndex);
        Intrinsics.m151743i(string4, "getString(...)");
        EnWord enWord = new EnWord(string, i3, listO0, string3, string4);
        enWord.setId(cursor.getInt(idIndex));
        String string5 = cursor.getString(addedIndex);
        if (string5 == null) {
            string5 = DateTime.f117260a.m108212m();
        }
        enWord.setAdded(string5);
        enWord.setWordPairs(this.relDao.m101471e(enWord));
        return enWord;
    }
}
