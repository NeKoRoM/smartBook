package com.kursx.smartbook.p211db.model;

import android.content.ContentValues;
import com.json.C12918ad;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0014¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/db/model/SDNotation;", "", "english", "", "russian", "partOfSpeech", "", "context", "transcription", C12918ad.f95477p, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnglish", "()Ljava/lang/String;", "getRussian", "getPartOfSpeech", "()I", "getContext", "getTranscription", "setTranscription", "(Ljava/lang/String;)V", "getLang", "setLang", "toValues", "Landroid/content/ContentValues;", "book", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SDNotation {

    @NotNull
    private final String context;

    @NotNull
    private final String english;

    @NotNull
    private String lang;
    private final int partOfSpeech;

    @NotNull
    private final String russian;

    @NotNull
    private String transcription;

    public SDNotation(@NotNull String english, @NotNull String russian, int i3, @NotNull String context, @NotNull String transcription, @NotNull String lang) {
        Intrinsics.m151744j(english, "english");
        Intrinsics.m151744j(russian, "russian");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(transcription, "transcription");
        Intrinsics.m151744j(lang, "lang");
        this.english = english;
        this.russian = russian;
        this.partOfSpeech = i3;
        this.context = context;
        this.transcription = transcription;
        this.lang = lang;
    }

    @NotNull
    public final String getContext() {
        return this.context;
    }

    @NotNull
    public final String getEnglish() {
        return this.english;
    }

    @NotNull
    public final String getLang() {
        return this.lang;
    }

    public final int getPartOfSpeech() {
        return this.partOfSpeech;
    }

    @NotNull
    public final String getRussian() {
        return this.russian;
    }

    @NotNull
    public final String getTranscription() {
        return this.transcription;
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
    public final ContentValues toValues(@Nullable String book) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("word", this.english);
        contentValues.put("translation", this.russian);
        contentValues.put("context", this.context);
        if (book != null) {
            contentValues.put("tags", book);
        }
        contentValues.put(C12918ad.f95477p, this.lang);
        contentValues.put("part_of_speech", Integer.valueOf(this.partOfSpeech));
        contentValues.put("transcription", this.transcription);
        return contentValues;
    }
}
