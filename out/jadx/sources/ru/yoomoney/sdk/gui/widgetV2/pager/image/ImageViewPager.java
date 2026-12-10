package ru.yoomoney.sdk.gui.widgetV2.pager.image;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.json.C13588if;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.BaseCardView;
import ru.yoomoney.sdk.gui.widget.pager.CirclePageIndicator;
import ru.yoomoney.sdk.gui.widgetV2.image.IconVectorSmallView;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R.\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eRd\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102#\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R$\u0010-\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u0006¨\u0006."}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/pager/image/ImageViewPager;", "Lru/yoomoney/sdk/gui/widget/BaseCardView;", "", C13588if.f100689k, "", "setPagerIndicatorVisible", "(Z)V", "Lru/yoomoney/sdk/gui/widgetV2/pager/image/ImageViewPagerAdapterBase;", "value", C13832nb.f102296q, "Lru/yoomoney/sdk/gui/widgetV2/pager/image/ImageViewPagerAdapterBase;", "getAdapter", "()Lru/yoomoney/sdk/gui/widgetV2/pager/image/ImageViewPagerAdapterBase;", "setAdapter", "(Lru/yoomoney/sdk/gui/widgetV2/pager/image/ImageViewPagerAdapterBase;)V", "adapter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "o", "Lkotlin/jvm/functions/Function1;", "getBookmarkListener", "()Lkotlin/jvm/functions/Function1;", "setBookmarkListener", "(Lkotlin/jvm/functions/Function1;)V", "bookmarkListener", "Landroidx/viewpager2/widget/ViewPager2;", "getViewPager", "()Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lru/yoomoney/sdk/gui/widget/pager/CirclePageIndicator;", "getPageIndicator", "()Lru/yoomoney/sdk/gui/widget/pager/CirclePageIndicator;", "pageIndicator", "Landroid/view/View;", "getBookmarkIconLayout", "()Landroid/view/View;", "bookmarkIconLayout", "Lru/yoomoney/sdk/gui/widgetV2/image/IconVectorSmallView;", "getBookmarkIconView", "()Lru/yoomoney/sdk/gui/widgetV2/image/IconVectorSmallView;", "bookmarkIconView", CampaignEx.JSON_KEY_AD_K, "()Z", "setBookmarkEnabled", "isBookmarkEnabled", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ImageViewPager extends BaseCardView {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private ImageViewPagerAdapterBase adapter;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Function1 bookmarkListener;

    private final View getBookmarkIconLayout() {
        View viewFindViewById = findViewById(R.id.f189905k);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.bookmark_icon_layout)");
        return viewFindViewById;
    }

    private final IconVectorSmallView getBookmarkIconView() {
        View viewFindViewById = findViewById(R.id.f189907l);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.bookmark_icon_view)");
        return (IconVectorSmallView) viewFindViewById;
    }

    private final CirclePageIndicator getPageIndicator() {
        View viewFindViewById = findViewById(R.id.f189875Q);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.page_indicator)");
        return (CirclePageIndicator) viewFindViewById;
    }

    private final ViewPager2 getViewPager() {
        View viewFindViewById = findViewById(R.id.f189864F);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.image_view_pager)");
        return (ViewPager2) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m166883j(Function1 function1, ImageViewPager this$0, View view) {
        Function1 function2;
        Intrinsics.m151744j(this$0, "this$0");
        if (function1 == null || (function2 = this$0.bookmarkListener) == null) {
            return;
        }
        function2.invoke(Boolean.valueOf(this$0.m166884k()));
    }

    @Nullable
    public final ImageViewPagerAdapterBase getAdapter() {
        return this.adapter;
    }

    @Nullable
    public final Function1<Boolean, Unit> getBookmarkListener() {
        return this.bookmarkListener;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m166884k() {
        return getBookmarkIconView().isEnabled();
    }

    public final void setAdapter(@Nullable ImageViewPagerAdapterBase imageViewPagerAdapterBase) {
        this.adapter = imageViewPagerAdapterBase;
        getViewPager().setAdapter(imageViewPagerAdapterBase);
        CirclePageIndicator.m166486q(getPageIndicator(), getViewPager(), 0, 2, null);
    }

    public final void setBookmarkEnabled(boolean z2) {
        if (z2) {
            getBookmarkIconView().setContentDescription(getContext().getString(R.string.f189954d));
        } else {
            getBookmarkIconView().setContentDescription(getContext().getString(R.string.f189953c));
        }
        getBookmarkIconView().setEnabled(z2);
    }

    public final void setBookmarkListener(@Nullable final Function1<? super Boolean, Unit> function1) {
        getBookmarkIconLayout().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.pager.image.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageViewPager.m166883j(function1, this, view);
            }
        });
        this.bookmarkListener = function1;
    }

    public final void setPagerIndicatorVisible(boolean isVisible) {
        ViewExtensions.m166278h(getPageIndicator(), isVisible);
    }
}
