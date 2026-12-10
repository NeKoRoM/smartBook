package com.yandex.div.internal.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.internal.util.PositiveNumberDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u001c\u0018\u0000 '2\u00020\u0001:\u0001?B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\u000bB\u0013\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0006\u0010\u000eB\u0013\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010.\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R+\u00103\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b2\u0010\u001cR+\u00107\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00101\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010\u001cR\"\u00109\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0019\u001a\u0004\b0\u0010\u0017\"\u0004\b8\u0010\u001cR\"\u0010<\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0019\u001a\u0004\b4\u0010\u0017\"\u0004\b;\u0010\u001cR\u0014\u0010=\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0017R\u0014\u0010>\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0017¨\u0006@"}, m150671d2 = {"Lcom/yandex/div/internal/widget/DivLayoutParams;", "Landroid/view/ViewGroup$MarginLayoutParams;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "width", "height", "(II)V", "Landroid/view/ViewGroup$LayoutParams;", "source", "(Landroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/ViewGroup$MarginLayoutParams;)V", "(Lcom/yandex/div/internal/widget/DivLayoutParams;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "m", "(I)V", "gravity", "Z", "j", "()Z", CampaignEx.JSON_KEY_AD_K, "(Z)V", "isBaselineAligned", "", "c", "F", "i", "()F", "r", "(F)V", "verticalWeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, C13832nb.f102296q, "horizontalWeight", "<set-?>", "e", "Lcom/yandex/div/internal/util/PositiveNumberDelegate;", "l", "columnSpan", "f", "g", CampaignEx.JSON_KEY_AD_Q, "rowSpan", "o", "maxHeight", "h", TtmlNode.TAG_P, "maxWidth", "horizontalMargins", "verticalMargins", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivLayoutParams extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int gravity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isBaselineAligned;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float verticalWeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private float horizontalWeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final PositiveNumberDelegate columnSpan;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final PositiveNumberDelegate rowSpan;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int maxHeight;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int maxWidth;

    /* JADX INFO: renamed from: j */
    static final /* synthetic */ KProperty[] f135857j = {Reflection.m151771f(new MutablePropertyReference1Impl(DivLayoutParams.class, "columnSpan", "getColumnSpan()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(DivLayoutParams.class, "rowSpan", "getRowSpan()I", 0))};

    public DivLayoutParams(int i3, int i4) {
        super(i3, i4);
        this.gravity = 8388659;
        this.columnSpan = new PositiveNumberDelegate(1, null, 2, null);
        this.rowSpan = new PositiveNumberDelegate(1, null, 2, null);
        this.maxHeight = Integer.MAX_VALUE;
        this.maxWidth = Integer.MAX_VALUE;
    }

    public DivLayoutParams(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gravity = 8388659;
        this.columnSpan = new PositiveNumberDelegate(1, null, 2, null);
        this.rowSpan = new PositiveNumberDelegate(1, null, 2, null);
        this.maxHeight = Integer.MAX_VALUE;
        this.maxWidth = Integer.MAX_VALUE;
    }

    public DivLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.gravity = 8388659;
        this.columnSpan = new PositiveNumberDelegate(1, null, 2, null);
        this.rowSpan = new PositiveNumberDelegate(1, null, 2, null);
        this.maxHeight = Integer.MAX_VALUE;
        this.maxWidth = Integer.MAX_VALUE;
    }

    public DivLayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.gravity = 8388659;
        this.columnSpan = new PositiveNumberDelegate(1, null, 2, null);
        this.rowSpan = new PositiveNumberDelegate(1, null, 2, null);
        this.maxHeight = Integer.MAX_VALUE;
        this.maxWidth = Integer.MAX_VALUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DivLayoutParams(DivLayoutParams source) {
        super((ViewGroup.MarginLayoutParams) source);
        Intrinsics.m151744j(source, "source");
        this.gravity = 8388659;
        this.columnSpan = new PositiveNumberDelegate(1, null, 2, null);
        this.rowSpan = new PositiveNumberDelegate(1, null, 2, null);
        this.maxHeight = Integer.MAX_VALUE;
        this.maxWidth = Integer.MAX_VALUE;
        this.gravity = source.gravity;
        this.isBaselineAligned = source.isBaselineAligned;
        this.verticalWeight = source.verticalWeight;
        this.horizontalWeight = source.horizontalWeight;
        m123703l(source.m123692a());
        m123708q(source.m123698g());
        this.maxHeight = source.maxHeight;
        this.maxWidth = source.maxWidth;
    }

    /* JADX INFO: renamed from: a */
    public final int m123692a() {
        return this.columnSpan.m123549a(this, f135857j[0]).intValue();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getGravity() {
        return this.gravity;
    }

    /* JADX INFO: renamed from: c */
    public final int m123694c() {
        return ((ViewGroup.MarginLayoutParams) this).leftMargin + ((ViewGroup.MarginLayoutParams) this).rightMargin;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getHorizontalWeight() {
        return this.horizontalWeight;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMaxHeight() {
        return this.maxHeight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || DivLayoutParams.class != other.getClass()) {
            return false;
        }
        DivLayoutParams divLayoutParams = (DivLayoutParams) other;
        return ((ViewGroup.MarginLayoutParams) this).width == ((ViewGroup.MarginLayoutParams) divLayoutParams).width && ((ViewGroup.MarginLayoutParams) this).height == ((ViewGroup.MarginLayoutParams) divLayoutParams).height && ((ViewGroup.MarginLayoutParams) this).leftMargin == ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin && ((ViewGroup.MarginLayoutParams) this).rightMargin == ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin && ((ViewGroup.MarginLayoutParams) this).topMargin == ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin && ((ViewGroup.MarginLayoutParams) this).bottomMargin == ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin && this.gravity == divLayoutParams.gravity && this.isBaselineAligned == divLayoutParams.isBaselineAligned && m123692a() == divLayoutParams.m123692a() && m123698g() == divLayoutParams.m123698g() && this.verticalWeight == divLayoutParams.verticalWeight && this.horizontalWeight == divLayoutParams.horizontalWeight && this.maxHeight == divLayoutParams.maxHeight && this.maxWidth == divLayoutParams.maxWidth;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getMaxWidth() {
        return this.maxWidth;
    }

    /* JADX INFO: renamed from: g */
    public final int m123698g() {
        return this.rowSpan.m123549a(this, f135857j[1]).intValue();
    }

    /* JADX INFO: renamed from: h */
    public final int m123699h() {
        return ((ViewGroup.MarginLayoutParams) this).topMargin + ((ViewGroup.MarginLayoutParams) this).bottomMargin;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((super.hashCode() * 31) + this.gravity) * 31) + (this.isBaselineAligned ? 1 : 0)) * 31) + m123692a()) * 31) + m123698g()) * 31) + Float.floatToIntBits(this.verticalWeight)) * 31) + Float.floatToIntBits(this.horizontalWeight)) * 31;
        int i3 = this.maxHeight;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        int i4 = (iHashCode + i3) * 31;
        int i5 = this.maxWidth;
        return i4 + (i5 != Integer.MAX_VALUE ? i5 : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final float getVerticalWeight() {
        return this.verticalWeight;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsBaselineAligned() {
        return this.isBaselineAligned;
    }

    /* JADX INFO: renamed from: k */
    public final void m123702k(boolean z2) {
        this.isBaselineAligned = z2;
    }

    /* JADX INFO: renamed from: l */
    public final void m123703l(int i3) {
        this.columnSpan.m123550b(this, f135857j[0], Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: m */
    public final void m123704m(int i3) {
        this.gravity = i3;
    }

    /* JADX INFO: renamed from: n */
    public final void m123705n(float f3) {
        this.horizontalWeight = f3;
    }

    /* JADX INFO: renamed from: o */
    public final void m123706o(int i3) {
        this.maxHeight = i3;
    }

    /* JADX INFO: renamed from: p */
    public final void m123707p(int i3) {
        this.maxWidth = i3;
    }

    /* JADX INFO: renamed from: q */
    public final void m123708q(int i3) {
        this.rowSpan.m123550b(this, f135857j[1], Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: r */
    public final void m123709r(float f3) {
        this.verticalWeight = f3;
    }
}
