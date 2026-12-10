package com.yandex.div.core.view2.state;

import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivViewScope;
import com.yandex.div.core.state.DivPathUtils;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.widgets.DivStateLayout;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivData;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@DivViewScope
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/core/view2/state/DivJoinedStateSwitcher;", "Lcom/yandex/div/core/view2/state/DivStateSwitcher;", "Lcom/yandex/div/core/view2/Div2View;", "divView", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "<init>", "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/view2/DivBinder;)V", "", "Lcom/yandex/div/core/state/DivStatePath;", "pathList", "rootPath", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Lcom/yandex/div/core/state/DivStatePath;)Lcom/yandex/div/core/state/DivStatePath;", "Lcom/yandex/div2/DivData$State;", "state", "paths", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "a", "(Lcom/yandex/div2/DivData$State;Ljava/util/List;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div/core/view2/Div2View;", "Lcom/yandex/div/core/view2/DivBinder;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivJoinedStateSwitcher implements DivStateSwitcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Div2View divView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivBinder divBinder;

    public DivJoinedStateSwitcher(Div2View divView, DivBinder divBinder) {
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(divBinder, "divBinder");
        this.divView = divView;
        this.divBinder = divBinder;
    }

    /* JADX INFO: renamed from: b */
    private final DivStatePath m122556b(List pathList, DivStatePath rootPath) {
        int size = pathList.size();
        if (size == 0) {
            return rootPath;
        }
        if (size == 1) {
            return (DivStatePath) CollectionsKt.m151148u0(pathList);
        }
        Iterator it = pathList.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            DivStatePath divStatePath = (DivStatePath) it.next();
            next = DivStatePath.INSTANCE.m120585e((DivStatePath) next, divStatePath);
            if (next == null) {
                next = rootPath;
            }
        }
        return (DivStatePath) next;
    }

    @Override // com.yandex.div.core.view2.state.DivStateSwitcher
    /* JADX INFO: renamed from: a */
    public void mo122557a(DivData.State state, List paths, ExpressionResolver resolver) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(paths, "paths");
        Intrinsics.m151744j(resolver, "resolver");
        View view = this.divView.getChildAt(0);
        Div div = state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
        DivStatePath divStatePathM120584d = DivStatePath.INSTANCE.m120584d(state.stateId);
        DivStatePath divStatePathM122556b = m122556b(paths, divStatePathM120584d);
        if (!divStatePathM122556b.m120579k()) {
            DivPathUtils divPathUtils = DivPathUtils.f132232a;
            Intrinsics.m151743i(view, "rootView");
            Pair pairM120560j = divPathUtils.m120560j(view, state, divStatePathM122556b, resolver);
            if (pairM120560j == null) {
                return;
            }
            DivStateLayout divStateLayout = (DivStateLayout) pairM120560j.getFirst();
            Div.State state2 = (Div.State) pairM120560j.getSecond();
            if (divStateLayout != null) {
                div = state2;
                divStatePathM120584d = divStatePathM122556b;
                view = divStateLayout;
            }
        }
        Intrinsics.m151743i(view, "view");
        BindingContext bindingContextM121346U = BaseDivViewExtensionsKt.m121346U(view);
        if (bindingContextM121346U == null) {
            bindingContextM121346U = this.divView.getBindingContext();
        }
        DivBinder divBinder = this.divBinder;
        Intrinsics.m151743i(view, "view");
        divBinder.m121056b(bindingContextM121346U, view, div, divStatePathM120584d.m120580l());
        this.divBinder.m121055a();
    }
}
