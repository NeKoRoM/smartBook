package com.yandex.div.core.view2.items;

import android.net.Uri;
import android.util.DisplayMetrics;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Landroid/net/Uri;", "uri", "", "currentItem", "itemCount", "scrollRange", "scrollOffset", "Landroid/util/DisplayMetrics;", "metrics", "Lcom/yandex/div/core/view2/items/OverflowItemStrategy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/net/Uri;IIIILandroid/util/DisplayMetrics;)Lcom/yandex/div/core/view2/items/OverflowItemStrategy;", "", "authority", "Lcom/yandex/div/core/view2/items/Direction;", "c", "(Ljava/lang/String;)Lcom/yandex/div/core/view2/items/Direction;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivItemChangeActionHandlerKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Direction m122448c(String str) {
        if (Intrinsics.m151739e(str, "set_previous_item")) {
            return Direction.PREVIOUS;
        }
        return Intrinsics.m151739e(str, "set_next_item") ? Direction.NEXT : Direction.NEXT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final OverflowItemStrategy m122449d(Uri uri, int i3, int i4, int i5, int i6, DisplayMetrics displayMetrics) {
        return OverflowItemStrategy.INSTANCE.m122481a(uri.getQueryParameter("overflow"), i3, i4, i5, i6, displayMetrics);
    }
}
