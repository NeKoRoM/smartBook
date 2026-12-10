package com.yandex.div.core.view2.state;

import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivViewScope;
import com.yandex.div.core.state.DivPathUtils;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.divs.widgets.DivStateLayout;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivData;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@DivViewScope
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/state/DivMultipleStateSwitcher;", "Lcom/yandex/div/core/view2/state/DivStateSwitcher;", "Lcom/yandex/div/core/view2/Div2View;", "divView", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "<init>", "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/view2/DivBinder;)V", "Lcom/yandex/div2/DivData$State;", "state", "", "Lcom/yandex/div/core/state/DivStatePath;", "paths", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "a", "(Lcom/yandex/div2/DivData$State;Ljava/util/List;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div/core/view2/Div2View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/DivBinder;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivMultipleStateSwitcher implements DivStateSwitcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Div2View divView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivBinder divBinder;

    public DivMultipleStateSwitcher(Div2View divView, DivBinder divBinder) {
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(divBinder, "divBinder");
        this.divView = divView;
        this.divBinder = divBinder;
    }

    @Override // com.yandex.div.core.view2.state.DivStateSwitcher
    /* JADX INFO: renamed from: a */
    public void mo122557a(DivData.State state, List paths, ExpressionResolver resolver) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(paths, "paths");
        Intrinsics.m151744j(resolver, "resolver");
        View rootView = this.divView.getChildAt(0);
        Div div = state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
        List listM120556a = DivPathUtils.f132232a.m120556a(paths);
        ArrayList<DivStatePath> arrayList = new ArrayList();
        for (Object obj : listM120556a) {
            if (!((DivStatePath) obj).m120579k()) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (DivStatePath divStatePath : arrayList) {
            DivPathUtils divPathUtils = DivPathUtils.f132232a;
            Intrinsics.m151743i(rootView, "rootView");
            Pair pairM120560j = divPathUtils.m120560j(rootView, state, divStatePath, resolver);
            if (pairM120560j == null) {
                return;
            }
            DivStateLayout divStateLayout = (DivStateLayout) pairM120560j.getFirst();
            Div.State state2 = (Div.State) pairM120560j.getSecond();
            if (divStateLayout != null && !linkedHashSet.contains(divStateLayout)) {
                BindingContext bindingContext = divStateLayout.getBindingContext();
                if (bindingContext == null) {
                    bindingContext = this.divView.getBindingContext();
                }
                this.divBinder.m121056b(bindingContext, divStateLayout, state2, divStatePath.m120580l());
                linkedHashSet.add(divStateLayout);
            }
        }
        if (linkedHashSet.isEmpty()) {
            DivBinder divBinder = this.divBinder;
            BindingContext bindingContext2 = this.divView.getBindingContext();
            Intrinsics.m151743i(rootView, "rootView");
            divBinder.m121056b(bindingContext2, rootView, div, DivStatePath.INSTANCE.m120584d(state.stateId));
        }
        this.divBinder.m121055a();
    }
}
