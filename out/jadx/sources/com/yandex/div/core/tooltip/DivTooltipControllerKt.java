package com.yandex.div.core.tooltip;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.mbridge.msdk.MBridgeConstans;
import com.yandex.div.R;
import com.yandex.div.core.util.SafePopupWindow;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivDimension;
import com.yandex.div2.DivPoint;
import com.yandex.div2.DivTooltip;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a*\u0096\u0001\b\u0000\u0010\"\"G\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\b0\u001b2G\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\b0\u001b¨\u0006#"}, m150671d2 = {"", "tooltipId", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lkotlin/Pair;", "Lcom/yandex/div2/DivTooltip;", "g", "(Ljava/lang/String;Landroid/view/View;)Lkotlin/Pair;", "Lcom/yandex/div/core/util/SafePopupWindow;", "", "j", "(Lcom/yandex/div/core/util/SafePopupWindow;)V", "", "i", "(Landroid/view/View;)Z", "popupView", "anchor", "divTooltip", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Landroid/graphics/Point;", "f", "(Landroid/view/View;Landroid/view/View;Lcom/yandex/div2/DivTooltip;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroid/graphics/Point;", "Lcom/yandex/div/core/view2/Div2View;", "Landroid/graphics/Rect;", "h", "(Lcom/yandex/div/core/view2/Div2View;)Landroid/graphics/Rect;", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "contentView", "", "width", "height", "CreatePopupCall", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivTooltipControllerKt {

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132351a;

        static {
            int[] iArr = new int[DivTooltip.Position.values().length];
            try {
                iArr[DivTooltip.Position.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivTooltip.Position.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivTooltip.Position.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DivTooltip.Position.TOP_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DivTooltip.Position.RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DivTooltip.Position.BOTTOM_RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DivTooltip.Position.TOP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DivTooltip.Position.BOTTOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[DivTooltip.Position.CENTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f132351a = iArr;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final Point m120699f(View popupView, View anchor, DivTooltip divTooltip, ExpressionResolver resolver) {
        int width;
        int height;
        int iM121318D0;
        DivDimension divDimension;
        DivDimension divDimension2;
        Intrinsics.m151744j(popupView, "popupView");
        Intrinsics.m151744j(anchor, "anchor");
        Intrinsics.m151744j(divTooltip, "divTooltip");
        Intrinsics.m151744j(resolver, "resolver");
        int[] iArr = new int[2];
        anchor.getLocationInWindow(iArr);
        int iM121318D1 = 0;
        Point point = new Point(iArr[0], iArr[1]);
        DivTooltip.Position position = (DivTooltip.Position) divTooltip.com.ironsource.v8.h.L java.lang.String.mo124184c(resolver);
        int i3 = point.x;
        int[] iArr2 = WhenMappings.f132351a;
        switch (iArr2[position.ordinal()]) {
            case 1:
            case 2:
            case 3:
                width = -popupView.getWidth();
                break;
            case 4:
            case 5:
            case 6:
                width = anchor.getWidth();
                break;
            case 7:
            case 8:
            case 9:
                width = (anchor.getWidth() / 2) - (popupView.getWidth() / 2);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        point.x = i3 + width;
        int i4 = point.y;
        switch (iArr2[position.ordinal()]) {
            case 1:
            case 5:
            case 9:
                height = (anchor.getHeight() / 2) - (popupView.getHeight() / 2);
                break;
            case 2:
            case 4:
            case 7:
                height = -popupView.getHeight();
                break;
            case 3:
            case 6:
            case 8:
                height = anchor.getHeight();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        point.y = i4 + height;
        DisplayMetrics displayMetrics = anchor.getResources().getDisplayMetrics();
        int i5 = point.x;
        DivPoint divPoint = divTooltip.offset;
        if (divPoint == null || (divDimension2 = divPoint.x) == null) {
            iM121318D0 = 0;
        } else {
            Intrinsics.m151743i(displayMetrics, "displayMetrics");
            iM121318D0 = BaseDivViewExtensionsKt.m121318D0(divDimension2, displayMetrics, resolver);
        }
        point.x = i5 + iM121318D0;
        int i6 = point.y;
        DivPoint divPoint2 = divTooltip.offset;
        if (divPoint2 != null && (divDimension = divPoint2.y) != null) {
            Intrinsics.m151743i(displayMetrics, "displayMetrics");
            iM121318D1 = BaseDivViewExtensionsKt.m121318D0(divDimension, displayMetrics, resolver);
        }
        point.y = i6 + iM121318D1;
        return point;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Pair m120700g(String str, View view) {
        Object tag = view.getTag(R.id.f131631r);
        List<DivTooltip> list = tag instanceof List ? (List) tag : null;
        if (list != null) {
            for (DivTooltip divTooltip : list) {
                if (Intrinsics.m151739e(divTooltip.id, str)) {
                    return TuplesKt.m150704a(divTooltip, view);
                }
            }
        }
        if (view instanceof ViewGroup) {
            Iterator f180295a = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a.hasNext()) {
                Pair pairM120700g = m120700g(str, (View) f180295a.next());
                if (pairM120700g != null) {
                    return pairM120700g;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Rect m120701h(Div2View div2View) {
        Rect rect = new Rect();
        div2View.getWindowVisibleDisplayFrame(rect);
        return rect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m120702i(View view) {
        return view.isAttachedToWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m120703j(final SafePopupWindow safePopupWindow) {
        safePopupWindow.setOutsideTouchable(true);
        safePopupWindow.setTouchInterceptor(new View.OnTouchListener() { // from class: com.yandex.div.core.tooltip.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return DivTooltipControllerKt.m120704k(safePopupWindow, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m120704k(SafePopupWindow this_setDismissOnTouchOutside, View view, MotionEvent motionEvent) {
        Intrinsics.m151744j(this_setDismissOnTouchOutside, "$this_setDismissOnTouchOutside");
        if (motionEvent.getAction() != 4) {
            return false;
        }
        this_setDismissOnTouchOutside.dismiss();
        return true;
    }
}
