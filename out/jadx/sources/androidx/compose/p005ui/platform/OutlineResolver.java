package androidx.compose.p005ui.platform;

import android.graphics.Outline;
import android.os.Build;
import androidx.compose.p005ui.geometry.CornerRadius;
import androidx.compose.p005ui.geometry.CornerRadiusKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RoundRect;
import androidx.compose.p005ui.geometry.RoundRectKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AbstractC1562p0;
import androidx.compose.p005ui.graphics.AbstractC1568q2;
import androidx.compose.p005ui.graphics.AndroidPath;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\"\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J0\u0010\u0019\u001a\u00020\u0018*\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ:\u0010 \u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0018\u0010#\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0012ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R$\u00108\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00188\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b/\u00107R\u0016\u00109\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010)R\u0018\u0010:\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00102R\u0018\u0010<\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0016\u0010>\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010=R\u001c\u0010@\u001a\u00020\u00128\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\b\u0010?R\u001c\u0010A\u001a\u00020\u00148\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\f\u0010?R\u0016\u0010C\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010)R\u0018\u0010E\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00102R\u0018\u0010G\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00102R\u0013\u0010I\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010HR\u0011\u0010J\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b4\u00107R\u0013\u0010L\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b1\u0010K\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, m150671d2 = {"Landroidx/compose/ui/platform/OutlineResolver;", "", "<init>", "()V", "", "i", "Landroidx/compose/ui/geometry/Rect;", "rect", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/geometry/Rect;)V", "Landroidx/compose/ui/geometry/RoundRect;", "roundRect", "l", "(Landroidx/compose/ui/geometry/RoundRect;)V", "Landroidx/compose/ui/graphics/Path;", "composePath", "j", "(Landroidx/compose/ui/graphics/Path;)V", "Landroidx/compose/ui/geometry/Offset;", "offset", "Landroidx/compose/ui/geometry/Size;", "size", "", "radius", "", "g", "(Landroidx/compose/ui/geometry/RoundRect;JJF)Z", "Landroidx/compose/ui/graphics/Outline;", "outline", "alpha", "clipToOutline", "elevation", "h", "(Landroidx/compose/ui/graphics/Outline;FZFJ)Z", C14170v8.h.f104147L, "f", "(J)Z", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "a", "(Landroidx/compose/ui/graphics/Canvas;)V", "Z", "isSupportedOutline", "Landroid/graphics/Outline;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/Outline;", "cachedOutline", "c", "Landroidx/compose/ui/graphics/Outline;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/graphics/Path;", "cachedRrectPath", "e", "outlinePath", "<set-?>", "()Z", "cacheIsDirty", "usePathForClip", "tmpPath", "Landroidx/compose/ui/geometry/RoundRect;", "tmpRoundRect", "F", "roundedCornerRadius", "J", "rectTopLeft", "rectSize", "m", "outlineNeeded", C13832nb.f102296q, "tmpTouchPointPath", "o", "tmpOpPath", "()Landroid/graphics/Outline;", "androidOutline", "outlineClipSupported", "()Landroidx/compose/ui/graphics/Path;", "clipPath", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OutlineResolver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean isSupportedOutline = true;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Outline cachedOutline;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private androidx.compose.p005ui.graphics.Outline outline;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Path cachedRrectPath;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Path outlinePath;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean cacheIsDirty;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean usePathForClip;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Path tmpPath;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private RoundRect tmpRoundRect;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float roundedCornerRadius;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private long rectTopLeft;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private long rectSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean outlineNeeded;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Path tmpTouchPointPath;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Path tmpOpPath;

    public OutlineResolver() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.cachedOutline = outline;
        this.rectTopLeft = Offset.INSTANCE.m17474c();
        this.rectSize = Size.INSTANCE.m17543b();
    }

    /* JADX INFO: renamed from: g */
    private final boolean m21339g(RoundRect roundRect, long j3, long j4, float f3) {
        return roundRect != null && RoundRectKt.m17528g(roundRect) && roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String() == Offset.m17462m(j3) && roundRect.getTop() == Offset.m17463n(j3) && roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String() == Offset.m17462m(j3) + Size.m17537i(j4) && roundRect.getBottom() == Offset.m17463n(j3) + Size.m17535g(j4) && CornerRadius.m17428e(roundRect.getTopLeftCornerRadius()) == f3;
    }

    /* JADX INFO: renamed from: i */
    private final void m21340i() {
        if (this.cacheIsDirty) {
            this.rectTopLeft = Offset.INSTANCE.m17474c();
            this.roundedCornerRadius = 0.0f;
            this.outlinePath = null;
            this.cacheIsDirty = false;
            this.usePathForClip = false;
            androidx.compose.p005ui.graphics.Outline outline = this.outline;
            if (outline == null || !this.outlineNeeded || Size.m17537i(this.rectSize) <= 0.0f || Size.m17535g(this.rectSize) <= 0.0f) {
                this.cachedOutline.setEmpty();
                return;
            }
            this.isSupportedOutline = true;
            if (outline instanceof androidx.compose.ui.graphics.Outline.Rectangle) {
                m21342k(((androidx.compose.ui.graphics.Outline.Rectangle) outline).m18016b());
            } else if (outline instanceof androidx.compose.ui.graphics.Outline.Rounded) {
                m21343l(((androidx.compose.ui.graphics.Outline.Rounded) outline).getRoundRect());
            } else if (outline instanceof androidx.compose.ui.graphics.Outline.Generic) {
                m21341j(((androidx.compose.ui.graphics.Outline.Generic) outline).getPath());
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m21341j(Path composePath) {
        if (Build.VERSION.SDK_INT > 28 || composePath.mo17666k()) {
            Outline outline = this.cachedOutline;
            if (!(composePath instanceof AndroidPath)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((AndroidPath) composePath).getInternalPath());
            this.usePathForClip = !this.cachedOutline.canClip();
        } else {
            this.isSupportedOutline = false;
            this.cachedOutline.setEmpty();
            this.usePathForClip = true;
        }
        this.outlinePath = composePath;
    }

    /* JADX INFO: renamed from: k */
    private final void m21342k(Rect rect) {
        this.rectTopLeft = OffsetKt.m17475a(rect.m17496o(), rect.m17499r());
        this.rectSize = SizeKt.m17544a(rect.m17503v(), rect.m17495n());
        this.cachedOutline.setRect(Math.round(rect.m17496o()), Math.round(rect.m17499r()), Math.round(rect.m17497p()), Math.round(rect.m17490i()));
    }

    /* JADX INFO: renamed from: l */
    private final void m21343l(RoundRect roundRect) {
        float fM17428e = CornerRadius.m17428e(roundRect.getTopLeftCornerRadius());
        this.rectTopLeft = OffsetKt.m17475a(roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), roundRect.getTop());
        this.rectSize = SizeKt.m17544a(roundRect.m17521j(), roundRect.m17515d());
        if (RoundRectKt.m17528g(roundRect)) {
            this.cachedOutline.setRoundRect(Math.round(roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String()), Math.round(roundRect.getTop()), Math.round(roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String()), Math.round(roundRect.getBottom()), fM17428e);
            this.roundedCornerRadius = fM17428e;
            return;
        }
        Path pathM17686a = this.cachedRrectPath;
        if (pathM17686a == null) {
            pathM17686a = AndroidPath_androidKt.m17686a();
            this.cachedRrectPath = pathM17686a;
        }
        pathM17686a.reset();
        AbstractC1568q2.m18762d(pathM17686a, roundRect, null, 2, null);
        m21341j(pathM17686a);
    }

    /* JADX INFO: renamed from: a */
    public final void m21344a(Canvas canvas) {
        Path pathM21347d = m21347d();
        if (pathM21347d != null) {
            AbstractC1562p0.m18739c(canvas, pathM21347d, 0, 2, null);
            return;
        }
        float f3 = this.roundedCornerRadius;
        if (f3 <= 0.0f) {
            AbstractC1562p0.m18740d(canvas, Offset.m17462m(this.rectTopLeft), Offset.m17463n(this.rectTopLeft), Offset.m17462m(this.rectTopLeft) + Size.m17537i(this.rectSize), Offset.m17463n(this.rectTopLeft) + Size.m17535g(this.rectSize), 0, 16, null);
            return;
        }
        Path pathM17686a = this.tmpPath;
        RoundRect roundRect = this.tmpRoundRect;
        if (pathM17686a == null || !m21339g(roundRect, this.rectTopLeft, this.rectSize, f3)) {
            RoundRect roundRectM17525d = RoundRectKt.m17525d(Offset.m17462m(this.rectTopLeft), Offset.m17463n(this.rectTopLeft), Offset.m17462m(this.rectTopLeft) + Size.m17537i(this.rectSize), Offset.m17463n(this.rectTopLeft) + Size.m17535g(this.rectSize), CornerRadiusKt.m17435b(this.roundedCornerRadius, 0.0f, 2, null));
            if (pathM17686a == null) {
                pathM17686a = AndroidPath_androidKt.m17686a();
            } else {
                pathM17686a.reset();
            }
            AbstractC1568q2.m18762d(pathM17686a, roundRectM17525d, null, 2, null);
            this.tmpRoundRect = roundRectM17525d;
            this.tmpPath = pathM17686a;
        }
        AbstractC1562p0.m18739c(canvas, pathM17686a, 0, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public final Outline m21345b() {
        m21340i();
        if (this.outlineNeeded && this.isSupportedOutline) {
            return this.cachedOutline;
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getCacheIsDirty() {
        return this.cacheIsDirty;
    }

    /* JADX INFO: renamed from: d */
    public final Path m21347d() {
        m21340i();
        return this.outlinePath;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m21348e() {
        return !this.usePathForClip;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m21349f(long position) {
        androidx.compose.p005ui.graphics.Outline outline;
        if (this.outlineNeeded && (outline = this.outline) != null) {
            return ShapeContainingUtilKt.m21399b(outline, Offset.m17462m(position), Offset.m17463n(position), this.tmpTouchPointPath, this.tmpOpPath);
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m21350h(androidx.compose.p005ui.graphics.Outline outline, float alpha, boolean clipToOutline, float elevation, long size) {
        this.cachedOutline.setAlpha(alpha);
        boolean zM151739e = Intrinsics.m151739e(this.outline, outline);
        boolean z2 = !zM151739e;
        if (!zM151739e) {
            this.outline = outline;
            this.cacheIsDirty = true;
        }
        this.rectSize = size;
        boolean z3 = outline != null && (clipToOutline || elevation > 0.0f);
        if (this.outlineNeeded != z3) {
            this.outlineNeeded = z3;
            this.cacheIsDirty = true;
        }
        return z2;
    }
}
