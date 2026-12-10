package com.afollestad.materialdialogs.utils;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0000*\u00020\u0007*\u00028\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\b\"\b\b\u0000\u0010\u0000*\u00020\u0007*\u00028\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\n\u001a\u001d\u0010\f\u001a\u00020\b\"\b\b\u0000\u0010\u0000*\u00020\u0007*\u00028\u0000H\u0000¢\u0006\u0004\b\f\u0010\n\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\u000e*\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroid/view/ViewGroup;", "", "res", "root", "a", "(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;)Ljava/lang/Object;", "Landroid/view/View;", "", "e", "(Landroid/view/View;)Z", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/TextView;", "", "g", "(Landroid/widget/TextView;)V", "f", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class ViewsKt {
    /* JADX INFO: renamed from: a */
    public static final Object m43559a(ViewGroup inflate, int i3, ViewGroup viewGroup) {
        Intrinsics.m151745k(inflate, "$this$inflate");
        return LayoutInflater.from(inflate.getContext()).inflate(i3, viewGroup, false);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m43560b(ViewGroup viewGroup, int i3, ViewGroup viewGroup2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            viewGroup2 = viewGroup;
        }
        return m43559a(viewGroup, i3, viewGroup2);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m43561c(View isNotVisible) {
        Intrinsics.m151745k(isNotVisible, "$this$isNotVisible");
        return !m43563e(isNotVisible);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m43562d(View isRtl) {
        Intrinsics.m151745k(isRtl, "$this$isRtl");
        Resources resources = isRtl.getResources();
        Intrinsics.m151740f(resources, "resources");
        Configuration configuration = resources.getConfiguration();
        Intrinsics.m151740f(configuration, "resources.configuration");
        return configuration.getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m43563e(View isVisible) {
        Intrinsics.m151745k(isVisible, "$this$isVisible");
        if (isVisible instanceof Button) {
            Button button = (Button) isVisible;
            if (button.getVisibility() != 0) {
                return false;
            }
            CharSequence text = button.getText();
            Intrinsics.m151740f(text, "this.text");
            if (StringsKt.m158041n0(StringsKt.m158044o1(text))) {
                return false;
            }
        } else if (isVisible.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static final void m43564f(TextView setGravityEndCompat) {
        Intrinsics.m151745k(setGravityEndCompat, "$this$setGravityEndCompat");
        setGravityEndCompat.setTextAlignment(6);
        setGravityEndCompat.setGravity(8388629);
    }

    /* JADX INFO: renamed from: g */
    public static final void m43565g(TextView setGravityStartCompat) {
        Intrinsics.m151745k(setGravityStartCompat, "$this$setGravityStartCompat");
        setGravityStartCompat.setTextAlignment(5);
        setGravityStartCompat.setGravity(8388627);
    }
}
