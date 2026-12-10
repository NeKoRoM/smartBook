package com.kursx.smartbook.p211db.model;

import android.database.Cursor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\fR\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/db/model/PairWord;", "Lcom/kursx/smartbook/db/model/BaseEntity;", "cursor", "Landroid/database/Cursor;", "<init>", "(Landroid/database/Cursor;)V", "enWord", "Lcom/kursx/smartbook/db/model/EnWord;", "ruWord", "Lcom/kursx/smartbook/db/model/RuWord;", "context", "", "(Lcom/kursx/smartbook/db/model/EnWord;Lcom/kursx/smartbook/db/model/RuWord;Ljava/lang/String;)V", "russian", "getRussian", "()Lcom/kursx/smartbook/db/model/RuWord;", "setRussian", "(Lcom/kursx/smartbook/db/model/RuWord;)V", "english", "getEnglish", "()Lcom/kursx/smartbook/db/model/EnWord;", "setEnglish", "(Lcom/kursx/smartbook/db/model/EnWord;)V", "getContext", "()Ljava/lang/String;", "setContext", "(Ljava/lang/String;)V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class PairWord extends BaseEntity {

    @NotNull
    private String context;

    @NotNull
    private EnWord english;

    @NotNull
    private RuWord russian;

    public PairWord(@NotNull Cursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        this.context = "";
        setId(cursor.getInt(cursor.getColumnIndex(BaseEntity.f107935ID)));
        RuWord ruWord = new RuWord();
        ruWord.setId(cursor.getInt(cursor.getColumnIndex("russian")));
        this.russian = ruWord;
        EnWord enWord = new EnWord();
        this.english = enWord;
        enWord.setId(cursor.getInt(cursor.getColumnIndex("english")));
        String string = cursor.getString(cursor.getColumnIndex("context"));
        this.context = string != null ? string : "";
    }

    public PairWord(@NotNull EnWord enWord, @NotNull RuWord ruWord, @NotNull String context) {
        Intrinsics.m151744j(enWord, "enWord");
        Intrinsics.m151744j(ruWord, "ruWord");
        Intrinsics.m151744j(context, "context");
        this.russian = ruWord;
        this.english = enWord;
        this.context = context;
    }

    @NotNull
    public final String getContext() {
        return this.context;
    }

    @NotNull
    public final EnWord getEnglish() {
        return this.english;
    }

    @NotNull
    public final RuWord getRussian() {
        return this.russian;
    }

    public final void setContext(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.context = str;
    }

    public final void setEnglish(@NotNull EnWord enWord) {
        Intrinsics.m151744j(enWord, "<set-?>");
        this.english = enWord;
    }

    public final void setRussian(@NotNull RuWord ruWord) {
        Intrinsics.m151744j(ruWord, "<set-?>");
        this.russian = ruWord;
    }
}
