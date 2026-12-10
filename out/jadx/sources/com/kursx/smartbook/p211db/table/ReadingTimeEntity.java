package com.kursx.smartbook.p211db.table;

import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.shared.dto.ReadingTimeDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 \"2\u00020\u0001:\u0001#B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, m150671d2 = {"Lcom/kursx/smartbook/db/table/ReadingTimeEntity;", "Lcom/kursx/smartbook/db/model/BaseEntity;", "", "book", "translation", "", "seconds", "clicks", "date", "", "sent", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Z)V", "Lcom/kursx/smartbook/shared/dto/ReadingTimeDto;", "a", "()Lcom/kursx/smartbook/shared/dto/ReadingTimeDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getBook", "()Ljava/lang/String;", "c", "getTranslation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getSeconds", "()I", "f", "getClicks", "g", "getDate", "h", "Z", "getSent", "()Z", "i", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReadingTimeEntity extends BaseEntity {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String book;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String translation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int seconds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int clicks;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String date;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean sent;

    public ReadingTimeEntity(String book, String translation, int i3, int i4, String date, boolean z2) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(date, "date");
        this.book = book;
        this.translation = translation;
        this.seconds = i3;
        this.clicks = i4;
        this.date = date;
        this.sent = z2;
    }

    /* JADX INFO: renamed from: a */
    public final ReadingTimeDto m101783a() {
        return new ReadingTimeDto(getId(), this.date, this.book, this.seconds, this.translation, this.clicks);
    }
}
