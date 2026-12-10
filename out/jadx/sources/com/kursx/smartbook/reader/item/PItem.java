package com.kursx.smartbook.reader.item;

import com.kursx.fb2.C14346P;
import com.kursx.smartbook.reader.holder.ReaderHolderType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/item/PItem;", "Lcom/kursx/smartbook/reader/item/ReaderItem;", "Lcom/kursx/fb2/P;", TtmlNode.TAG_P, "<init>", "(Lcom/kursx/fb2/P;)V", "", "a", "()Ljava/lang/String;", "Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", "Lcom/kursx/fb2/P;", "c", "()Lcom/kursx/fb2/P;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class PItem extends ReaderItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final C14346P p;

    public PItem(C14346P p2) {
        Intrinsics.m151744j(p2, "p");
        this.p = p2;
    }

    @Override // com.kursx.smartbook.reader.item.ReaderItem
    /* JADX INFO: renamed from: a */
    public String mo105584a() {
        String strMo99277a = this.p.mo99277a();
        Intrinsics.m151743i(strMo99277a, "getText(...)");
        return strMo99277a;
    }

    @Override // com.kursx.smartbook.reader.item.ReaderItem
    /* JADX INFO: renamed from: b */
    public ReaderHolderType mo105585b() {
        return ReaderHolderType.P;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final C14346P getP() {
        return this.p;
    }
}
