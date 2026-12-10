package com.yandex.div.storage;

import android.database.Cursor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.storage.database.ReadState;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lcom/yandex/div/storage/database/ReadState;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/storage/database/ReadState;)V"}, m150672k = 3, m150673mv = {1, 5, 1})
final class DivStorageImpl$collectsRecordsFor$1 extends Lambda implements Function1<ReadState, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ DivStorageImpl f136490g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f136491h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Set f136492i;

    /* JADX INFO: renamed from: b */
    public final void m124315b(ReadState it) {
        Intrinsics.m151744j(it, "it");
        Cursor cursorM124372a = it.m124372a();
        if (cursorM124372a.getCount() == 0 || !cursorM124372a.moveToFirst()) {
            return;
        }
        do {
            DivStorageImpl.CursorDrivenRawDataAndMetadata cursorDrivenRawDataAndMetadata = new DivStorageImpl.CursorDrivenRawDataAndMetadata(this.f136490g, cursorM124372a);
            if (((Boolean) this.f136491h.invoke(cursorDrivenRawDataAndMetadata)).booleanValue()) {
                this.f136492i.add(cursorDrivenRawDataAndMetadata.getId());
            }
            cursorDrivenRawDataAndMetadata.close();
        } while (cursorM124372a.moveToNext());
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m124315b((ReadState) obj);
        return Unit.f175455a;
    }
}
