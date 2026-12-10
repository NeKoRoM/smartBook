package com.kursx.smartbook.p211db.model;

import android.content.ContentValues;
import android.database.Cursor;
import com.json.C12918ad;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.dao.RelDao;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.dto.WordCard;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B7\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0006\u0010\u001d\u001a\u00020\u001eJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\tJ\u0016\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\tJ\b\u0010&\u001a\u00020'H\u0016R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/db/model/EnWord;", "Lcom/kursx/smartbook/db/model/Word;", "<init>", "()V", "word", "", "partOfSpeech", "", "tags", "", "transcription", C12918ad.f95477p, "(Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getTranscription", "()Ljava/lang/String;", "setTranscription", "(Ljava/lang/String;)V", "getLang", "setLang", C13832nb.f102275Q, "getTable", ToolBar.REFRESH, "", "cursor", "Landroid/database/Cursor;", "translations", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/model/RuWord;", "Lkotlin/collections/ArrayList;", "toWordCard", "Lcom/kursx/smartbook/shared/dto/WordCard;", "getAnswersStringList", "refreshTranslationsList", "relDao", "Lcom/kursx/smartbook/db/dao/RelDao;", "wordsDao", "Lcom/kursx/smartbook/db/dao/WordsDao;", "getTranslations", "getValues", "Landroid/content/ContentValues;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EnWord extends Word {

    @NotNull
    private String lang;

    @NotNull
    private String transcription;

    @NotNull
    private ArrayList<RuWord> translations;

    public EnWord() {
        this.transcription = "";
        this.lang = "";
        this.translations = new ArrayList<>();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnWord(@NotNull String word, int i3, @NotNull List<String> tags, @NotNull String transcription, @NotNull String lang) {
        super(word, i3, tags);
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(tags, "tags");
        Intrinsics.m151744j(transcription, "transcription");
        Intrinsics.m151744j(lang, "lang");
        this.transcription = "";
        this.lang = "";
        this.translations = new ArrayList<>();
        this.transcription = transcription;
        this.lang = lang;
    }

    @NotNull
    public final List<String> getAnswersStringList() {
        ArrayList<RuWord> arrayList = this.translations;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((RuWord) it.next()).getWord());
        }
        return arrayList2;
    }

    @NotNull
    public final String getLang() {
        return this.lang;
    }

    @Override // com.kursx.smartbook.p211db.model.Word
    @NotNull
    public String getTable() {
        return "enword";
    }

    @NotNull
    public final String getTranscription() {
        return this.transcription;
    }

    @NotNull
    public final List<RuWord> getTranslations() {
        return this.translations;
    }

    @Override // com.kursx.smartbook.p211db.model.Word
    @NotNull
    public ContentValues getValues() {
        ContentValues values = super.getValues();
        values.put("transcription", this.transcription);
        values.put(C12918ad.f95477p, this.lang);
        return values;
    }

    @Override // com.kursx.smartbook.p211db.model.Word
    public void refresh(@NotNull Cursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        super.refresh(cursor);
        this.transcription = cursor.getString(cursor.getColumnIndex("en_transcription"));
        this.lang = cursor.getString(cursor.getColumnIndex(C12918ad.f95477p));
    }

    public final void refreshTranslationsList(@NotNull RelDao relDao, @NotNull WordsDao wordsDao) {
        Intrinsics.m151744j(relDao, "relDao");
        Intrinsics.m151744j(wordsDao, "wordsDao");
        this.translations.clear();
        Iterator<PairWord> it = getWordPairs().iterator();
        while (it.hasNext()) {
            try {
                this.translations.add(it.next().getRussian());
            } catch (UninitializedPropertyAccessException e3) {
                relDao.mo101465a(wordsDao);
                LoggerKt.m108356c(e3, null, 2, null);
            }
        }
    }

    public final void setLang(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.lang = str;
    }

    public final void setTranscription(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.transcription = str;
    }

    @NotNull
    public final WordCard toWordCard() {
        String context;
        String word = getWord();
        String str = this.lang;
        int partOfSpeechIndex = getPartOfSpeechIndex();
        String str2 = this.transcription;
        List<RuWord> translations = getTranslations();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(translations, 10));
        int i3 = 0;
        for (Object obj : translations) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            PairWord[] pairWordArr = (PairWord[]) getWordPairs().toArray(new PairWord[0]);
            String word2 = ((RuWord) obj).getWord();
            PairWord pairWord = (PairWord) ArraysKt.m151012y0(pairWordArr, i3);
            if (pairWord == null || (context = pairWord.getContext()) == null) {
                context = "";
            }
            arrayList.add(new WordCard.Translation(word2, context));
            i3 = i4;
        }
        WordCard wordCard = new WordCard(word, str, partOfSpeechIndex, str2, arrayList);
        wordCard.m108689k(Long.valueOf(getId()));
        String tags = getTags();
        List listO0 = tags != null ? StringsKt.m157995O0(tags, new String[]{Word.TAGS_SPLITTER}, false, 0, 6, null) : null;
        if (listO0 == null) {
            listO0 = CollectionsKt.m151042n();
        }
        wordCard.m108690m(listO0);
        return wordCard;
    }
}
