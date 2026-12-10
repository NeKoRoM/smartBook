package com.kursx.smartbook.reader.item;

import com.kursx.smartbook.reader.holder.ReaderHolderType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/reader/item/EmptyItem;", "Lcom/kursx/smartbook/reader/item/ReaderItem;", "<init>", "()V", "", "a", "()Ljava/lang/String;", "Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EmptyItem extends ReaderItem {
    @Override // com.kursx.smartbook.reader.item.ReaderItem
    /* JADX INFO: renamed from: a */
    public String mo105584a() {
        return "";
    }

    @Override // com.kursx.smartbook.reader.item.ReaderItem
    /* JADX INFO: renamed from: b */
    public ReaderHolderType mo105585b() {
        return ReaderHolderType.Empty;
    }
}
