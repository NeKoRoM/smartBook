package com.kursx.smartbook.shared;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.kursx.smartbook.shared.extensions.AndroidExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DisplayManager;", "", "<init>", "()V", "", "dp", "", "a", "(D)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(F)F", "", "visible", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "text", "", "c", "(ZLandroid/view/View;Ljava/lang/String;)V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DisplayManager {

    /* JADX INFO: renamed from: a */
    public static final DisplayManager f117298a = new DisplayManager();

    private DisplayManager() {
    }

    /* JADX INFO: renamed from: a */
    public final int m108239a(double dp) {
        return AndroidExtensionsKt.m108709a(dp);
    }

    /* JADX INFO: renamed from: b */
    public final int m108240b(int dp) {
        return AndroidExtensionsKt.m108711c(dp);
    }

    /* JADX INFO: renamed from: c */
    public final void m108241c(boolean visible, View view, String text) {
        Intrinsics.m151744j(view, "view");
        view.setVisibility(visible ? 0 : 8);
        if (text != null) {
            ((TextView) view).setText(text);
        }
    }

    /* JADX INFO: renamed from: d */
    public final float m108242d(float dp) {
        return TypedValue.applyDimension(2, dp, Resources.getSystem().getDisplayMetrics());
    }
}
