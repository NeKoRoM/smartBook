package com.kursx.smartbook.p211db.model;

import android.content.ContentValues;
import android.database.Cursor;
import com.json.C12918ad;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.SBResources;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 ,2\u00020\u0001:\u0001,B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B'\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\u0002\u0010\nJ\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016R\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u0014R\u0012\u0010*\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0014¨\u0006-"}, m150671d2 = {"Lcom/kursx/smartbook/db/model/Word;", "Ljava/io/Serializable;", "<init>", "()V", "word", "", "partOfSpeech", "", "tags", "", "(Ljava/lang/String;ILjava/util/List;)V", "id", "getId", "()I", "setId", "(I)V", "partOfSpeechIndex", "getPartOfSpeechIndex", "setPartOfSpeechIndex", "getWord", "()Ljava/lang/String;", "setWord", "(Ljava/lang/String;)V", "wordPairs", "", "Lcom/kursx/smartbook/db/model/PairWord;", "getWordPairs", "()Ljava/util/Collection;", "setWordPairs", "(Ljava/util/Collection;)V", "added", "getAdded", "setAdded", "getTags", "setTags", "getValues", "Landroid/content/ContentValues;", ToolBar.REFRESH, "", "cursor", "Landroid/database/Cursor;", "getPartOfSpeech", C13832nb.f102275Q, "getTable", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class Word implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DATE_YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";

    @NotNull
    public static final String TAGS_SPLITTER = ";";

    @NotNull
    private static String[] parts;

    @NotNull
    private String added;
    private int id;
    private int partOfSpeechIndex;

    @Nullable
    private String tags;

    @NotNull
    private String word;

    @NotNull
    private Collection<PairWord> wordPairs;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/db/model/Word$Companion;", "", "<init>", "()V", "DATE_YYYY_MM_DD_HH_MM_SS", "", "TAGS_SPLITTER", "parts", "", "getParts", "()[Ljava/lang/String;", "setParts", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String[] getParts() {
            return Word.parts;
        }

        public final void setParts(@NotNull String[] strArr) {
            Intrinsics.m151744j(strArr, "<set-?>");
            Word.parts = strArr;
        }
    }

    static {
        String[] stringArray = SBResources.f117956a.m108445f().getStringArray(R.array.f117415d);
        Intrinsics.m151743i(stringArray, "getStringArray(...)");
        parts = stringArray;
    }

    public Word() {
        this.word = "";
        this.wordPairs = new ArrayList();
        this.added = "";
    }

    public Word(@NotNull String word, int i3, @NotNull List<String> tags) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(tags, "tags");
        this.word = "";
        this.wordPairs = new ArrayList();
        this.added = "";
        this.word = word;
        this.partOfSpeechIndex = i3;
        this.added = new SimpleDateFormat(DATE_YYYY_MM_DD_HH_MM_SS, Locale.getDefault()).format(new Date());
        this.tags = CollectionsKt.m151091E0(tags, TAGS_SPLITTER, null, null, 0, null, new Function1() { // from class: k0.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Word._init_$lambda$0((String) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence _init_$lambda$0(String it) {
        Intrinsics.m151744j(it, "it");
        return StringsKt.m157963J(it, TAGS_SPLITTER, ".", false, 4, null);
    }

    @NotNull
    public final String getAdded() {
        return this.added;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getPartOfSpeech() {
        return parts[this.partOfSpeechIndex];
    }

    public final int getPartOfSpeechIndex() {
        return this.partOfSpeechIndex;
    }

    @NotNull
    public abstract String getTable();

    @Nullable
    public final String getTags() {
        return this.tags;
    }

    @NotNull
    public ContentValues getValues() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(this.id));
        contentValues.put("word", this.word);
        contentValues.put("part_of_speech", Integer.valueOf(this.partOfSpeechIndex));
        String str = this.tags;
        if (str != null) {
            contentValues.put("tags", str);
        }
        contentValues.put(C12918ad.f95477p, "en");
        return contentValues;
    }

    @NotNull
    public final String getWord() {
        return this.word;
    }

    @NotNull
    public final Collection<PairWord> getWordPairs() {
        return this.wordPairs;
    }

    public void refresh(@NotNull Cursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        this.id = cursor.getInt(cursor.getColumnIndex(BaseEntity.f107935ID));
        this.partOfSpeechIndex = cursor.getInt(cursor.getColumnIndex("part_of_speech"));
        this.word = cursor.getString(cursor.getColumnIndex("word"));
        if (cursor.getColumnIndex("tags") != -1) {
            this.tags = cursor.getString(cursor.getColumnIndex("tags"));
        }
    }

    public final void setAdded(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.added = str;
    }

    public final void setId(int i3) {
        this.id = i3;
    }

    public final void setPartOfSpeechIndex(int i3) {
        this.partOfSpeechIndex = i3;
    }

    public final void setTags(@Nullable String str) {
        this.tags = str;
    }

    public final void setWord(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.word = str;
    }

    public final void setWordPairs(@NotNull Collection<PairWord> collection) {
        Intrinsics.m151744j(collection, "<set-?>");
        this.wordPairs = collection;
    }
}
