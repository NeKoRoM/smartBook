package androidx.compose.p005ui.node;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathEffect;
import androidx.compose.p005ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006Jq\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJY\u0010\u001e\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\u000e2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJO\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#Jw\u0010,\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010(\u001a\u00020$2\b\b\u0002\u0010)\u001a\u00020&2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020*H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-Jk\u00107\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000e2\b\b\u0002\u00102\u001a\u00020\t2\b\b\u0002\u00104\u001a\u0002032\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0003\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b7\u00108Jk\u00109\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000e2\b\b\u0002\u00102\u001a\u00020\t2\b\b\u0002\u00104\u001a\u0002032\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0003\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010:JM\u0010=\u001a\u00020\u00192\u0006\u0010<\u001a\u00020;2\u0006\u0010/\u001a\u00020.2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010>JM\u0010?\u001a\u00020\u00192\u0006\u0010<\u001a\u00020;2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b?\u0010@Jq\u0010E\u001a\u00020\u00192\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000e0A2\u0006\u0010D\u001a\u00020C2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u00102\u001a\u00020\t2\b\b\u0002\u00104\u001a\u0002032\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0003\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bE\u0010FJY\u0010G\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bG\u0010HJY\u0010I\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bI\u0010JJc\u0010M\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010L\u001a\u00020K2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bM\u0010NJc\u0010O\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010L\u001a\u00020K2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0003\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bO\u0010PJ:\u0010U\u001a\u00020\u0019*\u00020Q2\b\b\u0002\u0010\u0011\u001a\u00020&2\u0017\u0010T\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190R¢\u0006\u0002\bSH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020X*\u00020WH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020X*\u00020[H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020W*\u00020[H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b^\u0010_J\u001a\u0010`\u001a\u00020W*\u00020\tH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b`\u0010aJ\u001a\u0010b\u001a\u00020W*\u00020XH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020d*\u00020\u0010H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020\t*\u00020WH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bg\u0010aJ\u0017\u0010h\u001a\u00020\t*\u00020[H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bh\u0010_J\u0017\u0010i\u001a\u00020\u0010*\u00020dH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bi\u0010fJ\u0017\u0010j\u001a\u00020[*\u00020WH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bj\u0010kJ\u001a\u0010l\u001a\u00020[*\u00020\tH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bl\u0010kJ\u000f\u0010m\u001a\u00020\u0019H\u0016¢\u0006\u0004\bm\u0010nJ#\u0010s\u001a\u00020\u0019*\u00020o2\u0006\u0010q\u001a\u00020p2\b\u0010r\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bs\u0010tJ<\u0010y\u001a\u00020\u00192\u0006\u0010q\u001a\u00020p2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010v\u001a\u00020u2\u0006\u0010x\u001a\u00020w2\b\u0010r\u001a\u0004\u0018\u00010QH\u0000ø\u0001\u0000¢\u0006\u0004\by\u0010zJ<\u0010{\u001a\u00020\u00192\u0006\u0010q\u001a\u00020p2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010v\u001a\u00020u2\u0006\u0010x\u001a\u00020o2\b\u0010r\u001a\u0004\u0018\u00010QH\u0000ø\u0001\u0000¢\u0006\u0004\b{\u0010|R\u0018\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010x\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u001d\u001a\u00020\u000e8VX\u0096\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u0087\u0001\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u0086\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001b\u0010\u0011\u001a\u00020\u00108VX\u0096\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\u001a\u0005\b}\u0010\u0084\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0092\u0001"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNodeDrawScope;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "canvasDrawScope", "<init>", "(Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "Landroidx/compose/ui/graphics/Color;", "color", "", "startAngle", "sweepAngle", "", "useCenter", "Landroidx/compose/ui/geometry/Offset;", "topLeft", "Landroidx/compose/ui/geometry/Size;", "size", "alpha", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", TtmlNode.TAG_STYLE, "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", "", "v0", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "radius", TtmlNode.CENTER, "r0", "(JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/ImageBitmap;", "image", "k0", "(Landroidx/compose/ui/graphics/ImageBitmap;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/unit/IntOffset;", "srcOffset", "Landroidx/compose/ui/unit/IntSize;", "srcSize", "dstOffset", "dstSize", "Landroidx/compose/ui/graphics/FilterQuality;", "filterQuality", "K1", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;II)V", "Landroidx/compose/ui/graphics/Brush;", "brush", "start", TtmlNode.END, "strokeWidth", "Landroidx/compose/ui/graphics/StrokeCap;", "cap", "Landroidx/compose/ui/graphics/PathEffect;", "pathEffect", "G1", "(Landroidx/compose/ui/graphics/Brush;JJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "n0", "(JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/Path;", "path", "b0", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "o0", "(Landroidx/compose/ui/graphics/Path;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "", "points", "Landroidx/compose/ui/graphics/PointMode;", "pointMode", "F1", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "m0", "(Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "q1", "(JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/geometry/CornerRadius;", "cornerRadius", "z1", "(Landroidx/compose/ui/graphics/Brush;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "d1", "(JJJJLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "A0", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/Dp;", "", "b1", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "H1", "(J)I", "S", "(J)F", "z0", "(F)F", "w", "(I)F", "Landroidx/compose/ui/unit/DpSize;", "R", "(J)J", "D1", "f1", "G0", "O0", "(F)J", "U", "J0", "()V", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "layer", TtmlNode.TAG_P, "(Landroidx/compose/ui/node/DrawModifierNode;Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Landroidx/compose/ui/node/NodeCoordinator;", "coordinator", "Landroidx/compose/ui/Modifier$Node;", "drawNode", "m", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/node/NodeCoordinator;Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", C13832nb.f102296q, "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/node/NodeCoordinator;Landroidx/compose/ui/node/DrawModifierNode;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "getCanvasDrawScope", "()Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "c", "Landroidx/compose/ui/node/DrawModifierNode;", "E0", "()J", "getDensity", "()F", "density", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "C0", "()Landroidx/compose/ui/graphics/drawscope/DrawContext;", "drawContext", "C1", "fontScale", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutNodeDrawScope implements DrawScope, ContentDrawScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CanvasDrawScope canvasDrawScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private DrawModifierNode drawNode;

    public LayoutNodeDrawScope(CanvasDrawScope canvasDrawScope) {
        this.canvasDrawScope = canvasDrawScope;
    }

    public /* synthetic */ LayoutNodeDrawScope(CanvasDrawScope canvasDrawScope, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new CanvasDrawScope() : canvasDrawScope);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: A0 */
    public void mo18408A0(GraphicsLayer graphicsLayer, long j3, Function1 function1) {
        this.canvasDrawScope.mo18408A0(graphicsLayer, j3, function1);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: C0 */
    public DrawContext getDrawContext() {
        return this.canvasDrawScope.getDrawContext();
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: C1 */
    public float getFontScale() {
        return this.canvasDrawScope.getFontScale();
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: D1 */
    public float mo4383D1(float f3) {
        return this.canvasDrawScope.mo4383D1(f3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: E0 */
    public long mo18411E0() {
        return this.canvasDrawScope.mo18411E0();
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: F1 */
    public void mo18412F1(List points, int pointMode, long color, float strokeWidth, int cap, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18412F1(points, pointMode, color, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: G0 */
    public long mo4384G0(long j3) {
        return this.canvasDrawScope.mo4384G0(j3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: G1 */
    public void mo18413G1(Brush brush, long start, long end, float strokeWidth, int cap, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18413G1(brush, start, end, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: H1 */
    public int mo4385H1(long j3) {
        return this.canvasDrawScope.mo4385H1(j3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // androidx.compose.p005ui.graphics.drawscope.ContentDrawScope
    /* JADX INFO: renamed from: J0 */
    public void mo18457J0() {
        Canvas canvasMo18442e = getDrawContext().mo18442e();
        DrawModifierNode drawModifierNode = this.drawNode;
        Intrinsics.m151741g(drawModifierNode);
        ?? M20264b = LayoutNodeDrawScopeKt.m20264b(drawModifierNode);
        if (M20264b == 0) {
            NodeCoordinator nodeCoordinatorM19991h = DelegatableNodeKt.m19991h(drawModifierNode, NodeKind.m20631a(4));
            if (nodeCoordinatorM19991h.mo20070r2() == drawModifierNode.getNode()) {
                nodeCoordinatorM19991h = nodeCoordinatorM19991h.getWrapped();
                Intrinsics.m151741g(nodeCoordinatorM19991h);
            }
            nodeCoordinatorM19991h.mo20064N2(canvasMo18442e, getDrawContext().getGraphicsLayer());
            return;
        }
        int iM20631a = NodeKind.m20631a(4);
        ?? mutableVector = 0;
        while (M20264b != 0) {
            if (M20264b instanceof DrawModifierNode) {
                m20262p((DrawModifierNode) M20264b, canvasMo18442e, getDrawContext().getGraphicsLayer());
            } else if ((M20264b.getKindSet() & iM20631a) != 0 && (M20264b instanceof DelegatingNode)) {
                Modifier.Node delegate = ((DelegatingNode) M20264b).getDelegate();
                int i3 = 0;
                M20264b = M20264b;
                mutableVector = mutableVector;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iM20631a) != 0) {
                        i3++;
                        mutableVector = mutableVector;
                        if (i3 == 1) {
                            M20264b = delegate;
                        } else {
                            if (mutableVector == 0) {
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            }
                            if (M20264b != 0) {
                                mutableVector.m16059b(M20264b);
                                M20264b = 0;
                            }
                            mutableVector.m16059b(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    M20264b = M20264b;
                    mutableVector = mutableVector;
                }
                if (i3 == 1) {
                }
            }
            M20264b = DelegatableNodeKt.m19990g(mutableVector);
        }
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: K1 */
    public void mo18414K1(ImageBitmap image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode, int filterQuality) {
        this.canvasDrawScope.mo18414K1(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, filterQuality);
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: O0 */
    public long mo4386O0(float f3) {
        return this.canvasDrawScope.mo4386O0(f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: R */
    public long mo4388R(long j3) {
        return this.canvasDrawScope.mo4388R(j3);
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: S */
    public float mo4389S(long j3) {
        return this.canvasDrawScope.mo4389S(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: U */
    public long mo4390U(float f3) {
        return this.canvasDrawScope.mo4390U(f3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: b */
    public long mo18415b() {
        return this.canvasDrawScope.mo18415b();
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: b0 */
    public void mo18416b0(Path path, Brush brush, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18416b0(path, brush, alpha, style, colorFilter, blendMode);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: b1 */
    public int mo4391b1(float f3) {
        return this.canvasDrawScope.mo4391b1(f3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: d1 */
    public void mo18417d1(long color, long topLeft, long size, long cornerRadius, DrawStyle style, float alpha, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18417d1(color, topLeft, size, cornerRadius, style, alpha, colorFilter, blendMode);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: f1 */
    public float mo4392f1(long j3) {
        return this.canvasDrawScope.mo4392f1(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    public float getDensity() {
        return this.canvasDrawScope.getDensity();
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    public LayoutDirection getLayoutDirection() {
        return this.canvasDrawScope.getLayoutDirection();
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: k0 */
    public void mo18418k0(ImageBitmap image, long topLeft, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18418k0(image, topLeft, alpha, style, colorFilter, blendMode);
    }

    /* JADX INFO: renamed from: m */
    public final void m20260m(Canvas canvas, long size, NodeCoordinator coordinator, Modifier.Node drawNode, GraphicsLayer layer) {
        int iM20631a = NodeKind.m20631a(4);
        Modifier.Node nodeM19990g = drawNode;
        MutableVector mutableVector = null;
        while (nodeM19990g != null) {
            if (nodeM19990g instanceof DrawModifierNode) {
                m20261n(canvas, size, coordinator, (DrawModifierNode) nodeM19990g, layer);
            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                int i3 = 0;
                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                    if ((delegate.getKindSet() & iM20631a) != 0) {
                        i3++;
                        if (i3 == 1) {
                            nodeM19990g = delegate;
                        } else {
                            if (mutableVector == null) {
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            }
                            if (nodeM19990g != null) {
                                mutableVector.m16059b(nodeM19990g);
                                nodeM19990g = null;
                            }
                            mutableVector.m16059b(delegate);
                        }
                    }
                }
                if (i3 == 1) {
                }
            }
            nodeM19990g = DelegatableNodeKt.m19990g(mutableVector);
        }
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: m0 */
    public void mo18419m0(Brush brush, long topLeft, long size, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18419m0(brush, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    /* JADX INFO: renamed from: n */
    public final void m20261n(Canvas canvas, long size, NodeCoordinator coordinator, DrawModifierNode drawNode, GraphicsLayer layer) {
        DrawModifierNode drawModifierNode = this.drawNode;
        this.drawNode = drawNode;
        CanvasDrawScope canvasDrawScope = this.canvasDrawScope;
        LayoutDirection layoutDirection = coordinator.getLayoutDirection();
        Density density = canvasDrawScope.getDrawContext().getDensity();
        LayoutDirection layoutDirection2 = canvasDrawScope.getDrawContext().getLayoutDirection();
        Canvas canvasMo18442e = canvasDrawScope.getDrawContext().mo18442e();
        long jMo18439b = canvasDrawScope.getDrawContext().mo18439b();
        GraphicsLayer graphicsLayer = canvasDrawScope.getDrawContext().getGraphicsLayer();
        DrawContext drawContext = canvasDrawScope.getDrawContext();
        drawContext.mo18440c(coordinator);
        drawContext.mo18438a(layoutDirection);
        drawContext.mo18446i(canvas);
        drawContext.mo18443f(size);
        drawContext.mo18445h(layer);
        canvas.mo17556e();
        try {
            drawNode.mo2969t(this);
            canvas.mo17567p();
            DrawContext drawContext2 = canvasDrawScope.getDrawContext();
            drawContext2.mo18440c(density);
            drawContext2.mo18438a(layoutDirection2);
            drawContext2.mo18446i(canvasMo18442e);
            drawContext2.mo18443f(jMo18439b);
            drawContext2.mo18445h(graphicsLayer);
            this.drawNode = drawModifierNode;
        } catch (Throwable th) {
            canvas.mo17567p();
            DrawContext drawContext3 = canvasDrawScope.getDrawContext();
            drawContext3.mo18440c(density);
            drawContext3.mo18438a(layoutDirection2);
            drawContext3.mo18446i(canvasMo18442e);
            drawContext3.mo18443f(jMo18439b);
            drawContext3.mo18445h(graphicsLayer);
            throw th;
        }
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: n0 */
    public void mo18420n0(long color, long start, long end, float strokeWidth, int cap, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18420n0(color, start, end, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: o0 */
    public void mo18421o0(Path path, long color, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18421o0(path, color, alpha, style, colorFilter, blendMode);
    }

    /* JADX INFO: renamed from: p */
    public final void m20262p(DrawModifierNode drawModifierNode, Canvas canvas, GraphicsLayer graphicsLayer) {
        NodeCoordinator nodeCoordinatorM19991h = DelegatableNodeKt.m19991h(drawModifierNode, NodeKind.m20631a(4));
        nodeCoordinatorM19991h.getLayoutNode().m20204c0().m20261n(canvas, IntSizeKt.m23646e(nodeCoordinatorM19991h.mo19651a()), nodeCoordinatorM19991h, drawModifierNode, graphicsLayer);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: q1 */
    public void mo18422q1(long color, long topLeft, long size, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18422q1(color, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: r0 */
    public void mo18423r0(long color, float radius, long center, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18423r0(color, radius, center, alpha, style, colorFilter, blendMode);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: v0 */
    public void mo18424v0(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18424v0(color, startAngle, sweepAngle, useCenter, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: w */
    public float mo4394w(int i3) {
        return this.canvasDrawScope.mo4394w(i3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: z0 */
    public float mo4395z0(float f3) {
        return this.canvasDrawScope.mo4395z0(f3);
    }

    @Override // androidx.compose.p005ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: z1 */
    public void mo18425z1(Brush brush, long topLeft, long size, long cornerRadius, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode) {
        this.canvasDrawScope.mo18425z1(brush, topLeft, size, cornerRadius, alpha, style, colorFilter, blendMode);
    }
}
