package com.afollestad.materialdialogs.utils;

import android.graphics.Typeface;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt;
import com.afollestad.materialdialogs.checkbox.DialogCheckboxExtKt;
import com.afollestad.materialdialogs.internal.main.DialogLayout;
import com.afollestad.materialdialogs.internal.message.DialogContentLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aS\u0010\u0013\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0003\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0015\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\b¨\u0006\u0016"}, m150671d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "", "showTop", "showBottom", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/afollestad/materialdialogs/MaterialDialog;ZZ)V", "e", "(Lcom/afollestad/materialdialogs/MaterialDialog;)V", "Landroid/widget/TextView;", "textView", "", "textRes", "", "text", "fallback", "Landroid/graphics/Typeface;", "typeface", "textColor", "c", "(Lcom/afollestad/materialdialogs/MaterialDialog;Landroid/widget/TextView;Ljava/lang/Integer;Ljava/lang/CharSequence;ILandroid/graphics/Typeface;Ljava/lang/Integer;)V", "a", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class DialogsKt {
    /* JADX INFO: renamed from: a */
    public static final void m43524a(MaterialDialog hideKeyboard) {
        Intrinsics.m151745k(hideKeyboard, "$this$hideKeyboard");
        Object systemService = hideKeyboard.getWindowContext().getSystemService("input_method");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        }
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View currentFocus = hideKeyboard.getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : hideKeyboard.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: b */
    public static final void m43525b(MaterialDialog invalidateDividers, boolean z2, boolean z3) {
        Intrinsics.m151745k(invalidateDividers, "$this$invalidateDividers");
        invalidateDividers.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().m43498e(z2, z3);
    }

    /* JADX INFO: renamed from: c */
    public static final void m43526c(MaterialDialog populateText, TextView textView, Integer num, CharSequence charSequence, int i3, Typeface typeface, Integer num2) {
        Intrinsics.m151745k(populateText, "$this$populateText");
        Intrinsics.m151745k(textView, "textView");
        if (charSequence == null) {
            charSequence = MDUtil.m43538u(MDUtil.f50860a, populateText, num, Integer.valueOf(i3), false, 8, null);
        }
        if (charSequence == null) {
            textView.setVisibility(8);
            return;
        }
        Object parent = textView.getParent();
        if (parent == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
        ((View) parent).setVisibility(0);
        textView.setVisibility(0);
        textView.setText(charSequence);
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        MDUtil.m43535j(MDUtil.f50860a, textView, populateText.getWindowContext(), num2, null, 4, null);
    }

    /* JADX INFO: renamed from: e */
    public static final void m43528e(MaterialDialog preShow) {
        Intrinsics.m151745k(preShow, "$this$preShow");
        Object obj = preShow.getConfig().get("md.custom_view_no_vertical_padding");
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        boolean zM151739e = Intrinsics.m151739e((Boolean) obj, Boolean.TRUE);
        DialogCallbackExtKt.m43433a(preShow.getPreShowListeners(), preShow);
        DialogLayout view = preShow.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String();
        if (view.getTitleLayout().m43504b() && !zM151739e) {
            view.getContentLayout().m43510d(view.getFrameMarginVertical(), view.getFrameMarginVertical());
        }
        if (ViewsKt.m43563e(DialogCheckboxExtKt.m43436a(preShow))) {
            DialogContentLayout.m43506e(view.getContentLayout(), 0, 0, 1, null);
        } else if (view.getContentLayout().m43509c()) {
            DialogContentLayout.m43507g(view.getContentLayout(), 0, view.getFrameMarginVerticalLess(), 1, null);
        }
    }
}
