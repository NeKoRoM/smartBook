package com.afollestad.materialdialogs.utils;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", "com/afollestad/materialdialogs/utils/IntArraysKt$removeAll$1$1"}, m150672k = 3, m150673mv = {1, 4, 0})
final class IntArraysKt$removeAll$$inlined$apply$lambda$1 extends Lambda implements Function1<Integer, Boolean> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Collection f50859g;

    /* JADX INFO: renamed from: b */
    public final boolean m43533b(int i3) {
        return this.f50859g.contains(Integer.valueOf(i3));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Boolean.valueOf(m43533b(((Number) obj).intValue()));
    }
}
