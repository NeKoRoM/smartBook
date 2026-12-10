package com.afollestad.materialdialogs.actions;

import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.internal.button.DialogActionButton;
import com.afollestad.materialdialogs.internal.button.DialogActionButtonLayout;
import com.afollestad.materialdialogs.utils.ViewsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "", "c", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Z", "Lcom/afollestad/materialdialogs/WhichButton;", "which", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/afollestad/materialdialogs/MaterialDialog;Lcom/afollestad/materialdialogs/WhichButton;)Z", "Lcom/afollestad/materialdialogs/internal/button/DialogActionButton;", "a", "(Lcom/afollestad/materialdialogs/MaterialDialog;Lcom/afollestad/materialdialogs/WhichButton;)Lcom/afollestad/materialdialogs/internal/button/DialogActionButton;", "enabled", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/afollestad/materialdialogs/MaterialDialog;Lcom/afollestad/materialdialogs/WhichButton;Z)V", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class DialogActionExtKt {
    /* JADX INFO: renamed from: a */
    public static final DialogActionButton m43429a(MaterialDialog getActionButton, WhichButton which) {
        DialogActionButton[] actionButtons;
        DialogActionButton dialogActionButton;
        Intrinsics.m151745k(getActionButton, "$this$getActionButton");
        Intrinsics.m151745k(which, "which");
        DialogActionButtonLayout buttonsLayout = getActionButton.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().getButtonsLayout();
        if (buttonsLayout == null || (actionButtons = buttonsLayout.getActionButtons()) == null || (dialogActionButton = actionButtons[which.getIndex()]) == null) {
            throw new IllegalStateException("The dialog does not have an attached buttons layout.");
        }
        return dialogActionButton;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m43430b(MaterialDialog hasActionButton, WhichButton which) {
        Intrinsics.m151745k(hasActionButton, "$this$hasActionButton");
        Intrinsics.m151745k(which, "which");
        return ViewsKt.m43563e(m43429a(hasActionButton, which));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m43431c(MaterialDialog hasActionButtons) {
        DialogActionButton[] visibleButtons;
        Intrinsics.m151745k(hasActionButtons, "$this$hasActionButtons");
        DialogActionButtonLayout buttonsLayout = hasActionButtons.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().getButtonsLayout();
        if (buttonsLayout == null || (visibleButtons = buttonsLayout.getVisibleButtons()) == null) {
            return false;
        }
        return !(visibleButtons.length == 0);
    }

    /* JADX INFO: renamed from: d */
    public static final void m43432d(MaterialDialog setActionButtonEnabled, WhichButton which, boolean z2) {
        Intrinsics.m151745k(setActionButtonEnabled, "$this$setActionButtonEnabled");
        Intrinsics.m151745k(which, "which");
        m43429a(setActionButtonEnabled, which).setEnabled(z2);
    }
}
