package com.yandex.div.core.view2.divs.tabs;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div2.Div;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/tabs/TabModel;", "", "", "index", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(ILcom/yandex/div2/Div;Landroid/view/View;)V", "a", "I", "getIndex", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/Div;", "()Lcom/yandex/div2/Div;", "c", "Landroid/view/View;", "()Landroid/view/View;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
final class TabModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Div div;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final View view;

    public TabModel(int i3, Div div, View view) {
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(view, "view");
        this.index = i3;
        this.div = div;
        this.view = view;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Div getDiv() {
        return this.div;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final View getView() {
        return this.view;
    }
}
