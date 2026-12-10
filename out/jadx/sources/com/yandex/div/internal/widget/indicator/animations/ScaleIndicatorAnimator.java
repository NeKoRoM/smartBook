package com.yandex.div.internal.widget.indicator.animations;

import android.animation.ArgbEvaluator;
import android.graphics.RectF;
import android.util.SparseArray;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.internal.widget.indicator.IndicatorParams;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p496y1.AbstractC28166a;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0011J\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010\u001eJ1\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010\u001aJ\u0017\u0010-\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0006038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00104R\u0016\u00107\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00106¨\u00068"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/animations/ScaleIndicatorAnimator;", "Lcom/yandex/div/internal/widget/indicator/animations/IndicatorAnimator;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", "styleParams", "<init>", "(Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;)V", "", "src", "dst", "fraction", "m", "(FFF)F", "", C14170v8.h.f104147L, "offset", "", C13832nb.f102296q, "(IF)V", "l", "(I)F", "scaleOffset", "from", "to", CampaignEx.JSON_KEY_AD_K, "(FII)I", "j", "(I)I", "positionOffset", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "count", "c", "xOffset", "yOffset", "viewportWidth", "", "isLayoutRtl", "Landroid/graphics/RectF;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFFZ)Landroid/graphics/RectF;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "g", "(I)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "h", "f", "a", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", "Landroid/animation/ArgbEvaluator;", "Landroid/animation/ArgbEvaluator;", "colorEvaluator", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "itemsScale", "I", "itemsCount", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ScaleIndicatorAnimator implements IndicatorAnimator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final IndicatorParams.Style styleParams;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ArgbEvaluator colorEvaluator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SparseArray itemsScale;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int itemsCount;

    public ScaleIndicatorAnimator(IndicatorParams.Style styleParams) {
        Intrinsics.m151744j(styleParams, "styleParams");
        this.styleParams = styleParams;
        this.colorEvaluator = new ArgbEvaluator();
        this.itemsScale = new SparseArray();
    }

    /* JADX INFO: renamed from: k */
    private final int m123857k(float scaleOffset, int from, int to) {
        Object objEvaluate = this.colorEvaluator.evaluate(scaleOffset, Integer.valueOf(from), Integer.valueOf(to));
        Intrinsics.m151742h(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objEvaluate).intValue();
    }

    /* JADX INFO: renamed from: l */
    private final float m123858l(int position) {
        Object obj = this.itemsScale.get(position, Float.valueOf(0.0f));
        Intrinsics.m151743i(obj, "itemsScale.get(position, 0f)");
        return ((Number) obj).floatValue();
    }

    /* JADX INFO: renamed from: m */
    private final float m123859m(float src, float dst, float fraction) {
        return src + ((dst - src) * fraction);
    }

    /* JADX INFO: renamed from: n */
    private final void m123860n(int position, float offset) {
        if (offset == 0.0f) {
            this.itemsScale.remove(position);
        } else {
            this.itemsScale.put(position, Float.valueOf(Math.abs(offset)));
        }
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo123846a(float f3) {
        AbstractC28166a.m168076b(this, f3);
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: b */
    public void mo123847b(int position) {
        this.itemsScale.clear();
        this.itemsScale.put(position, Float.valueOf(1.0f));
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: c */
    public void mo123848c(int count) {
        this.itemsCount = count;
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: d */
    public RectF mo123849d(float xOffset, float yOffset, float viewportWidth, boolean isLayoutRtl) {
        return null;
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo123850e(float f3) {
        AbstractC28166a.m168075a(this, f3);
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: f */
    public float mo123851f(int position) {
        IndicatorParams.Shape activeShape = this.styleParams.getActiveShape();
        if (!(activeShape instanceof IndicatorParams.Shape.RoundedRect)) {
            return 0.0f;
        }
        IndicatorParams.Shape inactiveShape = this.styleParams.getInactiveShape();
        Intrinsics.m151742h(inactiveShape, "null cannot be cast to non-null type com.yandex.div.internal.widget.indicator.IndicatorParams.Shape.RoundedRect");
        IndicatorParams.Shape.RoundedRect roundedRect = (IndicatorParams.Shape.RoundedRect) inactiveShape;
        return roundedRect.getStrokeWidth() + ((((IndicatorParams.Shape.RoundedRect) activeShape).getStrokeWidth() - roundedRect.getStrokeWidth()) * m123858l(position));
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: g */
    public IndicatorParams.ItemSize mo123852g(int position) {
        IndicatorParams.Shape activeShape = this.styleParams.getActiveShape();
        if (activeShape instanceof IndicatorParams.Shape.Circle) {
            IndicatorParams.Shape inactiveShape = this.styleParams.getInactiveShape();
            Intrinsics.m151742h(inactiveShape, "null cannot be cast to non-null type com.yandex.div.internal.widget.indicator.IndicatorParams.Shape.Circle");
            return new IndicatorParams.ItemSize.Circle(m123859m(((IndicatorParams.Shape.Circle) inactiveShape).mo123798d().getRadius(), ((IndicatorParams.Shape.Circle) activeShape).mo123798d().getRadius(), m123858l(position)));
        }
        if (!(activeShape instanceof IndicatorParams.Shape.RoundedRect)) {
            throw new NoWhenBranchMatchedException();
        }
        IndicatorParams.Shape inactiveShape2 = this.styleParams.getInactiveShape();
        Intrinsics.m151742h(inactiveShape2, "null cannot be cast to non-null type com.yandex.div.internal.widget.indicator.IndicatorParams.Shape.RoundedRect");
        IndicatorParams.Shape.RoundedRect roundedRect = (IndicatorParams.Shape.RoundedRect) inactiveShape2;
        IndicatorParams.Shape.RoundedRect roundedRect2 = (IndicatorParams.Shape.RoundedRect) activeShape;
        return new IndicatorParams.ItemSize.RoundedRect(m123859m(roundedRect.mo123798d().getItemWidth() + roundedRect.getStrokeWidth(), roundedRect2.mo123798d().getItemWidth() + roundedRect2.getStrokeWidth(), m123858l(position)), m123859m(roundedRect.mo123798d().getItemHeight() + roundedRect.getStrokeWidth(), roundedRect2.mo123798d().getItemHeight() + roundedRect2.getStrokeWidth(), m123858l(position)), m123859m(roundedRect.mo123798d().getCornerRadius(), roundedRect2.mo123798d().getCornerRadius(), m123858l(position)));
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: h */
    public int mo123853h(int position) {
        IndicatorParams.Shape activeShape = this.styleParams.getActiveShape();
        if (!(activeShape instanceof IndicatorParams.Shape.RoundedRect)) {
            return 0;
        }
        IndicatorParams.Shape inactiveShape = this.styleParams.getInactiveShape();
        Intrinsics.m151742h(inactiveShape, "null cannot be cast to non-null type com.yandex.div.internal.widget.indicator.IndicatorParams.Shape.RoundedRect");
        return m123857k(m123858l(position), ((IndicatorParams.Shape.RoundedRect) inactiveShape).getStrokeColor(), ((IndicatorParams.Shape.RoundedRect) activeShape).getStrokeColor());
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: i */
    public void mo123854i(int position, float positionOffset) {
        m123860n(position, 1.0f - positionOffset);
        if (position < this.itemsCount - 1) {
            m123860n(position + 1, positionOffset);
        } else {
            m123860n(0, positionOffset);
        }
    }

    @Override // com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator
    /* JADX INFO: renamed from: j */
    public int mo123855j(int position) {
        return m123857k(m123858l(position), this.styleParams.getInactiveShape().getColor(), this.styleParams.getActiveShape().getColor());
    }
}
