package androidx.compose.p005ui.graphics.drawscope;

import androidx.compose.p005ui.geometry.CornerRadius;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.AndroidPaint_androidKt;
import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.FilterQuality;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.Paint;
import androidx.compose.p005ui.graphics.PaintingStyle;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathEffect;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.StrokeJoin;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.unit.AbstractC1841a;
import androidx.compose.p005ui.unit.AbstractC1842b;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001}B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJJ\u0010\u0017\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJj\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&Jl\u0010'\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001e\u0010)\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*J`\u0010/\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b/\u00100J`\u00101\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b1\u00102JN\u00106\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107JN\u00108\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00109JF\u0010<\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u00103\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b<\u0010=Jf\u0010D\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020>2\u0006\u0010C\u001a\u00020@2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\bD\u0010EJV\u0010H\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\u0006\u0010G\u001a\u00020F2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bH\u0010IJV\u0010J\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\u0006\u0010G\u001a\u00020F2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJN\u0010N\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bN\u0010OJf\u0010T\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020R2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bT\u0010UJF\u0010X\u001a\u00020.2\u0006\u0010W\u001a\u00020V2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bX\u0010YJF\u0010Z\u001a\u00020.2\u0006\u0010W\u001a\u00020V2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bZ\u0010[Jf\u0010`\u001a\u00020.2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020+0\\2\u0006\u0010_\u001a\u00020^2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b`\u0010aR \u0010h\u001a\u00020b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bc\u0010d\u0012\u0004\bg\u0010\u0003\u001a\u0004\be\u0010fR\u001a\u0010n\u001a\u00020i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0018\u0010q\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010s\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010pR\u0014\u0010w\u001a\u00020t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0014\u0010z\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0014\u0010|\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010y\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006~"}, m150671d2 = {"Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "<init>", "()V", "Landroidx/compose/ui/graphics/Paint;", "D", "()Landroidx/compose/ui/graphics/Paint;", "I", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "drawStyle", "K", "(Landroidx/compose/ui/graphics/drawscope/DrawStyle;)Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/Brush;", "brush", TtmlNode.TAG_STYLE, "", "alpha", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", "Landroidx/compose/ui/graphics/FilterQuality;", "filterQuality", TtmlNode.TAG_P, "(Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;II)Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/Color;", "color", "m", "(JLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;II)Landroidx/compose/ui/graphics/Paint;", "strokeWidth", "miter", "Landroidx/compose/ui/graphics/StrokeCap;", "cap", "Landroidx/compose/ui/graphics/StrokeJoin;", "join", "Landroidx/compose/ui/graphics/PathEffect;", "pathEffect", "t", "(JFFIILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;II)Landroidx/compose/ui/graphics/Paint;", "x", "(Landroidx/compose/ui/graphics/Brush;FFIILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;II)Landroidx/compose/ui/graphics/Paint;", "C", "(JF)J", "Landroidx/compose/ui/geometry/Offset;", "start", TtmlNode.END, "", "G1", "(Landroidx/compose/ui/graphics/Brush;JJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "n0", "(JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "topLeft", "Landroidx/compose/ui/geometry/Size;", "size", "m0", "(Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "q1", "(JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/ImageBitmap;", "image", "k0", "(Landroidx/compose/ui/graphics/ImageBitmap;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/unit/IntOffset;", "srcOffset", "Landroidx/compose/ui/unit/IntSize;", "srcSize", "dstOffset", "dstSize", "K1", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;II)V", "Landroidx/compose/ui/geometry/CornerRadius;", "cornerRadius", "z1", "(Landroidx/compose/ui/graphics/Brush;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "d1", "(JJJJLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "radius", TtmlNode.CENTER, "r0", "(JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "startAngle", "sweepAngle", "", "useCenter", "v0", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/Path;", "path", "o0", "(Landroidx/compose/ui/graphics/Path;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "b0", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "", "points", "Landroidx/compose/ui/graphics/PointMode;", "pointMode", "F1", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "B", "()Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "getDrawParams$annotations", "drawParams", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "c", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "C0", "()Landroidx/compose/ui/graphics/drawscope/DrawContext;", "drawContext", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/graphics/Paint;", "fillPaint", "f", "strokePaint", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "getDensity", "()F", "density", "C1", "fontScale", "DrawParams", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CanvasDrawScope implements DrawScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DrawParams drawParams = new DrawParams(null, null, null, 0, 15, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DrawContext drawContext = new DrawContext() { // from class: androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final DrawTransform transform = CanvasDrawScopeKt.m18448b(this);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private GraphicsLayer graphicsLayer;

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: a */
        public void mo18438a(LayoutDirection layoutDirection) {
            this.f26865c.getDrawParams().m18436k(layoutDirection);
        }

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: b */
        public long mo18439b() {
            return this.f26865c.getDrawParams().m18433h();
        }

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: c */
        public void mo18440c(Density density) {
            this.f26865c.getDrawParams().m18435j(density);
        }

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: d, reason: from getter */
        public DrawTransform getTransform() {
            return this.transform;
        }

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: e */
        public Canvas mo18442e() {
            return this.f26865c.getDrawParams().m18430e();
        }

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: f */
        public void mo18443f(long j3) {
            this.f26865c.getDrawParams().m18437l(j3);
        }

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: g, reason: from getter */
        public GraphicsLayer getGraphicsLayer() {
            return this.graphicsLayer;
        }

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        public Density getDensity() {
            return this.f26865c.getDrawParams().m18431f();
        }

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        public LayoutDirection getLayoutDirection() {
            return this.f26865c.getDrawParams().m18432g();
        }

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: h */
        public void mo18445h(GraphicsLayer graphicsLayer) {
            this.graphicsLayer = graphicsLayer;
        }

        @Override // androidx.compose.p005ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: i */
        public void mo18446i(Canvas canvas) {
            this.f26865c.getDrawParams().m18434i(canvas);
        }
    };

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Paint fillPaint;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Paint strokePaint;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\bHÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010)R(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006."}, m150671d2 = {"Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "Landroidx/compose/ui/geometry/Size;", "size", "<init>", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/Canvas;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Landroidx/compose/ui/unit/Density;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/ui/unit/LayoutDirection;", "c", "()Landroidx/compose/ui/graphics/Canvas;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/unit/Density;", "f", "j", "(Landroidx/compose/ui/unit/Density;)V", "Landroidx/compose/ui/unit/LayoutDirection;", "g", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/graphics/Canvas;", "e", "i", "(Landroidx/compose/ui/graphics/Canvas;)V", "J", "h", "l", "(J)V", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @PublishedApi
    public static final /* data */ class DrawParams {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private Density density;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private LayoutDirection layoutDirection;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private Canvas canvas;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private long size;

        private DrawParams(Density density, LayoutDirection layoutDirection, Canvas canvas, long j3) {
            this.density = density;
            this.layoutDirection = layoutDirection;
            this.canvas = canvas;
            this.size = j3;
        }

        public /* synthetic */ DrawParams(Density density, LayoutDirection layoutDirection, Canvas canvas, long j3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? DrawContextKt.m18458a() : density, (i3 & 2) != 0 ? LayoutDirection.Ltr : layoutDirection, (i3 & 4) != 0 ? new EmptyCanvas() : canvas, (i3 & 8) != 0 ? Size.INSTANCE.m17543b() : j3, null);
        }

        public /* synthetic */ DrawParams(Density density, LayoutDirection layoutDirection, Canvas canvas, long j3, DefaultConstructorMarker defaultConstructorMarker) {
            this(density, layoutDirection, canvas, j3);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Density getDensity() {
            return this.density;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final LayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Canvas getCanvas() {
            return this.canvas;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: e */
        public final Canvas m18430e() {
            return this.canvas;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrawParams)) {
                return false;
            }
            DrawParams drawParams = (DrawParams) other;
            return Intrinsics.m151739e(this.density, drawParams.density) && this.layoutDirection == drawParams.layoutDirection && Intrinsics.m151739e(this.canvas, drawParams.canvas) && Size.m17534f(this.size, drawParams.size);
        }

        /* JADX INFO: renamed from: f */
        public final Density m18431f() {
            return this.density;
        }

        /* JADX INFO: renamed from: g */
        public final LayoutDirection m18432g() {
            return this.layoutDirection;
        }

        /* JADX INFO: renamed from: h */
        public final long m18433h() {
            return this.size;
        }

        public int hashCode() {
            return (((((this.density.hashCode() * 31) + this.layoutDirection.hashCode()) * 31) + this.canvas.hashCode()) * 31) + Size.m17538j(this.size);
        }

        /* JADX INFO: renamed from: i */
        public final void m18434i(Canvas canvas) {
            this.canvas = canvas;
        }

        /* JADX INFO: renamed from: j */
        public final void m18435j(Density density) {
            this.density = density;
        }

        /* JADX INFO: renamed from: k */
        public final void m18436k(LayoutDirection layoutDirection) {
            this.layoutDirection = layoutDirection;
        }

        /* JADX INFO: renamed from: l */
        public final void m18437l(long j3) {
            this.size = j3;
        }

        public String toString() {
            return "DrawParams(density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", canvas=" + this.canvas + ", size=" + ((Object) Size.m17540l(this.size)) + ')';
        }
    }

    /* JADX INFO: renamed from: C */
    private final long m18396C(long j3, float f3) {
        return f3 == 1.0f ? j3 : Color.m17826l(j3, Color.m17829o(j3) * f3, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: renamed from: D */
    private final Paint m18397D() {
        Paint paint = this.fillPaint;
        if (paint != null) {
            return paint;
        }
        Paint paintM17633a = AndroidPaint_androidKt.m17633a();
        paintM17633a.mo17610B(PaintingStyle.INSTANCE.m18036a());
        this.fillPaint = paintM17633a;
        return paintM17633a;
    }

    /* JADX INFO: renamed from: I */
    private final Paint m18398I() {
        Paint paint = this.strokePaint;
        if (paint != null) {
            return paint;
        }
        Paint paintM17633a = AndroidPaint_androidKt.m17633a();
        paintM17633a.mo17610B(PaintingStyle.INSTANCE.m18037b());
        this.strokePaint = paintM17633a;
        return paintM17633a;
    }

    /* JADX INFO: renamed from: K */
    private final Paint m18399K(DrawStyle drawStyle) {
        if (Intrinsics.m151739e(drawStyle, Fill.f26874a)) {
            return m18397D();
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new NoWhenBranchMatchedException();
        }
        Paint paintM18398I = m18398I();
        Stroke stroke = (Stroke) drawStyle;
        if (paintM18398I.mo17612D() != stroke.getWidth()) {
            paintM18398I.mo17611C(stroke.getWidth());
        }
        if (!StrokeCap.m18172g(paintM18398I.mo17626t(), stroke.getCap())) {
            paintM18398I.mo17624r(stroke.getCap());
        }
        if (paintM18398I.mo17630x() != stroke.getMiter()) {
            paintM18398I.mo17609A(stroke.getMiter());
        }
        if (!StrokeJoin.m18185g(paintM18398I.mo17629w(), stroke.getJoin())) {
            paintM18398I.mo17627u(stroke.getJoin());
        }
        if (!Intrinsics.m151739e(paintM18398I.getPathEffect(), stroke.getPathEffect())) {
            paintM18398I.mo17614F(stroke.getPathEffect());
        }
        return paintM18398I;
    }

    /* JADX INFO: renamed from: m */
    private final Paint m18400m(long color, DrawStyle style, float alpha, ColorFilter colorFilter, int blendMode, int filterQuality) {
        Paint paintM18399K = m18399K(style);
        long jM18396C = m18396C(color, alpha);
        if (!Color.m17828n(paintM18399K.mo17620b(), jM18396C)) {
            paintM18399K.mo17628v(jM18396C);
        }
        if (paintM18399K.getInternalShader() != null) {
            paintM18399K.mo17616H(null);
        }
        if (!Intrinsics.m151739e(paintM18399K.getInternalColorFilter(), colorFilter)) {
            paintM18399K.mo17617I(colorFilter);
        }
        if (!BlendMode.m17724F(paintM18399K.get_blendMode(), blendMode)) {
            paintM18399K.mo17613E(blendMode);
        }
        if (!FilterQuality.m17890e(paintM18399K.mo17618J(), filterQuality)) {
            paintM18399K.mo17625s(filterQuality);
        }
        return paintM18399K;
    }

    /* JADX INFO: renamed from: n */
    static /* synthetic */ Paint m18401n(CanvasDrawScope canvasDrawScope, long j3, DrawStyle drawStyle, float f3, ColorFilter colorFilter, int i3, int i4, int i5, Object obj) {
        return canvasDrawScope.m18400m(j3, drawStyle, f3, colorFilter, i3, (i5 & 32) != 0 ? DrawScope.INSTANCE.m18478b() : i4);
    }

    /* JADX INFO: renamed from: p */
    private final Paint m18402p(Brush brush, DrawStyle style, float alpha, ColorFilter colorFilter, int blendMode, int filterQuality) {
        Paint paintM18399K = m18399K(style);
        if (brush != null) {
            brush.mo17792a(mo18415b(), paintM18399K, alpha);
        } else {
            if (paintM18399K.getInternalShader() != null) {
                paintM18399K.mo17616H(null);
            }
            long jMo17620b = paintM18399K.mo17620b();
            Color.Companion companion = Color.INSTANCE;
            if (!Color.m17828n(jMo17620b, companion.m17837a())) {
                paintM18399K.mo17628v(companion.m17837a());
            }
            if (paintM18399K.mo17619a() != alpha) {
                paintM18399K.mo17621c(alpha);
            }
        }
        if (!Intrinsics.m151739e(paintM18399K.getInternalColorFilter(), colorFilter)) {
            paintM18399K.mo17617I(colorFilter);
        }
        if (!BlendMode.m17724F(paintM18399K.get_blendMode(), blendMode)) {
            paintM18399K.mo17613E(blendMode);
        }
        if (!FilterQuality.m17890e(paintM18399K.mo17618J(), filterQuality)) {
            paintM18399K.mo17625s(filterQuality);
        }
        return paintM18399K;
    }

    /* JADX INFO: renamed from: q */
    static /* synthetic */ Paint m18403q(CanvasDrawScope canvasDrawScope, Brush brush, DrawStyle drawStyle, float f3, ColorFilter colorFilter, int i3, int i4, int i5, Object obj) {
        if ((i5 & 32) != 0) {
            i4 = DrawScope.INSTANCE.m18478b();
        }
        return canvasDrawScope.m18402p(brush, drawStyle, f3, colorFilter, i3, i4);
    }

    /* JADX INFO: renamed from: t */
    private final Paint m18404t(long color, float strokeWidth, float miter, int cap, int join, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode, int filterQuality) {
        Paint paintM18398I = m18398I();
        long jM18396C = m18396C(color, alpha);
        if (!Color.m17828n(paintM18398I.mo17620b(), jM18396C)) {
            paintM18398I.mo17628v(jM18396C);
        }
        if (paintM18398I.getInternalShader() != null) {
            paintM18398I.mo17616H(null);
        }
        if (!Intrinsics.m151739e(paintM18398I.getInternalColorFilter(), colorFilter)) {
            paintM18398I.mo17617I(colorFilter);
        }
        if (!BlendMode.m17724F(paintM18398I.get_blendMode(), blendMode)) {
            paintM18398I.mo17613E(blendMode);
        }
        if (paintM18398I.mo17612D() != strokeWidth) {
            paintM18398I.mo17611C(strokeWidth);
        }
        if (paintM18398I.mo17630x() != miter) {
            paintM18398I.mo17609A(miter);
        }
        if (!StrokeCap.m18172g(paintM18398I.mo17626t(), cap)) {
            paintM18398I.mo17624r(cap);
        }
        if (!StrokeJoin.m18185g(paintM18398I.mo17629w(), join)) {
            paintM18398I.mo17627u(join);
        }
        if (!Intrinsics.m151739e(paintM18398I.getPathEffect(), pathEffect)) {
            paintM18398I.mo17614F(pathEffect);
        }
        if (!FilterQuality.m17890e(paintM18398I.mo17618J(), filterQuality)) {
            paintM18398I.mo17625s(filterQuality);
        }
        return paintM18398I;
    }

    /* JADX INFO: renamed from: v */
    static /* synthetic */ Paint m18405v(CanvasDrawScope canvasDrawScope, long j3, float f3, float f4, int i3, int i4, PathEffect pathEffect, float f5, ColorFilter colorFilter, int i5, int i6, int i7, Object obj) {
        return canvasDrawScope.m18404t(j3, f3, f4, i3, i4, pathEffect, f5, colorFilter, i5, (i7 & 512) != 0 ? DrawScope.INSTANCE.m18478b() : i6);
    }

    /* JADX INFO: renamed from: x */
    private final Paint m18406x(Brush brush, float strokeWidth, float miter, int cap, int join, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode, int filterQuality) {
        Paint paintM18398I = m18398I();
        if (brush != null) {
            brush.mo17792a(mo18415b(), paintM18398I, alpha);
        } else if (paintM18398I.mo17619a() != alpha) {
            paintM18398I.mo17621c(alpha);
        }
        if (!Intrinsics.m151739e(paintM18398I.getInternalColorFilter(), colorFilter)) {
            paintM18398I.mo17617I(colorFilter);
        }
        if (!BlendMode.m17724F(paintM18398I.get_blendMode(), blendMode)) {
            paintM18398I.mo17613E(blendMode);
        }
        if (paintM18398I.mo17612D() != strokeWidth) {
            paintM18398I.mo17611C(strokeWidth);
        }
        if (paintM18398I.mo17630x() != miter) {
            paintM18398I.mo17609A(miter);
        }
        if (!StrokeCap.m18172g(paintM18398I.mo17626t(), cap)) {
            paintM18398I.mo17624r(cap);
        }
        if (!StrokeJoin.m18185g(paintM18398I.mo17629w(), join)) {
            paintM18398I.mo17627u(join);
        }
        if (!Intrinsics.m151739e(paintM18398I.getPathEffect(), pathEffect)) {
            paintM18398I.mo17614F(pathEffect);
        }
        if (!FilterQuality.m17890e(paintM18398I.mo17618J(), filterQuality)) {
            paintM18398I.mo17625s(filterQuality);
        }
        return paintM18398I;
    }

    /* JADX INFO: renamed from: y */
    static /* synthetic */ Paint m18407y(CanvasDrawScope canvasDrawScope, Brush brush, float f3, float f4, int i3, int i4, PathEffect pathEffect, float f5, ColorFilter colorFilter, int i5, int i6, int i7, Object obj) {
        return canvasDrawScope.m18406x(brush, f3, f4, i3, i4, pathEffect, f5, colorFilter, i5, (i7 & 512) != 0 ? DrawScope.INSTANCE.m18478b() : i6);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: A0 */
    public /* synthetic */ void mo18408A0(GraphicsLayer graphicsLayer, long j3, Function1 function1) {
        DrawScope.CC.m18461c(this, graphicsLayer, j3, function1);
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final DrawParams getDrawParams() {
        return this.drawParams;
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: C0, reason: from getter */
    public DrawContext getDrawContext() {
        return this.drawContext;
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: C1 */
    public float getFontScale() {
        return this.drawParams.m18431f().getFontScale();
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: D1 */
    public /* synthetic */ float mo4383D1(float f3) {
        return AbstractC1841a.m23707g(this, f3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: E0 */
    public /* synthetic */ long mo18411E0() {
        return DrawScope.CC.m18459a(this);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: F1 */
    public void mo18412F1(List points, int pointMode, long color, float strokeWidth, int cap, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17557f(pointMode, points, m18405v(this, color, strokeWidth, 4.0f, cap, StrokeJoin.INSTANCE.m18190b(), pathEffect, alpha, colorFilter, blendMode, 0, 512, null));
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: G0 */
    public /* synthetic */ long mo4384G0(long j3) {
        return AbstractC1841a.m23708h(this, j3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: G1 */
    public void mo18413G1(Brush brush, long start, long end, float strokeWidth, int cap, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17569r(start, end, m18407y(this, brush, strokeWidth, 4.0f, cap, StrokeJoin.INSTANCE.m18190b(), pathEffect, alpha, colorFilter, blendMode, 0, 512, null));
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: H1 */
    public /* synthetic */ int mo4385H1(long j3) {
        return AbstractC1841a.m23701a(this, j3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: K1 */
    public void mo18414K1(ImageBitmap image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode, int filterQuality) {
        this.drawParams.m18430e().mo17558g(image, srcOffset, srcSize, dstOffset, dstSize, m18402p(null, style, alpha, colorFilter, blendMode, filterQuality));
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: O0 */
    public /* synthetic */ long mo4386O0(float f3) {
        return AbstractC1842b.m23711b(this, f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: R */
    public /* synthetic */ long mo4388R(long j3) {
        return AbstractC1841a.m23705e(this, j3);
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: S */
    public /* synthetic */ float mo4389S(long j3) {
        return AbstractC1842b.m23710a(this, j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: U */
    public /* synthetic */ long mo4390U(float f3) {
        return AbstractC1841a.m23709i(this, f3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: b */
    public /* synthetic */ long mo18415b() {
        return DrawScope.CC.m18460b(this);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: b0 */
    public void mo18416b0(Path path, Brush brush, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17572u(path, m18403q(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: b1 */
    public /* synthetic */ int mo4391b1(float f3) {
        return AbstractC1841a.m23702b(this, f3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: d1 */
    public void mo18417d1(long color, long topLeft, long size, long cornerRadius, DrawStyle style, float alpha, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17574w(Offset.m17462m(topLeft), Offset.m17463n(topLeft), Offset.m17462m(topLeft) + Size.m17537i(size), Offset.m17463n(topLeft) + Size.m17535g(size), CornerRadius.m17428e(cornerRadius), CornerRadius.m17429f(cornerRadius), m18401n(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: f1 */
    public /* synthetic */ float mo4392f1(long j3) {
        return AbstractC1841a.m23706f(this, j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    public float getDensity() {
        return this.drawParams.m18431f().getDensity();
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    public LayoutDirection getLayoutDirection() {
        return this.drawParams.m18432g();
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: k0 */
    public void mo18418k0(ImageBitmap image, long topLeft, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17566o(image, topLeft, m18403q(this, null, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: m0 */
    public void mo18419m0(Brush brush, long topLeft, long size, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17565n(Offset.m17462m(topLeft), Offset.m17463n(topLeft), Offset.m17462m(topLeft) + Size.m17537i(size), Offset.m17463n(topLeft) + Size.m17535g(size), m18403q(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: n0 */
    public void mo18420n0(long color, long start, long end, float strokeWidth, int cap, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17569r(start, end, m18405v(this, color, strokeWidth, 4.0f, cap, StrokeJoin.INSTANCE.m18190b(), pathEffect, alpha, colorFilter, blendMode, 0, 512, null));
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: o0 */
    public void mo18421o0(Path path, long color, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17572u(path, m18401n(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: q1 */
    public void mo18422q1(long color, long topLeft, long size, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17565n(Offset.m17462m(topLeft), Offset.m17463n(topLeft), Offset.m17462m(topLeft) + Size.m17537i(size), Offset.m17463n(topLeft) + Size.m17535g(size), m18401n(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: r0 */
    public void mo18423r0(long color, float radius, long center, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17573v(center, radius, m18401n(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: v0 */
    public void mo18424v0(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17559h(Offset.m17462m(topLeft), Offset.m17463n(topLeft), Offset.m17462m(topLeft) + Size.m17537i(size), Offset.m17463n(topLeft) + Size.m17535g(size), startAngle, sweepAngle, useCenter, m18401n(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: w */
    public /* synthetic */ float mo4394w(int i3) {
        return AbstractC1841a.m23704d(this, i3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: z0 */
    public /* synthetic */ float mo4395z0(float f3) {
        return AbstractC1841a.m23703c(this, f3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: z1 */
    public void mo18425z1(Brush brush, long topLeft, long size, long cornerRadius, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.drawParams.m18430e().mo17574w(Offset.m17462m(topLeft), Offset.m17463n(topLeft), Offset.m17462m(topLeft) + Size.m17537i(size), Offset.m17463n(topLeft) + Size.m17535g(size), CornerRadius.m17428e(cornerRadius), CornerRadius.m17429f(cornerRadius), m18403q(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }
}
