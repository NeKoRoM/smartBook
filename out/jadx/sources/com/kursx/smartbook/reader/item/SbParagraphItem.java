package com.kursx.smartbook.reader.item;

import com.kursx.smartbook.book.text.dto.SbParagraphDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\"\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000b¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/reader/item/SbParagraphItem;", "Lcom/kursx/smartbook/reader/item/BaseParagraphItem;", "Lcom/kursx/smartbook/book/text/dto/SbParagraphDto;", "paragraph", "<init>", "(Lcom/kursx/smartbook/book/text/dto/SbParagraphDto;)V", "a", "Lcom/kursx/smartbook/book/text/dto/SbParagraphDto;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "from", "Lkotlinx/coroutines/flow/MutableStateFlow;", "c", "Lkotlinx/coroutines/flow/MutableStateFlow;", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "to", "img", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SbParagraphItem implements BaseParagraphItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SbParagraphDto paragraph;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String from;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableStateFlow to;

    public SbParagraphItem(SbParagraphDto paragraph) {
        Intrinsics.m151744j(paragraph, "paragraph");
        this.paragraph = paragraph;
        this.from = paragraph.getFrom();
        this.to = StateFlowKt.m159308a(paragraph.getTo());
    }

    @Override // com.kursx.smartbook.reader.item.BaseParagraphItem
    /* JADX INFO: renamed from: a */
    public String mo105582a() {
        return this.paragraph.getImg();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public MutableStateFlow getTo() {
        return this.to;
    }
}
