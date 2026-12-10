package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RectKt;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AbstractC1562p0;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorProducer;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.graphics.drawscope.Fill;
import androidx.compose.p005ui.layout.AlignmentLineKt;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.AbstractC1640a;
import androidx.compose.p005ui.node.AbstractC1645f;
import androidx.compose.p005ui.node.DrawModifierNode;
import androidx.compose.p005ui.node.DrawModifierNodeKt;
import androidx.compose.p005ui.node.LayoutModifierNode;
import androidx.compose.p005ui.node.LayoutModifierNodeKt;
import androidx.compose.p005ui.node.SemanticsModifierNode;
import androidx.compose.p005ui.node.SemanticsModifierNodeKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.MultiParagraph;
import androidx.compose.p005ui.text.TextLayoutInput;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.style.Hyphens;
import androidx.compose.p005ui.text.style.LineBreak;
import androidx.compose.p005ui.text.style.TextAlign;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.text.style.TextDirection;
import androidx.compose.p005ui.text.style.TextOverflow;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0087\u0001BÇ\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b1\u0010+JV\u00102\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b2\u00103Ja\u00104\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b4\u00105J-\u0010:\u001a\u00020\r2\u0006\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u0011¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\rH\u0000¢\u0006\u0004\b<\u0010-J\u0013\u0010>\u001a\u00020\r*\u00020=H\u0016¢\u0006\u0004\b>\u0010?J(\u0010G\u001a\u00020F2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020Dø\u0001\u0000¢\u0006\u0004\bG\u0010HJ&\u0010I\u001a\u00020F*\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020DH\u0016ø\u0001\u0000¢\u0006\u0004\bI\u0010HJ%\u0010N\u001a\u00020\u00132\u0006\u0010K\u001a\u00020J2\u0006\u0010C\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0013¢\u0006\u0004\bN\u0010OJ#\u0010P\u001a\u00020\u0013*\u00020J2\u0006\u0010C\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0013H\u0016¢\u0006\u0004\bP\u0010OJ%\u0010R\u001a\u00020\u00132\u0006\u0010K\u001a\u00020J2\u0006\u0010C\u001a\u00020L2\u0006\u0010Q\u001a\u00020\u0013¢\u0006\u0004\bR\u0010OJ#\u0010S\u001a\u00020\u0013*\u00020J2\u0006\u0010C\u001a\u00020L2\u0006\u0010Q\u001a\u00020\u0013H\u0016¢\u0006\u0004\bS\u0010OJ%\u0010T\u001a\u00020\u00132\u0006\u0010K\u001a\u00020J2\u0006\u0010C\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0013¢\u0006\u0004\bT\u0010OJ#\u0010U\u001a\u00020\u0013*\u00020J2\u0006\u0010C\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0013H\u0016¢\u0006\u0004\bU\u0010OJ%\u0010V\u001a\u00020\u00132\u0006\u0010K\u001a\u00020J2\u0006\u0010C\u001a\u00020L2\u0006\u0010Q\u001a\u00020\u0013¢\u0006\u0004\bV\u0010OJ#\u0010W\u001a\u00020\u0013*\u00020J2\u0006\u0010C\u001a\u00020L2\u0006\u0010Q\u001a\u00020\u0013H\u0016¢\u0006\u0004\bW\u0010OJ\u0015\u0010Z\u001a\u00020\r2\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\u0013\u0010\\\u001a\u00020\r*\u00020XH\u0016¢\u0006\u0004\b\\\u0010[R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR$\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001c\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\\\u0010SR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010SR\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010SR$\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR,\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010dR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR$\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010dR*\u0010t\u001a\u0010\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020\u0013\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bq\u0010r\u0012\u0004\bs\u0010-R\u0018\u0010v\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010uR*\u0010y\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0w\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010dR%\u0010\u0080\u0001\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u0017\u0010\u0083\u0001\u001a\u00020&8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0017\u0010\u0086\u0001\u001a\u00020\u00118VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0088\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/text/AnnotatedString;", "text", "Landroidx/compose/ui/text/TextStyle;", TtmlNode.TAG_STYLE, "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "", "onTextLayout", "Landroidx/compose/ui/text/style/TextOverflow;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "placeholders", "Landroidx/compose/ui/geometry/Rect;", "onPlaceholderLayout", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "selectionController", "Landroidx/compose/ui/graphics/ColorProducer;", "overrideColor", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "onShowTranslation", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "B2", "(Landroidx/compose/ui/unit/Density;)Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "updatedText", "J2", "(Landroidx/compose/ui/text/AnnotatedString;)Z", "D2", "()V", "color", "L2", "(Landroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/ui/text/TextStyle;)Z", "N2", "M2", "(Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IIZLandroidx/compose/ui/text/font/FontFamily$Resolver;I)Z", "K2", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Lkotlin/jvm/functions/Function1;)Z", "drawChanged", "textChanged", "layoutChanged", "callbacksChanged", "y2", "(ZZZZ)V", "x2", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "M", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/ui/layout/MeasureScope;", "measureScope", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "G2", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "m", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "intrinsicMeasureScope", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "I2", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "v", "width", "H2", "I", "F2", "y", "E2", "D", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "contentDrawScope", "z2", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "t", TtmlNode.TAG_P, "Landroidx/compose/ui/text/AnnotatedString;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/text/TextStyle;", "r", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "s", "Lkotlin/jvm/functions/Function1;", "u", "Z", "w", "x", "Ljava/util/List;", "z", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "A", "Landroidx/compose/ui/graphics/ColorProducer;", "B", "", "Landroidx/compose/ui/layout/AlignmentLine;", "C", "Ljava/util/Map;", "getBaselineCache$annotations", "baselineCache", "Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "_layoutCache", "", "E", "semanticsTextLayoutResult", "F", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "C2", "()Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "setTextSubstitution$foundation_release", "(Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;)V", "textSubstitution", "A2", "()Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "layoutCache", "T0", "()Z", "shouldClearDescendantSemantics", "TextSubstitutionValue", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextAnnotatedStringNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private ColorProducer overrideColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Function1 onShowTranslation;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private Map baselineCache;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private MultiParagraphLayoutCache _layoutCache;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private Function1 semanticsTextLayoutResult;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private TextSubstitutionValue textSubstitution;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private AnnotatedString text;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private FontFamily.Resolver fontFamilyResolver;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Function1 onTextLayout;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int overflow;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private boolean softWrap;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private List placeholders;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private Function1 onPlaceholderLayout;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private SelectionController selectionController;

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b\u0014\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, m150671d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "", "Landroidx/compose/ui/text/AnnotatedString;", "original", "substitution", "", "isShowingSubstitution", "Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "layoutCache", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/AnnotatedString;ZLandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/ui/text/AnnotatedString;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/ui/text/AnnotatedString;", "c", "g", "(Landroidx/compose/ui/text/AnnotatedString;)V", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "f", "(Z)V", "Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "()Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "e", "(Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;)V", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class TextSubstitutionValue {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final AnnotatedString original;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private AnnotatedString substitution;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private boolean isShowingSubstitution;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private MultiParagraphLayoutCache layoutCache;

        public TextSubstitutionValue(AnnotatedString annotatedString, AnnotatedString annotatedString2, boolean z2, MultiParagraphLayoutCache multiParagraphLayoutCache) {
            this.original = annotatedString;
            this.substitution = annotatedString2;
            this.isShowingSubstitution = z2;
            this.layoutCache = multiParagraphLayoutCache;
        }

        public /* synthetic */ TextSubstitutionValue(AnnotatedString annotatedString, AnnotatedString annotatedString2, boolean z2, MultiParagraphLayoutCache multiParagraphLayoutCache, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(annotatedString, annotatedString2, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? null : multiParagraphLayoutCache);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final MultiParagraphLayoutCache getLayoutCache() {
            return this.layoutCache;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final AnnotatedString getOriginal() {
            return this.original;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final AnnotatedString getSubstitution() {
            return this.substitution;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsShowingSubstitution() {
            return this.isShowingSubstitution;
        }

        /* JADX INFO: renamed from: e */
        public final void m8482e(MultiParagraphLayoutCache multiParagraphLayoutCache) {
            this.layoutCache = multiParagraphLayoutCache;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) other;
            return Intrinsics.m151739e(this.original, textSubstitutionValue.original) && Intrinsics.m151739e(this.substitution, textSubstitutionValue.substitution) && this.isShowingSubstitution == textSubstitutionValue.isShowingSubstitution && Intrinsics.m151739e(this.layoutCache, textSubstitutionValue.layoutCache);
        }

        /* JADX INFO: renamed from: f */
        public final void m8483f(boolean z2) {
            this.isShowingSubstitution = z2;
        }

        /* JADX INFO: renamed from: g */
        public final void m8484g(AnnotatedString annotatedString) {
            this.substitution = annotatedString;
        }

        public int hashCode() {
            int iHashCode = ((((this.original.hashCode() * 31) + this.substitution.hashCode()) * 31) + AbstractC0536a.m3176a(this.isShowingSubstitution)) * 31;
            MultiParagraphLayoutCache multiParagraphLayoutCache = this.layoutCache;
            return iHashCode + (multiParagraphLayoutCache == null ? 0 : multiParagraphLayoutCache.hashCode());
        }

        public String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.original) + ", substitution=" + ((Object) this.substitution) + ", isShowingSubstitution=" + this.isShowingSubstitution + ", layoutCache=" + this.layoutCache + ')';
        }
    }

    private TextAnnotatedStringNode(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i3, boolean z2, int i4, int i5, List list, Function1 function2, SelectionController selectionController, ColorProducer colorProducer, Function1 function3) {
        this.text = annotatedString;
        this.style = textStyle;
        this.fontFamilyResolver = resolver;
        this.onTextLayout = function1;
        this.overflow = i3;
        this.softWrap = z2;
        this.maxLines = i4;
        this.minLines = i5;
        this.placeholders = list;
        this.onPlaceholderLayout = function2;
        this.selectionController = selectionController;
        this.overrideColor = colorProducer;
        this.onShowTranslation = function3;
    }

    public /* synthetic */ TextAnnotatedStringNode(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i3, boolean z2, int i4, int i5, List list, Function1 function2, SelectionController selectionController, ColorProducer colorProducer, Function1 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, textStyle, resolver, function1, i3, z2, i4, i5, list, function2, selectionController, colorProducer, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A2 */
    public final MultiParagraphLayoutCache m8455A2() {
        if (this._layoutCache == null) {
            this._layoutCache = new MultiParagraphLayoutCache(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, null);
        }
        MultiParagraphLayoutCache multiParagraphLayoutCache = this._layoutCache;
        Intrinsics.m151741g(multiParagraphLayoutCache);
        return multiParagraphLayoutCache;
    }

    /* JADX INFO: renamed from: B2 */
    private final MultiParagraphLayoutCache m8456B2(Density density) {
        MultiParagraphLayoutCache layoutCache;
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null && textSubstitutionValue.getIsShowingSubstitution() && (layoutCache = textSubstitutionValue.getLayoutCache()) != null) {
            layoutCache.m8414k(density);
            return layoutCache;
        }
        MultiParagraphLayoutCache multiParagraphLayoutCacheM8455A2 = m8455A2();
        multiParagraphLayoutCacheM8455A2.m8414k(density);
        return multiParagraphLayoutCacheM8455A2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D2 */
    public final void m8457D2() {
        SemanticsModifierNodeKt.m20726b(this);
        LayoutModifierNodeKt.m20113b(this);
        DrawModifierNodeKt.m20034a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J2 */
    public final boolean m8458J2(AnnotatedString updatedText) {
        Unit unit;
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue == null) {
            TextSubstitutionValue textSubstitutionValue2 = new TextSubstitutionValue(this.text, updatedText, false, null, 12, null);
            MultiParagraphLayoutCache multiParagraphLayoutCache = new MultiParagraphLayoutCache(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, null);
            multiParagraphLayoutCache.m8414k(m8455A2().getDensity());
            textSubstitutionValue2.m8482e(multiParagraphLayoutCache);
            this.textSubstitution = textSubstitutionValue2;
            return true;
        }
        if (Intrinsics.m151739e(updatedText, textSubstitutionValue.getSubstitution())) {
            return false;
        }
        textSubstitutionValue.m8484g(updatedText);
        MultiParagraphLayoutCache layoutCache = textSubstitutionValue.getLayoutCache();
        if (layoutCache != null) {
            layoutCache.m8415n(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        return unit != null;
    }

    /* JADX INFO: renamed from: C2, reason: from getter */
    public final TextSubstitutionValue getTextSubstitution() {
        return this.textSubstitution;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: D */
    public int mo2955D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return m8456B2(intrinsicMeasureScope).m8410d(i3, intrinsicMeasureScope.getLayoutDirection());
    }

    /* JADX INFO: renamed from: E2 */
    public final int m8466E2(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int width) {
        return mo2955D(intrinsicMeasureScope, measurable, width);
    }

    /* JADX INFO: renamed from: F2 */
    public final int m8467F2(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int height) {
        return mo2958y(intrinsicMeasureScope, measurable, height);
    }

    /* JADX INFO: renamed from: G2 */
    public final MeasureResult m8468G2(MeasureScope measureScope, Measurable measurable, long constraints) {
        return mo2915m(measureScope, measurable, constraints);
    }

    /* JADX INFO: renamed from: H2 */
    public final int m8469H2(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int width) {
        return mo2956I(intrinsicMeasureScope, measurable, width);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: I */
    public int mo2956I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return m8456B2(intrinsicMeasureScope).m8410d(i3, intrinsicMeasureScope.getLayoutDirection());
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: I0 */
    public /* synthetic */ boolean getMergeDescendants() {
        return AbstractC1645f.m20767b(this);
    }

    /* JADX INFO: renamed from: I2 */
    public final int m8470I2(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int height) {
        return mo2957v(intrinsicMeasureScope, measurable, height);
    }

    /* JADX INFO: renamed from: K2 */
    public final boolean m8471K2(Function1 onTextLayout, Function1 onPlaceholderLayout, SelectionController selectionController, Function1 onShowTranslation) {
        boolean z2;
        if (this.onTextLayout != onTextLayout) {
            this.onTextLayout = onTextLayout;
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.onPlaceholderLayout != onPlaceholderLayout) {
            this.onPlaceholderLayout = onPlaceholderLayout;
            z2 = true;
        }
        if (!Intrinsics.m151739e(this.selectionController, selectionController)) {
            this.selectionController = selectionController;
            z2 = true;
        }
        if (this.onShowTranslation == onShowTranslation) {
            return z2;
        }
        this.onShowTranslation = onShowTranslation;
        return true;
    }

    /* JADX INFO: renamed from: L2 */
    public final boolean m8472L2(ColorProducer color, TextStyle style) {
        boolean zM151739e = Intrinsics.m151739e(color, this.overrideColor);
        this.overrideColor = color;
        return (zM151739e && style.m22414F(this.style)) ? false : true;
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: M */
    public void mo3785M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Function1<List<TextLayoutResult>, Boolean> function1 = this.semanticsTextLayoutResult;
        if (function1 == null) {
            function1 = new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$1
                {
                    super(1);
                }

                /* JADX WARN: Code duplicated, block: B:11:0x00b8  */
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(List list) {
                    TextLayoutResult textLayoutResultM22344b;
                    TextLayoutResult layoutCache = this.f11457g.m8455A2().getLayoutCache();
                    if (layoutCache != null) {
                        AnnotatedString text = layoutCache.getLayoutInput().getText();
                        TextStyle textStyle = this.f11457g.style;
                        ColorProducer colorProducer = this.f11457g.overrideColor;
                        textLayoutResultM22344b = TextLayoutResult.m22344b(layoutCache, new TextLayoutInput(text, textStyle.m22419K((16609105 & 1) != 0 ? Color.INSTANCE.m17842f() : colorProducer != null ? colorProducer.mo9527a() : Color.INSTANCE.m17842f(), (16609105 & 2) != 0 ? TextUnit.INSTANCE.m23661a() : 0L, (16609105 & 4) != 0 ? null : null, (16609105 & 8) != 0 ? null : null, (16609105 & 16) != 0 ? null : null, (16609105 & 32) != 0 ? null : null, (16609105 & 64) != 0 ? null : null, (16609105 & 128) != 0 ? TextUnit.INSTANCE.m23661a() : 0L, (16609105 & 256) != 0 ? null : null, (16609105 & 512) != 0 ? null : null, (16609105 & 1024) != 0 ? null : null, (16609105 & C13781a.f101803n) != 0 ? Color.INSTANCE.m17842f() : 0L, (16609105 & 4096) != 0 ? null : null, (16609105 & Segment.SIZE) != 0 ? null : null, (16609105 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : null, (16609105 & 32768) != 0 ? TextAlign.INSTANCE.m23427g() : 0, (16609105 & 65536) != 0 ? TextDirection.INSTANCE.m23455f() : 0, (16609105 & 131072) != 0 ? TextUnit.INSTANCE.m23661a() : 0L, (16609105 & 262144) != 0 ? null : null, (16609105 & 524288) != 0 ? null : null, (16609105 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? LineBreak.INSTANCE.m23335b() : 0, (16609105 & 2097152) != 0 ? Hyphens.INSTANCE.m23321c() : 0, (16609105 & 4194304) != 0 ? null : null, (16609105 & 8388608) != 0 ? null : null), layoutCache.getLayoutInput().getPlaceholders(), layoutCache.getLayoutInput().getMaxLines(), layoutCache.getLayoutInput().getSoftWrap(), layoutCache.getLayoutInput().getOverflow(), layoutCache.getLayoutInput().getDensity(), layoutCache.getLayoutInput().getLayoutDirection(), layoutCache.getLayoutInput().getFontFamilyResolver(), layoutCache.getLayoutInput().getConstraints(), (DefaultConstructorMarker) null), 0L, 2, null);
                        if (textLayoutResultM22344b != null) {
                            list.add(textLayoutResultM22344b);
                        } else {
                            textLayoutResultM22344b = null;
                        }
                    } else {
                        textLayoutResultM22344b = null;
                    }
                    return Boolean.valueOf(textLayoutResultM22344b != null);
                }
            };
            this.semanticsTextLayoutResult = function1;
        }
        SemanticsPropertiesKt.m21913t0(semanticsPropertyReceiver, this.text);
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            SemanticsPropertiesKt.m21921x0(semanticsPropertyReceiver, textSubstitutionValue.getSubstitution());
            SemanticsPropertiesKt.m21907q0(semanticsPropertyReceiver, textSubstitutionValue.getIsShowingSubstitution());
        }
        SemanticsPropertiesKt.m21925z0(semanticsPropertyReceiver, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(AnnotatedString annotatedString) {
                this.f11458g.m8458J2(annotatedString);
                this.f11458g.m8457D2();
                return Boolean.TRUE;
            }
        }, 1, null);
        SemanticsPropertiesKt.m21853F0(semanticsPropertyReceiver, null, new Function1<Boolean, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$3
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Boolean m8487b(boolean z2) {
                if (this.f11459g.getTextSubstitution() == null) {
                    return Boolean.FALSE;
                }
                Function1 function2 = this.f11459g.onShowTranslation;
                if (function2 != null) {
                    TextAnnotatedStringNode.TextSubstitutionValue textSubstitution = this.f11459g.getTextSubstitution();
                    Intrinsics.m151741g(textSubstitution);
                    function2.invoke(textSubstitution);
                }
                TextAnnotatedStringNode.TextSubstitutionValue textSubstitution2 = this.f11459g.getTextSubstitution();
                if (textSubstitution2 != null) {
                    textSubstitution2.m8483f(z2);
                }
                this.f11459g.m8457D2();
                return Boolean.TRUE;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m8487b(((Boolean) obj).booleanValue());
            }
        }, 1, null);
        SemanticsPropertiesKt.m21880d(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                this.f11460g.m8475x2();
                this.f11460g.m8457D2();
                return Boolean.TRUE;
            }
        }, 1, null);
        SemanticsPropertiesKt.m21914u(semanticsPropertyReceiver, null, function1, 1, null);
    }

    /* JADX INFO: renamed from: M2 */
    public final boolean m8473M2(TextStyle style, List placeholders, int minLines, int maxLines, boolean softWrap, FontFamily.Resolver fontFamilyResolver, int overflow) {
        boolean z2 = !this.style.m22415G(style);
        this.style = style;
        if (!Intrinsics.m151739e(this.placeholders, placeholders)) {
            this.placeholders = placeholders;
            z2 = true;
        }
        if (this.minLines != minLines) {
            this.minLines = minLines;
            z2 = true;
        }
        if (this.maxLines != maxLines) {
            this.maxLines = maxLines;
            z2 = true;
        }
        if (this.softWrap != softWrap) {
            this.softWrap = softWrap;
            z2 = true;
        }
        if (!Intrinsics.m151739e(this.fontFamilyResolver, fontFamilyResolver)) {
            this.fontFamilyResolver = fontFamilyResolver;
            z2 = true;
        }
        if (TextOverflow.m23497f(this.overflow, overflow)) {
            return z2;
        }
        this.overflow = overflow;
        return true;
    }

    /* JADX INFO: renamed from: N2 */
    public final boolean m8474N2(AnnotatedString text) {
        boolean zM151739e = Intrinsics.m151739e(this.text.getText(), text.getText());
        boolean z2 = (zM151739e && Intrinsics.m151739e(this.text.m21995g(), text.m21995g()) && Intrinsics.m151739e(this.text.m21993e(), text.m21993e()) && this.text.m22001m(text)) ? false : true;
        if (z2) {
            this.text = text;
        }
        if (!zM151739e) {
            m8475x2();
        }
        return z2;
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: T0 */
    public boolean getIsClearingSemantics() {
        return true;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(MeasureScope measureScope, Measurable measurable, long j3) {
        MultiParagraphLayoutCache multiParagraphLayoutCacheM8456B2 = m8456B2(measureScope);
        boolean zM8411f = multiParagraphLayoutCacheM8456B2.m8411f(j3, measureScope.getLayoutDirection());
        TextLayoutResult textLayoutResultM8409c = multiParagraphLayoutCacheM8456B2.m8409c();
        textLayoutResultM8409c.getMultiParagraph().getIntrinsics().mo22106b();
        if (zM8411f) {
            LayoutModifierNodeKt.m20112a(this);
            Function1 function1 = this.onTextLayout;
            if (function1 != null) {
                function1.invoke(textLayoutResultM8409c);
            }
            SelectionController selectionController = this.selectionController;
            if (selectionController != null) {
                selectionController.m8439h(textLayoutResultM8409c);
            }
            Map linkedHashMap = this.baselineCache;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AlignmentLineKt.m19572a(), Integer.valueOf(Math.round(textLayoutResultM8409c.getFirstBaseline())));
            linkedHashMap.put(AlignmentLineKt.m19573b(), Integer.valueOf(Math.round(textLayoutResultM8409c.getLastBaseline())));
            this.baselineCache = linkedHashMap;
        }
        Function1 function2 = this.onPlaceholderLayout;
        if (function2 != null) {
            function2.invoke(textLayoutResultM8409c.getPlaceholderRects());
        }
        final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.INSTANCE.m23526b(IntSize.m23637g(textLayoutResultM8409c.getSize()), IntSize.m23637g(textLayoutResultM8409c.getSize()), IntSize.m23636f(textLayoutResultM8409c.getSize()), IntSize.m23636f(textLayoutResultM8409c.getSize())));
        int iM23637g = IntSize.m23637g(textLayoutResultM8409c.getSize());
        int iM23636f = IntSize.m23636f(textLayoutResultM8409c.getSize());
        Map map = this.baselineCache;
        Intrinsics.m151741g(map);
        return measureScope.mo6278o1(iM23637g, iM23636f, map, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$measure$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m8488b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m8488b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        });
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: t */
    public void mo2969t(ContentDrawScope contentDrawScope) {
        if (getIsAttached()) {
            SelectionController selectionController = this.selectionController;
            if (selectionController != null) {
                selectionController.m8436e(contentDrawScope);
            }
            Canvas canvasMo18442e = contentDrawScope.getDrawContext().mo18442e();
            TextLayoutResult textLayoutResultM8409c = m8456B2(contentDrawScope).m8409c();
            MultiParagraph multiParagraph = textLayoutResultM8409c.getMultiParagraph();
            boolean z2 = true;
            boolean z3 = textLayoutResultM8409c.m22356i() && !TextOverflow.m23497f(this.overflow, TextOverflow.INSTANCE.m23503c());
            if (z3) {
                Rect rectM17511c = RectKt.m17511c(Offset.INSTANCE.m17474c(), SizeKt.m17544a(IntSize.m23637g(textLayoutResultM8409c.getSize()), IntSize.m23636f(textLayoutResultM8409c.getSize())));
                canvasMo18442e.mo17556e();
                AbstractC1562p0.m18741e(canvasMo18442e, rectM17511c, 0, 2, null);
            }
            try {
                TextDecoration textDecorationM22409A = this.style.m22409A();
                if (textDecorationM22409A == null) {
                    textDecorationM22409A = TextDecoration.INSTANCE.m23435c();
                }
                TextDecoration textDecoration = textDecorationM22409A;
                Shadow shadowM22443x = this.style.m22443x();
                if (shadowM22443x == null) {
                    shadowM22443x = Shadow.INSTANCE.m18119a();
                }
                Shadow shadow = shadowM22443x;
                DrawStyle drawStyleM22428i = this.style.m22428i();
                if (drawStyleM22428i == null) {
                    drawStyleM22428i = Fill.f26874a;
                }
                DrawStyle drawStyle = drawStyleM22428i;
                Brush brushM22426g = this.style.m22426g();
                if (brushM22426g != null) {
                    multiParagraph.m22075E(canvasMo18442e, brushM22426g, (64 & 4) != 0 ? Float.NaN : this.style.m22423d(), (64 & 8) != 0 ? null : shadow, (64 & 16) != 0 ? null : textDecoration, (64 & 32) != 0 ? null : drawStyle, (64 & 64) != 0 ? DrawScope.INSTANCE.m18477a() : 0);
                } else {
                    ColorProducer colorProducer = this.overrideColor;
                    long jMo9527a = colorProducer != null ? colorProducer.mo9527a() : Color.INSTANCE.m17842f();
                    if (jMo9527a == 16) {
                        jMo9527a = this.style.m22427h() != 16 ? this.style.m22427h() : Color.INSTANCE.m17837a();
                    }
                    multiParagraph.m22074C(canvasMo18442e, (32 & 2) != 0 ? Color.INSTANCE.m17842f() : jMo9527a, (32 & 4) != 0 ? null : shadow, (32 & 8) != 0 ? null : textDecoration, (32 & 16) == 0 ? drawStyle : null, (32 & 32) != 0 ? DrawScope.INSTANCE.m18477a() : 0);
                }
                if (z3) {
                    canvasMo18442e.mo17567p();
                }
                TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
                if (!((textSubstitutionValue == null || !textSubstitutionValue.getIsShowingSubstitution()) ? TextAnnotatedStringNodeKt.m8489a(this.text) : false)) {
                    List list = this.placeholders;
                    if (list != null && !list.isEmpty()) {
                        z2 = false;
                    }
                    if (z2) {
                        return;
                    }
                }
                contentDrawScope.mo18457J0();
            } catch (Throwable th) {
                if (z3) {
                    canvasMo18442e.mo17567p();
                }
                throw th;
            }
        }
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return m8456B2(intrinsicMeasureScope).m8413i(intrinsicMeasureScope.getLayoutDirection());
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo2973w0() {
        AbstractC1640a.m20754a(this);
    }

    /* JADX INFO: renamed from: x2 */
    public final void m8475x2() {
        this.textSubstitution = null;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return m8456B2(intrinsicMeasureScope).m8412h(intrinsicMeasureScope.getLayoutDirection());
    }

    /* JADX INFO: renamed from: y2 */
    public final void m8476y2(boolean drawChanged, boolean textChanged, boolean layoutChanged, boolean callbacksChanged) {
        if (textChanged || layoutChanged || callbacksChanged) {
            m8455A2().m8415n(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders);
        }
        if (getIsAttached()) {
            if (textChanged || (drawChanged && this.semanticsTextLayoutResult != null)) {
                SemanticsModifierNodeKt.m20726b(this);
            }
            if (textChanged || layoutChanged || callbacksChanged) {
                LayoutModifierNodeKt.m20113b(this);
                DrawModifierNodeKt.m20034a(this);
            }
            if (drawChanged) {
                DrawModifierNodeKt.m20034a(this);
            }
        }
    }

    /* JADX INFO: renamed from: z2 */
    public final void m8477z2(ContentDrawScope contentDrawScope) {
        mo2969t(contentDrawScope);
    }
}
