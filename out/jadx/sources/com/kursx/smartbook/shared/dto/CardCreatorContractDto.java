package com.kursx.smartbook.shared.dto;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;", "", "", "word", "language", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "translationResponse", "wordContext", "bookName", "chapterName", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", "variant", "translation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/shared/dto/TranslationResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "e", "()Lcom/kursx/smartbook/shared/dto/TranslationResponse;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "h", "f", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", "()Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class CardCreatorContractDto {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String word;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String language;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TranslationResponse translationResponse;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String wordContext;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String bookName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String chapterName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final TranslationVariantDto variant;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String translation;

    public CardCreatorContractDto(String word, String language, TranslationResponse translationResponse, String str, String str2, String str3, TranslationVariantDto translationVariantDto, String str4) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        this.word = word;
        this.language = language;
        this.translationResponse = translationResponse;
        this.wordContext = str;
        this.bookName = str2;
        this.chapterName = str3;
        this.variant = translationVariantDto;
        this.translation = str4;
    }

    public /* synthetic */ CardCreatorContractDto(String str, String str2, TranslationResponse translationResponse, String str3, String str4, String str5, TranslationVariantDto translationVariantDto, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? null : translationResponse, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? null : str5, (i3 & 64) != 0 ? null : translationVariantDto, (i3 & 128) != 0 ? null : str6);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBookName() {
        return this.bookName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getChapterName() {
        return this.chapterName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TranslationResponse getTranslationResponse() {
        return this.translationResponse;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TranslationVariantDto getVariant() {
        return this.variant;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getWordContext() {
        return this.wordContext;
    }
}
