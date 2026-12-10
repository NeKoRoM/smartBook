package com.yandex.div.core.state;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.divs.widgets.DivStateLayout;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivData;
import com.yandex.div2.DivState;
import com.yandex.div2.DivTabs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0004\u0018\u00010\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJI\u0010\u000f\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00040\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u0004\u0018\u00010\u0004*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010 \u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e*\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b \u0010!J#\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\"H\u0000¢\u0006\u0004\b$\u0010%J%\u0010*\u001a\u00020\u0005*\u00020&2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0000¢\u0006\u0004\b*\u0010+¨\u0006,"}, m150671d2 = {"Lcom/yandex/div/core/state/DivPathUtils;", "", "<init>", "()V", "Lcom/yandex/div2/Div;", "", "divId", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/Div;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/Div;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlin/Function1;", "getDiv", "e", "(Ljava/lang/Iterable;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div2/Div;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Iterable;Ljava/lang/String;)Lcom/yandex/div2/Div;", "Landroid/view/View;", "Lcom/yandex/div/core/state/DivStatePath;", "path", "Lcom/yandex/div/core/view2/divs/widgets/DivStateLayout;", "g", "(Landroid/view/View;Lcom/yandex/div/core/state/DivStatePath;)Lcom/yandex/div/core/view2/divs/widgets/DivStateLayout;", "c", "(Lcom/yandex/div2/Div;Lcom/yandex/div/core/state/DivStatePath;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/Div;", "Lcom/yandex/div2/DivData$State;", "state", "Lkotlin/Pair;", "Lcom/yandex/div2/Div$State;", "j", "(Landroid/view/View;Lcom/yandex/div2/DivData$State;Lcom/yandex/div/core/state/DivStatePath;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lkotlin/Pair;", "", "paths", "a", "(Ljava/util/List;)Ljava/util/List;", "Lcom/yandex/div2/DivState;", "Lkotlin/Function0;", "", "errorCallback", "h", "(Lcom/yandex/div2/DivState;Lkotlin/jvm/functions/Function0;)Ljava/lang/String;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivPathUtils {

    /* JADX INFO: renamed from: a */
    public static final DivPathUtils f132232a = new DivPathUtils();

    private DivPathUtils() {
    }

    /* JADX INFO: renamed from: b */
    private final Div m120551b(Div div, String str, ExpressionResolver expressionResolver) {
        if (div instanceof Div.State) {
            Div.State state = (Div.State) div;
            if (!Intrinsics.m151739e(m120555i(f132232a, state.getValue(), null, 1, null), str)) {
                div = null;
            }
            Div.State state2 = (Div.State) div;
            return state2 != null ? state2 : m120553e(state.getValue().states, str, expressionResolver, new Function1<DivState.State, Div>() { // from class: com.yandex.div.core.state.DivPathUtils$findByPath$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke(DivState.State it) {
                    Intrinsics.m151744j(it, "it");
                    return it.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
                }
            });
        }
        if (div instanceof Div.Tabs) {
            return m120553e(((Div.Tabs) div).getValue().items, str, expressionResolver, new Function1<DivTabs.Item, Div>() { // from class: com.yandex.div.core.state.DivPathUtils$findByPath$3
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke(DivTabs.Item it) {
                    Intrinsics.m151744j(it, "it");
                    return it.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
                }
            });
        }
        if (div instanceof Div.Container) {
            return m120552d(DivCollectionExtensionsKt.m123261c(((Div.Container) div).getValue(), expressionResolver), str);
        }
        if (div instanceof Div.Grid) {
            return m120554f(this, DivCollectionExtensionsKt.m123272n(((Div.Grid) div).getValue()), str, expressionResolver, null, 4, null);
        }
        if (div instanceof Div.Gallery) {
            return m120552d(DivCollectionExtensionsKt.m123262d(((Div.Gallery) div).getValue(), expressionResolver), str);
        }
        if (div instanceof Div.Pager) {
            return m120552d(DivCollectionExtensionsKt.m123263e(((Div.Pager) div).getValue(), expressionResolver), str);
        }
        if (div instanceof Div.Custom) {
            List list = ((Div.Custom) div).getValue().items;
            if (list != null) {
                return m120554f(this, list, str, expressionResolver, null, 4, null);
            }
            return null;
        }
        if ((div instanceof Div.Text) || (div instanceof Div.Image) || (div instanceof Div.Slider) || (div instanceof Div.Input) || (div instanceof Div.GifImage) || (div instanceof Div.Indicator) || (div instanceof Div.Separator) || (div instanceof Div.Select) || (div instanceof Div.Video)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    private final Div m120552d(Iterable iterable, String str) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) it.next();
            Div divM120551b = f132232a.m120551b(divItemBuilderResult.getDiv(), str, divItemBuilderResult.getExpressionResolver());
            if (divM120551b != null) {
                return divM120551b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private final Div m120553e(Iterable iterable, String str, ExpressionResolver expressionResolver, Function1 function1) {
        Div divM120551b;
        Iterator it = iterable.iterator();
        do {
            divM120551b = null;
            if (!it.hasNext()) {
                break;
            }
            Div div = (Div) function1.invoke(it.next());
            if (div != null) {
                divM120551b = f132232a.m120551b(div, str, expressionResolver);
            }
        } while (divM120551b == null);
        return divM120551b;
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ Div m120554f(DivPathUtils divPathUtils, Iterable iterable, String str, ExpressionResolver expressionResolver, Function1 function1, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            function1 = new Function1() { // from class: com.yandex.div.core.state.DivPathUtils$findRecursively$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke(Object obj2) {
                    return (Div) obj2;
                }
            };
        }
        return divPathUtils.m120553e(iterable, str, expressionResolver, function1);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ String m120555i(DivPathUtils divPathUtils, DivState divState, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            function0 = null;
        }
        return divPathUtils.m120559h(divState, function0);
    }

    /* JADX INFO: renamed from: a */
    public final List m120556a(List paths) {
        List listE;
        Intrinsics.m151744j(paths, "paths");
        if (paths.isEmpty()) {
            return paths;
        }
        List listD1 = CollectionsKt.m151116d1(paths, DivStatePath.INSTANCE.m120583b());
        List<DivStatePath> list = listD1;
        Object objU0 = CollectionsKt.m151148u0(listD1);
        int iY = CollectionsKt.m151055y(list, 9);
        if (iY == 0) {
            listE = CollectionsKt.m151033e(objU0);
        } else {
            ArrayList arrayList = new ArrayList(iY + 1);
            arrayList.add(objU0);
            Object obj = objU0;
            for (DivStatePath divStatePath : list) {
                DivStatePath divStatePath2 = (DivStatePath) obj;
                if (!divStatePath2.m120578j(divStatePath)) {
                    divStatePath2 = divStatePath;
                }
                arrayList.add(divStatePath2);
                obj = divStatePath2;
            }
            listE = arrayList;
        }
        return CollectionsKt.m151130l0(listE);
    }

    /* JADX INFO: renamed from: c */
    public final Div m120557c(Div div, DivStatePath path, ExpressionResolver resolver) {
        Intrinsics.m151744j(div, "<this>");
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(resolver, "resolver");
        List states = path.getStates();
        if (states.isEmpty()) {
            return null;
        }
        Iterator it = states.iterator();
        while (it.hasNext()) {
            String str = (String) ((Pair) it.next()).getFirst();
            if (div == null || (div = f132232a.m120551b(div, str, resolver)) == null) {
                return null;
            }
        }
        return div;
    }

    /* JADX INFO: renamed from: g */
    public final DivStateLayout m120558g(View view, DivStatePath path) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(path, "path");
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof DivStateLayout) {
            DivStateLayout divStateLayout = (DivStateLayout) view;
            DivStatePath path2 = divStateLayout.getPath();
            if (Intrinsics.m151739e(path2 != null ? path2.m120575g() : null, path.m120575g())) {
                return divStateLayout;
            }
        }
        Iterator f180295a = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
        while (f180295a.hasNext()) {
            DivStateLayout divStateLayoutM120558g = m120558g((View) f180295a.next(), path);
            if (divStateLayoutM120558g != null) {
                return divStateLayoutM120558g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final String m120559h(DivState divState, Function0 function0) {
        Intrinsics.m151744j(divState, "<this>");
        String str = divState.divId;
        if (str != null) {
            return str;
        }
        String id = divState.getId();
        if (id != null) {
            return id;
        }
        if (function0 != null) {
            function0.invoke();
        }
        return "";
    }

    /* JADX INFO: renamed from: j */
    public final Pair m120560j(View view, DivData.State state, DivStatePath path, ExpressionResolver resolver) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(resolver, "resolver");
        DivStateLayout divStateLayoutM120558g = m120558g(view, path);
        if (divStateLayoutM120558g == null) {
            DivStatePath divStatePathM120580l = path.m120580l();
            if ((divStatePathM120580l.m120579k() && state.stateId == path.getTopLevelStateId()) || m120558g(view, divStatePathM120580l) == null) {
                return null;
            }
        }
        Div divM120557c = m120557c(state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, path, resolver);
        Div.State state2 = divM120557c instanceof Div.State ? (Div.State) divM120557c : null;
        if (state2 == null) {
            return null;
        }
        return new Pair(divStateLayoutM120558g, state2);
    }
}
