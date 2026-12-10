package androidx.compose.foundation.text;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.AbstractC1623a;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\u00020\t*\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u000bJ\u001a\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u001d\"\u0004\b \u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m150671d2 = {"Landroidx/compose/foundation/text/TextLayoutResultProxy;", "", "Landroidx/compose/ui/text/TextLayoutResult;", "value", "Landroidx/compose/ui/layout/LayoutCoordinates;", "innerTextFieldCoordinates", "decorationBoxCoordinates", "<init>", "(Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/layout/LayoutCoordinates;)V", "Landroidx/compose/ui/geometry/Offset;", "a", "(J)J", C14170v8.h.f104147L, "", "coerceInVisibleBounds", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JZ)I", "offset", "g", "(J)Z", "j", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/ui/text/TextLayoutResult;", "f", "()Landroidx/compose/ui/text/TextLayoutResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/layout/LayoutCoordinates;", "c", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "i", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "h", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextLayoutResultProxy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TextLayoutResult value;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private LayoutCoordinates innerTextFieldCoordinates;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private LayoutCoordinates decorationBoxCoordinates;

    public TextLayoutResultProxy(TextLayoutResult textLayoutResult, LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2) {
        this.value = textLayoutResult;
        this.innerTextFieldCoordinates = layoutCoordinates;
        this.decorationBoxCoordinates = layoutCoordinates2;
    }

    public /* synthetic */ TextLayoutResultProxy(TextLayoutResult textLayoutResult, LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(textLayoutResult, (i3 & 2) != 0 ? null : layoutCoordinates, (i3 & 4) != 0 ? null : layoutCoordinates2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    /* JADX INFO: renamed from: a */
    private final long m7341a(long j3) {
        Rect rectM17508a;
        LayoutCoordinates layoutCoordinates = this.innerTextFieldCoordinates;
        if (layoutCoordinates == null) {
            rectM17508a = Rect.INSTANCE.m17508a();
        } else {
            if (layoutCoordinates.mo19647P()) {
                LayoutCoordinates layoutCoordinates2 = this.decorationBoxCoordinates;
                rectM17508a = null;
                if (layoutCoordinates2 != null) {
                    rectM17508a = AbstractC1623a.m19861a(layoutCoordinates2, layoutCoordinates, false, 2, null);
                }
            } else {
                rectM17508a = Rect.INSTANCE.m17508a();
            }
            if (rectM17508a == null) {
                rectM17508a = Rect.INSTANCE.m17508a();
            }
        }
        return TextLayoutResultProxyKt.m7353b(j3, rectM17508a);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m7342e(TextLayoutResultProxy textLayoutResultProxy, long j3, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return textLayoutResultProxy.m7345d(j3, z2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LayoutCoordinates getDecorationBoxCoordinates() {
        return this.decorationBoxCoordinates;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LayoutCoordinates getInnerTextFieldCoordinates() {
        return this.innerTextFieldCoordinates;
    }

    /* JADX INFO: renamed from: d */
    public final int m7345d(long position, boolean coerceInVisibleBounds) {
        if (coerceInVisibleBounds) {
            position = m7341a(position);
        }
        return this.value.m22370x(m7350j(position));
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextLayoutResult getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7347g(long offset) {
        long jM7350j = m7350j(m7341a(offset));
        int iM22364r = this.value.m22364r(Offset.m17463n(jM7350j));
        return Offset.m17462m(jM7350j) >= this.value.m22365s(iM22364r) && Offset.m17462m(jM7350j) <= this.value.m22366t(iM22364r);
    }

    /* JADX INFO: renamed from: h */
    public final void m7348h(LayoutCoordinates layoutCoordinates) {
        this.decorationBoxCoordinates = layoutCoordinates;
    }

    /* JADX INFO: renamed from: i */
    public final void m7349i(LayoutCoordinates layoutCoordinates) {
        this.innerTextFieldCoordinates = layoutCoordinates;
    }

    /* JADX INFO: renamed from: j */
    public final long m7350j(long offset) {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2 = this.innerTextFieldCoordinates;
        if (layoutCoordinates2 == null) {
            return offset;
        }
        if (!layoutCoordinates2.mo19647P()) {
            layoutCoordinates2 = null;
        }
        if (layoutCoordinates2 == null || (layoutCoordinates = this.decorationBoxCoordinates) == null) {
            return offset;
        }
        LayoutCoordinates layoutCoordinates3 = layoutCoordinates.mo19647P() ? layoutCoordinates : null;
        return layoutCoordinates3 == null ? offset : layoutCoordinates2.mo19645K(layoutCoordinates3, offset);
    }

    /* JADX INFO: renamed from: k */
    public final long m7351k(long offset) {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2 = this.innerTextFieldCoordinates;
        if (layoutCoordinates2 == null) {
            return offset;
        }
        if (!layoutCoordinates2.mo19647P()) {
            layoutCoordinates2 = null;
        }
        if (layoutCoordinates2 == null || (layoutCoordinates = this.decorationBoxCoordinates) == null) {
            return offset;
        }
        LayoutCoordinates layoutCoordinates3 = layoutCoordinates.mo19647P() ? layoutCoordinates : null;
        return layoutCoordinates3 == null ? offset : layoutCoordinates3.mo19645K(layoutCoordinates2, offset);
    }
}
