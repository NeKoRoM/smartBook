package com.kursx.smartbook.reader.item;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\r\u0010\bR\"\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\b¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/reader/item/ParagraphItem;", "Lcom/kursx/smartbook/reader/item/BaseParagraphItem;", "", "source", "translation", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "getSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getTranslation", "Lkotlinx/coroutines/flow/MutableStateFlow;", "c", "Lkotlinx/coroutines/flow/MutableStateFlow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlinx/coroutines/flow/MutableStateFlow;", "to", "", "Ljava/lang/Void;", "()Ljava/lang/Void;", "img", "from", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ParagraphItem implements BaseParagraphItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String translation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableStateFlow to;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Void img;

    public ParagraphItem(String source, String str) {
        Intrinsics.m151744j(source, "source");
        this.source = source;
        this.translation = str;
        this.to = StateFlowKt.m159308a(str);
    }

    @Override // com.kursx.smartbook.reader.item.BaseParagraphItem
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ String mo105582a() {
        return (String) getImg();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public Void getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public MutableStateFlow getTo() {
        return this.to;
    }

    public String toString() {
        return "from=" + getSource() + ", to=" + getTo();
    }
}
