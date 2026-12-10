package com.kursx.smartbook.reader.item;

import com.kursx.fb2.C14346P;
import com.kursx.smartbook.reader.holder.ReaderHolderType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/item/TitleItem;", "Lcom/kursx/smartbook/reader/item/PItem;", "Lcom/kursx/fb2/P;", TtmlNode.TAG_P, "<init>", "(Lcom/kursx/fb2/P;)V", "Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TitleItem extends PItem {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleItem(C14346P p2) {
        super(p2);
        Intrinsics.m151744j(p2, "p");
    }

    @Override // com.kursx.smartbook.reader.item.PItem, com.kursx.smartbook.reader.item.ReaderItem
    /* JADX INFO: renamed from: b */
    public ReaderHolderType mo105585b() {
        return ReaderHolderType.Title;
    }
}
