package com.yandex.div.internal.widget.indicator.animations;

import android.graphics.RectF;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.widget.indicator.IndicatorParams;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0010J/\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\tJ\u0017\u0010$\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010&R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u0016\u0010*\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010)R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u0014\u0010-\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010,R\u0016\u0010\u0011\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010)R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010)R\u0014\u00100\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010/¨\u00061"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/animations/WormIndicatorAnimator;", "Lcom/yandex/div/internal/widget/indicator/animations/IndicatorAnimator;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", "styleParams", "<init>", "(Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;)V", "", C14170v8.h.f104147L, "j", "(I)I", "", "positionOffset", "", "i", "(IF)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "spaceBetweenCenters", "a", "(F)V", "width", "e", "count", "c", "xOffset", "yOffset", "viewportWidth", "", "isLayoutRtl", "Landroid/graphics/RectF;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFFZ)Landroid/graphics/RectF;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "g", "(I)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "h", "f", "(I)F", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", "I", "selectedPosition", "F", "selectedPositionOffset", "itemsCount", "Landroid/graphics/RectF;", "itemRect", "itemWidthOverride", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "inactiveItemSizeWithBorders", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class WormIndicatorAnimator implements IndicatorAnimator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final IndicatorParams.Style styleParams;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int selectedPosition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float selectedPositionOffset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int itemsCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final RectF itemRect;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private float spaceBetweenCenters;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private float itemWidthOverride;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final IndicatorParams.ItemSize inactiveItemSizeWithBorders;

    public WormIndicatorAnimator(IndicatorParams.Style styleParams) {
        IndicatorParams.ItemSize itemSizeM123790d;
        Intrinsics.m151744j(styleParams, "styleParams");
        this.styleParams = styleParams;
        this.itemRect = new RectF();
        IndicatorParams.Shape inactiveShape = styleParams.getInactiveShape();
        if (inactiveShape instanceof IndicatorParams.Shape.Circle) {
            itemSizeM123790d = ((IndicatorParams.Shape.Circle) inactiveShape).mo123798d();
        } else {
            if (!(inactiveShape instanceof IndicatorParams.Shape.RoundedRect)) {
                throw new NoWhenBranchMatchedException();
            }
            IndicatorParams.Shape.RoundedRect roundedRect = (IndicatorParams.Shape.RoundedRect) inactiveShape;
            itemSizeM123790d = IndicatorParams.ItemSize.RoundedRect.m123790d(roundedRect.mo123798d(), roundedRect.mo123798d().getItemWidth() + roundedRect.getStrokeWidth(), roundedRect.mo123798d().getItemHeight() + roundedRect.getStrokeWidth(), 0.0f, 4, null);
        }
        this.inactiveItemSizeWithBorders = itemSizeM123790d;
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: a */
    public void mo123846a(float spaceBetweenCenters) {
        this.spaceBetweenCenters = spaceBetweenCenters;
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: b */
    public void mo123847b(int position) {
        this.selectedPosition = position;
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: c */
    public void mo123848c(int count) {
        this.itemsCount = count;
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: d */
    public RectF mo123849d(float xOffset, float yOffset, float viewportWidth, boolean isLayoutRtl) {
        float fM123787b = this.itemWidthOverride;
        if (fM123787b == 0.0f) {
            fM123787b = this.styleParams.getActiveShape().getItemSize().m123787b();
        }
        this.itemRect.top = yOffset - (this.styleParams.getActiveShape().getItemSize().m123786a() / 2.0f);
        if (isLayoutRtl) {
            float f3 = fM123787b / 2.0f;
            this.itemRect.right = (xOffset - RangesKt.m151902c((this.spaceBetweenCenters * (this.selectedPositionOffset - 0.5f)) * 2.0f, 0.0f)) + f3;
            RectF rectF = this.itemRect;
            float f4 = this.spaceBetweenCenters;
            rectF.left = (xOffset - RangesKt.m151906g((this.selectedPositionOffset * f4) * 2.0f, f4)) - f3;
        } else {
            RectF rectF2 = this.itemRect;
            float f5 = this.spaceBetweenCenters;
            float f6 = fM123787b / 2.0f;
            rectF2.right = RangesKt.m151906g(this.selectedPositionOffset * f5 * 2.0f, f5) + xOffset + f6;
            this.itemRect.left = (xOffset + RangesKt.m151902c((this.spaceBetweenCenters * (this.selectedPositionOffset - 0.5f)) * 2.0f, 0.0f)) - f6;
        }
        this.itemRect.bottom = yOffset + (this.styleParams.getActiveShape().getItemSize().m123786a() / 2.0f);
        RectF rectF3 = this.itemRect;
        float f7 = rectF3.left;
        if (f7 < 0.0f) {
            rectF3.offset(-f7, 0.0f);
        }
        RectF rectF4 = this.itemRect;
        float f8 = rectF4.right;
        if (f8 > viewportWidth) {
            rectF4.offset(-(f8 - viewportWidth), 0.0f);
        }
        return this.itemRect;
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: e */
    public void mo123850e(float width) {
        this.itemWidthOverride = width;
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: f */
    public float mo123851f(int position) {
        return this.styleParams.getInactiveShape().m123796b();
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: g */
    public IndicatorParams.ItemSize mo123852g(int position) {
        return this.inactiveItemSizeWithBorders;
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: h */
    public int mo123853h(int position) {
        return this.styleParams.getInactiveShape().m123795a();
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: i */
    public void mo123854i(int position, float positionOffset) {
        this.selectedPosition = position;
        this.selectedPositionOffset = positionOffset;
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: j */
    public int mo123855j(int position) {
        return this.styleParams.getInactiveShape().getColor();
    }
}
