package ru.yoomoney.sdk.gui.utils.extensions;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.TextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroid/widget/TextView;", "", "color", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/widget/TextView;I)V", "", "value", "a", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmName
public final class TextViewExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m166268a(TextView textView, CharSequence charSequence) {
        Intrinsics.m151744j(textView, "<this>");
        textView.setText(charSequence);
        ViewExtensions.m166278h(textView, !(charSequence == null || charSequence.length() == 0));
    }

    /* JADX INFO: renamed from: b */
    public static final void m166269b(TextView textView, int i3) {
        Intrinsics.m151744j(textView, "<this>");
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.m151743i(compoundDrawables, "compoundDrawables");
        for (Drawable it : compoundDrawables) {
            if (it instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) it;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i4 = 0; i4 < numberOfLayers; i4++) {
                    Drawable drawable = layerDrawable.getDrawable(i4);
                    Intrinsics.m151743i(drawable, "it.getDrawable(i)");
                    DrawableExtensions.m166259a(drawable, i3);
                }
            } else if (it != null) {
                Intrinsics.m151743i(it, "it");
                DrawableExtensions.m166259a(it, i3);
            }
        }
    }
}
