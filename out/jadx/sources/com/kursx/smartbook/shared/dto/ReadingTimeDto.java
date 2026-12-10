package com.kursx.smartbook.shared.dto;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJL\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001c\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001d\u0010\u0011¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/ReadingTimeDto;", "", "", "id", "", "date", "book", "seconds", "translation", "clicks", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "a", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;I)Lcom/kursx/smartbook/shared/dto/ReadingTimeDto;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "f", "Ljava/lang/String;", "e", "c", "g", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class ReadingTimeDto {

    @SerializedName("book")
    @NotNull
    private final String book;

    @SerializedName("clicks")
    private final int clicks;

    @SerializedName("date")
    @NotNull
    private final String date;

    @SerializedName("id")
    private final int id;

    @SerializedName("seconds")
    private final int seconds;

    @SerializedName("translation")
    @NotNull
    private final String translation;

    public ReadingTimeDto(int i3, String date, String book, int i4, String translation, int i5) {
        Intrinsics.m151744j(date, "date");
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(translation, "translation");
        this.id = i3;
        this.date = date;
        this.book = book;
        this.seconds = i4;
        this.translation = translation;
        this.clicks = i5;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ReadingTimeDto m108645b(ReadingTimeDto readingTimeDto, int i3, String str, String str2, int i4, String str3, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i3 = readingTimeDto.id;
        }
        if ((i6 & 2) != 0) {
            str = readingTimeDto.date;
        }
        String str4 = str;
        if ((i6 & 4) != 0) {
            str2 = readingTimeDto.book;
        }
        String str5 = str2;
        if ((i6 & 8) != 0) {
            i4 = readingTimeDto.seconds;
        }
        int i7 = i4;
        if ((i6 & 16) != 0) {
            str3 = readingTimeDto.translation;
        }
        String str6 = str3;
        if ((i6 & 32) != 0) {
            i5 = readingTimeDto.clicks;
        }
        return readingTimeDto.m108646a(i3, str4, str5, i7, str6, i5);
    }

    /* JADX INFO: renamed from: a */
    public final ReadingTimeDto m108646a(int id, String date, String book, int seconds, String translation, int clicks) {
        Intrinsics.m151744j(date, "date");
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(translation, "translation");
        return new ReadingTimeDto(id, date, book, seconds, translation, clicks);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBook() {
        return this.book;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getClicks() {
        return this.clicks;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadingTimeDto)) {
            return false;
        }
        ReadingTimeDto readingTimeDto = (ReadingTimeDto) other;
        return this.id == readingTimeDto.id && Intrinsics.m151739e(this.date, readingTimeDto.date) && Intrinsics.m151739e(this.book, readingTimeDto.book) && this.seconds == readingTimeDto.seconds && Intrinsics.m151739e(this.translation, readingTimeDto.translation) && this.clicks == readingTimeDto.clicks;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getSeconds() {
        return this.seconds;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    public int hashCode() {
        return (((((((((this.id * 31) + this.date.hashCode()) * 31) + this.book.hashCode()) * 31) + this.seconds) * 31) + this.translation.hashCode()) * 31) + this.clicks;
    }

    public String toString() {
        return "ReadingTimeDto(id=" + this.id + ", date=" + this.date + ", book=" + this.book + ", seconds=" + this.seconds + ", translation=" + this.translation + ", clicks=" + this.clicks + ")";
    }
}
