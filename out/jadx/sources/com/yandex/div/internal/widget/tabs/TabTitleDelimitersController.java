package com.yandex.div.internal.widget.tabs;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J%\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0016\u0010!\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0014\u0010$\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010#¨\u0006%"}, m150671d2 = {"Lcom/yandex/div/internal/widget/tabs/TabTitleDelimitersController;", "", "Landroid/content/Context;", "context", "Lcom/yandex/div/internal/widget/tabs/BaseIndicatorTabLayout$OvalIndicators;", "indicators", "<init>", "(Landroid/content/Context;Lcom/yandex/div/internal/widget/tabs/BaseIndicatorTabLayout$OvalIndicators;)V", "", "a", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroid/view/View;", "", "index", "e", "(I)V", "f", "Landroid/graphics/Bitmap;", "bitmap", "width", "height", "g", "(Landroid/graphics/Bitmap;II)V", "Landroid/content/Context;", "Lcom/yandex/div/internal/widget/tabs/BaseIndicatorTabLayout$OvalIndicators;", "c", "Landroid/graphics/Bitmap;", "tabDelimiterBitmap", "I", "tabDelimiterHeight", "tabDelimiterWidth", "", "()Z", "hasTabDelimiters", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class TabTitleDelimitersController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BaseIndicatorTabLayout.OvalIndicators indicators;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Bitmap tabDelimiterBitmap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int tabDelimiterHeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int tabDelimiterWidth;

    public TabTitleDelimitersController(Context context, BaseIndicatorTabLayout.OvalIndicators indicators) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(indicators, "indicators");
        this.context = context;
        this.indicators = indicators;
    }

    /* JADX INFO: renamed from: a */
    private final void m124112a() {
        m124115d();
        if (m124114c()) {
            int childCount = this.indicators.getChildCount();
            for (int i3 = 1; i3 < childCount; i3++) {
                this.indicators.addView(m124113b(), (i3 * 2) - 1);
            }
            this.indicators.m124078s(true);
        }
    }

    /* JADX INFO: renamed from: b */
    private final View m124113b() {
        ImageView imageView = new ImageView(this.context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.tabDelimiterWidth, this.tabDelimiterHeight);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView.setImageBitmap(this.tabDelimiterBitmap);
        return imageView;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m124114c() {
        return this.tabDelimiterBitmap != null;
    }

    /* JADX INFO: renamed from: d */
    private final void m124115d() {
        if (this.indicators.m124076l()) {
            for (int childCount = this.indicators.getChildCount() - 1; childCount > 0; childCount -= 2) {
                this.indicators.removeViewAt(childCount);
            }
        }
        this.indicators.m124078s(false);
    }

    /* JADX INFO: renamed from: e */
    public final void m124116e(int index) {
        if (m124114c() && this.indicators.getChildCount() != 1) {
            if (index == 0) {
                this.indicators.addView(m124113b(), 1);
            } else {
                this.indicators.addView(m124113b(), index);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m124117f(int index) {
        if (m124114c() && this.indicators.getChildCount() != 0) {
            if (index == 0) {
                this.indicators.removeViewAt(0);
            } else {
                this.indicators.removeViewAt(index - 1);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m124118g(Bitmap bitmap, int width, int height) {
        Intrinsics.m151744j(bitmap, "bitmap");
        this.tabDelimiterBitmap = bitmap;
        this.tabDelimiterHeight = height;
        this.tabDelimiterWidth = width;
        m124112a();
    }
}
