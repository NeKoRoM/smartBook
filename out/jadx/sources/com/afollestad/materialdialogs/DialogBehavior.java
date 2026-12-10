package com.afollestad.materialdialogs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import com.afollestad.materialdialogs.internal.main.DialogLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000fH&¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00132\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010 \u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00132\b\b\u0001\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0002H&¢\u0006\u0004\b%\u0010&¨\u0006'"}, m150671d2 = {"Lcom/afollestad/materialdialogs/DialogBehavior;", "", "", "isDark", "", "a", "(Z)I", "Landroid/content/Context;", "creatingContext", "Landroid/view/Window;", "dialogWindow", "Landroid/view/LayoutInflater;", "layoutInflater", "Lcom/afollestad/materialdialogs/MaterialDialog;", "dialog", "Landroid/view/ViewGroup;", "e", "(Landroid/content/Context;Landroid/view/Window;Landroid/view/LayoutInflater;Lcom/afollestad/materialdialogs/MaterialDialog;)Landroid/view/ViewGroup;", "root", "Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/ViewGroup;)Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", "context", "window", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "maxWidth", "", "g", "(Landroid/content/Context;Landroid/view/Window;Lcom/afollestad/materialdialogs/internal/main/DialogLayout;Ljava/lang/Integer;)V", "color", "", "cornerRadius", "f", "(Lcom/afollestad/materialdialogs/internal/main/DialogLayout;IF)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/afollestad/materialdialogs/MaterialDialog;)V", "c", "onDismiss", "()Z", "core"}, m150672k = 1, m150673mv = {1, 4, 0})
public interface DialogBehavior {
    /* JADX INFO: renamed from: a */
    int mo43391a(boolean isDark);

    /* JADX INFO: renamed from: b */
    DialogLayout mo43392b(ViewGroup root);

    /* JADX INFO: renamed from: c */
    void mo43393c(MaterialDialog dialog);

    /* JADX INFO: renamed from: d */
    void mo43394d(MaterialDialog dialog);

    /* JADX INFO: renamed from: e */
    ViewGroup mo43395e(Context creatingContext, Window dialogWindow, LayoutInflater layoutInflater, MaterialDialog dialog);

    /* JADX INFO: renamed from: f */
    void mo43396f(DialogLayout view, int color, float cornerRadius);

    /* JADX INFO: renamed from: g */
    void mo43397g(Context context, Window window, DialogLayout view, Integer maxWidth);

    boolean onDismiss();
}
