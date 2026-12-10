package com.kursx.smartbook.shared.dto;

import com.google.gson.annotations.SerializedName;
import com.json.C12918ad;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.SBResources;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\n\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u000201B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u0011R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R(\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010&R$\u0010-\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010)\u001a\u0004\b\"\u0010*\"\u0004\b+\u0010,R\u0011\u0010/\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b.\u0010\u0011¨\u00062"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/WordCard;", "Ljava/io/Serializable;", "", "text", C12918ad.f95477p, "", "partOfSpeechIndex", "transcription", "", "Lcom/kursx/smartbook/shared/dto/WordCard$Translation;", "translations", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Collection;)V", "", "a", "()Ljava/util/List;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "c", "I", "e", "i", "Ljava/util/Collection;", "j", "()Ljava/util/Collection;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "f", "m", "(Ljava/util/List;)V", "tags", "", "Ljava/lang/Long;", "()Ljava/lang/Long;", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Long;)V", "id", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "partOfSpeech", "Translation", "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final /* data */ class WordCard implements Serializable {

    /* JADX INFO: renamed from: f */
    private static final String[] f118104f;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List tags;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Long id;

    @SerializedName(C12918ad.f95477p)
    @NotNull
    private final String lang;

    @SerializedName("partOfSpeechIndex")
    private final int partOfSpeechIndex;

    @SerializedName("text")
    @NotNull
    private final String text;

    @SerializedName("transcription")
    @NotNull
    private final String transcription;

    @SerializedName("translations")
    @NotNull
    private final Collection<Translation> translations;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/WordCard$Translation;", "Ljava/io/Serializable;", "", "text", "context", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "a", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Translation implements Serializable {

        @SerializedName("context")
        @NotNull
        private final String context;

        @SerializedName("text")
        @NotNull
        private final String text;

        public Translation(String text, String context) {
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(context, "context");
            this.text = text;
            this.context = context;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }
    }

    static {
        String[] stringArray = SBResources.f117956a.m108445f().getStringArray(R.array.f117415d);
        Intrinsics.m151743i(stringArray, "getStringArray(...)");
        f118104f = stringArray;
    }

    public WordCard(String text, String lang, int i3, String transcription, Collection translations) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(transcription, "transcription");
        Intrinsics.m151744j(translations, "translations");
        this.text = text;
        this.lang = lang;
        this.partOfSpeechIndex = i3;
        this.transcription = transcription;
        this.translations = translations;
        this.tags = CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: a */
    public final List m108680a() {
        Collection<Translation> collection = this.translations;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((Translation) it.next()).getText());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    /* JADX INFO: renamed from: d */
    public final String m108683d() {
        return f118104f[this.partOfSpeechIndex];
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getPartOfSpeechIndex() {
        return this.partOfSpeechIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordCard)) {
            return false;
        }
        WordCard wordCard = (WordCard) other;
        return Intrinsics.m151739e(this.text, wordCard.text) && Intrinsics.m151739e(this.lang, wordCard.lang) && this.partOfSpeechIndex == wordCard.partOfSpeechIndex && Intrinsics.m151739e(this.transcription, wordCard.transcription) && Intrinsics.m151739e(this.translations, wordCard.translations);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getTags() {
        return this.tags;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((((this.text.hashCode() * 31) + this.lang.hashCode()) * 31) + this.partOfSpeechIndex) * 31) + this.transcription.hashCode()) * 31) + this.translations.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Collection getTranslations() {
        return this.translations;
    }

    /* JADX INFO: renamed from: k */
    public final void m108689k(Long l2) {
        this.id = l2;
    }

    /* JADX INFO: renamed from: m */
    public final void m108690m(List list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.tags = list;
    }

    public String toString() {
        return "WordCard(text=" + this.text + ", lang=" + this.lang + ", partOfSpeechIndex=" + this.partOfSpeechIndex + ", transcription=" + this.transcription + ", translations=" + this.translations + ")";
    }
}
