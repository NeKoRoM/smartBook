package com.kursx.smartbook.shared;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.viewbinding.ViewBinding;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0002\u0010\u0007\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/shared/Dialog;", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "S", "()Landroidx/viewbinding/ViewBinding;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/viewbinding/ViewBinding;", "U", "(Landroidx/viewbinding/ViewBinding;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class Dialog<T extends ViewBinding> extends DialogFragment {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    protected ViewBinding view;

    /* JADX INFO: renamed from: S */
    public abstract ViewBinding m108224S();

    /* JADX INFO: renamed from: T */
    protected final ViewBinding m108225T() {
        ViewBinding viewBinding = this.view;
        if (viewBinding != null) {
            return viewBinding;
        }
        Intrinsics.m151734B(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        return null;
    }

    /* JADX INFO: renamed from: U */
    protected final void m108226U(ViewBinding viewBinding) {
        Intrinsics.m151744j(viewBinding, "<set-?>");
        this.view = viewBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        m108226U(m108224S());
        View root = m108225T().getRoot();
        Intrinsics.m151743i(root, "getRoot(...)");
        return root;
    }
}
