package com.yandex.div.core.view2.divs.pager;

import android.view.View;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div2.Div;
import com.yandex.div2.DivPager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J'\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010)R\u0016\u00102\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010)¨\u00063"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/pager/PageChangeCallback;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "Lcom/yandex/div2/DivPager;", "divPager", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "items", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", "pagerView", "<init>", "(Lcom/yandex/div2/DivPager;Ljava/util/List;Lcom/yandex/div/core/view2/BindingContext;Landroidx/recyclerview/widget/RecyclerView;Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;)V", "", "c", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "state", "onPageScrollStateChanged", "(I)V", C14170v8.h.f104147L, "onPageSelected", "", "positionOffset", "positionOffsetPixels", "onPageScrolled", "(IFI)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivPager;", "e", "Ljava/util/List;", "f", "Lcom/yandex/div/core/view2/BindingContext;", "g", "Landroidx/recyclerview/widget/RecyclerView;", "h", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", "i", "I", "prevPosition", "Lcom/yandex/div/core/view2/Div2View;", "j", "Lcom/yandex/div/core/view2/Div2View;", "divView", CampaignEx.JSON_KEY_AD_K, "minimumSignificantDx", "l", "totalDelta", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class PageChangeCallback extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivPager divPager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List items;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final BindingContext bindingContext;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final RecyclerView recyclerView;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final DivPagerView pagerView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int prevPosition;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Div2View divView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int minimumSignificantDx;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int totalDelta;

    public PageChangeCallback(DivPager divPager, List items, BindingContext bindingContext, RecyclerView recyclerView, DivPagerView pagerView) {
        Intrinsics.m151744j(divPager, "divPager");
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(bindingContext, "bindingContext");
        Intrinsics.m151744j(recyclerView, "recyclerView");
        Intrinsics.m151744j(pagerView, "pagerView");
        this.divPager = divPager;
        this.items = items;
        this.bindingContext = bindingContext;
        this.recyclerView = recyclerView;
        this.pagerView = pagerView;
        this.prevPosition = -1;
        Div2View divView = bindingContext.getDivView();
        this.divView = divView;
        this.minimumSignificantDx = divView.getConfig().mo120084a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m122153b() {
        for (View view : ViewGroupKt.m28099b(this.recyclerView)) {
            int childAdapterPosition = this.recyclerView.getChildAdapterPosition(view);
            if (childAdapterPosition == -1) {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Requesting child position during layout");
                    return;
                }
                return;
            }
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) this.items.get(childAdapterPosition);
            this.divView.getDiv2Component().mo120167F().m121172q(this.bindingContext.m120944c(divItemBuilderResult.m123282d()), view, divItemBuilderResult.m123281c());
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m122154c() {
        if (SequencesKt.m157813p(ViewGroupKt.m28099b(this.recyclerView)) > 0) {
            m122153b();
            return;
        }
        RecyclerView recyclerView = this.recyclerView;
        if (!ViewsKt.m120820d(recyclerView) || recyclerView.isLayoutRequested()) {
            recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.divs.pager.PageChangeCallback$trackVisibleViews$$inlined$doOnActualLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    Intrinsics.m151744j(view, "view");
                    view.removeOnLayoutChangeListener(this);
                    this.f133797b.m122153b();
                }
            });
        } else {
            m122153b();
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int state) {
        super.onPageScrollStateChanged(state);
        if (state == 0) {
            m122154c();
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        super.onPageScrolled(position, positionOffset, positionOffsetPixels);
        int width = this.minimumSignificantDx;
        if (width <= 0) {
            RecyclerView.LayoutManager layoutManager = this.recyclerView.getLayoutManager();
            width = (layoutManager != null ? layoutManager.getWidth() : 0) / 20;
        }
        int i3 = this.totalDelta + positionOffsetPixels;
        this.totalDelta = i3;
        if (i3 > width) {
            this.totalDelta = 0;
            m122154c();
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int position) {
        super.onPageSelected(position);
        m122154c();
        int i3 = this.prevPosition;
        if (position == i3) {
            return;
        }
        if (i3 != -1) {
            this.divView.m121010y0(this.pagerView);
            this.divView.getDiv2Component().mo120174g().mo119956l(this.divView, ((DivItemBuilderResult) this.items.get(position)).m123282d(), this.divPager, position, position > this.prevPosition ? "next" : "back");
        }
        Div divM123281c = ((DivItemBuilderResult) this.items.get(position)).m123281c();
        if (BaseDivViewExtensionsKt.m121348W(divM123281c.m124531d())) {
            this.divView.m120990J(this.pagerView, divM123281c);
        }
        this.prevPosition = position;
    }
}
