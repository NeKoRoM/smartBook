package com.kursx.smartbook.reader.item;

import com.kursx.fb2.Subtitle;
import com.kursx.smartbook.reader.holder.ReaderHolderType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/item/SubTitleItem;", "Lcom/kursx/smartbook/reader/item/PItem;", "Lcom/kursx/fb2/Subtitle;", "subtitle", "<init>", "(Lcom/kursx/fb2/Subtitle;)V", "", "a", "()Ljava/lang/String;", "Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", "Lcom/kursx/fb2/Subtitle;", "getSubtitle", "()Lcom/kursx/fb2/Subtitle;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SubTitleItem extends PItem {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Subtitle subtitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubTitleItem(Subtitle subtitle) {
        super(subtitle);
        Intrinsics.m151744j(subtitle, "subtitle");
        this.subtitle = subtitle;
    }

    @Override // com.kursx.smartbook.reader.item.PItem, com.kursx.smartbook.reader.item.ReaderItem
    /* JADX INFO: renamed from: a */
    public String mo105584a() {
        String strMo99277a = this.subtitle.mo99277a();
        Intrinsics.m151743i(strMo99277a, "getText(...)");
        return strMo99277a;
    }

    @Override // com.kursx.smartbook.reader.item.PItem, com.kursx.smartbook.reader.item.ReaderItem
    /* JADX INFO: renamed from: b */
    public ReaderHolderType mo105585b() {
        return ReaderHolderType.SubTitle;
    }
}
