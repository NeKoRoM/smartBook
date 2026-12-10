package androidx.compose.p005ui.graphics.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.os.Build;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.p005ui.geometry.CornerRadiusKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RoundRectKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.AbstractC1562p0;
import androidx.compose.p005ui.graphics.AbstractC1568q2;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.p005ui.graphics.AndroidPaint_androidKt;
import androidx.compose.p005ui.graphics.AndroidPath;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.Paint;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.RenderEffect;
import androidx.compose.p005ui.graphics.drawscope.DrawContextKt;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0093\u00012\u00020\u0001:\u0002µ\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u0010J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0010JA\u0010-\u001a\u00020\f2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020\n2\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f0)¢\u0006\u0002\b+ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0004\b1\u00102J!\u00104\u001a\u00020\f2\u0006\u00100\u001a\u00020/2\b\u00103\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\fH\u0000¢\u0006\u0004\b6\u0010\u0010J\u000f\u00107\u001a\u00020\fH\u0000¢\u0006\u0004\b7\u0010\u0010J\u0015\u00108\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b8\u00109J.\u0010>\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020:2\b\b\u0002\u0010\u000b\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020<ø\u0001\u0000¢\u0006\u0004\b>\u0010?J$\u0010@\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020:2\b\b\u0002\u0010\u000b\u001a\u00020;ø\u0001\u0000¢\u0006\u0004\b@\u0010\u000eJ\u0010\u0010B\u001a\u00020AH\u0086@¢\u0006\u0004\bB\u0010CR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010GR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010HR\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010IR'\u0010K\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\f0)¢\u0006\u0002\b+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001c\u0010T\u001a\u00020:8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bR\u0010SR\u001c\u0010V\u001a\u00020;8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bU\u0010SR\u0016\u0010X\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010$R\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0016\u0010c\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010PR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010o\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR$\u0010t\u001a\u00020N2\u0006\u0010p\u001a\u00020N8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bq\u0010P\u001a\u0004\br\u0010sR0\u0010\t\u001a\u00020\b2\u0006\u0010u\u001a\u00020\b8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bv\u0010S\u001a\u0004\bw\u0010x\"\u0004\bP\u0010yR0\u0010\u000b\u001a\u00020\n2\u0006\u0010u\u001a\u00020\n8\u0006@BX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bz\u0010S\u001a\u0004\bz\u0010x\"\u0004\b{\u0010yR0\u0010}\u001a\u00020:2\u0006\u0010u\u001a\u00020:8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bw\u0010S\u001a\u0004\b`\u0010x\"\u0004\b|\u0010yR-\u0010\u0082\u0001\u001a\u00020~2\u0006\u0010u\u001a\u00020~8F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\u001a\u0004\bZ\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R(\u0010\u0086\u0001\u001a\u00020<2\u0006\u0010u\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bO\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R/\u0010\u0089\u0001\u001a\u00030\u0087\u00012\u0007\u0010u\u001a\u00030\u0087\u00018F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\u001a\u0004\bR\u0010\u007f\"\u0006\b\u0088\u0001\u0010\u0081\u0001R.\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008a\u00012\t\u0010u\u001a\u0005\u0018\u00010\u008a\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bW\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R(\u0010\u0090\u0001\u001a\u00020<2\u0006\u0010u\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bm\u0010\u0083\u0001\"\u0006\b\u008f\u0001\u0010\u0085\u0001R(\u0010\u0092\u0001\u001a\u00020<2\u0006\u0010u\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bq\u0010\u0083\u0001\"\u0006\b\u0091\u0001\u0010\u0085\u0001R)\u0010\u0095\u0001\u001a\u00020<2\u0006\u0010u\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0093\u0001\u0010\u0083\u0001\"\u0006\b\u0094\u0001\u0010\u0085\u0001R)\u0010\u0098\u0001\u001a\u00020<2\u0006\u0010u\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0001\u0010\u0083\u0001\"\u0006\b\u0097\u0001\u0010\u0085\u0001R(\u0010\u009a\u0001\u001a\u00020<2\u0006\u0010u\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bv\u0010\u0083\u0001\"\u0006\b\u0099\u0001\u0010\u0085\u0001R(\u0010\u009c\u0001\u001a\u00020<2\u0006\u0010u\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bb\u0010\u0083\u0001\"\u0006\b\u009b\u0001\u0010\u0085\u0001R(\u0010\u009e\u0001\u001a\u00020<2\u0006\u0010u\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\be\u0010\u0083\u0001\"\u0006\b\u009d\u0001\u0010\u0085\u0001R(\u0010 \u0001\u001a\u00020<2\u0006\u0010u\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bi\u0010\u0083\u0001\"\u0006\b\u009f\u0001\u0010\u0085\u0001R(\u0010¢\u0001\u001a\u00020<2\u0006\u0010u\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\b¡\u0001\u0010\u0083\u0001\"\u0005\bj\u0010\u0085\u0001R-\u0010¥\u0001\u001a\u00020N2\u0006\u0010u\u001a\u00020N8F@FX\u0086\u000e¢\u0006\u0014\u0012\u0005\b¤\u0001\u0010\u0010\u001a\u0004\bU\u0010s\"\u0005\bS\u0010£\u0001R/\u0010«\u0001\u001a\u0005\u0018\u00010¦\u00012\t\u0010u\u001a\u0005\u0018\u00010¦\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R\u0013\u0010\u00ad\u0001\u001a\u00020Y8F¢\u0006\u0007\u001a\u0005\b]\u0010¬\u0001R/\u0010±\u0001\u001a\u00030®\u00012\u0007\u0010u\u001a\u00030®\u00018F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\u001a\u0005\b¯\u0001\u0010x\"\u0005\b°\u0001\u0010yR/\u0010´\u0001\u001a\u00030®\u00012\u0007\u0010u\u001a\u00030®\u00018F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\u001a\u0005\b²\u0001\u0010x\"\u0005\b³\u0001\u0010y\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¶\u0001"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "", "Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "impl", "Landroidx/compose/ui/graphics/layer/LayerManager;", "layerManager", "<init>", "(Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;Landroidx/compose/ui/graphics/layer/LayerManager;)V", "Landroidx/compose/ui/unit/IntOffset;", "topLeft", "Landroidx/compose/ui/unit/IntSize;", "size", "", "N", "(JJ)V", "C", "()V", "graphicsLayer", "a", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Landroid/graphics/Canvas;", "androidCanvas", "d0", "(Landroid/graphics/Canvas;)V", "D", "z", "A", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/Path;", "path", "Landroid/graphics/Outline;", "e0", "(Landroidx/compose/ui/graphics/Path;)Landroid/graphics/Outline;", "y", "()Landroid/graphics/Outline;", "c", "F", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "block", "B", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "f", "(Landroidx/compose/ui/graphics/Canvas;)V", "parentLayer", "e", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "E", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "L", "(Landroidx/compose/ui/graphics/Path;)V", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/geometry/Size;", "", "cornerRadius", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(JJF)V", "O", "Landroidx/compose/ui/graphics/ImageBitmap;", "c0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "getImpl$ui_graphics_release", "()Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "Landroidx/compose/ui/graphics/layer/LayerManager;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/LayoutDirection;", "Lkotlin/jvm/functions/Function1;", "drawBlock", "Landroid/graphics/Outline;", "androidOutline", "", "g", "Z", "outlineDirty", "h", "J", "roundRectOutlineTopLeft", "i", "roundRectOutlineSize", "j", "roundRectCornerRadius", "Landroidx/compose/ui/graphics/Outline;", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/ui/graphics/Outline;", "internalOutline", "l", "Landroidx/compose/ui/graphics/Path;", "outlinePath", "m", "roundRectClipPath", C13832nb.f102296q, "usePathForClip", "Landroidx/compose/ui/graphics/Paint;", "o", "Landroidx/compose/ui/graphics/Paint;", "softwareLayerPaint", "", TtmlNode.TAG_P, "I", "parentLayerUsages", "Landroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker;", "childDependenciesTracker", "<set-?>", "r", "x", "()Z", "isReleased", "value", "s", "u", "()J", "(J)V", "t", "X", "M", "pivotOffset", "Landroidx/compose/ui/graphics/layer/CompositingStrategy;", "()I", "K", "(I)V", "compositingStrategy", "()F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(F)V", "alpha", "Landroidx/compose/ui/graphics/BlendMode;", "setBlendMode-s9anfk8", "blendMode", "Landroidx/compose/ui/graphics/ColorFilter;", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "colorFilter", "U", "scaleX", "V", "scaleY", "v", "a0", "translationX", "w", "b0", "translationY", "W", "shadowElevation", "Q", "rotationX", "R", "rotationY", "S", "rotationZ", "getCameraDistance", "cameraDistance", "(Z)V", "getClip$annotations", "clip", "Landroidx/compose/ui/graphics/RenderEffect;", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "P", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "()Landroidx/compose/ui/graphics/Outline;", "outline", "Landroidx/compose/ui/graphics/Color;", "getAmbientShadowColor-0d7_KjU", "H", "ambientShadowColor", "getSpotShadowColor-0d7_KjU", "Y", "spotShadowColor", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GraphicsLayer {

    /* JADX INFO: renamed from: w */
    private static final LayerSnapshotImpl f26894w;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final GraphicsLayerImpl impl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LayerManager layerManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Outline androidOutline;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private long roundRectOutlineTopLeft;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private long roundRectOutlineSize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float roundRectCornerRadius;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private androidx.compose.p005ui.graphics.Outline internalOutline;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Path outlinePath;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Path roundRectClipPath;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean usePathForClip;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Paint softwareLayerPaint;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int parentLayerUsages;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final ChildLayerDependenciesTracker childDependenciesTracker;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean isReleased;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private long topLeft;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private long pivotOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Density density = DrawContextKt.m18458a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Function1 drawBlock = new Function1<DrawScope, Unit>() { // from class: androidx.compose.ui.graphics.layer.GraphicsLayer$drawBlock$1
        /* JADX INFO: renamed from: b */
        public final void m18599b(DrawScope drawScope) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m18599b((DrawScope) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean outlineDirty = true;

    static {
        LayerSnapshotImpl layerSnapshotImpl;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            layerSnapshotImpl = LayerSnapshotV28.f27043a;
        } else {
            layerSnapshotImpl = (i3 < 22 || !SurfaceUtils.f27054a.m18683a()) ? LayerSnapshotV21.f27032a : LayerSnapshotV22.f27033a;
        }
        f26894w = layerSnapshotImpl;
    }

    public GraphicsLayer(GraphicsLayerImpl graphicsLayerImpl, LayerManager layerManager) {
        this.impl = graphicsLayerImpl;
        this.layerManager = layerManager;
        Offset.Companion companion = Offset.INSTANCE;
        this.roundRectOutlineTopLeft = companion.m17474c();
        this.roundRectOutlineSize = Size.INSTANCE.m17542a();
        this.childDependenciesTracker = new ChildLayerDependenciesTracker();
        graphicsLayerImpl.mo18633s(false);
        this.topLeft = IntOffset.INSTANCE.m23609a();
        this.size = IntSize.INSTANCE.m23641a();
        this.pivotOffset = companion.m17473b();
    }

    /* JADX INFO: renamed from: A */
    private final void m18542A() {
        this.parentLayerUsages--;
        m18550c();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[LOOP:0: B:20:0x005c->B:30:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[EDGE_INSN: B:34:0x0096->B:31:0x0096 BREAK  A[LOOP:0: B:20:0x005c->B:30:0x0093], SYNTHETIC] */
    /* JADX INFO: renamed from: C */
    private final void m18543C() {
        ChildLayerDependenciesTracker childLayerDependenciesTracker = this.childDependenciesTracker;
        childLayerDependenciesTracker.oldDependency = childLayerDependenciesTracker.dependency;
        MutableScatterSet mutableScatterSet = childLayerDependenciesTracker.dependenciesSet;
        if (mutableScatterSet != null && mutableScatterSet.m2618f()) {
            MutableScatterSet mutableScatterSetM2622a = childLayerDependenciesTracker.oldDependenciesSet;
            if (mutableScatterSetM2622a == null) {
                mutableScatterSetM2622a = ScatterSetKt.m2622a();
                childLayerDependenciesTracker.oldDependenciesSet = mutableScatterSetM2622a;
            }
            mutableScatterSetM2622a.m2536j(mutableScatterSet);
            mutableScatterSet.m2540n();
        }
        childLayerDependenciesTracker.trackingInProgress = true;
        this.impl.mo18601B(this.density, this.layoutDirection, this, this.drawBlock);
        childLayerDependenciesTracker.trackingInProgress = false;
        GraphicsLayer graphicsLayer = childLayerDependenciesTracker.oldDependency;
        if (graphicsLayer != null) {
            graphicsLayer.m18542A();
        }
        MutableScatterSet mutableScatterSet2 = childLayerDependenciesTracker.oldDependenciesSet;
        if (mutableScatterSet2 == null || !mutableScatterSet2.m2618f()) {
            return;
        }
        Object[] objArr = mutableScatterSet2.elements;
        long[] jArr = mutableScatterSet2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            ((GraphicsLayer) objArr[(i3 << 3) + i5]).m18542A();
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        mutableScatterSet2.m2540n();
    }

    /* JADX INFO: renamed from: D */
    private final void m18544D() {
        if (this.impl.mo18627m()) {
            return;
        }
        try {
            m18543C();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: F */
    private final void m18545F() {
        this.internalOutline = null;
        this.outlinePath = null;
        this.roundRectOutlineSize = Size.INSTANCE.m17542a();
        this.roundRectOutlineTopLeft = Offset.INSTANCE.m17474c();
        this.roundRectCornerRadius = 0.0f;
        this.outlineDirty = true;
        this.usePathForClip = false;
    }

    /* JADX INFO: renamed from: N */
    private final void m18546N(long topLeft, long size) {
        this.impl.mo18603D(IntOffset.m23601h(topLeft), IntOffset.m23602i(topLeft), size);
    }

    /* JADX INFO: renamed from: X */
    private final void m18547X(long j3) {
        if (IntSize.m23635e(this.size, j3)) {
            return;
        }
        this.size = j3;
        m18546N(this.topLeft, j3);
        if (this.roundRectOutlineSize == 9205357640488583168L) {
            this.outlineDirty = true;
            m18549b();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m18548a(GraphicsLayer graphicsLayer) {
        if (this.childDependenciesTracker.m18529i(graphicsLayer)) {
            graphicsLayer.m18554z();
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m18549b() {
        if (this.outlineDirty) {
            if (m18583i() || m18593s() > 0.0f) {
                Path path = this.outlinePath;
                if (path != null) {
                    Outline outlineM18552e0 = m18552e0(path);
                    outlineM18552e0.setAlpha(m18581g());
                    this.impl.mo18628n(outlineM18552e0);
                } else {
                    Outline outlineM18553y = m18553y();
                    long jM23646e = IntSizeKt.m23646e(this.size);
                    long j3 = this.roundRectOutlineTopLeft;
                    long j4 = this.roundRectOutlineSize;
                    if (j4 != 9205357640488583168L) {
                        jM23646e = j4;
                    }
                    outlineM18553y.setRoundRect(Math.round(Offset.m17462m(j3)), Math.round(Offset.m17463n(j3)), Math.round(Offset.m17462m(j3) + Size.m17537i(jM23646e)), Math.round(Offset.m17463n(j3) + Size.m17535g(jM23646e)), this.roundRectCornerRadius);
                    outlineM18553y.setAlpha(m18581g());
                    this.impl.mo18628n(outlineM18553y);
                }
            } else {
                this.impl.mo18628n(null);
            }
        }
        this.outlineDirty = false;
    }

    /* JADX INFO: renamed from: c */
    private final void m18550c() {
        if (this.isReleased && this.parentLayerUsages == 0) {
            LayerManager layerManager = this.layerManager;
            if (layerManager != null) {
                layerManager.m18666e(this);
            } else {
                m18578d();
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    private final void m18551d0(Canvas androidCanvas) {
        float fM23601h = IntOffset.m23601h(this.topLeft);
        float fM23602i = IntOffset.m23602i(this.topLeft);
        float fM23601h2 = IntOffset.m23601h(this.topLeft) + IntSize.m23637g(this.size);
        float fM23602i2 = IntOffset.m23602i(this.topLeft) + IntSize.m23636f(this.size);
        float fM18581g = m18581g();
        ColorFilter colorFilterM18584j = m18584j();
        int iM18582h = m18582h();
        if (fM18581g < 1.0f || !BlendMode.m17724F(iM18582h, BlendMode.INSTANCE.m17755B()) || colorFilterM18584j != null || CompositingStrategy.m18535f(m18585k(), CompositingStrategy.INSTANCE.m18541c())) {
            Paint paintM17633a = this.softwareLayerPaint;
            if (paintM17633a == null) {
                paintM17633a = AndroidPaint_androidKt.m17633a();
                this.softwareLayerPaint = paintM17633a;
            }
            paintM17633a.mo17621c(fM18581g);
            paintM17633a.mo17613E(iM18582h);
            paintM17633a.mo17617I(colorFilterM18584j);
            androidCanvas.saveLayer(fM23601h, fM23602i, fM23601h2, fM23602i2, paintM17633a.getInternalPaint());
        } else {
            androidCanvas.save();
        }
        androidCanvas.translate(fM23601h, fM23602i);
        androidCanvas.concat(this.impl.mo18637w());
    }

    /* JADX INFO: renamed from: e0 */
    private final Outline m18552e0(Path path) {
        Outline outlineM18553y = m18553y();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 28 || path.mo17666k()) {
            if (i3 > 30) {
                OutlineVerificationHelper.f27049a.m18673a(outlineM18553y, path);
            } else {
                if (!(path instanceof AndroidPath)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outlineM18553y.setConvexPath(((AndroidPath) path).getInternalPath());
            }
            this.usePathForClip = !outlineM18553y.canClip();
        } else {
            Outline outline = this.androidOutline;
            if (outline != null) {
                outline.setEmpty();
            }
            this.usePathForClip = true;
            this.impl.mo18610K(true);
        }
        this.outlinePath = path;
        return outlineM18553y;
    }

    /* JADX INFO: renamed from: y */
    private final Outline m18553y() {
        Outline outline = this.androidOutline;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.androidOutline = outline2;
        return outline2;
    }

    /* JADX INFO: renamed from: z */
    private final void m18554z() {
        this.parentLayerUsages++;
    }

    /* JADX INFO: renamed from: B */
    public final void m18555B(Density density, LayoutDirection layoutDirection, long size, Function1 block) {
        m18547X(size);
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.drawBlock = block;
        this.impl.mo18610K(true);
        m18543C();
    }

    /* JADX INFO: renamed from: E */
    public final void m18556E() {
        if (this.isReleased) {
            return;
        }
        this.isReleased = true;
        m18550c();
    }

    /* JADX INFO: renamed from: G */
    public final void m18557G(float f3) {
        if (this.impl.getAlpha() == f3) {
            return;
        }
        this.impl.mo18617c(f3);
    }

    /* JADX INFO: renamed from: H */
    public final void m18558H(long j3) {
        if (Color.m17828n(j3, this.impl.getAmbientShadowColor())) {
            return;
        }
        this.impl.mo18606G(j3);
    }

    /* JADX INFO: renamed from: I */
    public final void m18559I(float f3) {
        if (this.impl.getCameraDistance() == f3) {
            return;
        }
        this.impl.mo18619e(f3);
    }

    /* JADX INFO: renamed from: J */
    public final void m18560J(boolean z2) {
        if (this.impl.getClip() != z2) {
            this.impl.mo18633s(z2);
            this.outlineDirty = true;
            m18549b();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m18561K(int i3) {
        if (CompositingStrategy.m18535f(this.impl.getCompositingStrategy(), i3)) {
            return;
        }
        this.impl.mo18614O(i3);
    }

    /* JADX INFO: renamed from: L */
    public final void m18562L(Path path) {
        m18545F();
        this.outlinePath = path;
        m18549b();
    }

    /* JADX INFO: renamed from: M */
    public final void m18563M(long j3) {
        if (Offset.m17459j(this.pivotOffset, j3)) {
            return;
        }
        this.pivotOffset = j3;
        this.impl.mo18612M(j3);
    }

    /* JADX INFO: renamed from: O */
    public final void m18564O(long topLeft, long size) {
        m18569T(topLeft, size, 0.0f);
    }

    /* JADX INFO: renamed from: P */
    public final void m18565P(RenderEffect renderEffect) {
        if (Intrinsics.m151739e(this.impl.getRenderEffect(), renderEffect)) {
            return;
        }
        this.impl.mo18624j(renderEffect);
    }

    /* JADX INFO: renamed from: Q */
    public final void m18566Q(float f3) {
        if (this.impl.getRotationX() == f3) {
            return;
        }
        this.impl.mo18620f(f3);
    }

    /* JADX INFO: renamed from: R */
    public final void m18567R(float f3) {
        if (this.impl.getRotationY() == f3) {
            return;
        }
        this.impl.mo18621g(f3);
    }

    /* JADX INFO: renamed from: S */
    public final void m18568S(float f3) {
        if (this.impl.getRotationZ() == f3) {
            return;
        }
        this.impl.mo18622h(f3);
    }

    /* JADX INFO: renamed from: T */
    public final void m18569T(long topLeft, long size, float cornerRadius) {
        if (Offset.m17459j(this.roundRectOutlineTopLeft, topLeft) && Size.m17534f(this.roundRectOutlineSize, size) && this.roundRectCornerRadius == cornerRadius && this.outlinePath == null) {
            return;
        }
        m18545F();
        this.roundRectOutlineTopLeft = topLeft;
        this.roundRectOutlineSize = size;
        this.roundRectCornerRadius = cornerRadius;
        m18549b();
    }

    /* JADX INFO: renamed from: U */
    public final void m18570U(float f3) {
        if (this.impl.getScaleX() == f3) {
            return;
        }
        this.impl.mo18623i(f3);
    }

    /* JADX INFO: renamed from: V */
    public final void m18571V(float f3) {
        if (this.impl.getScaleY() == f3) {
            return;
        }
        this.impl.mo18625k(f3);
    }

    /* JADX INFO: renamed from: W */
    public final void m18572W(float f3) {
        if (this.impl.getShadowElevation() == f3) {
            return;
        }
        this.impl.mo18635u(f3);
        this.impl.mo18633s(m18583i() || f3 > 0.0f);
        this.outlineDirty = true;
        m18549b();
    }

    /* JADX INFO: renamed from: Y */
    public final void m18573Y(long j3) {
        if (Color.m17828n(j3, this.impl.getSpotShadowColor())) {
            return;
        }
        this.impl.mo18607H(j3);
    }

    /* JADX INFO: renamed from: Z */
    public final void m18574Z(long j3) {
        if (IntOffset.m23600g(this.topLeft, j3)) {
            return;
        }
        this.topLeft = j3;
        m18546N(j3, this.size);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m18575a0(float f3) {
        if (this.impl.getTranslationX() == f3) {
            return;
        }
        this.impl.mo18626l(f3);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m18576b0(float f3) {
        if (this.impl.getTranslationY() == f3) {
            return;
        }
        this.impl.mo18618d(f3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c0 */
    public final Object m18577c0(Continuation continuation) {
        GraphicsLayer$toImageBitmap$1 graphicsLayer$toImageBitmap$1;
        if (continuation instanceof GraphicsLayer$toImageBitmap$1) {
            graphicsLayer$toImageBitmap$1 = (GraphicsLayer$toImageBitmap$1) continuation;
            int i3 = graphicsLayer$toImageBitmap$1.f26919n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                graphicsLayer$toImageBitmap$1.f26919n = i3 - Integer.MIN_VALUE;
            } else {
                graphicsLayer$toImageBitmap$1 = new GraphicsLayer$toImageBitmap$1(this, continuation);
            }
        } else {
            graphicsLayer$toImageBitmap$1 = new GraphicsLayer$toImageBitmap$1(this, continuation);
        }
        Object objMo18668a = graphicsLayer$toImageBitmap$1.f26917l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = graphicsLayer$toImageBitmap$1.f26919n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo18668a);
            LayerSnapshotImpl layerSnapshotImpl = f26894w;
            graphicsLayer$toImageBitmap$1.f26919n = 1;
            objMo18668a = layerSnapshotImpl.mo18668a(this, graphicsLayer$toImageBitmap$1);
            if (objMo18668a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo18668a);
        }
        return AndroidImageBitmap_androidKt.m17604c((Bitmap) objMo18668a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[LOOP:0: B:10:0x0022->B:20:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x005c A[EDGE_INSN: B:25:0x005c->B:21:0x005c BREAK  A[LOOP:0: B:10:0x0022->B:20:0x0059], SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final void m18578d() {
        ChildLayerDependenciesTracker childLayerDependenciesTracker = this.childDependenciesTracker;
        GraphicsLayer graphicsLayer = childLayerDependenciesTracker.dependency;
        if (graphicsLayer != null) {
            graphicsLayer.m18542A();
            childLayerDependenciesTracker.dependency = null;
        }
        MutableScatterSet mutableScatterSet = childLayerDependenciesTracker.dependenciesSet;
        if (mutableScatterSet != null) {
            Object[] objArr = mutableScatterSet.elements;
            long[] jArr = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j3 = jArr[i3];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j3) < 128) {
                                ((GraphicsLayer) objArr[(i3 << 3) + i5]).m18542A();
                            }
                            j3 >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
            mutableScatterSet.m2540n();
        }
        this.impl.mo18630p();
    }

    /* JADX INFO: renamed from: e */
    public final void m18579e(androidx.compose.p005ui.graphics.Canvas canvas, GraphicsLayer parentLayer) {
        if (this.isReleased) {
            return;
        }
        m18544D();
        m18549b();
        boolean z2 = true;
        boolean z3 = m18593s() > 0.0f;
        if (z3) {
            canvas.mo17568q();
        }
        Canvas canvasM17580d = AndroidCanvas_androidKt.m17580d(canvas);
        boolean zIsHardwareAccelerated = canvasM17580d.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            canvasM17580d.save();
            m18551d0(canvasM17580d);
        }
        if (!this.usePathForClip && (zIsHardwareAccelerated || !m18583i())) {
            z2 = false;
        }
        if (z2) {
            canvas.mo17556e();
            androidx.compose.p005ui.graphics.Outline outlineM18586l = m18586l();
            if (outlineM18586l instanceof androidx.compose.ui.graphics.Outline.Rectangle) {
                AbstractC1562p0.m18741e(canvas, outlineM18586l.getRect(), 0, 2, null);
            } else if (outlineM18586l instanceof androidx.compose.ui.graphics.Outline.Rounded) {
                Path pathM17686a = this.roundRectClipPath;
                if (pathM17686a != null) {
                    pathM17686a.rewind();
                } else {
                    pathM17686a = AndroidPath_androidKt.m17686a();
                    this.roundRectClipPath = pathM17686a;
                }
                AbstractC1568q2.m18762d(pathM17686a, ((androidx.compose.ui.graphics.Outline.Rounded) outlineM18586l).getRoundRect(), null, 2, null);
                AbstractC1562p0.m18739c(canvas, pathM17686a, 0, 2, null);
            } else if (outlineM18586l instanceof androidx.compose.ui.graphics.Outline.Generic) {
                AbstractC1562p0.m18739c(canvas, ((androidx.compose.ui.graphics.Outline.Generic) outlineM18586l).getPath(), 0, 2, null);
            }
        }
        if (parentLayer != null) {
            parentLayer.m18548a(this);
        }
        this.impl.mo18639y(canvas);
        if (z2) {
            canvas.mo17567p();
        }
        if (z3) {
            canvas.mo17561j();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasM17580d.restore();
    }

    /* JADX INFO: renamed from: f */
    public final void m18580f(androidx.compose.p005ui.graphics.Canvas canvas) {
        if (AndroidCanvas_androidKt.m17580d(canvas).isHardwareAccelerated()) {
            m18544D();
            this.impl.mo18639y(canvas);
        }
    }

    /* JADX INFO: renamed from: g */
    public final float m18581g() {
        return this.impl.getAlpha();
    }

    /* JADX INFO: renamed from: h */
    public final int m18582h() {
        return this.impl.getBlendMode();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m18583i() {
        return this.impl.getClip();
    }

    /* JADX INFO: renamed from: j */
    public final ColorFilter m18584j() {
        return this.impl.getColorFilter();
    }

    /* JADX INFO: renamed from: k */
    public final int m18585k() {
        return this.impl.getCompositingStrategy();
    }

    /* JADX INFO: renamed from: l */
    public final androidx.compose.p005ui.graphics.Outline m18586l() {
        androidx.compose.p005ui.graphics.Outline outline = this.internalOutline;
        Path path = this.outlinePath;
        if (outline != null) {
            return outline;
        }
        if (path != null) {
            androidx.compose.ui.graphics.Outline.Generic generic = new androidx.compose.ui.graphics.Outline.Generic(path);
            this.internalOutline = generic;
            return generic;
        }
        long jM23646e = IntSizeKt.m23646e(this.size);
        long j3 = this.roundRectOutlineTopLeft;
        long j4 = this.roundRectOutlineSize;
        if (j4 != 9205357640488583168L) {
            jM23646e = j4;
        }
        float fM17462m = Offset.m17462m(j3);
        float fM17463n = Offset.m17463n(j3);
        float fM17537i = fM17462m + Size.m17537i(jM23646e);
        float fM17535g = fM17463n + Size.m17535g(jM23646e);
        float f3 = this.roundRectCornerRadius;
        androidx.compose.p005ui.graphics.Outline rounded = f3 > 0.0f ? new androidx.compose.ui.graphics.Outline.Rounded(RoundRectKt.m17525d(fM17462m, fM17463n, fM17537i, fM17535g, CornerRadiusKt.m17435b(f3, 0.0f, 2, null))) : new androidx.compose.ui.graphics.Outline.Rectangle(new Rect(fM17462m, fM17463n, fM17537i, fM17535g));
        this.internalOutline = rounded;
        return rounded;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getPivotOffset() {
        return this.pivotOffset;
    }

    /* JADX INFO: renamed from: n */
    public final float m18588n() {
        return this.impl.getRotationX();
    }

    /* JADX INFO: renamed from: o */
    public final float m18589o() {
        return this.impl.getRotationY();
    }

    /* JADX INFO: renamed from: p */
    public final float m18590p() {
        return this.impl.getRotationZ();
    }

    /* JADX INFO: renamed from: q */
    public final float m18591q() {
        return this.impl.getScaleX();
    }

    /* JADX INFO: renamed from: r */
    public final float m18592r() {
        return this.impl.getScaleY();
    }

    /* JADX INFO: renamed from: s */
    public final float m18593s() {
        return this.impl.getShadowElevation();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getTopLeft() {
        return this.topLeft;
    }

    /* JADX INFO: renamed from: v */
    public final float m18596v() {
        return this.impl.getTranslationX();
    }

    /* JADX INFO: renamed from: w */
    public final float m18597w() {
        return this.impl.getTranslationY();
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getIsReleased() {
        return this.isReleased;
    }
}
