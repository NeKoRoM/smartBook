package androidx.compose.p005ui.graphics.vector;

import androidx.compose.p005ui.graphics.AndroidPathMeasure_androidKt;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathMeasure;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.Stroke;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u0012R.\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010#\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R6\u0010+\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R0\u00103\u001a\u00020,2\u0006\u0010\r\u001a\u00020,8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00107\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001e\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"R*\u0010:\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b8\u0010 \"\u0004\b9\u0010\"R.\u0010<\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001a\u0004\b4\u0010\u0018\"\u0004\b;\u0010\u001aR0\u0010@\u001a\u00020=2\u0006\u0010\r\u001a\u00020=8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0011\u0010.\u001a\u0004\b>\u00100\"\u0004\b?\u00102R0\u0010D\u001a\u00020A2\u0006\u0010\r\u001a\u00020A8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b)\u0010.\u001a\u0004\bB\u00100\"\u0004\bC\u00102R*\u0010G\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001e\u001a\u0004\bE\u0010 \"\u0004\bF\u0010\"R*\u0010J\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001e\u001a\u0004\bH\u0010 \"\u0004\bI\u0010\"R*\u0010M\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001e\u001a\u0004\bK\u0010 \"\u0004\bL\u0010\"R*\u0010P\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001e\u001a\u0004\bN\u0010 \"\u0004\bO\u0010\"R\u0016\u0010S\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010RR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010RR\u0016\u0010U\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010RR\u0018\u0010X\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010WR\u0014\u0010[\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010ZR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ZR\u001b\u0010`\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010^\u001a\u0004\b-\u0010_\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006a"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "Landroidx/compose/ui/graphics/vector/VNode;", "<init>", "()V", "", "v", "w", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "a", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "", "toString", "()Ljava/lang/String;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getName", "j", "(Ljava/lang/String;)V", "name", "Landroidx/compose/ui/graphics/Brush;", "c", "Landroidx/compose/ui/graphics/Brush;", "e", "()Landroidx/compose/ui/graphics/Brush;", "h", "(Landroidx/compose/ui/graphics/Brush;)V", "fill", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "getFillAlpha", "()F", "i", "(F)V", "fillAlpha", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "Ljava/util/List;", "getPathData", "()Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/List;)V", "pathData", "Landroidx/compose/ui/graphics/PathFillType;", "f", "I", "getPathFillType-Rg-k1Os", "()I", "l", "(I)V", "pathFillType", "g", "getStrokeAlpha", C13832nb.f102296q, "strokeAlpha", "getStrokeLineWidth", "r", "strokeLineWidth", "m", "stroke", "Landroidx/compose/ui/graphics/StrokeCap;", "getStrokeLineCap-KaPHkGw", "o", "strokeLineCap", "Landroidx/compose/ui/graphics/StrokeJoin;", "getStrokeLineJoin-LxFBmk8", TtmlNode.TAG_P, "strokeLineJoin", "getStrokeLineMiter", CampaignEx.JSON_KEY_AD_Q, "strokeLineMiter", "getTrimPathStart", "u", "trimPathStart", "getTrimPathEnd", "s", "trimPathEnd", "getTrimPathOffset", "t", "trimPathOffset", "", "Z", "isPathDirty", "isStrokeDirty", "isTrimPathDirty", "Landroidx/compose/ui/graphics/drawscope/Stroke;", "Landroidx/compose/ui/graphics/drawscope/Stroke;", "strokeStyle", "Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/graphics/Path;", "path", "renderPath", "Landroidx/compose/ui/graphics/PathMeasure;", "Lkotlin/Lazy;", "()Landroidx/compose/ui/graphics/PathMeasure;", "pathMeasure", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PathComponent extends VNode {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Brush fill;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private float fillAlpha;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List pathData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int pathFillType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private float strokeAlpha;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float strokeLineWidth;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Brush stroke;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int strokeLineCap;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int strokeLineJoin;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private float strokeLineMiter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float trimPathStart;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float trimPathEnd;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private float trimPathOffset;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isPathDirty;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean isStrokeDirty;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean isTrimPathDirty;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Stroke strokeStyle;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Path path;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private Path renderPath;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Lazy pathMeasure;

    public PathComponent() {
        super(null);
        this.name = "";
        this.fillAlpha = 1.0f;
        this.pathData = VectorKt.m19017e();
        this.pathFillType = VectorKt.m19014b();
        this.strokeAlpha = 1.0f;
        this.strokeLineCap = VectorKt.m19015c();
        this.strokeLineJoin = VectorKt.m19016d();
        this.strokeLineMiter = 4.0f;
        this.trimPathEnd = 1.0f;
        this.isPathDirty = true;
        this.isStrokeDirty = true;
        Path pathM17686a = AndroidPath_androidKt.m17686a();
        this.path = pathM17686a;
        this.renderPath = pathM17686a;
        this.pathMeasure = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<PathMeasure>() { // from class: androidx.compose.ui.graphics.vector.PathComponent$pathMeasure$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PathMeasure invoke() {
                return AndroidPathMeasure_androidKt.m17685a();
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private final PathMeasure m18861f() {
        return (PathMeasure) this.pathMeasure.getValue();
    }

    /* JADX INFO: renamed from: v */
    private final void m18862v() {
        PathParserKt.m18950c(this.pathData, this.path);
        m18863w();
    }

    /* JADX INFO: renamed from: w */
    private final void m18863w() {
        if (this.trimPathStart == 0.0f && this.trimPathEnd == 1.0f) {
            this.renderPath = this.path;
            return;
        }
        if (Intrinsics.m151739e(this.renderPath, this.path)) {
            this.renderPath = AndroidPath_androidKt.m17686a();
        } else {
            int iMo17664i = this.renderPath.mo17664i();
            this.renderPath.rewind();
            this.renderPath.mo17668m(iMo17664i);
        }
        m18861f().mo17684b(this.path, false);
        float length = m18861f().getLength();
        float f3 = this.trimPathStart;
        float f4 = this.trimPathOffset;
        float f5 = ((f3 + f4) % 1.0f) * length;
        float f6 = ((this.trimPathEnd + f4) % 1.0f) * length;
        if (f5 <= f6) {
            m18861f().mo17683a(f5, f6, this.renderPath, true);
        } else {
            m18861f().mo17683a(f5, length, this.renderPath, true);
            m18861f().mo17683a(0.0f, f6, this.renderPath, true);
        }
    }

    @Override // androidx.compose.p005ui.graphics.vector.VNode
    /* JADX INFO: renamed from: a */
    public void mo18795a(DrawScope drawScope) {
        if (this.isPathDirty) {
            m18862v();
        } else if (this.isTrimPathDirty) {
            m18863w();
        }
        this.isPathDirty = false;
        this.isTrimPathDirty = false;
        Brush brush = this.fill;
        if (brush != null) {
            DrawScope.CC.m18469k(drawScope, this.renderPath, brush, this.fillAlpha, null, null, 0, 56, null);
        }
        Brush brush2 = this.stroke;
        if (brush2 != null) {
            Stroke stroke = this.strokeStyle;
            if (this.isStrokeDirty || stroke == null) {
                stroke = new Stroke(this.strokeLineWidth, this.strokeLineMiter, this.strokeLineCap, this.strokeLineJoin, null, 16, null);
                this.strokeStyle = stroke;
                this.isStrokeDirty = false;
            }
            DrawScope.CC.m18469k(drawScope, this.renderPath, brush2, this.strokeAlpha, stroke, null, 0, 48, null);
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Brush getFill() {
        return this.fill;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Brush getStroke() {
        return this.stroke;
    }

    /* JADX INFO: renamed from: h */
    public final void m18866h(Brush brush) {
        this.fill = brush;
        m18951c();
    }

    /* JADX INFO: renamed from: i */
    public final void m18867i(float f3) {
        this.fillAlpha = f3;
        m18951c();
    }

    /* JADX INFO: renamed from: j */
    public final void m18868j(String str) {
        this.name = str;
        m18951c();
    }

    /* JADX INFO: renamed from: k */
    public final void m18869k(List list) {
        this.pathData = list;
        this.isPathDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: l */
    public final void m18870l(int i3) {
        this.pathFillType = i3;
        this.renderPath.mo17668m(i3);
        m18951c();
    }

    /* JADX INFO: renamed from: m */
    public final void m18871m(Brush brush) {
        this.stroke = brush;
        m18951c();
    }

    /* JADX INFO: renamed from: n */
    public final void m18872n(float f3) {
        this.strokeAlpha = f3;
        m18951c();
    }

    /* JADX INFO: renamed from: o */
    public final void m18873o(int i3) {
        this.strokeLineCap = i3;
        this.isStrokeDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: p */
    public final void m18874p(int i3) {
        this.strokeLineJoin = i3;
        this.isStrokeDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: q */
    public final void m18875q(float f3) {
        this.strokeLineMiter = f3;
        this.isStrokeDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: r */
    public final void m18876r(float f3) {
        this.strokeLineWidth = f3;
        this.isStrokeDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: s */
    public final void m18877s(float f3) {
        this.trimPathEnd = f3;
        this.isTrimPathDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: t */
    public final void m18878t(float f3) {
        this.trimPathOffset = f3;
        this.isTrimPathDirty = true;
        m18951c();
    }

    public String toString() {
        return this.path.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m18879u(float f3) {
        this.trimPathStart = f3;
        this.isTrimPathDirty = true;
        m18951c();
    }
}
