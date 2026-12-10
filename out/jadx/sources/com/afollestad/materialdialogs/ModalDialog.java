package com.afollestad.materialdialogs;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.internal.button.DialogActionButton;
import com.afollestad.materialdialogs.internal.main.DialogLayout;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.afollestad.materialdialogs.utils.ViewsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00152\b\b\u0001\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010(¨\u0006)"}, m150671d2 = {"Lcom/afollestad/materialdialogs/ModalDialog;", "Lcom/afollestad/materialdialogs/DialogBehavior;", "<init>", "()V", "", "isDark", "", "a", "(Z)I", "Landroid/content/Context;", "creatingContext", "Landroid/view/Window;", "dialogWindow", "Landroid/view/LayoutInflater;", "layoutInflater", "Lcom/afollestad/materialdialogs/MaterialDialog;", "dialog", "Landroid/view/ViewGroup;", "e", "(Landroid/content/Context;Landroid/view/Window;Landroid/view/LayoutInflater;Lcom/afollestad/materialdialogs/MaterialDialog;)Landroid/view/ViewGroup;", "root", "Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/ViewGroup;)Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", "context", "window", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "maxWidth", "", "g", "(Landroid/content/Context;Landroid/view/Window;Lcom/afollestad/materialdialogs/internal/main/DialogLayout;Ljava/lang/Integer;)V", "color", "", "cornerRadius", "f", "(Lcom/afollestad/materialdialogs/internal/main/DialogLayout;IF)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/afollestad/materialdialogs/MaterialDialog;)V", "c", "onDismiss", "()Z", "core"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class ModalDialog implements DialogBehavior {

    /* JADX INFO: renamed from: a */
    public static final ModalDialog f50544a = new ModalDialog();

    private ModalDialog() {
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    /* JADX INFO: renamed from: a */
    public int mo43391a(boolean isDark) {
        return isDark ? R.style.f50603a : R.style.f50604b;
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    /* JADX INFO: renamed from: b */
    public DialogLayout mo43392b(ViewGroup root) {
        Intrinsics.m151745k(root, "root");
        return (DialogLayout) root;
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    /* JADX INFO: renamed from: c */
    public void mo43393c(MaterialDialog dialog) {
        Intrinsics.m151745k(dialog, "dialog");
        final DialogActionButton dialogActionButtonM43429a = DialogActionExtKt.m43429a(dialog, WhichButton.NEGATIVE);
        if (ViewsKt.m43563e(dialogActionButtonM43429a)) {
            dialogActionButtonM43429a.post(new Runnable() { // from class: com.afollestad.materialdialogs.ModalDialog$onPostShow$1
                @Override // java.lang.Runnable
                public final void run() {
                    dialogActionButtonM43429a.requestFocus();
                }
            });
            return;
        }
        final DialogActionButton dialogActionButtonM43429a2 = DialogActionExtKt.m43429a(dialog, WhichButton.POSITIVE);
        if (ViewsKt.m43563e(dialogActionButtonM43429a2)) {
            dialogActionButtonM43429a2.post(new Runnable() { // from class: com.afollestad.materialdialogs.ModalDialog$onPostShow$2
                @Override // java.lang.Runnable
                public final void run() {
                    dialogActionButtonM43429a2.requestFocus();
                }
            });
        }
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    /* JADX INFO: renamed from: d */
    public void mo43394d(MaterialDialog dialog) {
        Intrinsics.m151745k(dialog, "dialog");
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    /* JADX INFO: renamed from: e */
    public ViewGroup mo43395e(Context creatingContext, Window dialogWindow, LayoutInflater layoutInflater, MaterialDialog dialog) {
        Intrinsics.m151745k(creatingContext, "creatingContext");
        Intrinsics.m151745k(dialogWindow, "dialogWindow");
        Intrinsics.m151745k(layoutInflater, "layoutInflater");
        Intrinsics.m151745k(dialog, "dialog");
        View viewInflate = layoutInflater.inflate(R.layout.f50597a, (ViewGroup) null, false);
        if (viewInflate != null) {
            return (ViewGroup) viewInflate;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    /* JADX INFO: renamed from: f */
    public void mo43396f(DialogLayout view, int color, float cornerRadius) {
        Intrinsics.m151745k(view, "view");
        view.setCornerRadii(new float[]{cornerRadius, cornerRadius, cornerRadius, cornerRadius, 0.0f, 0.0f, 0.0f, 0.0f});
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(cornerRadius);
        gradientDrawable.setColor(color);
        view.setBackground(gradientDrawable);
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    /* JADX INFO: renamed from: g */
    public void mo43397g(Context context, Window window, DialogLayout view, Integer maxWidth) {
        Intrinsics.m151745k(context, "context");
        Intrinsics.m151745k(window, "window");
        Intrinsics.m151745k(view, "view");
        if (maxWidth != null && maxWidth.intValue() == 0) {
            return;
        }
        window.setSoftInputMode(16);
        WindowManager windowManager = window.getWindowManager();
        if (windowManager != null) {
            Resources resources = context.getResources();
            Pair pairM43544e = MDUtil.f50860a.m43544e(windowManager);
            int iIntValue = ((Number) pairM43544e.getFirst()).intValue();
            view.setMaxHeight(((Number) pairM43544e.getSecond()).intValue() - (resources.getDimensionPixelSize(R.dimen.f50582n) * 2));
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = Math.min(maxWidth != null ? maxWidth.intValue() : resources.getDimensionPixelSize(R.dimen.f50580l), iIntValue - (resources.getDimensionPixelSize(R.dimen.f50579k) * 2));
            window.setAttributes(layoutParams);
        }
    }

    @Override // com.afollestad.materialdialogs.DialogBehavior
    public boolean onDismiss() {
        return false;
    }
}
