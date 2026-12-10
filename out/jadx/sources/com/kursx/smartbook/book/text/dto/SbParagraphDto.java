package com.kursx.smartbook.book.text.dto;

import com.kursx.smartbook.shared.model.SbParagraph;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\f\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\r¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/dto/SbParagraphDto;", "", "", "from", "to", "img", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kursx/smartbook/shared/model/SbParagraph;", "paragraph", "(Lcom/kursx/smartbook/shared/model/SbParagraph;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SbParagraphDto {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String from;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String to;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String img;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SbParagraphDto(SbParagraph paragraph) {
        this(paragraph.m108882a(), paragraph.m108884c(), paragraph.getImg());
        Intrinsics.m151744j(paragraph, "paragraph");
    }

    public SbParagraphDto(String from, String to, String str) {
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(to, "to");
        this.from = from;
        this.to = to;
        this.img = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTo() {
        return this.to;
    }
}
