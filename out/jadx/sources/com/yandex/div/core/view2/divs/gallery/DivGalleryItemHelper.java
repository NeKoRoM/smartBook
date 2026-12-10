package com.yandex.div.core.view2.divs.gallery;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.divs.widgets.DivHolderView;
import com.yandex.div.core.widget.ViewsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivGallery;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0006\b`\u0018\u0000 >2\u00020\u0001:\u0001?J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJA\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H&¢\u0006\u0004\b!\u0010\u0016J+\u0010\"\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J7\u0010$\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u0004\u0018\u00010\n2\u0006\u0010&\u001a\u00020\u0002H&¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\n0:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006@À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/gallery/DivGalleryItemHelper;", "", "", C14170v8.h.f104147L, "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "u", "(I)Lcom/yandex/div/internal/core/DivItemBuilderResult;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "t", "()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "Landroid/view/View;", "child", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "", "isRelayoutingChildren", "", "a", "(Landroid/view/View;IIIIZ)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "l", "w", C13832nb.f102296q, "Lcom/yandex/div/core/view2/divs/gallery/ScrollPosition;", "scrollPosition", "e", "(ILcom/yandex/div/core/view2/divs/gallery/ScrollPosition;)V", "offset", "g", "(IILcom/yandex/div/core/view2/divs/gallery/ScrollPosition;)V", "C", "B", "(ILcom/yandex/div/core/view2/divs/gallery/ScrollPosition;I)V", CampaignEx.JSON_KEY_AD_Q, "(Landroid/view/View;IIII)V", "index", "v", "(I)Landroid/view/View;", "x", "(Landroid/view/View;)I", "clear", "i", "(Landroid/view/View;Z)V", "Lcom/yandex/div/core/view2/BindingContext;", "getBindingContext", "()Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "Landroidx/recyclerview/widget/RecyclerView;", "getView", "()Landroidx/recyclerview/widget/RecyclerView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div2/DivGallery;", "getDiv", "()Lcom/yandex/div2/DivGallery;", TtmlNode.TAG_DIV, "", "y", "()Ljava/util/Set;", "childrenToRelayout", "w8", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public interface DivGalleryItemHelper {

    /* JADX INFO: renamed from: w8, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f133660a;

    /* JADX INFO: renamed from: com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    public abstract /* synthetic */ class CC {
        static {
            Companion companion = DivGalleryItemHelper.INSTANCE;
        }

        /* JADX INFO: renamed from: a */
        public static void m122054a(DivGalleryItemHelper divGalleryItemHelper, View child) {
            Intrinsics.m151744j(child, "child");
            divGalleryItemHelper.mo39739i(child, true);
        }

        /* JADX INFO: renamed from: b */
        public static void m122055b(DivGalleryItemHelper divGalleryItemHelper, int i3) {
            View viewMo39756v = divGalleryItemHelper.mo39756v(i3);
            if (viewMo39756v == null) {
                return;
            }
            divGalleryItemHelper.mo39739i(viewMo39756v, true);
        }

        /* JADX INFO: renamed from: c */
        public static void m122056c(DivGalleryItemHelper divGalleryItemHelper, View child, int i3, int i4, int i5, int i6) {
            Intrinsics.m151744j(child, "child");
            m122069p(divGalleryItemHelper, child, false, 2, null);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0081  */
        /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
        /* JADX INFO: renamed from: d */
        public static void m122057d(DivGalleryItemHelper divGalleryItemHelper, View child, int i3, int i4, int i5, int i6, boolean z2) {
            ExpressionResolver expressionResolver;
            int iM122075f;
            int iM122075f2;
            DivGallery.CrossContentAlignment crossContentAlignmentM122074e;
            Object objMo124184c;
            DivGallery.CrossContentAlignment crossContentAlignmentM122073d;
            Object objMo124184c2;
            Div divM123281c;
            Intrinsics.m151744j(child, "child");
            int iMo39734C = divGalleryItemHelper.mo39734C();
            if ((iMo39734C == 1 && child.getMeasuredWidth() == 0) || (iMo39734C == 0 && child.getMeasuredHeight() == 0)) {
                divGalleryItemHelper.mo39748q(child, i3, i4, i5, i6);
                if (z2) {
                    return;
                }
                divGalleryItemHelper.mo39760y().add(child);
                return;
            }
            Integer num = (Integer) child.getTag(R.id.f131621h);
            DivItemBuilderResult divItemBuilderResultMo39754u = num != null ? divGalleryItemHelper.mo39754u(num.intValue()) : null;
            DivBase divBaseM124531d = (divItemBuilderResultMo39754u == null || (divM123281c = divItemBuilderResultMo39754u.m123281c()) == null) ? null : divM123281c.m124531d();
            if (divItemBuilderResultMo39754u == null || (expressionResolver = divItemBuilderResultMo39754u.m123282d()) == null) {
                expressionResolver = divGalleryItemHelper.getBindingContext().getExpressionResolver();
            }
            Expression expression = divGalleryItemHelper.getDiv().crossContentAlignment;
            if (iMo39734C == 1) {
                Companion companion = DivGalleryItemHelper.INSTANCE;
                Expression alignmentHorizontal = divBaseM124531d != null ? divBaseM124531d.getAlignmentHorizontal() : null;
                if (alignmentHorizontal == null || (objMo124184c2 = alignmentHorizontal.mo124184c(expressionResolver)) == null) {
                    crossContentAlignmentM122073d = (DivGallery.CrossContentAlignment) expression.mo124184c(expressionResolver);
                } else {
                    crossContentAlignmentM122073d = DivGalleryItemHelper.INSTANCE.m122073d((DivAlignmentHorizontal) objMo124184c2);
                    if (crossContentAlignmentM122073d == null) {
                        crossContentAlignmentM122073d = (DivGallery.CrossContentAlignment) expression.mo124184c(expressionResolver);
                    }
                }
                iM122075f = DivGalleryItemHelper.INSTANCE.m122075f((divGalleryItemHelper.getView().getMeasuredWidth() - divGalleryItemHelper.getView().getPaddingLeft()) - divGalleryItemHelper.getView().getPaddingRight(), i5 - i3, crossContentAlignmentM122073d);
            } else {
                iM122075f = 0;
            }
            if (iMo39734C == 0) {
                Companion companion2 = DivGalleryItemHelper.INSTANCE;
                Expression alignmentVertical = divBaseM124531d != null ? divBaseM124531d.getAlignmentVertical() : null;
                if (alignmentVertical == null || (objMo124184c = alignmentVertical.mo124184c(expressionResolver)) == null) {
                    crossContentAlignmentM122074e = (DivGallery.CrossContentAlignment) expression.mo124184c(expressionResolver);
                } else {
                    crossContentAlignmentM122074e = DivGalleryItemHelper.INSTANCE.m122074e((DivAlignmentVertical) objMo124184c);
                    if (crossContentAlignmentM122074e == null) {
                        crossContentAlignmentM122074e = (DivGallery.CrossContentAlignment) expression.mo124184c(expressionResolver);
                    }
                }
                iM122075f2 = DivGalleryItemHelper.INSTANCE.m122075f((divGalleryItemHelper.getView().getMeasuredHeight() - divGalleryItemHelper.getView().getPaddingTop()) - divGalleryItemHelper.getView().getPaddingBottom(), i6 - i4, crossContentAlignmentM122074e);
            } else {
                iM122075f2 = 0;
            }
            divGalleryItemHelper.mo39748q(child, i3 + iM122075f, i4 + iM122075f2, i5 + iM122075f, i6 + iM122075f2);
            m122069p(divGalleryItemHelper, child, false, 2, null);
            if (z2) {
                return;
            }
            divGalleryItemHelper.mo39760y().remove(child);
        }

        /* JADX INFO: renamed from: e */
        public static void m122058e(DivGalleryItemHelper divGalleryItemHelper, RecyclerView view) {
            Intrinsics.m151744j(view, "view");
            int childCount = view.getChildCount();
            if (childCount <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                View childAt = view.getChildAt(i3);
                Intrinsics.m151743i(childAt, "getChildAt(index)");
                m122069p(divGalleryItemHelper, childAt, false, 2, null);
                if (i4 >= childCount) {
                    return;
                } else {
                    i3 = i4;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public static void m122059f(DivGalleryItemHelper divGalleryItemHelper, RecyclerView view, RecyclerView.Recycler recycler) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(recycler, "recycler");
            int childCount = view.getChildCount();
            if (childCount <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                View childAt = view.getChildAt(i3);
                Intrinsics.m151743i(childAt, "getChildAt(index)");
                divGalleryItemHelper.mo39739i(childAt, true);
                if (i4 >= childCount) {
                    return;
                } else {
                    i3 = i4;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public static void m122060g(DivGalleryItemHelper divGalleryItemHelper, RecyclerView.State state) {
            for (View view : divGalleryItemHelper.mo39760y()) {
                divGalleryItemHelper.mo39735a(view, view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), true);
            }
            divGalleryItemHelper.mo39760y().clear();
        }

        /* JADX INFO: renamed from: h */
        public static void m122061h(DivGalleryItemHelper divGalleryItemHelper, RecyclerView.Recycler recycler) {
            Intrinsics.m151744j(recycler, "recycler");
            RecyclerView view = divGalleryItemHelper.getView();
            int childCount = view.getChildCount();
            if (childCount <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                View childAt = view.getChildAt(i3);
                Intrinsics.m151743i(childAt, "getChildAt(index)");
                divGalleryItemHelper.mo39739i(childAt, true);
                if (i4 >= childCount) {
                    return;
                } else {
                    i3 = i4;
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public static void m122062i(DivGalleryItemHelper divGalleryItemHelper, View child) {
            Intrinsics.m151744j(child, "child");
            divGalleryItemHelper.mo39739i(child, true);
        }

        /* JADX INFO: renamed from: j */
        public static void m122063j(DivGalleryItemHelper divGalleryItemHelper, int i3) {
            View viewMo39756v = divGalleryItemHelper.mo39756v(i3);
            if (viewMo39756v == null) {
                return;
            }
            divGalleryItemHelper.mo39739i(viewMo39756v, true);
        }

        /* JADX INFO: renamed from: k */
        public static int m122064k(DivGalleryItemHelper divGalleryItemHelper, int i3, int i4, int i5, int i6, int i7, boolean z2) {
            int iD = RangesKt.m151903d(i3 - i5, 0);
            if (i6 >= 0 && i6 <= Integer.MAX_VALUE) {
                return ViewsKt.m122731h(i6);
            }
            if (i6 == -1) {
                return (z2 && i4 == 0) ? ViewsKt.m122732i() : View.MeasureSpec.makeMeasureSpec(iD, i4);
            }
            if (i6 == -2) {
                return i7 == Integer.MAX_VALUE ? ViewsKt.m122732i() : ViewsKt.m122730g(i7);
            }
            if (i6 != -3) {
                return ViewsKt.m122732i();
            }
            if (i4 == Integer.MIN_VALUE || i4 == 1073741824) {
                return ViewsKt.m122730g(Math.min(iD, i7));
            }
            return i7 == Integer.MAX_VALUE ? ViewsKt.m122732i() : ViewsKt.m122730g(i7);
        }

        /* JADX INFO: renamed from: l */
        public static void m122065l(final DivGalleryItemHelper divGalleryItemHelper, final int i3, final ScrollPosition scrollPosition, final int i4) {
            Intrinsics.m151744j(scrollPosition, "scrollPosition");
            RecyclerView view = divGalleryItemHelper.getView();
            if (!com.yandex.div.core.util.ViewsKt.m120820d(view) || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper$instantScroll$$inlined$doOnActualLayout$1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view2, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                        Intrinsics.m151744j(view2, "view");
                        view2.removeOnLayoutChangeListener(this);
                        if (i3 == 0) {
                            RecyclerView view3 = divGalleryItemHelper.getView();
                            int i5 = i4;
                            view3.scrollBy(-i5, -i5);
                            return;
                        }
                        divGalleryItemHelper.getView().scrollBy(-divGalleryItemHelper.getView().getScrollX(), -divGalleryItemHelper.getView().getScrollY());
                        RecyclerView.LayoutManager layoutManager = divGalleryItemHelper.getView().getLayoutManager();
                        View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(i3) : null;
                        OrientationHelper orientationHelperM39968b = OrientationHelper.m39968b(divGalleryItemHelper.getView().getLayoutManager(), divGalleryItemHelper.mo39734C());
                        while (viewFindViewByPosition == null && (divGalleryItemHelper.getView().canScrollVertically(1) || divGalleryItemHelper.getView().canScrollHorizontally(1))) {
                            RecyclerView.LayoutManager layoutManager2 = divGalleryItemHelper.getView().getLayoutManager();
                            if (layoutManager2 != null) {
                                layoutManager2.requestLayout();
                            }
                            RecyclerView.LayoutManager layoutManager3 = divGalleryItemHelper.getView().getLayoutManager();
                            viewFindViewByPosition = layoutManager3 != null ? layoutManager3.findViewByPosition(i3) : null;
                            if (viewFindViewByPosition != null) {
                                break;
                            } else {
                                divGalleryItemHelper.getView().scrollBy(divGalleryItemHelper.getView().getWidth(), divGalleryItemHelper.getView().getHeight());
                            }
                        }
                        if (viewFindViewByPosition != null) {
                            int i6 = DivGalleryItemHelper.WhenMappings.f133664a[scrollPosition.ordinal()];
                            if (i6 == 1) {
                                int[] iArr = {0, 0};
                                int[] iArr2 = {0, 0};
                                divGalleryItemHelper.getView().getLocationOnScreen(iArr2);
                                viewFindViewByPosition.getLocationOnScreen(iArr);
                                divGalleryItemHelper.getView().scrollBy(((viewFindViewByPosition.getWidth() - divGalleryItemHelper.getView().getWidth()) / 2) + (iArr[0] - iArr2[0]), ((viewFindViewByPosition.getHeight() - divGalleryItemHelper.getView().getHeight()) / 2) + (iArr[1] - iArr2[1]));
                                return;
                            }
                            if (i6 != 2) {
                                return;
                            }
                            int iMo39973g = orientationHelperM39968b.mo39973g(viewFindViewByPosition) - i4;
                            ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
                            int iM27761b = iMo39973g + (layoutParams instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.m27761b((ViewGroup.MarginLayoutParams) layoutParams) : 0);
                            if (divGalleryItemHelper.getView().getClipToPadding()) {
                                iM27761b -= orientationHelperM39968b.mo39980n();
                            }
                            divGalleryItemHelper.getView().scrollBy(iM27761b, iM27761b);
                        }
                    }
                });
                return;
            }
            if (i3 == 0) {
                int i5 = -i4;
                divGalleryItemHelper.getView().scrollBy(i5, i5);
                return;
            }
            divGalleryItemHelper.getView().scrollBy(-divGalleryItemHelper.getView().getScrollX(), -divGalleryItemHelper.getView().getScrollY());
            RecyclerView.LayoutManager layoutManager = divGalleryItemHelper.getView().getLayoutManager();
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(i3) : null;
            OrientationHelper orientationHelperM39968b = OrientationHelper.m39968b(divGalleryItemHelper.getView().getLayoutManager(), divGalleryItemHelper.mo39734C());
            while (viewFindViewByPosition == null && (divGalleryItemHelper.getView().canScrollVertically(1) || divGalleryItemHelper.getView().canScrollHorizontally(1))) {
                RecyclerView.LayoutManager layoutManager2 = divGalleryItemHelper.getView().getLayoutManager();
                if (layoutManager2 != null) {
                    layoutManager2.requestLayout();
                }
                RecyclerView.LayoutManager layoutManager3 = divGalleryItemHelper.getView().getLayoutManager();
                viewFindViewByPosition = layoutManager3 != null ? layoutManager3.findViewByPosition(i3) : null;
                if (viewFindViewByPosition != null) {
                    break;
                } else {
                    divGalleryItemHelper.getView().scrollBy(divGalleryItemHelper.getView().getWidth(), divGalleryItemHelper.getView().getHeight());
                }
            }
            if (viewFindViewByPosition != null) {
                int i6 = WhenMappings.f133664a[scrollPosition.ordinal()];
                if (i6 == 1) {
                    int[] iArr = {0, 0};
                    int[] iArr2 = {0, 0};
                    divGalleryItemHelper.getView().getLocationOnScreen(iArr2);
                    viewFindViewByPosition.getLocationOnScreen(iArr);
                    divGalleryItemHelper.getView().scrollBy(((viewFindViewByPosition.getWidth() - divGalleryItemHelper.getView().getWidth()) / 2) + (iArr[0] - iArr2[0]), ((viewFindViewByPosition.getHeight() - divGalleryItemHelper.getView().getHeight()) / 2) + (iArr[1] - iArr2[1]));
                    return;
                }
                if (i6 != 2) {
                    return;
                }
                int iMo39973g = orientationHelperM39968b.mo39973g(viewFindViewByPosition) - i4;
                ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
                int iM27761b = iMo39973g + (layoutParams instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.m27761b((ViewGroup.MarginLayoutParams) layoutParams) : 0);
                if (divGalleryItemHelper.getView().getClipToPadding()) {
                    iM27761b -= orientationHelperM39968b.mo39980n();
                }
                divGalleryItemHelper.getView().scrollBy(iM27761b, iM27761b);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: m */
        public static void m122066m(DivGalleryItemHelper divGalleryItemHelper, View child, boolean z2) {
            View view;
            BindingContext bindingContext;
            Intrinsics.m151744j(child, "child");
            int iMo39759x = divGalleryItemHelper.mo39759x(child);
            if (iMo39759x == -1) {
                return;
            }
            ViewGroup viewGroup = child instanceof ViewGroup ? (ViewGroup) child : null;
            if (viewGroup == null || (view = (View) SequencesKt.m157819v(ViewGroupKt.m28099b(viewGroup))) == 0) {
                return;
            }
            Div2View divView = divGalleryItemHelper.getBindingContext().getDivView();
            if (!z2) {
                DivItemBuilderResult divItemBuilderResultMo39754u = divGalleryItemHelper.mo39754u(iMo39759x);
                if (divItemBuilderResultMo39754u == null) {
                    return;
                }
                divView.getDiv2Component().mo120167F().m121172q(divGalleryItemHelper.getBindingContext().m120944c(divItemBuilderResultMo39754u.m123282d()), view, divItemBuilderResultMo39754u.m123281c());
                divView.m120990J(view, divItemBuilderResultMo39754u.m123281c());
                return;
            }
            Div divM121007u0 = divView.m121007u0(view);
            if (divM121007u0 == null) {
                return;
            }
            DivHolderView divHolderView = view instanceof DivHolderView ? (DivHolderView) view : null;
            if (divHolderView == null || (bindingContext = divHolderView.getBindingContext()) == null) {
                return;
            }
            divView.getDiv2Component().mo120167F().m121170m(bindingContext, view, divM121007u0);
            divView.m121010y0(view);
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ void m122067n(DivGalleryItemHelper divGalleryItemHelper, View view, int i3, int i4, int i5, int i6, boolean z2, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: _layoutDecoratedWithMargins");
            }
            divGalleryItemHelper.mo39735a(view, i3, i4, i5, i6, (i7 & 32) != 0 ? false : z2);
        }

        /* JADX INFO: renamed from: o */
        public static /* synthetic */ void m122068o(DivGalleryItemHelper divGalleryItemHelper, int i3, ScrollPosition scrollPosition, int i4, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: instantScroll");
            }
            if ((i5 & 2) != 0) {
                scrollPosition = ScrollPosition.DEFAULT;
            }
            if ((i5 & 4) != 0) {
                i4 = 0;
            }
            divGalleryItemHelper.mo39733B(i3, scrollPosition, i4);
        }

        /* JADX INFO: renamed from: p */
        public static /* synthetic */ void m122069p(DivGalleryItemHelper divGalleryItemHelper, View view, boolean z2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackVisibilityAction");
            }
            if ((i3 & 2) != 0) {
                z2 = false;
            }
            divGalleryItemHelper.mo39739i(view, z2);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u0007*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u0007*\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/gallery/DivGalleryItemHelper$Companion;", "", "<init>", "()V", "", "totalSpace", "decoratedMeasurement", "Lcom/yandex/div2/DivGallery$CrossContentAlignment;", "crossContentAlignment", "f", "(IILcom/yandex/div2/DivGallery$CrossContentAlignment;)I", "Lcom/yandex/div2/DivAlignmentHorizontal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivAlignmentHorizontal;)Lcom/yandex/div2/DivGallery$CrossContentAlignment;", "Lcom/yandex/div2/DivAlignmentVertical;", "e", "(Lcom/yandex/div2/DivAlignmentVertical;)Lcom/yandex/div2/DivGallery$CrossContentAlignment;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f133660a = new Companion();

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f133661a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f133662b;

            /* JADX INFO: renamed from: c */
            public static final /* synthetic */ int[] f133663c;

            static {
                int[] iArr = new int[DivGallery.CrossContentAlignment.values().length];
                try {
                    iArr[DivGallery.CrossContentAlignment.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DivGallery.CrossContentAlignment.CENTER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DivGallery.CrossContentAlignment.END.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f133661a = iArr;
                int[] iArr2 = new int[DivAlignmentHorizontal.values().length];
                try {
                    iArr2[DivAlignmentHorizontal.LEFT.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[DivAlignmentHorizontal.CENTER.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[DivAlignmentHorizontal.RIGHT.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[DivAlignmentHorizontal.START.ordinal()] = 4;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[DivAlignmentHorizontal.END.ordinal()] = 5;
                } catch (NoSuchFieldError unused8) {
                }
                f133662b = iArr2;
                int[] iArr3 = new int[DivAlignmentVertical.values().length];
                try {
                    iArr3[DivAlignmentVertical.TOP.ordinal()] = 1;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr3[DivAlignmentVertical.BASELINE.ordinal()] = 2;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr3[DivAlignmentVertical.CENTER.ordinal()] = 3;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr3[DivAlignmentVertical.BOTTOM.ordinal()] = 4;
                } catch (NoSuchFieldError unused12) {
                }
                f133663c = iArr3;
            }
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final DivGallery.CrossContentAlignment m122073d(DivAlignmentHorizontal divAlignmentHorizontal) {
            int i3 = WhenMappings.f133662b[divAlignmentHorizontal.ordinal()];
            if (i3 == 1) {
                return DivGallery.CrossContentAlignment.START;
            }
            if (i3 == 2) {
                return DivGallery.CrossContentAlignment.CENTER;
            }
            if (i3 == 3) {
                return DivGallery.CrossContentAlignment.END;
            }
            if (i3 == 4) {
                return DivGallery.CrossContentAlignment.START;
            }
            if (i3 == 5) {
                return DivGallery.CrossContentAlignment.END;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final DivGallery.CrossContentAlignment m122074e(DivAlignmentVertical divAlignmentVertical) {
            int i3 = WhenMappings.f133663c[divAlignmentVertical.ordinal()];
            if (i3 == 1 || i3 == 2) {
                return DivGallery.CrossContentAlignment.START;
            }
            if (i3 == 3) {
                return DivGallery.CrossContentAlignment.CENTER;
            }
            if (i3 == 4) {
                return DivGallery.CrossContentAlignment.END;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final int m122075f(int totalSpace, int decoratedMeasurement, DivGallery.CrossContentAlignment crossContentAlignment) {
            int i3 = totalSpace - decoratedMeasurement;
            int i4 = WhenMappings.f133661a[crossContentAlignment.ordinal()];
            if (i4 == 1) {
                return 0;
            }
            if (i4 == 2) {
                return i3 / 2;
            }
            if (i4 == 3) {
                return i3;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f133664a;

        static {
            int[] iArr = new int[ScrollPosition.values().length];
            try {
                iArr[ScrollPosition.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScrollPosition.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f133664a = iArr;
        }
    }

    /* JADX INFO: renamed from: B */
    void mo39733B(int position, ScrollPosition scrollPosition, int offset);

    /* JADX INFO: renamed from: C */
    int mo39734C();

    /* JADX INFO: renamed from: a */
    void mo39735a(View child, int left, int top, int right, int bottom, boolean isRelayoutingChildren);

    /* JADX INFO: renamed from: d */
    int mo39736d();

    /* JADX INFO: renamed from: e */
    void mo39737e(int position, ScrollPosition scrollPosition);

    /* JADX INFO: renamed from: g */
    void mo39738g(int position, int offset, ScrollPosition scrollPosition);

    BindingContext getBindingContext();

    DivGallery getDiv();

    RecyclerView getView();

    /* JADX INFO: renamed from: i */
    void mo39739i(View child, boolean clear);

    /* JADX INFO: renamed from: l */
    int mo39741l();

    /* JADX INFO: renamed from: n */
    int mo39744n();

    /* JADX INFO: renamed from: q */
    void mo39748q(View child, int left, int top, int right, int bottom);

    /* JADX INFO: renamed from: t */
    RecyclerView.LayoutManager mo39752t();

    /* JADX INFO: renamed from: u */
    DivItemBuilderResult mo39754u(int position);

    /* JADX INFO: renamed from: v */
    View mo39756v(int index);

    /* JADX INFO: renamed from: w */
    int mo39758w();

    /* JADX INFO: renamed from: x */
    int mo39759x(View child);

    /* JADX INFO: renamed from: y */
    Set mo39760y();
}
