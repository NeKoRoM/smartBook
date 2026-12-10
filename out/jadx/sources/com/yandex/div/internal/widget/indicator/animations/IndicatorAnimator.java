package com.yandex.div.internal.widget.indicator.animations;

import android.graphics.RectF;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.widget.indicator.IndicatorParams;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\fJ1\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\u0005J\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010!ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\"À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/animations/IndicatorAnimator;", "", "", C14170v8.h.f104147L, "j", "(I)I", "", "positionOffset", "", "i", "(IF)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "spaceBetweenCenters", "a", "(F)V", "width", "e", "count", "c", "xOffset", "yOffset", "viewportWidth", "", "isLayoutRtl", "Landroid/graphics/RectF;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFFZ)Landroid/graphics/RectF;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "g", "(I)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "h", "f", "(I)F", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface IndicatorAnimator {
    /* JADX INFO: renamed from: a */
    void mo123846a(float spaceBetweenCenters);

    /* JADX INFO: renamed from: b */
    void mo123847b(int position);

    /* JADX INFO: renamed from: c */
    void mo123848c(int count);

    /* JADX INFO: renamed from: d */
    RectF mo123849d(float xOffset, float yOffset, float viewportWidth, boolean isLayoutRtl);

    /* JADX INFO: renamed from: e */
    void mo123850e(float width);

    /* JADX INFO: renamed from: f */
    float mo123851f(int position);

    /* JADX INFO: renamed from: g */
    IndicatorParams.ItemSize mo123852g(int position);

    /* JADX INFO: renamed from: h */
    int mo123853h(int position);

    /* JADX INFO: renamed from: i */
    void mo123854i(int position, float positionOffset);

    /* JADX INFO: renamed from: j */
    int mo123855j(int position);
}
