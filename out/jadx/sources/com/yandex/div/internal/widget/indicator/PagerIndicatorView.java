package com.yandex.div.internal.widget.indicator;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.internal.widget.indicator.animations.IndicatorAnimatorKt;
import com.yandex.div.internal.widget.indicator.forms.SingleIndicatorDrawerKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/PagerIndicatorView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer;", "", "l", "(Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer;)V", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", TtmlNode.TAG_STYLE, "setStyle", "(Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", "newDivPager", "g", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer;", "stripDrawer", "c", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", "divPager", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "f", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageChangeListener", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class PagerIndicatorView extends View {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private IndicatorsStripDrawer stripDrawer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private DivPagerView divPager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private IndicatorParams.Style style;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ViewPager2.OnPageChangeCallback onPageChangeListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerIndicatorView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.onPageChangeListener = new ViewPager2.OnPageChangeCallback() { // from class: com.yandex.div.internal.widget.indicator.PagerIndicatorView$onPageChangeListener$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                IndicatorsStripDrawer indicatorsStripDrawer = this.f135996d.stripDrawer;
                if (indicatorsStripDrawer != null) {
                    PagerIndicatorView pagerIndicatorView = this.f135996d;
                    if (positionOffset < 0.0f) {
                        positionOffset = 0.0f;
                    } else if (positionOffset > 1.0f) {
                        positionOffset = 1.0f;
                    }
                    indicatorsStripDrawer.m123821n(position, positionOffset);
                    pagerIndicatorView.invalidate();
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                IndicatorsStripDrawer indicatorsStripDrawer = this.f135996d.stripDrawer;
                if (indicatorsStripDrawer != null) {
                    PagerIndicatorView pagerIndicatorView = this.f135996d;
                    indicatorsStripDrawer.m123822o(position);
                    pagerIndicatorView.invalidate();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m123843k(PagerIndicatorView this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        IndicatorsStripDrawer indicatorsStripDrawer = this$0.stripDrawer;
        if (indicatorsStripDrawer != null) {
            this$0.m123844l(indicatorsStripDrawer);
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m123844l(IndicatorsStripDrawer indicatorsStripDrawer) {
        ViewPager2 viewPager;
        DivPagerView divPagerView = this.divPager;
        if (divPagerView == null || (viewPager = divPagerView.getViewPager()) == null) {
            return;
        }
        RecyclerView.Adapter adapter = viewPager.getAdapter();
        if (adapter != null) {
            indicatorsStripDrawer.m123823p(adapter.getItemCount());
        }
        indicatorsStripDrawer.m123822o(viewPager.getCurrentItem());
        invalidate();
    }

    /* JADX INFO: renamed from: g */
    public final void m123845g(DivPagerView newDivPager) {
        Intrinsics.m151744j(newDivPager, "newDivPager");
        DivPagerView divPagerView = this.divPager;
        if (divPagerView != null) {
            divPagerView.m122319n(this.onPageChangeListener);
        }
        newDivPager.m122314d(this.onPageChangeListener);
        if (newDivPager == this.divPager) {
            return;
        }
        this.divPager = newDivPager;
        if (newDivPager.getViewPager().getAdapter() == null) {
            throw new IllegalArgumentException("Attached pager adapter is null!");
        }
        IndicatorsStripDrawer indicatorsStripDrawer = this.stripDrawer;
        if (indicatorsStripDrawer != null) {
            m123844l(indicatorsStripDrawer);
        }
        newDivPager.setPagerOnItemsCountChange$div_release(new DivPagerView.OnItemsUpdatedCallback() { // from class: com.yandex.div.internal.widget.indicator.a
            @Override // com.yandex.div.core.view2.divs.widgets.DivPagerView.OnItemsUpdatedCallback
            /* JADX INFO: renamed from: a */
            public final void mo122320a() {
                PagerIndicatorView.m123843k(this.f135997a);
            }
        });
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.onDraw(canvas);
        canvas.translate(getPaddingLeft(), getPaddingTop());
        IndicatorsStripDrawer indicatorsStripDrawer = this.stripDrawer;
        if (indicatorsStripDrawer != null) {
            indicatorsStripDrawer.m123820m(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int paddingLeft;
        int paddingRight;
        int i3;
        IndicatorsStripDrawer indicatorsStripDrawer;
        ViewPager2 viewPager;
        RecyclerView.Adapter adapter;
        IndicatorParams.Shape activeShape;
        IndicatorParams.ItemSize itemSize;
        IndicatorParams.Shape activeShape2;
        IndicatorParams.ItemSize itemSize2;
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        IndicatorParams.Style style = this.style;
        float fM123787b = 0.0f;
        int iM123786a = (int) (((style == null || (activeShape2 = style.getActiveShape()) == null || (itemSize2 = activeShape2.getItemSize()) == null) ? 0.0f : itemSize2.m123786a()) + getPaddingTop() + getPaddingBottom());
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(iM123786a, size);
        } else if (mode != 1073741824) {
            size = iM123786a;
        }
        int mode2 = View.MeasureSpec.getMode(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(widthMeasureSpec);
        IndicatorParams.Style style2 = this.style;
        if (style2 != null && (activeShape = style2.getActiveShape()) != null && (itemSize = activeShape.getItemSize()) != null) {
            fM123787b = itemSize.m123787b();
        }
        IndicatorParams.Style style3 = this.style;
        IndicatorParams.ItemPlacement itemsPlacement = style3 != null ? style3.getItemsPlacement() : null;
        if (!(itemsPlacement instanceof IndicatorParams.ItemPlacement.Default)) {
            if (itemsPlacement instanceof IndicatorParams.ItemPlacement.Stretch) {
                i3 = size2;
            } else {
                if (itemsPlacement != null) {
                    throw new NoWhenBranchMatchedException();
                }
                paddingLeft = ((int) fM123787b) + getPaddingLeft();
                paddingRight = getPaddingRight();
            }
            if (mode2 != Integer.MIN_VALUE) {
                size2 = Math.min(i3, size2);
            } else if (mode2 != 1073741824) {
                size2 = i3;
            }
            setMeasuredDimension(size2, size);
            indicatorsStripDrawer = this.stripDrawer;
            if (indicatorsStripDrawer != null) {
                indicatorsStripDrawer.m123819k((size2 - getPaddingLeft()) - getPaddingRight(), (size - getPaddingTop()) - getPaddingBottom());
            }
        }
        float spaceBetweenCenters = ((IndicatorParams.ItemPlacement.Default) itemsPlacement).getSpaceBetweenCenters();
        DivPagerView divPagerView = this.divPager;
        paddingLeft = ((int) ((spaceBetweenCenters * ((divPagerView == null || (viewPager = divPagerView.getViewPager()) == null || (adapter = viewPager.getAdapter()) == null) ? 0 : adapter.getItemCount())) + fM123787b)) + getPaddingLeft();
        paddingRight = getPaddingRight();
        i3 = paddingLeft + paddingRight;
        if (mode2 != Integer.MIN_VALUE) {
            size2 = Math.min(i3, size2);
        } else if (mode2 != 1073741824) {
            size2 = i3;
        }
        setMeasuredDimension(size2, size);
        indicatorsStripDrawer = this.stripDrawer;
        if (indicatorsStripDrawer != null) {
            indicatorsStripDrawer.m123819k((size2 - getPaddingLeft()) - getPaddingRight(), (size - getPaddingTop()) - getPaddingBottom());
        }
    }

    public final void setStyle(@NotNull IndicatorParams.Style style) {
        Intrinsics.m151744j(style, "style");
        this.style = style;
        IndicatorsStripDrawer indicatorsStripDrawer = new IndicatorsStripDrawer(style, SingleIndicatorDrawerKt.m123863a(style), IndicatorAnimatorKt.m123856a(style), this);
        indicatorsStripDrawer.m123819k((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        m123844l(indicatorsStripDrawer);
        this.stripDrawer = indicatorsStripDrawer;
        requestLayout();
    }
}
