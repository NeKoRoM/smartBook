package com.afollestad.materialdialogs.customview;

import android.view.View;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001aQ\u0010\f\u001a\u00020\u0000*\u00020\u00002\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "Landroid/view/View;", "c", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Landroid/view/View;", "", "viewRes", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "scrollable", "noVerticalPadding", "horizontalPadding", "dialogWrapContent", "a", "(Lcom/afollestad/materialdialogs/MaterialDialog;Ljava/lang/Integer;Landroid/view/View;ZZZZ)Lcom/afollestad/materialdialogs/MaterialDialog;", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class DialogCustomViewExtKt {
    /* JADX INFO: renamed from: a */
    public static final MaterialDialog m43437a(final MaterialDialog customView, Integer num, View view, boolean z2, boolean z3, boolean z4, final boolean z5) {
        Intrinsics.m151745k(customView, "$this$customView");
        MDUtil mDUtil = MDUtil.f50860a;
        mDUtil.m43541b("customView", view, num);
        customView.getConfig().put("md.custom_view_no_vertical_padding", Boolean.valueOf(z3));
        if (z5) {
            MaterialDialog.m43399m(customView, null, 0, 1, null);
        }
        View viewM43508b = customView.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().getContentLayout().m43508b(num, view, z2, z3, z4);
        if (z5) {
            mDUtil.m43558y(viewM43508b, new Function1<View, Unit>() { // from class: com.afollestad.materialdialogs.customview.DialogCustomViewExtKt$customView$$inlined$also$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m43440b(View receiver) {
                    Intrinsics.m151745k(receiver, "$receiver");
                    MaterialDialog.m43399m(customView, null, Integer.valueOf(receiver.getMeasuredWidth()), 1, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m43440b((View) obj);
                    return Unit.f175455a;
                }
            });
        }
        return customView;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ MaterialDialog m43438b(MaterialDialog materialDialog, Integer num, View view, boolean z2, boolean z3, boolean z4, boolean z5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 2) != 0) {
            view = null;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        if ((i3 & 8) != 0) {
            z3 = false;
        }
        if ((i3 & 16) != 0) {
            z4 = false;
        }
        if ((i3 & 32) != 0) {
            z5 = false;
        }
        return m43437a(materialDialog, num, view, z2, z3, z4, z5);
    }

    /* JADX INFO: renamed from: c */
    public static final View m43439c(MaterialDialog getCustomView) {
        Intrinsics.m151745k(getCustomView, "$this$getCustomView");
        View customView = getCustomView.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().getContentLayout().getCustomView();
        if (customView != null) {
            return customView;
        }
        throw new IllegalStateException("You have not setup this dialog as a customView dialog.");
    }
}
