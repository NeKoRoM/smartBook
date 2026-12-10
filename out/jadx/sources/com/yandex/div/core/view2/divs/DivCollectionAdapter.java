package com.yandex.div.core.view2.divs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.json.C14170v8;
import com.yandex.div.core.downloader.DivPatchApply;
import com.yandex.div.core.downloader.DivPatchCache;
import com.yandex.div.core.downloader.DivPatchMap;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div2.Div;
import com.yandex.div2.DivVisibility;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b \u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0018\u0010\b¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivCollectionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lcom/yandex/div/core/view2/divs/VisibilityAwareAdapter;", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "items", "<init>", "(Ljava/util/List;)V", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/yandex/div/core/downloader/DivPatchCache;", "divPatchCache", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "", "s", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/yandex/div/core/downloader/DivPatchCache;Lcom/yandex/div/core/view2/BindingContext;)Z", "newItems", "", "t", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public abstract class DivCollectionAdapter<VH extends RecyclerView.ViewHolder> extends VisibilityAwareAdapter<VH> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DivCollectionAdapter(List items) {
        super(items);
        Intrinsics.m151744j(items, "items");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) CollectionsKt.m151154x0(getVisibleItems(), position);
        if (divItemBuilderResult == null) {
            return 0;
        }
        Expression reuseId = divItemBuilderResult.m123281c().m124531d().getReuseId();
        String str = reuseId != null ? (String) reuseId.mo124184c(divItemBuilderResult.m123282d()) : null;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m121565s(RecyclerView recyclerView, DivPatchCache divPatchCache, BindingContext bindingContext) {
        int i3;
        int i4;
        Intrinsics.m151744j(divPatchCache, "divPatchCache");
        Intrinsics.m151744j(bindingContext, "bindingContext");
        DivPatchMap divPatchMapM120344a = divPatchCache.m120344a(bindingContext.getDivView().getDataTag());
        if (divPatchMapM120344a == null) {
            return false;
        }
        DivPatchApply divPatchApply = new DivPatchApply(divPatchMapM120344a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = 0;
        int i5 = 0;
        while (size < getItems().size()) {
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) getItems().get(size);
            String id = divItemBuilderResult.m123281c().m124531d().getId();
            List listM120345b = id != null ? divPatchCache.m120345b(bindingContext.getDivView().getDataTag(), id) : null;
            if (listM120345b != null) {
                getItems().remove(size);
                if (m122026l(divItemBuilderResult)) {
                    mo122029o(i5);
                }
                getItems().addAll(size, DivCollectionExtensionsKt.m123277s(listM120345b, bindingContext.getExpressionResolver()));
                List list = listM120345b;
                if ((list instanceof Collection) && list.isEmpty()) {
                    i4 = 0;
                } else {
                    Iterator it = list.iterator();
                    i4 = 0;
                    while (it.hasNext()) {
                        if (VisibilityAwareAdapter.INSTANCE.m122036e((DivVisibility) ((Div) it.next()).m124531d().getVisibility().mo124184c(bindingContext.getExpressionResolver())) && (i4 = i4 + 1) < 0) {
                            CollectionsKt.m151051w();
                        }
                    }
                }
                mo122028n(i5, i4);
                i3 = 1;
                size += listM120345b.size() - 1;
                i5 += i4 - 1;
                linkedHashSet.add(id);
            } else {
                i3 = 1;
            }
            if (m122026l(divItemBuilderResult)) {
                i5++;
            }
            size += i3;
        }
        Set setKeySet = divPatchMapM120344a.getPatches().keySet();
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!linkedHashSet.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        for (String str : arrayList) {
            int size2 = getItems().size();
            for (int i6 = 0; i6 < size2; i6++) {
                Div divM120335t = divPatchApply.m120335t(recyclerView != null ? recyclerView : bindingContext.getDivView(), ((DivItemBuilderResult) getItems().get(i6)).m123281c(), str, bindingContext.getExpressionResolver());
                if (divM120335t != null) {
                    getItems().set(i6, new DivItemBuilderResult(divM120335t, bindingContext.getExpressionResolver()));
                    break;
                }
            }
        }
        m122031r();
        if (linkedHashSet.isEmpty()) {
            return false;
        }
        mo120777f();
        m122030p();
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final void m121566t(List newItems) {
        Intrinsics.m151744j(newItems, "newItems");
    }
}
