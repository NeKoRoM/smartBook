package com.yandex.div.core;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.annotations.PublicApi;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivCustom;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u000b2\u00020\u0001:\u0001\u001dJ/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/DivCustomContainerViewAdapter;", "", "Lcom/yandex/div2/DivCustom;", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/view2/Div2View;", "divView", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "expressionResolver", "Lcom/yandex/div/core/state/DivStatePath;", "path", "Landroid/view/View;", "a", "(Lcom/yandex/div2/DivCustom;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/state/DivStatePath;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;Lcom/yandex/div2/DivCustom;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/state/DivStatePath;)V", "", "type", "", "isCustomTypeSupported", "(Ljava/lang/String;)Z", "release", "(Landroid/view/View;Lcom/yandex/div2/DivCustom;)V", "Lcom/yandex/div/core/DivPreloader$Callback;", "callBack", "Lcom/yandex/div/core/DivPreloader$PreloadReference;", "preload", "(Lcom/yandex/div2/DivCustom;Lcom/yandex/div/core/DivPreloader$Callback;)Lcom/yandex/div/core/DivPreloader$PreloadReference;", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface DivCustomContainerViewAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f131775a;

    /* JADX INFO: renamed from: b */
    public static final DivCustomContainerViewAdapter f131774b = new DivCustomContainerViewAdapter() { // from class: com.yandex.div.core.DivCustomContainerViewAdapter$Companion$STUB$1
        @Override // com.yandex.div.core.DivCustomContainerViewAdapter
        /* JADX INFO: renamed from: a */
        public View mo120015a(DivCustom div, Div2View divView, ExpressionResolver expressionResolver, DivStatePath path) {
            Intrinsics.m151744j(div, "div");
            Intrinsics.m151744j(divView, "divView");
            Intrinsics.m151744j(expressionResolver, "expressionResolver");
            Intrinsics.m151744j(path, "path");
            throw new UnsupportedOperationException();
        }

        @Override // com.yandex.div.core.DivCustomContainerViewAdapter
        /* JADX INFO: renamed from: b */
        public void mo120016b(View view, DivCustom div, Div2View divView, ExpressionResolver expressionResolver, DivStatePath path) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(div, "div");
            Intrinsics.m151744j(divView, "divView");
            Intrinsics.m151744j(expressionResolver, "expressionResolver");
            Intrinsics.m151744j(path, "path");
        }

        @Override // com.yandex.div.core.DivCustomContainerViewAdapter
        public boolean isCustomTypeSupported(String type) {
            Intrinsics.m151744j(type, "type");
            return false;
        }

        @Override // com.yandex.div.core.DivCustomContainerViewAdapter
        public DivPreloader.PreloadReference preload(DivCustom div, DivPreloader.Callback callBack) {
            Intrinsics.m151744j(div, "div");
            Intrinsics.m151744j(callBack, "callBack");
            return DivPreloader.PreloadReference.INSTANCE.m120055c();
        }

        @Override // com.yandex.div.core.DivCustomContainerViewAdapter
        public void release(View view, DivCustom div) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(div, "div");
        }
    };

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/core/DivCustomContainerViewAdapter$Companion;", "", "<init>", "()V", "Lcom/yandex/div/core/DivCustomContainerViewAdapter;", "STUB", "Lcom/yandex/div/core/DivCustomContainerViewAdapter;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f131775a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: a */
    View mo120015a(DivCustom div, Div2View divView, ExpressionResolver expressionResolver, DivStatePath path);

    /* JADX INFO: renamed from: b */
    void mo120016b(View view, DivCustom div, Div2View divView, ExpressionResolver expressionResolver, DivStatePath path);

    boolean isCustomTypeSupported(String type);

    DivPreloader.PreloadReference preload(DivCustom div, DivPreloader.Callback callBack);

    void release(View view, DivCustom div);
}
