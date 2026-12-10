package com.yandex.div.core.view2.reuse;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.view2.divs.gallery.DivGalleryAdapter;
import com.yandex.div.core.view2.divs.pager.DivPagerAdapter;
import com.yandex.div.core.view2.divs.widgets.DivCustomWrapper;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.core.view2.divs.widgets.DivRecyclerView;
import com.yandex.div.core.view2.divs.widgets.DivStateLayout;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivContainer;
import com.yandex.div2.DivCustom;
import com.yandex.div2.DivGallery;
import com.yandex.div2.DivGrid;
import com.yandex.div2.DivPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e2\u0006\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\u00192\u0006\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\u001c2\u0006\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00000\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, m150671d2 = {"Lcom/yandex/div/core/view2/reuse/ExistingToken;", "Lcom/yandex/div/core/view2/reuse/Token;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "item", "", "childIndex", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "parentToken", "<init>", "(Lcom/yandex/div/internal/core/DivItemBuilderResult;ILandroid/view/View;Lcom/yandex/div/core/view2/reuse/ExistingToken;)V", "Lcom/yandex/div2/DivContainer;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "i", "(Lcom/yandex/div2/DivContainer;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/reuse/ExistingToken;)Ljava/util/List;", "Lcom/yandex/div2/DivCustom;", "j", "(Lcom/yandex/div2/DivCustom;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/reuse/ExistingToken;)Ljava/util/List;", "Lcom/yandex/div2/DivGrid;", "l", "(Lcom/yandex/div2/DivGrid;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/reuse/ExistingToken;)Ljava/util/List;", "o", "(Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/reuse/ExistingToken;)Ljava/util/List;", "Lcom/yandex/div2/DivPager;", "m", "(Lcom/yandex/div2/DivPager;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/reuse/ExistingToken;)Ljava/util/List;", "Lcom/yandex/div2/DivGallery;", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div2/DivGallery;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/reuse/ExistingToken;)Ljava/util/List;", "items", C13832nb.f102296q, "(Ljava/util/List;Lcom/yandex/div/core/view2/reuse/ExistingToken;)Ljava/util/List;", "e", "(Lcom/yandex/div/core/view2/reuse/ExistingToken;)Ljava/util/List;", "Landroid/view/View;", "h", "()Landroid/view/View;", "f", "Lcom/yandex/div/core/view2/reuse/ExistingToken;", "g", "()Lcom/yandex/div/core/view2/reuse/ExistingToken;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ExistingToken extends Token {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ExistingToken parentToken;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExistingToken(DivItemBuilderResult item, int i3, View view, ExistingToken existingToken) {
        super(item, i3);
        Intrinsics.m151744j(item, "item");
        Intrinsics.m151744j(view, "view");
        this.view = view;
        this.parentToken = existingToken;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ List m122502f(ExistingToken existingToken, ExistingToken existingToken2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            existingToken2 = null;
        }
        return existingToken.m122510e(existingToken2);
    }

    /* JADX INFO: renamed from: i */
    private final List m122503i(DivContainer divContainer, ExpressionResolver expressionResolver, ExistingToken existingToken) {
        return m122508n(DivCollectionExtensionsKt.m123261c(divContainer, expressionResolver), existingToken);
    }

    /* JADX INFO: renamed from: j */
    private final List m122504j(DivCustom divCustom, ExpressionResolver expressionResolver, ExistingToken existingToken) {
        ArrayList arrayList = new ArrayList();
        View view = this.view;
        DivCustomWrapper divCustomWrapper = view instanceof DivCustomWrapper ? (DivCustomWrapper) view : null;
        View customView = divCustomWrapper != null ? divCustomWrapper.getCustomView() : null;
        ViewGroup viewGroup = customView instanceof ViewGroup ? (ViewGroup) customView : null;
        if (viewGroup == null) {
            return CollectionsKt.m151042n();
        }
        int i3 = 0;
        for (Object obj : DivCollectionExtensionsKt.m123270l(divCustom)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            DivItemBuilderResult divItemBuilderResultM123278t = DivCollectionExtensionsKt.m123278t((Div) obj, expressionResolver);
            View childAt = viewGroup.getChildAt(i3);
            if (childAt == null) {
                return CollectionsKt.m151042n();
            }
            Intrinsics.m151743i(childAt, "customView.getChildAt(index) ?: return emptyList()");
            arrayList.add(new ExistingToken(divItemBuilderResultM123278t, i3, childAt, existingToken == null ? this : existingToken));
            i3 = i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    private final List m122505k(DivGallery divGallery, ExpressionResolver expressionResolver, ExistingToken existingToken) {
        View viewM122324k;
        ArrayList arrayList = new ArrayList();
        View view = this.view;
        DivRecyclerView divRecyclerView = view instanceof DivRecyclerView ? (DivRecyclerView) view : null;
        RecyclerView.Adapter adapter = divRecyclerView != null ? divRecyclerView.getAdapter() : null;
        DivGalleryAdapter divGalleryAdapter = adapter instanceof DivGalleryAdapter ? (DivGalleryAdapter) adapter : null;
        if (divGalleryAdapter == null) {
            return CollectionsKt.m151042n();
        }
        List listM122025k = divGalleryAdapter.getVisibleItems();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM122025k, 10));
        Iterator it = listM122025k.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((DivItemBuilderResult) it.next()).m123281c().mo122799c()));
        }
        int i3 = 0;
        for (Object obj : DivCollectionExtensionsKt.m123262d(divGallery, expressionResolver)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) obj;
            if (arrayList2.contains(Integer.valueOf(divItemBuilderResult.m123281c().mo122799c())) && (viewM122324k = ((DivRecyclerView) this.view).m122324k(i3)) != null) {
                arrayList.add(new ExistingToken(divItemBuilderResult, i3, viewM122324k, existingToken == null ? this : existingToken));
            }
            i3 = i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    private final List m122506l(DivGrid divGrid, ExpressionResolver expressionResolver, ExistingToken existingToken) {
        return m122508n(DivCollectionExtensionsKt.m123274p(divGrid, expressionResolver), existingToken);
    }

    /* JADX INFO: renamed from: m */
    private final List m122507m(DivPager divPager, ExpressionResolver expressionResolver, ExistingToken existingToken) {
        ViewPager2 viewPager;
        ArrayList arrayList = new ArrayList();
        View view = this.view;
        DivPagerView divPagerView = view instanceof DivPagerView ? (DivPagerView) view : null;
        if (divPagerView == null || (viewPager = divPagerView.getViewPager()) == null) {
            return CollectionsKt.m151042n();
        }
        RecyclerView.Adapter adapter = viewPager.getAdapter();
        DivPagerAdapter divPagerAdapter = adapter instanceof DivPagerAdapter ? (DivPagerAdapter) adapter : null;
        if (divPagerAdapter == null) {
            return CollectionsKt.m151042n();
        }
        List listM122025k = divPagerAdapter.getVisibleItems();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM122025k, 10));
        Iterator it = listM122025k.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((DivItemBuilderResult) it.next()).m123281c().mo122799c()));
        }
        int i3 = 0;
        for (Object obj : DivCollectionExtensionsKt.m123263e(divPager, expressionResolver)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) obj;
            if (arrayList2.contains(Integer.valueOf(divItemBuilderResult.m123281c().mo122799c()))) {
                View viewM122317l = ((DivPagerView) this.view).m122317l(arrayList2.indexOf(Integer.valueOf(divItemBuilderResult.m123281c().mo122799c())));
                if (viewM122317l != null) {
                    arrayList.add(new ExistingToken(divItemBuilderResult, i3, viewM122317l, existingToken == null ? this : existingToken));
                }
            }
            i3 = i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    private final List m122508n(List items, ExistingToken parentToken) {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (Object obj : items) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) obj;
            View view = this.view;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            View childAt = viewGroup != null ? viewGroup.getChildAt(i3) : null;
            if (childAt == null) {
                return CollectionsKt.m151042n();
            }
            Intrinsics.m151743i(childAt, "(view as? ViewGroup)?.ge…ex) ?: return emptyList()");
            arrayList.add(new ExistingToken(divItemBuilderResult, i3, childAt, parentToken == null ? this : parentToken));
            i3 = i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    private final List m122509o(ExpressionResolver resolver, ExistingToken parentToken) {
        Div activeStateDiv$div_release;
        View view = this.view;
        DivStateLayout divStateLayout = view instanceof DivStateLayout ? (DivStateLayout) view : null;
        return (divStateLayout == null || (activeStateDiv$div_release = divStateLayout.getActiveStateDiv()) == null) ? CollectionsKt.m151042n() : m122508n(DivCollectionExtensionsKt.m123277s(CollectionsKt.m151033e(activeStateDiv$div_release), resolver), parentToken);
    }

    /* JADX INFO: renamed from: e */
    public final List m122510e(ExistingToken parentToken) {
        Div divM122541b = getDiv();
        if (!(divM122541b instanceof Div.Text) && !(divM122541b instanceof Div.Image) && !(divM122541b instanceof Div.GifImage) && !(divM122541b instanceof Div.Separator) && !(divM122541b instanceof Div.Indicator) && !(divM122541b instanceof Div.Slider) && !(divM122541b instanceof Div.Input) && !(divM122541b instanceof Div.Select) && !(divM122541b instanceof Div.Video)) {
            if (divM122541b instanceof Div.Container) {
                return m122503i(((Div.Container) getDiv()).getValue(), getItem().m123282d(), parentToken);
            }
            if (divM122541b instanceof Div.Custom) {
                return m122504j(((Div.Custom) getDiv()).getValue(), getItem().m123282d(), parentToken);
            }
            if (divM122541b instanceof Div.Grid) {
                return m122506l(((Div.Grid) getDiv()).getValue(), getItem().m123282d(), parentToken);
            }
            if (divM122541b instanceof Div.Gallery) {
                return m122505k(((Div.Gallery) getDiv()).getValue(), getItem().m123282d(), parentToken);
            }
            if (divM122541b instanceof Div.Pager) {
                return m122507m(((Div.Pager) getDiv()).getValue(), getItem().m123282d(), parentToken);
            }
            if (divM122541b instanceof Div.Tabs) {
                throw new RebindTask.UnsupportedElementException(getDiv().getClass());
            }
            if (divM122541b instanceof Div.State) {
                return m122509o(getItem().m123282d(), parentToken);
            }
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ExistingToken getParentToken() {
        return this.parentToken;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final View getView() {
        return this.view;
    }
}
