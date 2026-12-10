package com.yandex.div.core.widget;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.PublicApi;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000eH&¢\u0006\u0004\b\u0015\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/widget/DivViewDelegate;", "", "Landroid/graphics/drawable/Drawable;", "who", "", "a", "(Landroid/graphics/drawable/Drawable;)V", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE, "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "Landroid/view/View;", "changedView", "", "visibility", "", "onVisibilityChanged", "(Landroid/view/View;I)Z", "onAttachedToWindow", "()V", "onDetachedFromWindow", "autoScale", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Z)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface DivViewDelegate {
    /* JADX INFO: renamed from: a */
    void m122581a(Drawable who);

    /* JADX INFO: renamed from: b */
    void m122582b(boolean autoScale);

    Drawable invalidateDrawable(Drawable dr);

    void onAttachedToWindow();

    void onDetachedFromWindow();

    boolean onVisibilityChanged(View changedView, int visibility);
}
