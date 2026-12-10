package com.yandex.div.core.player;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.view2.divs.widgets.DivVideoView;
import com.yandex.div2.DivVideo;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div/core/player/DivVideoViewMapper;", "", "<init>", "()V", "Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div2/DivVideo;", TtmlNode.TAG_DIV, "", "a", "(Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;Lcom/yandex/div2/DivVideo;)V", "Lcom/yandex/div/core/player/DivPlayerView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivVideo;)Lcom/yandex/div/core/player/DivPlayerView;", "Ljava/util/WeakHashMap;", "Ljava/util/WeakHashMap;", "currentViews", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
public final class DivVideoViewMapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final WeakHashMap currentViews = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final void m120540a(DivVideoView view, DivVideo div) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        this.currentViews.put(div, view);
    }

    /* JADX INFO: renamed from: b */
    public final DivPlayerView m120541b(DivVideo div) {
        Intrinsics.m151744j(div, "div");
        DivVideoView divVideoView = (DivVideoView) this.currentViews.get(div);
        DivPlayerView playerView = divVideoView != null ? divVideoView.getPlayerView() : null;
        if (playerView == null) {
            this.currentViews.remove(div);
        }
        return playerView;
    }
}
