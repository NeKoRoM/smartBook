package com.yandex.div.core;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivCustom;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/DivCustomViewAdapter;", "", "Lcom/yandex/div2/DivCustom;", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/view2/Div2View;", "divView", "Landroid/view/View;", "createView", "(Lcom/yandex/div2/DivCustom;Lcom/yandex/div/core/view2/Div2View;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "bindView", "(Landroid/view/View;Lcom/yandex/div2/DivCustom;Lcom/yandex/div/core/view2/Div2View;)V", "", "type", "", "isCustomTypeSupported", "(Ljava/lang/String;)Z", "release", "(Landroid/view/View;Lcom/yandex/div2/DivCustom;)V", "Lcom/yandex/div/core/DivPreloader$Callback;", "callBack", "Lcom/yandex/div/core/DivPreloader$PreloadReference;", "preload", "(Lcom/yandex/div2/DivCustom;Lcom/yandex/div/core/DivPreloader$Callback;)Lcom/yandex/div/core/DivPreloader$PreloadReference;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface DivCustomViewAdapter {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f131778a;

    /* JADX INFO: renamed from: c */
    public static final DivCustomViewAdapter f131777c = new DivCustomViewAdapter() { // from class: com.yandex.div.core.DivCustomViewAdapter$Companion$STUB$1
        @Override // com.yandex.div.core.DivCustomViewAdapter
        public void bindView(View view, DivCustom div, Div2View divView) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(div, "div");
            Intrinsics.m151744j(divView, "divView");
        }

        @Override // com.yandex.div.core.DivCustomViewAdapter
        public View createView(DivCustom div, Div2View divView) {
            Intrinsics.m151744j(div, "div");
            Intrinsics.m151744j(divView, "divView");
            throw new UnsupportedOperationException();
        }

        @Override // com.yandex.div.core.DivCustomViewAdapter
        public boolean isCustomTypeSupported(String type) {
            Intrinsics.m151744j(type, "type");
            return false;
        }

        @Override // com.yandex.div.core.DivCustomViewAdapter
        public DivPreloader.PreloadReference preload(DivCustom div, DivPreloader.Callback callBack) {
            Intrinsics.m151744j(div, "div");
            Intrinsics.m151744j(callBack, "callBack");
            return DivPreloader.PreloadReference.INSTANCE.m120055c();
        }

        @Override // com.yandex.div.core.DivCustomViewAdapter
        public void release(View view, DivCustom div) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(div, "div");
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/core/DivCustomViewAdapter$Companion;", "", "<init>", "()V", "Lcom/yandex/div/core/DivCustomViewAdapter;", "STUB", "Lcom/yandex/div/core/DivCustomViewAdapter;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f131778a = new Companion();

        private Companion() {
        }
    }

    void bindView(View view, DivCustom div, Div2View divView);

    View createView(DivCustom div, Div2View divView);

    boolean isCustomTypeSupported(String type);

    DivPreloader.PreloadReference preload(DivCustom div, DivPreloader.Callback callBack);

    void release(View view, DivCustom div);
}
