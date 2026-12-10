package com.kursx.smartbook.shared.dto;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/CardEditorContractDto;", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "wordCard", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "translationResponse", "", "wordContext", "bookName", "chapterName", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", "variant", "<init>", "(Lcom/kursx/smartbook/shared/dto/WordCard;Lcom/kursx/smartbook/shared/dto/TranslationResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kursx/smartbook/shared/dto/WordCard;", "e", "()Lcom/kursx/smartbook/shared/dto/WordCard;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "c", "()Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "Ljava/lang/String;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", "()Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class CardEditorContractDto {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final WordCard wordCard;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final TranslationResponse translationResponse;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String wordContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String bookName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String chapterName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final TranslationVariantDto variant;

    public CardEditorContractDto(WordCard wordCard, TranslationResponse translationResponse, String str, String str2, String str3, TranslationVariantDto translationVariantDto) {
        Intrinsics.m151744j(wordCard, "wordCard");
        this.wordCard = wordCard;
        this.translationResponse = translationResponse;
        this.wordContext = str;
        this.bookName = str2;
        this.chapterName = str3;
        this.variant = translationVariantDto;
    }

    public /* synthetic */ CardEditorContractDto(WordCard wordCard, TranslationResponse translationResponse, String str, String str2, String str3, TranslationVariantDto translationVariantDto, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(wordCard, (i3 & 2) != 0 ? null : translationResponse, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : str3, (i3 & 32) == 0 ? translationVariantDto : null);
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
    public final TranslationResponse getTranslationResponse() {
        return this.translationResponse;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TranslationVariantDto getVariant() {
        return this.variant;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final WordCard getWordCard() {
        return this.wordCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardEditorContractDto)) {
            return false;
        }
        CardEditorContractDto cardEditorContractDto = (CardEditorContractDto) other;
        return Intrinsics.m151739e(this.wordCard, cardEditorContractDto.wordCard) && Intrinsics.m151739e(this.translationResponse, cardEditorContractDto.translationResponse) && Intrinsics.m151739e(this.wordContext, cardEditorContractDto.wordContext) && Intrinsics.m151739e(this.bookName, cardEditorContractDto.bookName) && Intrinsics.m151739e(this.chapterName, cardEditorContractDto.chapterName) && Intrinsics.m151739e(this.variant, cardEditorContractDto.variant);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getWordContext() {
        return this.wordContext;
    }

    public int hashCode() {
        int iHashCode = this.wordCard.hashCode() * 31;
        TranslationResponse translationResponse = this.translationResponse;
        int iHashCode2 = (iHashCode + (translationResponse == null ? 0 : translationResponse.hashCode())) * 31;
        String str = this.wordContext;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bookName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.chapterName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TranslationVariantDto translationVariantDto = this.variant;
        return iHashCode5 + (translationVariantDto != null ? translationVariantDto.hashCode() : 0);
    }

    public String toString() {
        return "CardEditorContractDto(wordCard=" + this.wordCard + ", translationResponse=" + this.translationResponse + ", wordContext=" + this.wordContext + ", bookName=" + this.bookName + ", chapterName=" + this.chapterName + ", variant=" + this.variant + ")";
    }
}
