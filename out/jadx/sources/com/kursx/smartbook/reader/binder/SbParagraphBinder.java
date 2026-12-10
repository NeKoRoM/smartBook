package com.kursx.smartbook.reader.binder;

import com.kursx.smartbook.reader.item.SbParagraphItem;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/reader/binder/SbParagraphBinder;", "Lcom/kursx/smartbook/reader/binder/ReaderItemBinder;", "Lcom/kursx/smartbook/reader/item/SbParagraphItem;", "", "reversed", "<init>", "(Z)V", "item", "", "c", "(Lcom/kursx/smartbook/reader/item/SbParagraphItem;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Z", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SbParagraphBinder extends ReaderItemBinder<SbParagraphItem> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean reversed;

    public SbParagraphBinder(boolean z2) {
        this.reversed = z2;
    }

    public /* synthetic */ SbParagraphBinder(boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2);
    }

    @Override // com.kursx.smartbook.reader.binder.ReaderItemBinder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String mo105242a(SbParagraphItem item) {
        Intrinsics.m151744j(item, "item");
        if (!this.reversed) {
            return item.getFrom();
        }
        String str = (String) item.getTo().getValue();
        return str == null ? "" : str;
    }

    @Override // com.kursx.smartbook.reader.binder.ReaderItemBinder
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String mo105243b(SbParagraphItem item) {
        Intrinsics.m151744j(item, "item");
        if (this.reversed) {
            return item.getFrom();
        }
        String str = (String) item.getTo().getValue();
        return str == null ? "" : str;
    }
}
