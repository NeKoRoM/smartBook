package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.LayoutKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.MultiContentMeasurePolicy;
import androidx.compose.p005ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ai\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001ai\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00142\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a7\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001aZ\u0010'\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2#\u0010$\u001a\u001f\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060#¢\u0006\u0002\b\u000f2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0097\u0001\u0010+\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2#\u0010$\u001a\u001f\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060#¢\u0006\u0002\b\u000f2#\u0010)\u001a\u001f\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060#¢\u0006\u0002\b\u000f2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0019H\u0002¢\u0006\u0004\b+\u0010,\u001a]\u00102\u001a\u0002012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0019H\u0002¢\u0006\u0004\b2\u00103\u001a\u0097\u0001\u00104\u001a\u0002012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2#\u0010$\u001a\u001f\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060#¢\u0006\u0002\b\u000f2#\u0010)\u001a\u001f\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060#¢\u0006\u0002\b\u000f2\u0006\u00100\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0019H\u0002¢\u0006\u0004\b4\u00105\u001a\\\u0010B\u001a\u00020A*\u0002062\u0006\u00108\u001a\u0002072\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:092\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\bB\u0010C\u001a%\u0010F\u001a\u0004\u0018\u00010:*\b\u0012\u0004\u0012\u00020:092\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bF\u0010G\u001a#\u0010J\u001a\u00020\u0006*\u00020!2\u0006\u0010I\u001a\u00020H2\u0006\u0010)\u001a\u00020\u0006H\u0000¢\u0006\u0004\bJ\u0010K\u001a#\u0010L\u001a\u00020\u0006*\u00020!2\u0006\u0010I\u001a\u00020H2\u0006\u0010$\u001a\u00020\u0006H\u0000¢\u0006\u0004\bL\u0010K\u001a<\u0010P\u001a\u000201*\u00020:2\u0006\u00108\u001a\u0002072\u0006\u0010@\u001a\u00020M2\u0014\u0010O\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010N\u0012\u0004\u0012\u00020\r0\u000bH\u0000ø\u0001\u0000¢\u0006\u0004\bP\u0010Q\u001aT\u0010X\u001a\u00020A*\u0002062\u0006\u0010@\u001a\u00020?2\u0006\u0010R\u001a\u00020\u00062\u0006\u0010S\u001a\u00020\u00062\u0006\u0010/\u001a\u00020-2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020A0T2\u0006\u0010V\u001a\u0002072\u0006\u0010W\u001a\u00020-H\u0000ø\u0001\u0000¢\u0006\u0004\bX\u0010Y\"\u001a\u0010^\u001a\u00020Z8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010[\u001a\u0004\b\\\u0010]\"\u001a\u0010`\u001a\u00020Z8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010[\u001a\u0004\b_\u0010]\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006a"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "", "maxItemsInEachRow", "maxLines", "Landroidx/compose/foundation/layout/FlowRowOverflow;", "overflow", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/FlowRowScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowRowOverflow;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "maxItemsInEachColumn", "Landroidx/compose/foundation/layout/FlowColumnOverflow;", "Landroidx/compose/foundation/layout/FlowColumnScope;", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowColumnOverflow;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "maxItemsInMainAxis", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "overflowState", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "r", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "g", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "children", "Lkotlin/Function3;", "mainAxisSize", "crossAxisAvailable", "mainAxisSpacing", C13832nb.f102296q, "(Ljava/util/List;Lkotlin/jvm/functions/Function3;III)I", "crossAxisSize", "crossAxisSpacing", TtmlNode.TAG_P, "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)I", "", "mainAxisSizes", "crossAxisSizes", "mainAxisAvailable", "Landroidx/collection/IntIntPair;", "l", "(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)J", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)J", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "measurePolicy", "", "Landroidx/compose/ui/layout/Measurable;", "measurablesIterator", "Landroidx/compose/ui/unit/Dp;", "mainAxisSpacingDp", "crossAxisSpacingDp", "Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "f", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/layout/FlowLineInfo;", "info", "s", "(Ljava/util/Iterator;Landroidx/compose/foundation/layout/FlowLineInfo;)Landroidx/compose/ui/layout/Measurable;", "", "isHorizontal", "m", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;ZI)I", "h", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/Placeable;", "storePlaceable", "o", "(Landroidx/compose/ui/layout/Measurable;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;JLkotlin/jvm/functions/Function1;)J", "mainAxisTotalSize", "crossAxisTotalSize", "Landroidx/compose/runtime/collection/MutableVector;", "items", "measureHelper", "outPosition", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/ui/layout/MeasureScope;JII[ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;[I)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "j", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "CROSS_AXIS_ALIGNMENT_TOP", "i", "CROSS_AXIS_ALIGNMENT_START", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowLayoutKt {

    /* JADX INFO: renamed from: a */
    private static final CrossAxisAlignment f7463a;

    /* JADX INFO: renamed from: b */
    private static final CrossAxisAlignment f7464b;

    static {
        CrossAxisAlignment.Companion companion = CrossAxisAlignment.INSTANCE;
        Alignment.Companion companion2 = Alignment.INSTANCE;
        f7463a = companion.m5146c(companion2.m16920l());
        f7464b = companion.m5145b(companion2.m16919k());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0126  */
    /* JADX WARN: Code duplicated, block: B:106:0x0139  */
    /* JADX WARN: Code duplicated, block: B:107:0x013b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0142  */
    /* JADX WARN: Code duplicated, block: B:112:0x014a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0174  */
    /* JADX WARN: Code duplicated, block: B:116:0x0176  */
    /* JADX WARN: Code duplicated, block: B:119:0x017e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0180  */
    /* JADX WARN: Code duplicated, block: B:123:0x0188  */
    /* JADX WARN: Code duplicated, block: B:125:0x0190  */
    /* JADX WARN: Code duplicated, block: B:128:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:140:0x0218  */
    /* JADX WARN: Code duplicated, block: B:142:0x0226  */
    /* JADX WARN: Code duplicated, block: B:145:0x024b  */
    /* JADX WARN: Code duplicated, block: B:149:0x025b  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x010f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    /* JADX INFO: renamed from: a */
    public static final void m5188a(Modifier modifier, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, int i3, int i4, FlowColumnOverflow flowColumnOverflow, final Function3 function3, Composer composer, final int i5, final int i6) {
        int i7;
        Arrangement.Vertical verticalM5027h;
        int i8;
        Arrangement.Horizontal horizontal2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Modifier modifier2;
        Arrangement.Horizontal horizontalM5026g;
        int i19;
        FlowColumnOverflow flowColumnOverflowM5170a;
        int i20;
        boolean z2;
        Object objMo14909L;
        FlowLayoutOverflowState flowLayoutOverflowState;
        FlowColumnOverflow flowColumnOverflow2;
        MultiContentMeasurePolicy multiContentMeasurePolicyM5194g;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objMo14909L2;
        Object obj;
        boolean zMo14935p;
        Object objMo14909L3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        Modifier modifier3;
        FlowColumnOverflow flowColumnOverflow3;
        final int i21;
        final Arrangement.Horizontal horizontal3;
        final int i22;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1704849416);
        int i23 = i6 & 1;
        if (i23 != 0) {
            i7 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i7 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i24 = i6 & 2;
        if (i24 == 0) {
            if ((i5 & 48) == 0) {
                verticalM5027h = vertical;
                i7 |= composerMo14944y.mo14935p(verticalM5027h) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 != 0) {
                if ((i5 & 384) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i9 = 256;
                    } else {
                        i9 = 128;
                    }
                    i7 |= i9;
                }
                i10 = i6 & 8;
                if (i10 != 0) {
                    if ((i5 & 3072) == 0) {
                        i11 = i3;
                        if (composerMo14944y.mo14940u(i11)) {
                            i12 = C13781a.f101803n;
                        } else {
                            i12 = 1024;
                        }
                        i7 |= i12;
                    }
                    i13 = i6 & 16;
                    if (i13 != 0) {
                        if ((i5 & 24576) == 0) {
                            i14 = i4;
                            if (composerMo14944y.mo14940u(i14)) {
                                i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i15 = Segment.SIZE;
                            }
                            i7 |= i15;
                        }
                        i16 = i6 & 32;
                        if (i16 != 0) {
                            i7 |= 196608;
                        } else if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i7 |= i17;
                        }
                        if ((i6 & 64) != 0) {
                            i7 |= 1572864;
                        } else if ((i5 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i18 = 524288;
                            }
                            i7 |= i18;
                        }
                        if ((i7 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i24 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            }
                            if (i8 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if (i10 != 0) {
                                i19 = Integer.MAX_VALUE;
                            } else {
                                i19 = i11;
                            }
                            int i25 = i13 == 0 ? i14 : Integer.MAX_VALUE;
                            if (i16 != 0) {
                                flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                            } else {
                                flowColumnOverflowM5170a = flowColumnOverflow;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                            }
                            i20 = i7 & 458752;
                            if (i20 == 131072) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = flowColumnOverflowM5170a.m5217b();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                            Arrangement.Horizontal horizontal4 = horizontalM5026g;
                            int i26 = i25;
                            int i27 = i25;
                            flowColumnOverflow2 = flowColumnOverflowM5170a;
                            multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i26, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                            if (i20 == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((3670016 & i7) == 1048576) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4 | z3;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (z5) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5208b(Composer composer2, int i28) {
                                        if ((i28 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(985886665, i28, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                        }
                                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList);
                                composerMo14944y.mo14902E(arrayList);
                                obj = arrayList;
                            } else {
                                obj = objMo14909L2;
                                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m5208b(Composer composer2, int i28) {
                                            if ((i28 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(985886665, i28, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                            }
                                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }));
                                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList2);
                                    composerMo14944y.mo14902E(arrayList2);
                                    obj = arrayList2;
                                }
                            }
                            Function2 function2M19673b = LayoutKt.m19673b((List) obj);
                            zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14935p || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L3;
                            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            function0M19969a = companion.m19969a();
                            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M19969a);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            composerM15873a = Updater.m15873a(composerMo14944y);
                            Updater.m15877e(composerM15873a, measurePolicy, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            function2M19673b.invoke(composerMo14944y, 0);
                            composerMo14944y.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            flowColumnOverflow3 = flowColumnOverflow2;
                            i21 = i19;
                            horizontal3 = horizontal4;
                            i22 = i27;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier;
                            flowColumnOverflow3 = flowColumnOverflow;
                            horizontal3 = horizontal2;
                            i21 = i11;
                            i22 = i14;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier3;
                            final Arrangement.Vertical vertical2 = verticalM5027h;
                            final FlowColumnOverflow flowColumnOverflow4 = flowColumnOverflow3;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5207b(Composer composer2, int i28) {
                                    FlowLayoutKt.m5188a(modifier4, vertical2, horizontal3, i21, i22, flowColumnOverflow4, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5207b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i7 |= 24576;
                    i14 = i4;
                    i16 = i6 & 32;
                    if (i16 != 0) {
                        i7 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                    if ((i6 & 64) != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i18 = 524288;
                        }
                        i7 |= i18;
                    }
                    if ((i7 & 599187) == 599186) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i8 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                        } else {
                            flowColumnOverflowM5170a = flowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Horizontal horizontal5 = horizontalM5026g;
                        int i28 = i25;
                        int i29 = i25;
                        flowColumnOverflow2 = flowColumnOverflowM5170a;
                        multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i28, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5208b(Composer composer2, int i210) {
                                        if ((i210 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(985886665, i210, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                        }
                                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList3);
                                composerMo14944y.mo14902E(arrayList3);
                                obj = arrayList3;
                            }
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i210) {
                                    if ((i210 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i210, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList4);
                            composerMo14944y.mo14902E(arrayList4);
                            obj = arrayList4;
                        }
                        Function2 function2M19673b2 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy2 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion2.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy2, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
                        function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
                        function2M19673b2.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowColumnOverflow3 = flowColumnOverflow2;
                        i21 = i19;
                        horizontal3 = horizontal5;
                        i22 = i29;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i8 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                        } else {
                            flowColumnOverflowM5170a = flowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Horizontal horizontal6 = horizontalM5026g;
                        int i210 = i25;
                        int i211 = i25;
                        flowColumnOverflow2 = flowColumnOverflowM5170a;
                        multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i210, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5208b(Composer composer2, int i212) {
                                        if ((i212 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(985886665, i212, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                        }
                                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList5);
                                composerMo14944y.mo14902E(arrayList5);
                                obj = arrayList5;
                            }
                        } else {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i212) {
                                    if ((i212 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i212, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList6);
                            composerMo14944y.mo14902E(arrayList6);
                            obj = arrayList6;
                        }
                        Function2 function2M19673b3 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy3 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion3.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy3, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
                        function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
                        function2M19673b3.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowColumnOverflow3 = flowColumnOverflow2;
                        i21 = i19;
                        horizontal3 = horizontal6;
                        i22 = i211;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier3;
                        final Arrangement.Vertical vertical3 = verticalM5027h;
                        final FlowColumnOverflow flowColumnOverflow5 = flowColumnOverflow3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5207b(Composer composer2, int i212) {
                                FlowLayoutKt.m5188a(modifier5, vertical3, horizontal3, i21, i22, flowColumnOverflow5, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5207b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 3072;
                i11 = i3;
                i13 = i6 & 16;
                if (i13 != 0) {
                    if ((i5 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 32;
                    if (i16 != 0) {
                        i7 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                    if ((i6 & 64) != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i18 = 524288;
                        }
                        i7 |= i18;
                    }
                    if ((i7 & 599187) == 599186) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i8 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                        } else {
                            flowColumnOverflowM5170a = flowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Horizontal horizontal7 = horizontalM5026g;
                        int i212 = i25;
                        int i213 = i25;
                        flowColumnOverflow2 = flowColumnOverflowM5170a;
                        multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i212, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList7 = new ArrayList();
                                arrayList7.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5208b(Composer composer2, int i214) {
                                        if ((i214 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(985886665, i214, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                        }
                                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList7);
                                composerMo14944y.mo14902E(arrayList7);
                                obj = arrayList7;
                            }
                        } else {
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i214) {
                                    if ((i214 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i214, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList8);
                            composerMo14944y.mo14902E(arrayList8);
                            obj = arrayList8;
                        }
                        Function2 function2M19673b4 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy4 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion4.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy4, companion4.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
                        function2M19970b = companion4.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
                        function2M19673b4.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowColumnOverflow3 = flowColumnOverflow2;
                        i21 = i19;
                        horizontal3 = horizontal7;
                        i22 = i213;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i8 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                        } else {
                            flowColumnOverflowM5170a = flowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Horizontal horizontal8 = horizontalM5026g;
                        int i214 = i25;
                        int i215 = i25;
                        flowColumnOverflow2 = flowColumnOverflowM5170a;
                        multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i214, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList9 = new ArrayList();
                                arrayList9.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5208b(Composer composer2, int i216) {
                                        if ((i216 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(985886665, i216, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                        }
                                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList9);
                                composerMo14944y.mo14902E(arrayList9);
                                obj = arrayList9;
                            }
                        } else {
                            ArrayList arrayList10 = new ArrayList();
                            arrayList10.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i216) {
                                    if ((i216 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i216, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList10);
                            composerMo14944y.mo14902E(arrayList10);
                            obj = arrayList10;
                        }
                        Function2 function2M19673b5 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy5 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion5.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy5, companion5.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion5.m19973e());
                        function2M19970b = companion5.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e5, companion5.m19972d());
                        function2M19673b5.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowColumnOverflow3 = flowColumnOverflow2;
                        i21 = i19;
                        horizontal3 = horizontal8;
                        i22 = i215;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier3;
                        final Arrangement.Vertical vertical4 = verticalM5027h;
                        final FlowColumnOverflow flowColumnOverflow6 = flowColumnOverflow3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5207b(Composer composer2, int i216) {
                                FlowLayoutKt.m5188a(modifier6, vertical4, horizontal3, i21, i22, flowColumnOverflow6, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5207b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i14 = i4;
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal9 = horizontalM5026g;
                    int i216 = i25;
                    int i217 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i216, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11 = new ArrayList();
                            arrayList11.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i218) {
                                    if ((i218 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i218, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11);
                            composerMo14944y.mo14902E(arrayList11);
                            obj = arrayList11;
                        }
                    } else {
                        ArrayList arrayList12 = new ArrayList();
                        arrayList12.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i218) {
                                if ((i218 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i218, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList12);
                        composerMo14944y.mo14902E(arrayList12);
                        obj = arrayList12;
                    }
                    Function2 function2M19673b6 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy6 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion6.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy6, companion6.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion6.m19973e());
                    function2M19970b = companion6.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e6, companion6.m19972d());
                    function2M19673b6.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal9;
                    i22 = i217;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal10 = horizontalM5026g;
                    int i218 = i25;
                    int i219 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i218, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList13 = new ArrayList();
                            arrayList13.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i2110) {
                                    if ((i2110 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i2110, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList13);
                            composerMo14944y.mo14902E(arrayList13);
                            obj = arrayList13;
                        }
                    } else {
                        ArrayList arrayList14 = new ArrayList();
                        arrayList14.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i2110) {
                                if ((i2110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i2110, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList14);
                        composerMo14944y.mo14902E(arrayList14);
                        obj = arrayList14;
                    }
                    Function2 function2M19673b7 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy7 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion7.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy7, companion7.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion7.m19973e());
                    function2M19970b = companion7.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e7, companion7.m19972d());
                    function2M19673b7.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal10;
                    i22 = i219;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier3;
                    final Arrangement.Vertical vertical5 = verticalM5027h;
                    final FlowColumnOverflow flowColumnOverflow7 = flowColumnOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5207b(Composer composer2, int i2110) {
                            FlowLayoutKt.m5188a(modifier7, vertical5, horizontal3, i21, i22, flowColumnOverflow7, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5207b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 384;
            horizontal2 = horizontal;
            i10 = i6 & 8;
            if (i10 != 0) {
                if ((i5 & 3072) == 0) {
                    i11 = i3;
                    if (composerMo14944y.mo14940u(i11)) {
                        i12 = C13781a.f101803n;
                    } else {
                        i12 = 1024;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 16;
                if (i13 != 0) {
                    if ((i5 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 32;
                    if (i16 != 0) {
                        i7 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                    if ((i6 & 64) != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i18 = 524288;
                        }
                        i7 |= i18;
                    }
                    if ((i7 & 599187) == 599186) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i8 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                        } else {
                            flowColumnOverflowM5170a = flowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Horizontal horizontal11 = horizontalM5026g;
                        int i2110 = i25;
                        int i2111 = i25;
                        flowColumnOverflow2 = flowColumnOverflowM5170a;
                        multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i2110, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList15 = new ArrayList();
                                arrayList15.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5208b(Composer composer2, int i2112) {
                                        if ((i2112 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(985886665, i2112, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                        }
                                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList15);
                                composerMo14944y.mo14902E(arrayList15);
                                obj = arrayList15;
                            }
                        } else {
                            ArrayList arrayList16 = new ArrayList();
                            arrayList16.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i2112) {
                                    if ((i2112 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i2112, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList16);
                            composerMo14944y.mo14902E(arrayList16);
                            obj = arrayList16;
                        }
                        Function2 function2M19673b8 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy8 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion8.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy8, companion8.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion8.m19973e());
                        function2M19970b = companion8.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e8, companion8.m19972d());
                        function2M19673b8.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowColumnOverflow3 = flowColumnOverflow2;
                        i21 = i19;
                        horizontal3 = horizontal11;
                        i22 = i2111;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i8 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                        } else {
                            flowColumnOverflowM5170a = flowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Horizontal horizontal12 = horizontalM5026g;
                        int i2112 = i25;
                        int i2113 = i25;
                        flowColumnOverflow2 = flowColumnOverflowM5170a;
                        multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i2112, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList17 = new ArrayList();
                                arrayList17.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5208b(Composer composer2, int i2114) {
                                        if ((i2114 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(985886665, i2114, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                        }
                                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList17);
                                composerMo14944y.mo14902E(arrayList17);
                                obj = arrayList17;
                            }
                        } else {
                            ArrayList arrayList18 = new ArrayList();
                            arrayList18.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i2114) {
                                    if ((i2114 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i2114, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList18);
                            composerMo14944y.mo14902E(arrayList18);
                            obj = arrayList18;
                        }
                        Function2 function2M19673b9 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy9 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion9.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy9, companion9.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion9.m19973e());
                        function2M19970b = companion9.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e9, companion9.m19972d());
                        function2M19673b9.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowColumnOverflow3 = flowColumnOverflow2;
                        i21 = i19;
                        horizontal3 = horizontal12;
                        i22 = i2113;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier3;
                        final Arrangement.Vertical vertical6 = verticalM5027h;
                        final FlowColumnOverflow flowColumnOverflow8 = flowColumnOverflow3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5207b(Composer composer2, int i2114) {
                                FlowLayoutKt.m5188a(modifier8, vertical6, horizontal3, i21, i22, flowColumnOverflow8, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5207b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i14 = i4;
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal13 = horizontalM5026g;
                    int i2114 = i25;
                    int i2115 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i2114, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList19 = new ArrayList();
                            arrayList19.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i2116) {
                                    if ((i2116 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i2116, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList19);
                            composerMo14944y.mo14902E(arrayList19);
                            obj = arrayList19;
                        }
                    } else {
                        ArrayList arrayList110 = new ArrayList();
                        arrayList110.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i2116) {
                                if ((i2116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i2116, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList110);
                        composerMo14944y.mo14902E(arrayList110);
                        obj = arrayList110;
                    }
                    Function2 function2M19673b10 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy10 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion10.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy10, companion10.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion10.m19973e());
                    function2M19970b = companion10.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e10, companion10.m19972d());
                    function2M19673b10.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal13;
                    i22 = i2115;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal14 = horizontalM5026g;
                    int i2116 = i25;
                    int i2117 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i2116, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList111 = new ArrayList();
                            arrayList111.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i2118) {
                                    if ((i2118 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i2118, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111);
                            composerMo14944y.mo14902E(arrayList111);
                            obj = arrayList111;
                        }
                    } else {
                        ArrayList arrayList112 = new ArrayList();
                        arrayList112.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i2118) {
                                if ((i2118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i2118, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList112);
                        composerMo14944y.mo14902E(arrayList112);
                        obj = arrayList112;
                    }
                    Function2 function2M19673b11 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy11 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy11, companion11.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion11.m19973e());
                    function2M19970b = companion11.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e11, companion11.m19972d());
                    function2M19673b11.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal14;
                    i22 = i2117;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier3;
                    final Arrangement.Vertical vertical7 = verticalM5027h;
                    final FlowColumnOverflow flowColumnOverflow9 = flowColumnOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5207b(Composer composer2, int i2118) {
                            FlowLayoutKt.m5188a(modifier9, vertical7, horizontal3, i21, i22, flowColumnOverflow9, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5207b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            i11 = i3;
            i13 = i6 & 16;
            if (i13 != 0) {
                if ((i5 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal15 = horizontalM5026g;
                    int i2118 = i25;
                    int i2119 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i2118, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList113 = new ArrayList();
                            arrayList113.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i21110) {
                                    if ((i21110 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i21110, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList113);
                            composerMo14944y.mo14902E(arrayList113);
                            obj = arrayList113;
                        }
                    } else {
                        ArrayList arrayList114 = new ArrayList();
                        arrayList114.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i21110) {
                                if ((i21110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i21110, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList114);
                        composerMo14944y.mo14902E(arrayList114);
                        obj = arrayList114;
                    }
                    Function2 function2M19673b12 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy12 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion12.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy12, companion12.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion12.m19973e());
                    function2M19970b = companion12.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e12, companion12.m19972d());
                    function2M19673b12.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal15;
                    i22 = i2119;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal16 = horizontalM5026g;
                    int i21110 = i25;
                    int i21111 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i21110, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList115 = new ArrayList();
                            arrayList115.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i21112) {
                                    if ((i21112 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i21112, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList115);
                            composerMo14944y.mo14902E(arrayList115);
                            obj = arrayList115;
                        }
                    } else {
                        ArrayList arrayList116 = new ArrayList();
                        arrayList116.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i21112) {
                                if ((i21112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i21112, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList116);
                        composerMo14944y.mo14902E(arrayList116);
                        obj = arrayList116;
                    }
                    Function2 function2M19673b13 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy13 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion13.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy13, companion13.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion13.m19973e());
                    function2M19970b = companion13.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e13, companion13.m19972d());
                    function2M19673b13.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal16;
                    i22 = i21111;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier3;
                    final Arrangement.Vertical vertical8 = verticalM5027h;
                    final FlowColumnOverflow flowColumnOverflow10 = flowColumnOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5207b(Composer composer2, int i21112) {
                            FlowLayoutKt.m5188a(modifier10, vertical8, horizontal3, i21, i22, flowColumnOverflow10, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5207b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i14 = i4;
            i16 = i6 & 32;
            if (i16 != 0) {
                i7 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i7 |= i17;
            }
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            if ((i7 & 599187) == 599186) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i8 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                } else {
                    flowColumnOverflowM5170a = flowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Horizontal horizontal17 = horizontalM5026g;
                int i21112 = i25;
                int i21113 = i25;
                flowColumnOverflow2 = flowColumnOverflowM5170a;
                multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i21112, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList117 = new ArrayList();
                        arrayList117.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i21114) {
                                if ((i21114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i21114, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList117);
                        composerMo14944y.mo14902E(arrayList117);
                        obj = arrayList117;
                    }
                } else {
                    ArrayList arrayList118 = new ArrayList();
                    arrayList118.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5208b(Composer composer2, int i21114) {
                            if ((i21114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(985886665, i21114, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                            }
                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList118);
                    composerMo14944y.mo14902E(arrayList118);
                    obj = arrayList118;
                }
                Function2 function2M19673b14 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy14 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                function0M19969a = companion14.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy14, companion14.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion14.m19973e());
                function2M19970b = companion14.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e14, companion14.m19972d());
                function2M19673b14.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowColumnOverflow3 = flowColumnOverflow2;
                i21 = i19;
                horizontal3 = horizontal17;
                i22 = i21113;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i8 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                } else {
                    flowColumnOverflowM5170a = flowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Horizontal horizontal18 = horizontalM5026g;
                int i21114 = i25;
                int i21115 = i25;
                flowColumnOverflow2 = flowColumnOverflowM5170a;
                multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i21114, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList119 = new ArrayList();
                        arrayList119.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i21116) {
                                if ((i21116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i21116, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList119);
                        composerMo14944y.mo14902E(arrayList119);
                        obj = arrayList119;
                    }
                } else {
                    ArrayList arrayList1110 = new ArrayList();
                    arrayList1110.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5208b(Composer composer2, int i21116) {
                            if ((i21116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(985886665, i21116, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                            }
                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1110);
                    composerMo14944y.mo14902E(arrayList1110);
                    obj = arrayList1110;
                }
                Function2 function2M19673b15 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy15 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
                Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
                function0M19969a = companion15.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy15, companion15.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion15.m19973e());
                function2M19970b = companion15.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e15, companion15.m19972d());
                function2M19673b15.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowColumnOverflow3 = flowColumnOverflow2;
                i21 = i19;
                horizontal3 = horizontal18;
                i22 = i21115;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier11 = modifier3;
                final Arrangement.Vertical vertical9 = verticalM5027h;
                final FlowColumnOverflow flowColumnOverflow11 = flowColumnOverflow3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5207b(Composer composer2, int i21116) {
                        FlowLayoutKt.m5188a(modifier11, vertical9, horizontal3, i21, i22, flowColumnOverflow11, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5207b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 48;
        verticalM5027h = vertical;
        i8 = i6 & 4;
        if (i8 != 0) {
            if ((i5 & 384) == 0) {
                horizontal2 = horizontal;
                if (composerMo14944y.mo14935p(horizontal2)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i7 |= i9;
            }
            i10 = i6 & 8;
            if (i10 != 0) {
                if ((i5 & 3072) == 0) {
                    i11 = i3;
                    if (composerMo14944y.mo14940u(i11)) {
                        i12 = C13781a.f101803n;
                    } else {
                        i12 = 1024;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 16;
                if (i13 != 0) {
                    if ((i5 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 32;
                    if (i16 != 0) {
                        i7 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                    if ((i6 & 64) != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i18 = 524288;
                        }
                        i7 |= i18;
                    }
                    if ((i7 & 599187) == 599186) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i8 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                        } else {
                            flowColumnOverflowM5170a = flowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Horizontal horizontal19 = horizontalM5026g;
                        int i21116 = i25;
                        int i21117 = i25;
                        flowColumnOverflow2 = flowColumnOverflowM5170a;
                        multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i21116, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList1111 = new ArrayList();
                                arrayList1111.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5208b(Composer composer2, int i21118) {
                                        if ((i21118 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(985886665, i21118, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                        }
                                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1111);
                                composerMo14944y.mo14902E(arrayList1111);
                                obj = arrayList1111;
                            }
                        } else {
                            ArrayList arrayList1112 = new ArrayList();
                            arrayList1112.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i21118) {
                                    if ((i21118 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i21118, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1112);
                            composerMo14944y.mo14902E(arrayList1112);
                            obj = arrayList1112;
                        }
                        Function2 function2M19673b16 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy16 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d16 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion16 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion16.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy16, companion16.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d16, companion16.m19973e());
                        function2M19970b = companion16.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e16, companion16.m19972d());
                        function2M19673b16.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowColumnOverflow3 = flowColumnOverflow2;
                        i21 = i19;
                        horizontal3 = horizontal19;
                        i22 = i21117;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i8 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                        } else {
                            flowColumnOverflowM5170a = flowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowColumnOverflowM5170a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Horizontal horizontal110 = horizontalM5026g;
                        int i21118 = i25;
                        int i21119 = i25;
                        flowColumnOverflow2 = flowColumnOverflowM5170a;
                        multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i21118, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList1113 = new ArrayList();
                                arrayList1113.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5208b(Composer composer2, int i211110) {
                                        if ((i211110 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(985886665, i211110, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                        }
                                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1113);
                                composerMo14944y.mo14902E(arrayList1113);
                                obj = arrayList1113;
                            }
                        } else {
                            ArrayList arrayList1114 = new ArrayList();
                            arrayList1114.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i211110) {
                                    if ((i211110 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i211110, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1114);
                            composerMo14944y.mo14902E(arrayList1114);
                            obj = arrayList1114;
                        }
                        Function2 function2M19673b17 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy17 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d17 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e17 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion17.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy17, companion17.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d17, companion17.m19973e());
                        function2M19970b = companion17.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e17, companion17.m19972d());
                        function2M19673b17.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowColumnOverflow3 = flowColumnOverflow2;
                        i21 = i19;
                        horizontal3 = horizontal110;
                        i22 = i21119;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier3;
                        final Arrangement.Vertical vertical10 = verticalM5027h;
                        final FlowColumnOverflow flowColumnOverflow12 = flowColumnOverflow3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5207b(Composer composer2, int i211110) {
                                FlowLayoutKt.m5188a(modifier12, vertical10, horizontal3, i21, i22, flowColumnOverflow12, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5207b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i14 = i4;
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal111 = horizontalM5026g;
                    int i211110 = i25;
                    int i211111 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i211110, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1115 = new ArrayList();
                            arrayList1115.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i211112) {
                                    if ((i211112 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i211112, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1115);
                            composerMo14944y.mo14902E(arrayList1115);
                            obj = arrayList1115;
                        }
                    } else {
                        ArrayList arrayList1116 = new ArrayList();
                        arrayList1116.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i211112) {
                                if ((i211112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i211112, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1116);
                        composerMo14944y.mo14902E(arrayList1116);
                        obj = arrayList1116;
                    }
                    Function2 function2M19673b18 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy18 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d18 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e18 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion18 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion18.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy18, companion18.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d18, companion18.m19973e());
                    function2M19970b = companion18.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e18, companion18.m19972d());
                    function2M19673b18.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal111;
                    i22 = i211111;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal112 = horizontalM5026g;
                    int i211112 = i25;
                    int i211113 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i211112, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1117 = new ArrayList();
                            arrayList1117.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i211114) {
                                    if ((i211114 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i211114, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1117);
                            composerMo14944y.mo14902E(arrayList1117);
                            obj = arrayList1117;
                        }
                    } else {
                        ArrayList arrayList1118 = new ArrayList();
                        arrayList1118.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i211114) {
                                if ((i211114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i211114, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1118);
                        composerMo14944y.mo14902E(arrayList1118);
                        obj = arrayList1118;
                    }
                    Function2 function2M19673b19 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy19 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d19 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e19 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion19 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion19.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy19, companion19.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d19, companion19.m19973e());
                    function2M19970b = companion19.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e19, companion19.m19972d());
                    function2M19673b19.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal112;
                    i22 = i211113;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier3;
                    final Arrangement.Vertical vertical11 = verticalM5027h;
                    final FlowColumnOverflow flowColumnOverflow13 = flowColumnOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5207b(Composer composer2, int i211114) {
                            FlowLayoutKt.m5188a(modifier13, vertical11, horizontal3, i21, i22, flowColumnOverflow13, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5207b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            i11 = i3;
            i13 = i6 & 16;
            if (i13 != 0) {
                if ((i5 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal113 = horizontalM5026g;
                    int i211114 = i25;
                    int i211115 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i211114, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1119 = new ArrayList();
                            arrayList1119.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i211116) {
                                    if ((i211116 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i211116, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1119);
                            composerMo14944y.mo14902E(arrayList1119);
                            obj = arrayList1119;
                        }
                    } else {
                        ArrayList arrayList11110 = new ArrayList();
                        arrayList11110.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i211116) {
                                if ((i211116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i211116, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11110);
                        composerMo14944y.mo14902E(arrayList11110);
                        obj = arrayList11110;
                    }
                    Function2 function2M19673b110 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy110 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d110 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e110 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion110 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion110.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy110, companion110.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d110, companion110.m19973e());
                    function2M19970b = companion110.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e110, companion110.m19972d());
                    function2M19673b110.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal113;
                    i22 = i211115;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal114 = horizontalM5026g;
                    int i211116 = i25;
                    int i211117 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i211116, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11111 = new ArrayList();
                            arrayList11111.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i211118) {
                                    if ((i211118 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i211118, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11111);
                            composerMo14944y.mo14902E(arrayList11111);
                            obj = arrayList11111;
                        }
                    } else {
                        ArrayList arrayList11112 = new ArrayList();
                        arrayList11112.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i211118) {
                                if ((i211118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i211118, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11112);
                        composerMo14944y.mo14902E(arrayList11112);
                        obj = arrayList11112;
                    }
                    Function2 function2M19673b111 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy111 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d111 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e111 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion111 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion111.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy111, companion111.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d111, companion111.m19973e());
                    function2M19970b = companion111.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e111, companion111.m19972d());
                    function2M19673b111.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal114;
                    i22 = i211117;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier3;
                    final Arrangement.Vertical vertical12 = verticalM5027h;
                    final FlowColumnOverflow flowColumnOverflow14 = flowColumnOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5207b(Composer composer2, int i211118) {
                            FlowLayoutKt.m5188a(modifier14, vertical12, horizontal3, i21, i22, flowColumnOverflow14, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5207b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i14 = i4;
            i16 = i6 & 32;
            if (i16 != 0) {
                i7 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i7 |= i17;
            }
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            if ((i7 & 599187) == 599186) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i8 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                } else {
                    flowColumnOverflowM5170a = flowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Horizontal horizontal115 = horizontalM5026g;
                int i211118 = i25;
                int i211119 = i25;
                flowColumnOverflow2 = flowColumnOverflowM5170a;
                multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i211118, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList11113 = new ArrayList();
                        arrayList11113.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i2111110) {
                                if ((i2111110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i2111110, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11113);
                        composerMo14944y.mo14902E(arrayList11113);
                        obj = arrayList11113;
                    }
                } else {
                    ArrayList arrayList11114 = new ArrayList();
                    arrayList11114.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5208b(Composer composer2, int i2111110) {
                            if ((i2111110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(985886665, i2111110, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                            }
                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11114);
                    composerMo14944y.mo14902E(arrayList11114);
                    obj = arrayList11114;
                }
                Function2 function2M19673b112 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy112 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d112 = composerMo14944y.mo14923d();
                Modifier modifierM16934e112 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion112 = ComposeUiNode.INSTANCE;
                function0M19969a = companion112.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy112, companion112.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d112, companion112.m19973e());
                function2M19970b = companion112.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e112, companion112.m19972d());
                function2M19673b112.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowColumnOverflow3 = flowColumnOverflow2;
                i21 = i19;
                horizontal3 = horizontal115;
                i22 = i211119;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i8 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                } else {
                    flowColumnOverflowM5170a = flowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Horizontal horizontal116 = horizontalM5026g;
                int i2111110 = i25;
                int i2111111 = i25;
                flowColumnOverflow2 = flowColumnOverflowM5170a;
                multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i2111110, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList11115 = new ArrayList();
                        arrayList11115.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i2111112) {
                                if ((i2111112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i2111112, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11115);
                        composerMo14944y.mo14902E(arrayList11115);
                        obj = arrayList11115;
                    }
                } else {
                    ArrayList arrayList11116 = new ArrayList();
                    arrayList11116.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5208b(Composer composer2, int i2111112) {
                            if ((i2111112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(985886665, i2111112, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                            }
                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11116);
                    composerMo14944y.mo14902E(arrayList11116);
                    obj = arrayList11116;
                }
                Function2 function2M19673b113 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy113 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d113 = composerMo14944y.mo14923d();
                Modifier modifierM16934e113 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion113 = ComposeUiNode.INSTANCE;
                function0M19969a = companion113.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy113, companion113.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d113, companion113.m19973e());
                function2M19970b = companion113.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e113, companion113.m19972d());
                function2M19673b113.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowColumnOverflow3 = flowColumnOverflow2;
                i21 = i19;
                horizontal3 = horizontal116;
                i22 = i2111111;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier15 = modifier3;
                final Arrangement.Vertical vertical13 = verticalM5027h;
                final FlowColumnOverflow flowColumnOverflow15 = flowColumnOverflow3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5207b(Composer composer2, int i2111112) {
                        FlowLayoutKt.m5188a(modifier15, vertical13, horizontal3, i21, i22, flowColumnOverflow15, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5207b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 384;
        horizontal2 = horizontal;
        i10 = i6 & 8;
        if (i10 != 0) {
            if ((i5 & 3072) == 0) {
                i11 = i3;
                if (composerMo14944y.mo14940u(i11)) {
                    i12 = C13781a.f101803n;
                } else {
                    i12 = 1024;
                }
                i7 |= i12;
            }
            i13 = i6 & 16;
            if (i13 != 0) {
                if ((i5 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal117 = horizontalM5026g;
                    int i2111112 = i25;
                    int i2111113 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i2111112, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11117 = new ArrayList();
                            arrayList11117.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i2111114) {
                                    if ((i2111114 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i2111114, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11117);
                            composerMo14944y.mo14902E(arrayList11117);
                            obj = arrayList11117;
                        }
                    } else {
                        ArrayList arrayList11118 = new ArrayList();
                        arrayList11118.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i2111114) {
                                if ((i2111114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i2111114, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11118);
                        composerMo14944y.mo14902E(arrayList11118);
                        obj = arrayList11118;
                    }
                    Function2 function2M19673b114 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy114 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d114 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e114 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion114 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion114.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy114, companion114.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d114, companion114.m19973e());
                    function2M19970b = companion114.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e114, companion114.m19972d());
                    function2M19673b114.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal117;
                    i22 = i2111113;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i8 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                    } else {
                        flowColumnOverflowM5170a = flowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowColumnOverflowM5170a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Horizontal horizontal118 = horizontalM5026g;
                    int i2111114 = i25;
                    int i2111115 = i25;
                    flowColumnOverflow2 = flowColumnOverflowM5170a;
                    multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i2111114, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11119 = new ArrayList();
                            arrayList11119.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5208b(Composer composer2, int i2111116) {
                                    if ((i2111116 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(985886665, i2111116, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                    }
                                    function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5208b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList11119);
                            composerMo14944y.mo14902E(arrayList11119);
                            obj = arrayList11119;
                        }
                    } else {
                        ArrayList arrayList111110 = new ArrayList();
                        arrayList111110.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i2111116) {
                                if ((i2111116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i2111116, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111110);
                        composerMo14944y.mo14902E(arrayList111110);
                        obj = arrayList111110;
                    }
                    Function2 function2M19673b115 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy115 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d115 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e115 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion115 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion115.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy115, companion115.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d115, companion115.m19973e());
                    function2M19970b = companion115.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e115, companion115.m19972d());
                    function2M19673b115.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowColumnOverflow3 = flowColumnOverflow2;
                    i21 = i19;
                    horizontal3 = horizontal118;
                    i22 = i2111115;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier3;
                    final Arrangement.Vertical vertical14 = verticalM5027h;
                    final FlowColumnOverflow flowColumnOverflow16 = flowColumnOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5207b(Composer composer2, int i2111116) {
                            FlowLayoutKt.m5188a(modifier16, vertical14, horizontal3, i21, i22, flowColumnOverflow16, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5207b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i14 = i4;
            i16 = i6 & 32;
            if (i16 != 0) {
                i7 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i7 |= i17;
            }
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            if ((i7 & 599187) == 599186) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i8 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                } else {
                    flowColumnOverflowM5170a = flowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Horizontal horizontal119 = horizontalM5026g;
                int i2111116 = i25;
                int i2111117 = i25;
                flowColumnOverflow2 = flowColumnOverflowM5170a;
                multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i2111116, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111111 = new ArrayList();
                        arrayList111111.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i2111118) {
                                if ((i2111118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i2111118, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111111);
                        composerMo14944y.mo14902E(arrayList111111);
                        obj = arrayList111111;
                    }
                } else {
                    ArrayList arrayList111112 = new ArrayList();
                    arrayList111112.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5208b(Composer composer2, int i2111118) {
                            if ((i2111118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(985886665, i2111118, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                            }
                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111112);
                    composerMo14944y.mo14902E(arrayList111112);
                    obj = arrayList111112;
                }
                Function2 function2M19673b116 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy116 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d116 = composerMo14944y.mo14923d();
                Modifier modifierM16934e116 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion116 = ComposeUiNode.INSTANCE;
                function0M19969a = companion116.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy116, companion116.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d116, companion116.m19973e());
                function2M19970b = companion116.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e116, companion116.m19972d());
                function2M19673b116.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowColumnOverflow3 = flowColumnOverflow2;
                i21 = i19;
                horizontal3 = horizontal119;
                i22 = i2111117;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i8 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                } else {
                    flowColumnOverflowM5170a = flowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Horizontal horizontal1110 = horizontalM5026g;
                int i2111118 = i25;
                int i2111119 = i25;
                flowColumnOverflow2 = flowColumnOverflowM5170a;
                multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i2111118, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111113 = new ArrayList();
                        arrayList111113.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i21111110) {
                                if ((i21111110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i21111110, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111113);
                        composerMo14944y.mo14902E(arrayList111113);
                        obj = arrayList111113;
                    }
                } else {
                    ArrayList arrayList111114 = new ArrayList();
                    arrayList111114.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5208b(Composer composer2, int i21111110) {
                            if ((i21111110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(985886665, i21111110, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                            }
                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111114);
                    composerMo14944y.mo14902E(arrayList111114);
                    obj = arrayList111114;
                }
                Function2 function2M19673b117 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy117 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d117 = composerMo14944y.mo14923d();
                Modifier modifierM16934e117 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion117 = ComposeUiNode.INSTANCE;
                function0M19969a = companion117.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy117, companion117.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d117, companion117.m19973e());
                function2M19970b = companion117.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e117, companion117.m19972d());
                function2M19673b117.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowColumnOverflow3 = flowColumnOverflow2;
                i21 = i19;
                horizontal3 = horizontal1110;
                i22 = i2111119;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier3;
                final Arrangement.Vertical vertical15 = verticalM5027h;
                final FlowColumnOverflow flowColumnOverflow17 = flowColumnOverflow3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5207b(Composer composer2, int i21111110) {
                        FlowLayoutKt.m5188a(modifier17, vertical15, horizontal3, i21, i22, flowColumnOverflow17, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5207b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 3072;
        i11 = i3;
        i13 = i6 & 16;
        if (i13 != 0) {
            if ((i5 & 24576) == 0) {
                i14 = i4;
                if (composerMo14944y.mo14940u(i14)) {
                    i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i15 = Segment.SIZE;
                }
                i7 |= i15;
            }
            i16 = i6 & 32;
            if (i16 != 0) {
                i7 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i7 |= i17;
            }
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            if ((i7 & 599187) == 599186) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i8 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                } else {
                    flowColumnOverflowM5170a = flowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Horizontal horizontal1111 = horizontalM5026g;
                int i21111110 = i25;
                int i21111111 = i25;
                flowColumnOverflow2 = flowColumnOverflowM5170a;
                multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i21111110, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111115 = new ArrayList();
                        arrayList111115.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i21111112) {
                                if ((i21111112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i21111112, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111115);
                        composerMo14944y.mo14902E(arrayList111115);
                        obj = arrayList111115;
                    }
                } else {
                    ArrayList arrayList111116 = new ArrayList();
                    arrayList111116.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5208b(Composer composer2, int i21111112) {
                            if ((i21111112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(985886665, i21111112, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                            }
                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111116);
                    composerMo14944y.mo14902E(arrayList111116);
                    obj = arrayList111116;
                }
                Function2 function2M19673b118 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy118 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d118 = composerMo14944y.mo14923d();
                Modifier modifierM16934e118 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion118 = ComposeUiNode.INSTANCE;
                function0M19969a = companion118.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy118, companion118.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d118, companion118.m19973e());
                function2M19970b = companion118.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e118, companion118.m19972d());
                function2M19673b118.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowColumnOverflow3 = flowColumnOverflow2;
                i21 = i19;
                horizontal3 = horizontal1111;
                i22 = i21111111;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i8 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
                } else {
                    flowColumnOverflowM5170a = flowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowColumnOverflowM5170a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Horizontal horizontal1112 = horizontalM5026g;
                int i21111112 = i25;
                int i21111113 = i25;
                flowColumnOverflow2 = flowColumnOverflowM5170a;
                multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i21111112, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111117 = new ArrayList();
                        arrayList111117.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5208b(Composer composer2, int i21111114) {
                                if ((i21111114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(985886665, i21111114, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                                }
                                function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5208b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111117);
                        composerMo14944y.mo14902E(arrayList111117);
                        obj = arrayList111117;
                    }
                } else {
                    ArrayList arrayList111118 = new ArrayList();
                    arrayList111118.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5208b(Composer composer2, int i21111114) {
                            if ((i21111114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(985886665, i21111114, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                            }
                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111118);
                    composerMo14944y.mo14902E(arrayList111118);
                    obj = arrayList111118;
                }
                Function2 function2M19673b119 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy119 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d119 = composerMo14944y.mo14923d();
                Modifier modifierM16934e119 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion119 = ComposeUiNode.INSTANCE;
                function0M19969a = companion119.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy119, companion119.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d119, companion119.m19973e());
                function2M19970b = companion119.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e119, companion119.m19972d());
                function2M19673b119.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowColumnOverflow3 = flowColumnOverflow2;
                i21 = i19;
                horizontal3 = horizontal1112;
                i22 = i21111113;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier3;
                final Arrangement.Vertical vertical16 = verticalM5027h;
                final FlowColumnOverflow flowColumnOverflow18 = flowColumnOverflow3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5207b(Composer composer2, int i21111114) {
                        FlowLayoutKt.m5188a(modifier18, vertical16, horizontal3, i21, i22, flowColumnOverflow18, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5207b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 24576;
        i14 = i4;
        i16 = i6 & 32;
        if (i16 != 0) {
            i7 |= 196608;
        } else if ((i5 & 196608) == 0) {
            if (composerMo14944y.mo14935p(flowColumnOverflow)) {
                i17 = 131072;
            } else {
                i17 = 65536;
            }
            i7 |= i17;
        }
        if ((i6 & 64) != 0) {
            i7 |= 1572864;
        } else if ((i5 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i18 = 524288;
            }
            i7 |= i18;
        }
        if ((i7 & 599187) == 599186) {
            if (i23 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i24 != 0) {
                verticalM5027h = Arrangement.f7231a.m5027h();
            }
            if (i8 != 0) {
                horizontalM5026g = Arrangement.f7231a.m5026g();
            } else {
                horizontalM5026g = horizontal2;
            }
            if (i10 != 0) {
                i19 = Integer.MAX_VALUE;
            } else {
                i19 = i11;
            }
            if (i13 == 0) {
            }
            if (i16 != 0) {
                flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
            } else {
                flowColumnOverflowM5170a = flowColumnOverflow;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
            }
            i20 = i7 & 458752;
            if (i20 == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = flowColumnOverflowM5170a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = flowColumnOverflowM5170a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            }
            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
            Arrangement.Horizontal horizontal1113 = horizontalM5026g;
            int i21111114 = i25;
            int i21111115 = i25;
            flowColumnOverflow2 = flowColumnOverflowM5170a;
            multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i21111114, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
            if (i20 == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((3670016 & i7) == 1048576) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | z3;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z5) {
                obj = objMo14909L2;
                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    ArrayList arrayList111119 = new ArrayList();
                    arrayList111119.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5208b(Composer composer2, int i21111116) {
                            if ((i21111116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(985886665, i21111116, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                            }
                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList111119);
                    composerMo14944y.mo14902E(arrayList111119);
                    obj = arrayList111119;
                }
            } else {
                ArrayList arrayList1111110 = new ArrayList();
                arrayList1111110.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5208b(Composer composer2, int i21111116) {
                        if ((i21111116 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(985886665, i21111116, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                        }
                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1111110);
                composerMo14944y.mo14902E(arrayList1111110);
                obj = arrayList1111110;
            }
            Function2 function2M19673b1110 = LayoutKt.m19673b((List) obj);
            zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            MeasurePolicy measurePolicy1110 = (MeasurePolicy) objMo14909L3;
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1110 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1110 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
            ComposeUiNode.Companion companion1110 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1110.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy1110, companion1110.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1110, companion1110.m19973e());
            function2M19970b = companion1110.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1110, companion1110.m19972d());
            function2M19673b1110.invoke(composerMo14944y, 0);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            flowColumnOverflow3 = flowColumnOverflow2;
            i21 = i19;
            horizontal3 = horizontal1113;
            i22 = i21111115;
        } else {
            if (i23 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i24 != 0) {
                verticalM5027h = Arrangement.f7231a.m5027h();
            }
            if (i8 != 0) {
                horizontalM5026g = Arrangement.f7231a.m5026g();
            } else {
                horizontalM5026g = horizontal2;
            }
            if (i10 != 0) {
                i19 = Integer.MAX_VALUE;
            } else {
                i19 = i11;
            }
            if (i13 == 0) {
            }
            if (i16 != 0) {
                flowColumnOverflowM5170a = FlowColumnOverflow.INSTANCE.m5170a();
            } else {
                flowColumnOverflowM5170a = flowColumnOverflow;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1704849416, i7, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
            }
            i20 = i7 & 458752;
            if (i20 == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = flowColumnOverflowM5170a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = flowColumnOverflowM5170a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            }
            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
            Arrangement.Horizontal horizontal1114 = horizontalM5026g;
            int i21111116 = i25;
            int i21111117 = i25;
            flowColumnOverflow2 = flowColumnOverflowM5170a;
            multiContentMeasurePolicyM5194g = m5194g(verticalM5027h, horizontalM5026g, i19, i21111116, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
            if (i20 == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((3670016 & i7) == 1048576) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | z3;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z5) {
                obj = objMo14909L2;
                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    ArrayList arrayList1111111 = new ArrayList();
                    arrayList1111111.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5208b(Composer composer2, int i21111118) {
                            if ((i21111118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(985886665, i21111118, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                            }
                            function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5208b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1111111);
                    composerMo14944y.mo14902E(arrayList1111111);
                    obj = arrayList1111111;
                }
            } else {
                ArrayList arrayList1111112 = new ArrayList();
                arrayList1111112.add(ComposableLambdaKt.m16514c(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5208b(Composer composer2, int i21111118) {
                        if ((i21111118 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(985886665, i21111118, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                        }
                        function3.invoke(FlowColumnScopeInstance.f7448b, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5208b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                flowColumnOverflow2.m5216a(flowLayoutOverflowState, arrayList1111112);
                composerMo14944y.mo14902E(arrayList1111112);
                obj = arrayList1111112;
            }
            Function2 function2M19673b1111 = LayoutKt.m19673b((List) obj);
            zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5194g);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5194g);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            MeasurePolicy measurePolicy1111 = (MeasurePolicy) objMo14909L3;
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1111 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1111 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
            ComposeUiNode.Companion companion1111 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1111.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy1111, companion1111.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1111, companion1111.m19973e());
            function2M19970b = companion1111.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1111, companion1111.m19972d());
            function2M19673b1111.invoke(composerMo14944y, 0);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            flowColumnOverflow3 = flowColumnOverflow2;
            i21 = i19;
            horizontal3 = horizontal1114;
            i22 = i21111117;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier19 = modifier3;
            final Arrangement.Vertical vertical17 = verticalM5027h;
            final FlowColumnOverflow flowColumnOverflow19 = flowColumnOverflow3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5207b(Composer composer2, int i21111118) {
                    FlowLayoutKt.m5188a(modifier19, vertical17, horizontal3, i21, i22, flowColumnOverflow19, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m5207b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0126  */
    /* JADX WARN: Code duplicated, block: B:106:0x0139  */
    /* JADX WARN: Code duplicated, block: B:107:0x013b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0142  */
    /* JADX WARN: Code duplicated, block: B:112:0x014a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0174  */
    /* JADX WARN: Code duplicated, block: B:116:0x0176  */
    /* JADX WARN: Code duplicated, block: B:119:0x017e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0180  */
    /* JADX WARN: Code duplicated, block: B:123:0x0188  */
    /* JADX WARN: Code duplicated, block: B:125:0x0190  */
    /* JADX WARN: Code duplicated, block: B:128:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:140:0x0218  */
    /* JADX WARN: Code duplicated, block: B:142:0x0226  */
    /* JADX WARN: Code duplicated, block: B:145:0x024b  */
    /* JADX WARN: Code duplicated, block: B:149:0x025b  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x010f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    /* JADX INFO: renamed from: b */
    public static final void m5189b(Modifier modifier, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, int i3, int i4, FlowRowOverflow flowRowOverflow, final Function3 function3, Composer composer, final int i5, final int i6) {
        int i7;
        Arrangement.Horizontal horizontalM5026g;
        int i8;
        Arrangement.Vertical vertical2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Modifier modifier2;
        Arrangement.Vertical verticalM5027h;
        int i19;
        FlowRowOverflow flowRowOverflowM5282a;
        int i20;
        boolean z2;
        Object objMo14909L;
        FlowLayoutOverflowState flowLayoutOverflowState;
        FlowRowOverflow flowRowOverflow2;
        MultiContentMeasurePolicy multiContentMeasurePolicyM5205r;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objMo14909L2;
        Object obj;
        boolean zMo14935p;
        Object objMo14909L3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        Modifier modifier3;
        FlowRowOverflow flowRowOverflow3;
        final int i21;
        final Arrangement.Vertical vertical3;
        final int i22;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(437853230);
        int i23 = i6 & 1;
        if (i23 != 0) {
            i7 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i7 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i24 = i6 & 2;
        if (i24 == 0) {
            if ((i5 & 48) == 0) {
                horizontalM5026g = horizontal;
                i7 |= composerMo14944y.mo14935p(horizontalM5026g) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 != 0) {
                if ((i5 & 384) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i9 = 256;
                    } else {
                        i9 = 128;
                    }
                    i7 |= i9;
                }
                i10 = i6 & 8;
                if (i10 != 0) {
                    if ((i5 & 3072) == 0) {
                        i11 = i3;
                        if (composerMo14944y.mo14940u(i11)) {
                            i12 = C13781a.f101803n;
                        } else {
                            i12 = 1024;
                        }
                        i7 |= i12;
                    }
                    i13 = i6 & 16;
                    if (i13 != 0) {
                        if ((i5 & 24576) == 0) {
                            i14 = i4;
                            if (composerMo14944y.mo14940u(i14)) {
                                i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i15 = Segment.SIZE;
                            }
                            i7 |= i15;
                        }
                        i16 = i6 & 32;
                        if (i16 != 0) {
                            i7 |= 196608;
                        } else if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14935p(flowRowOverflow)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i7 |= i17;
                        }
                        if ((i6 & 64) != 0) {
                            i7 |= 1572864;
                        } else if ((i5 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i18 = 524288;
                            }
                            i7 |= i18;
                        }
                        if ((i7 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i24 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            }
                            if (i8 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if (i10 != 0) {
                                i19 = Integer.MAX_VALUE;
                            } else {
                                i19 = i11;
                            }
                            int i25 = i13 == 0 ? i14 : Integer.MAX_VALUE;
                            if (i16 != 0) {
                                flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                            } else {
                                flowRowOverflowM5282a = flowRowOverflow;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                            }
                            i20 = i7 & 458752;
                            if (i20 == 131072) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = flowRowOverflowM5282a.m5217b();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                            Arrangement.Vertical vertical4 = verticalM5027h;
                            int i26 = i25;
                            int i27 = i25;
                            flowRowOverflow2 = flowRowOverflowM5282a;
                            multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i26, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                            if (i20 == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((3670016 & i7) == 1048576) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4 | z3;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (z5) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5210b(Composer composer2, int i28) {
                                        if ((i28 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-139531073, i28, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                        }
                                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList);
                                composerMo14944y.mo14902E(arrayList);
                                obj = arrayList;
                            } else {
                                obj = objMo14909L2;
                                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m5210b(Composer composer2, int i28) {
                                            if ((i28 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-139531073, i28, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                            }
                                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }));
                                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList2);
                                    composerMo14944y.mo14902E(arrayList2);
                                    obj = arrayList2;
                                }
                            }
                            Function2 function2M19673b = LayoutKt.m19673b((List) obj);
                            zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14935p || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L3;
                            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            function0M19969a = companion.m19969a();
                            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M19969a);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            composerM15873a = Updater.m15873a(composerMo14944y);
                            Updater.m15877e(composerM15873a, measurePolicy, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            function2M19673b.invoke(composerMo14944y, 0);
                            composerMo14944y.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            flowRowOverflow3 = flowRowOverflow2;
                            i21 = i19;
                            vertical3 = vertical4;
                            i22 = i27;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier;
                            flowRowOverflow3 = flowRowOverflow;
                            vertical3 = vertical2;
                            i21 = i11;
                            i22 = i14;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier3;
                            final Arrangement.Horizontal horizontal2 = horizontalM5026g;
                            final FlowRowOverflow flowRowOverflow4 = flowRowOverflow3;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5209b(Composer composer2, int i28) {
                                    FlowLayoutKt.m5189b(modifier4, horizontal2, vertical3, i21, i22, flowRowOverflow4, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5209b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i7 |= 24576;
                    i14 = i4;
                    i16 = i6 & 32;
                    if (i16 != 0) {
                        i7 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(flowRowOverflow)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                    if ((i6 & 64) != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i18 = 524288;
                        }
                        i7 |= i18;
                    }
                    if ((i7 & 599187) == 599186) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i8 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                        } else {
                            flowRowOverflowM5282a = flowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Vertical vertical5 = verticalM5027h;
                        int i28 = i25;
                        int i29 = i25;
                        flowRowOverflow2 = flowRowOverflowM5282a;
                        multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i28, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5210b(Composer composer2, int i210) {
                                        if ((i210 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-139531073, i210, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                        }
                                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList3);
                                composerMo14944y.mo14902E(arrayList3);
                                obj = arrayList3;
                            }
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i210) {
                                    if ((i210 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i210, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList4);
                            composerMo14944y.mo14902E(arrayList4);
                            obj = arrayList4;
                        }
                        Function2 function2M19673b2 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy2 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion2.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy2, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
                        function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
                        function2M19673b2.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowRowOverflow3 = flowRowOverflow2;
                        i21 = i19;
                        vertical3 = vertical5;
                        i22 = i29;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i8 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                        } else {
                            flowRowOverflowM5282a = flowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Vertical vertical6 = verticalM5027h;
                        int i210 = i25;
                        int i211 = i25;
                        flowRowOverflow2 = flowRowOverflowM5282a;
                        multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i210, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5210b(Composer composer2, int i212) {
                                        if ((i212 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-139531073, i212, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                        }
                                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList5);
                                composerMo14944y.mo14902E(arrayList5);
                                obj = arrayList5;
                            }
                        } else {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i212) {
                                    if ((i212 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i212, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList6);
                            composerMo14944y.mo14902E(arrayList6);
                            obj = arrayList6;
                        }
                        Function2 function2M19673b3 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy3 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion3.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy3, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
                        function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
                        function2M19673b3.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowRowOverflow3 = flowRowOverflow2;
                        i21 = i19;
                        vertical3 = vertical6;
                        i22 = i211;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier3;
                        final Arrangement.Horizontal horizontal3 = horizontalM5026g;
                        final FlowRowOverflow flowRowOverflow5 = flowRowOverflow3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5209b(Composer composer2, int i212) {
                                FlowLayoutKt.m5189b(modifier5, horizontal3, vertical3, i21, i22, flowRowOverflow5, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5209b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 3072;
                i11 = i3;
                i13 = i6 & 16;
                if (i13 != 0) {
                    if ((i5 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 32;
                    if (i16 != 0) {
                        i7 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(flowRowOverflow)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                    if ((i6 & 64) != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i18 = 524288;
                        }
                        i7 |= i18;
                    }
                    if ((i7 & 599187) == 599186) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i8 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                        } else {
                            flowRowOverflowM5282a = flowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Vertical vertical7 = verticalM5027h;
                        int i212 = i25;
                        int i213 = i25;
                        flowRowOverflow2 = flowRowOverflowM5282a;
                        multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i212, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList7 = new ArrayList();
                                arrayList7.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5210b(Composer composer2, int i214) {
                                        if ((i214 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-139531073, i214, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                        }
                                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList7);
                                composerMo14944y.mo14902E(arrayList7);
                                obj = arrayList7;
                            }
                        } else {
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i214) {
                                    if ((i214 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i214, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList8);
                            composerMo14944y.mo14902E(arrayList8);
                            obj = arrayList8;
                        }
                        Function2 function2M19673b4 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy4 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion4.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy4, companion4.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
                        function2M19970b = companion4.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
                        function2M19673b4.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowRowOverflow3 = flowRowOverflow2;
                        i21 = i19;
                        vertical3 = vertical7;
                        i22 = i213;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i8 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                        } else {
                            flowRowOverflowM5282a = flowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Vertical vertical8 = verticalM5027h;
                        int i214 = i25;
                        int i215 = i25;
                        flowRowOverflow2 = flowRowOverflowM5282a;
                        multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i214, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList9 = new ArrayList();
                                arrayList9.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5210b(Composer composer2, int i216) {
                                        if ((i216 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-139531073, i216, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                        }
                                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList9);
                                composerMo14944y.mo14902E(arrayList9);
                                obj = arrayList9;
                            }
                        } else {
                            ArrayList arrayList10 = new ArrayList();
                            arrayList10.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i216) {
                                    if ((i216 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i216, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList10);
                            composerMo14944y.mo14902E(arrayList10);
                            obj = arrayList10;
                        }
                        Function2 function2M19673b5 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy5 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion5.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy5, companion5.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion5.m19973e());
                        function2M19970b = companion5.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e5, companion5.m19972d());
                        function2M19673b5.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowRowOverflow3 = flowRowOverflow2;
                        i21 = i19;
                        vertical3 = vertical8;
                        i22 = i215;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier3;
                        final Arrangement.Horizontal horizontal4 = horizontalM5026g;
                        final FlowRowOverflow flowRowOverflow6 = flowRowOverflow3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5209b(Composer composer2, int i216) {
                                FlowLayoutKt.m5189b(modifier6, horizontal4, vertical3, i21, i22, flowRowOverflow6, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5209b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i14 = i4;
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowRowOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical9 = verticalM5027h;
                    int i216 = i25;
                    int i217 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i216, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11 = new ArrayList();
                            arrayList11.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i218) {
                                    if ((i218 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i218, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11);
                            composerMo14944y.mo14902E(arrayList11);
                            obj = arrayList11;
                        }
                    } else {
                        ArrayList arrayList12 = new ArrayList();
                        arrayList12.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i218) {
                                if ((i218 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i218, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList12);
                        composerMo14944y.mo14902E(arrayList12);
                        obj = arrayList12;
                    }
                    Function2 function2M19673b6 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy6 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion6.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy6, companion6.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion6.m19973e());
                    function2M19970b = companion6.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e6, companion6.m19972d());
                    function2M19673b6.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical9;
                    i22 = i217;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical10 = verticalM5027h;
                    int i218 = i25;
                    int i219 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i218, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList13 = new ArrayList();
                            arrayList13.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i2110) {
                                    if ((i2110 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i2110, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList13);
                            composerMo14944y.mo14902E(arrayList13);
                            obj = arrayList13;
                        }
                    } else {
                        ArrayList arrayList14 = new ArrayList();
                        arrayList14.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i2110) {
                                if ((i2110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i2110, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList14);
                        composerMo14944y.mo14902E(arrayList14);
                        obj = arrayList14;
                    }
                    Function2 function2M19673b7 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy7 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion7.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy7, companion7.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion7.m19973e());
                    function2M19970b = companion7.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e7, companion7.m19972d());
                    function2M19673b7.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical10;
                    i22 = i219;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier3;
                    final Arrangement.Horizontal horizontal5 = horizontalM5026g;
                    final FlowRowOverflow flowRowOverflow7 = flowRowOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5209b(Composer composer2, int i2110) {
                            FlowLayoutKt.m5189b(modifier7, horizontal5, vertical3, i21, i22, flowRowOverflow7, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5209b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 384;
            vertical2 = vertical;
            i10 = i6 & 8;
            if (i10 != 0) {
                if ((i5 & 3072) == 0) {
                    i11 = i3;
                    if (composerMo14944y.mo14940u(i11)) {
                        i12 = C13781a.f101803n;
                    } else {
                        i12 = 1024;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 16;
                if (i13 != 0) {
                    if ((i5 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 32;
                    if (i16 != 0) {
                        i7 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(flowRowOverflow)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                    if ((i6 & 64) != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i18 = 524288;
                        }
                        i7 |= i18;
                    }
                    if ((i7 & 599187) == 599186) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i8 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                        } else {
                            flowRowOverflowM5282a = flowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Vertical vertical11 = verticalM5027h;
                        int i2110 = i25;
                        int i2111 = i25;
                        flowRowOverflow2 = flowRowOverflowM5282a;
                        multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i2110, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList15 = new ArrayList();
                                arrayList15.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5210b(Composer composer2, int i2112) {
                                        if ((i2112 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-139531073, i2112, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                        }
                                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList15);
                                composerMo14944y.mo14902E(arrayList15);
                                obj = arrayList15;
                            }
                        } else {
                            ArrayList arrayList16 = new ArrayList();
                            arrayList16.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i2112) {
                                    if ((i2112 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i2112, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList16);
                            composerMo14944y.mo14902E(arrayList16);
                            obj = arrayList16;
                        }
                        Function2 function2M19673b8 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy8 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion8.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy8, companion8.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion8.m19973e());
                        function2M19970b = companion8.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e8, companion8.m19972d());
                        function2M19673b8.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowRowOverflow3 = flowRowOverflow2;
                        i21 = i19;
                        vertical3 = vertical11;
                        i22 = i2111;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i8 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                        } else {
                            flowRowOverflowM5282a = flowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Vertical vertical12 = verticalM5027h;
                        int i2112 = i25;
                        int i2113 = i25;
                        flowRowOverflow2 = flowRowOverflowM5282a;
                        multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i2112, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList17 = new ArrayList();
                                arrayList17.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5210b(Composer composer2, int i2114) {
                                        if ((i2114 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-139531073, i2114, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                        }
                                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList17);
                                composerMo14944y.mo14902E(arrayList17);
                                obj = arrayList17;
                            }
                        } else {
                            ArrayList arrayList18 = new ArrayList();
                            arrayList18.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i2114) {
                                    if ((i2114 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i2114, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList18);
                            composerMo14944y.mo14902E(arrayList18);
                            obj = arrayList18;
                        }
                        Function2 function2M19673b9 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy9 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion9.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy9, companion9.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion9.m19973e());
                        function2M19970b = companion9.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e9, companion9.m19972d());
                        function2M19673b9.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowRowOverflow3 = flowRowOverflow2;
                        i21 = i19;
                        vertical3 = vertical12;
                        i22 = i2113;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier3;
                        final Arrangement.Horizontal horizontal6 = horizontalM5026g;
                        final FlowRowOverflow flowRowOverflow8 = flowRowOverflow3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5209b(Composer composer2, int i2114) {
                                FlowLayoutKt.m5189b(modifier8, horizontal6, vertical3, i21, i22, flowRowOverflow8, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5209b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i14 = i4;
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowRowOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical13 = verticalM5027h;
                    int i2114 = i25;
                    int i2115 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i2114, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList19 = new ArrayList();
                            arrayList19.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i2116) {
                                    if ((i2116 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i2116, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList19);
                            composerMo14944y.mo14902E(arrayList19);
                            obj = arrayList19;
                        }
                    } else {
                        ArrayList arrayList110 = new ArrayList();
                        arrayList110.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i2116) {
                                if ((i2116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i2116, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList110);
                        composerMo14944y.mo14902E(arrayList110);
                        obj = arrayList110;
                    }
                    Function2 function2M19673b10 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy10 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion10.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy10, companion10.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion10.m19973e());
                    function2M19970b = companion10.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e10, companion10.m19972d());
                    function2M19673b10.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical13;
                    i22 = i2115;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical14 = verticalM5027h;
                    int i2116 = i25;
                    int i2117 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i2116, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList111 = new ArrayList();
                            arrayList111.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i2118) {
                                    if ((i2118 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i2118, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111);
                            composerMo14944y.mo14902E(arrayList111);
                            obj = arrayList111;
                        }
                    } else {
                        ArrayList arrayList112 = new ArrayList();
                        arrayList112.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i2118) {
                                if ((i2118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i2118, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList112);
                        composerMo14944y.mo14902E(arrayList112);
                        obj = arrayList112;
                    }
                    Function2 function2M19673b11 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy11 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy11, companion11.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion11.m19973e());
                    function2M19970b = companion11.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e11, companion11.m19972d());
                    function2M19673b11.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical14;
                    i22 = i2117;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier3;
                    final Arrangement.Horizontal horizontal7 = horizontalM5026g;
                    final FlowRowOverflow flowRowOverflow9 = flowRowOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5209b(Composer composer2, int i2118) {
                            FlowLayoutKt.m5189b(modifier9, horizontal7, vertical3, i21, i22, flowRowOverflow9, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5209b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            i11 = i3;
            i13 = i6 & 16;
            if (i13 != 0) {
                if ((i5 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowRowOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical15 = verticalM5027h;
                    int i2118 = i25;
                    int i2119 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i2118, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList113 = new ArrayList();
                            arrayList113.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i21110) {
                                    if ((i21110 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i21110, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList113);
                            composerMo14944y.mo14902E(arrayList113);
                            obj = arrayList113;
                        }
                    } else {
                        ArrayList arrayList114 = new ArrayList();
                        arrayList114.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i21110) {
                                if ((i21110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i21110, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList114);
                        composerMo14944y.mo14902E(arrayList114);
                        obj = arrayList114;
                    }
                    Function2 function2M19673b12 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy12 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion12.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy12, companion12.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion12.m19973e());
                    function2M19970b = companion12.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e12, companion12.m19972d());
                    function2M19673b12.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical15;
                    i22 = i2119;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical16 = verticalM5027h;
                    int i21110 = i25;
                    int i21111 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i21110, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList115 = new ArrayList();
                            arrayList115.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i21112) {
                                    if ((i21112 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i21112, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList115);
                            composerMo14944y.mo14902E(arrayList115);
                            obj = arrayList115;
                        }
                    } else {
                        ArrayList arrayList116 = new ArrayList();
                        arrayList116.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i21112) {
                                if ((i21112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i21112, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList116);
                        composerMo14944y.mo14902E(arrayList116);
                        obj = arrayList116;
                    }
                    Function2 function2M19673b13 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy13 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion13.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy13, companion13.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion13.m19973e());
                    function2M19970b = companion13.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e13, companion13.m19972d());
                    function2M19673b13.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical16;
                    i22 = i21111;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier3;
                    final Arrangement.Horizontal horizontal8 = horizontalM5026g;
                    final FlowRowOverflow flowRowOverflow10 = flowRowOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5209b(Composer composer2, int i21112) {
                            FlowLayoutKt.m5189b(modifier10, horizontal8, vertical3, i21, i22, flowRowOverflow10, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5209b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i14 = i4;
            i16 = i6 & 32;
            if (i16 != 0) {
                i7 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14935p(flowRowOverflow)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i7 |= i17;
            }
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            if ((i7 & 599187) == 599186) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i8 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                } else {
                    flowRowOverflowM5282a = flowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Vertical vertical17 = verticalM5027h;
                int i21112 = i25;
                int i21113 = i25;
                flowRowOverflow2 = flowRowOverflowM5282a;
                multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i21112, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList117 = new ArrayList();
                        arrayList117.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i21114) {
                                if ((i21114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i21114, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList117);
                        composerMo14944y.mo14902E(arrayList117);
                        obj = arrayList117;
                    }
                } else {
                    ArrayList arrayList118 = new ArrayList();
                    arrayList118.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5210b(Composer composer2, int i21114) {
                            if ((i21114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-139531073, i21114, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                            }
                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList118);
                    composerMo14944y.mo14902E(arrayList118);
                    obj = arrayList118;
                }
                Function2 function2M19673b14 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy14 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                function0M19969a = companion14.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy14, companion14.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion14.m19973e());
                function2M19970b = companion14.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e14, companion14.m19972d());
                function2M19673b14.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowRowOverflow3 = flowRowOverflow2;
                i21 = i19;
                vertical3 = vertical17;
                i22 = i21113;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i8 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                } else {
                    flowRowOverflowM5282a = flowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Vertical vertical18 = verticalM5027h;
                int i21114 = i25;
                int i21115 = i25;
                flowRowOverflow2 = flowRowOverflowM5282a;
                multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i21114, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList119 = new ArrayList();
                        arrayList119.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i21116) {
                                if ((i21116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i21116, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList119);
                        composerMo14944y.mo14902E(arrayList119);
                        obj = arrayList119;
                    }
                } else {
                    ArrayList arrayList1110 = new ArrayList();
                    arrayList1110.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5210b(Composer composer2, int i21116) {
                            if ((i21116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-139531073, i21116, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                            }
                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1110);
                    composerMo14944y.mo14902E(arrayList1110);
                    obj = arrayList1110;
                }
                Function2 function2M19673b15 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy15 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
                Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
                function0M19969a = companion15.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy15, companion15.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion15.m19973e());
                function2M19970b = companion15.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e15, companion15.m19972d());
                function2M19673b15.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowRowOverflow3 = flowRowOverflow2;
                i21 = i19;
                vertical3 = vertical18;
                i22 = i21115;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier11 = modifier3;
                final Arrangement.Horizontal horizontal9 = horizontalM5026g;
                final FlowRowOverflow flowRowOverflow11 = flowRowOverflow3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5209b(Composer composer2, int i21116) {
                        FlowLayoutKt.m5189b(modifier11, horizontal9, vertical3, i21, i22, flowRowOverflow11, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5209b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 48;
        horizontalM5026g = horizontal;
        i8 = i6 & 4;
        if (i8 != 0) {
            if ((i5 & 384) == 0) {
                vertical2 = vertical;
                if (composerMo14944y.mo14935p(vertical2)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i7 |= i9;
            }
            i10 = i6 & 8;
            if (i10 != 0) {
                if ((i5 & 3072) == 0) {
                    i11 = i3;
                    if (composerMo14944y.mo14940u(i11)) {
                        i12 = C13781a.f101803n;
                    } else {
                        i12 = 1024;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 16;
                if (i13 != 0) {
                    if ((i5 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 32;
                    if (i16 != 0) {
                        i7 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(flowRowOverflow)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i7 |= i17;
                    }
                    if ((i6 & 64) != 0) {
                        i7 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i18 = 524288;
                        }
                        i7 |= i18;
                    }
                    if ((i7 & 599187) == 599186) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i8 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                        } else {
                            flowRowOverflowM5282a = flowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Vertical vertical19 = verticalM5027h;
                        int i21116 = i25;
                        int i21117 = i25;
                        flowRowOverflow2 = flowRowOverflowM5282a;
                        multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i21116, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList1111 = new ArrayList();
                                arrayList1111.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5210b(Composer composer2, int i21118) {
                                        if ((i21118 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-139531073, i21118, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                        }
                                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1111);
                                composerMo14944y.mo14902E(arrayList1111);
                                obj = arrayList1111;
                            }
                        } else {
                            ArrayList arrayList1112 = new ArrayList();
                            arrayList1112.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i21118) {
                                    if ((i21118 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i21118, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1112);
                            composerMo14944y.mo14902E(arrayList1112);
                            obj = arrayList1112;
                        }
                        Function2 function2M19673b16 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy16 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d16 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion16 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion16.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy16, companion16.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d16, companion16.m19973e());
                        function2M19970b = companion16.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e16, companion16.m19972d());
                        function2M19673b16.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowRowOverflow3 = flowRowOverflow2;
                        i21 = i19;
                        vertical3 = vertical19;
                        i22 = i21117;
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i24 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i8 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i10 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i11;
                        }
                        if (i13 == 0) {
                        }
                        if (i16 != 0) {
                            flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                        } else {
                            flowRowOverflowM5282a = flowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i20 = i7 & 458752;
                        if (i20 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = flowRowOverflowM5282a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        Arrangement.Vertical vertical110 = verticalM5027h;
                        int i21118 = i25;
                        int i21119 = i25;
                        flowRowOverflow2 = flowRowOverflowM5282a;
                        multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i21118, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                        if (i20 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((3670016 & i7) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z5) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList1113 = new ArrayList();
                                arrayList1113.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5210b(Composer composer2, int i211110) {
                                        if ((i211110 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-139531073, i211110, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                        }
                                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }));
                                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1113);
                                composerMo14944y.mo14902E(arrayList1113);
                                obj = arrayList1113;
                            }
                        } else {
                            ArrayList arrayList1114 = new ArrayList();
                            arrayList1114.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i211110) {
                                    if ((i211110 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i211110, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1114);
                            composerMo14944y.mo14902E(arrayList1114);
                            obj = arrayList1114;
                        }
                        Function2 function2M19673b17 = LayoutKt.m19673b((List) obj);
                        zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        MeasurePolicy measurePolicy17 = (MeasurePolicy) objMo14909L3;
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d17 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e17 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                        ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion17.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicy17, companion17.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d17, companion17.m19973e());
                        function2M19970b = companion17.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e17, companion17.m19972d());
                        function2M19673b17.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        flowRowOverflow3 = flowRowOverflow2;
                        i21 = i19;
                        vertical3 = vertical110;
                        i22 = i21119;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier3;
                        final Arrangement.Horizontal horizontal10 = horizontalM5026g;
                        final FlowRowOverflow flowRowOverflow12 = flowRowOverflow3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5209b(Composer composer2, int i211110) {
                                FlowLayoutKt.m5189b(modifier12, horizontal10, vertical3, i21, i22, flowRowOverflow12, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5209b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                i14 = i4;
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowRowOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical111 = verticalM5027h;
                    int i211110 = i25;
                    int i211111 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i211110, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1115 = new ArrayList();
                            arrayList1115.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i211112) {
                                    if ((i211112 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i211112, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1115);
                            composerMo14944y.mo14902E(arrayList1115);
                            obj = arrayList1115;
                        }
                    } else {
                        ArrayList arrayList1116 = new ArrayList();
                        arrayList1116.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i211112) {
                                if ((i211112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i211112, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1116);
                        composerMo14944y.mo14902E(arrayList1116);
                        obj = arrayList1116;
                    }
                    Function2 function2M19673b18 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy18 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d18 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e18 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion18 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion18.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy18, companion18.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d18, companion18.m19973e());
                    function2M19970b = companion18.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e18, companion18.m19972d());
                    function2M19673b18.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical111;
                    i22 = i211111;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical112 = verticalM5027h;
                    int i211112 = i25;
                    int i211113 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i211112, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1117 = new ArrayList();
                            arrayList1117.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i211114) {
                                    if ((i211114 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i211114, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1117);
                            composerMo14944y.mo14902E(arrayList1117);
                            obj = arrayList1117;
                        }
                    } else {
                        ArrayList arrayList1118 = new ArrayList();
                        arrayList1118.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i211114) {
                                if ((i211114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i211114, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1118);
                        composerMo14944y.mo14902E(arrayList1118);
                        obj = arrayList1118;
                    }
                    Function2 function2M19673b19 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy19 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d19 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e19 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion19 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion19.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy19, companion19.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d19, companion19.m19973e());
                    function2M19970b = companion19.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e19, companion19.m19972d());
                    function2M19673b19.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical112;
                    i22 = i211113;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier3;
                    final Arrangement.Horizontal horizontal11 = horizontalM5026g;
                    final FlowRowOverflow flowRowOverflow13 = flowRowOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5209b(Composer composer2, int i211114) {
                            FlowLayoutKt.m5189b(modifier13, horizontal11, vertical3, i21, i22, flowRowOverflow13, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5209b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            i11 = i3;
            i13 = i6 & 16;
            if (i13 != 0) {
                if ((i5 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowRowOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical113 = verticalM5027h;
                    int i211114 = i25;
                    int i211115 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i211114, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1119 = new ArrayList();
                            arrayList1119.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i211116) {
                                    if ((i211116 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i211116, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1119);
                            composerMo14944y.mo14902E(arrayList1119);
                            obj = arrayList1119;
                        }
                    } else {
                        ArrayList arrayList11110 = new ArrayList();
                        arrayList11110.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i211116) {
                                if ((i211116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i211116, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11110);
                        composerMo14944y.mo14902E(arrayList11110);
                        obj = arrayList11110;
                    }
                    Function2 function2M19673b110 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy110 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d110 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e110 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion110 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion110.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy110, companion110.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d110, companion110.m19973e());
                    function2M19970b = companion110.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e110, companion110.m19972d());
                    function2M19673b110.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical113;
                    i22 = i211115;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical114 = verticalM5027h;
                    int i211116 = i25;
                    int i211117 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i211116, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11111 = new ArrayList();
                            arrayList11111.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i211118) {
                                    if ((i211118 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i211118, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11111);
                            composerMo14944y.mo14902E(arrayList11111);
                            obj = arrayList11111;
                        }
                    } else {
                        ArrayList arrayList11112 = new ArrayList();
                        arrayList11112.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i211118) {
                                if ((i211118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i211118, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11112);
                        composerMo14944y.mo14902E(arrayList11112);
                        obj = arrayList11112;
                    }
                    Function2 function2M19673b111 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy111 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d111 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e111 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion111 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion111.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy111, companion111.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d111, companion111.m19973e());
                    function2M19970b = companion111.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e111, companion111.m19972d());
                    function2M19673b111.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical114;
                    i22 = i211117;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier3;
                    final Arrangement.Horizontal horizontal12 = horizontalM5026g;
                    final FlowRowOverflow flowRowOverflow14 = flowRowOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5209b(Composer composer2, int i211118) {
                            FlowLayoutKt.m5189b(modifier14, horizontal12, vertical3, i21, i22, flowRowOverflow14, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5209b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i14 = i4;
            i16 = i6 & 32;
            if (i16 != 0) {
                i7 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14935p(flowRowOverflow)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i7 |= i17;
            }
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            if ((i7 & 599187) == 599186) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i8 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                } else {
                    flowRowOverflowM5282a = flowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Vertical vertical115 = verticalM5027h;
                int i211118 = i25;
                int i211119 = i25;
                flowRowOverflow2 = flowRowOverflowM5282a;
                multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i211118, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList11113 = new ArrayList();
                        arrayList11113.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i2111110) {
                                if ((i2111110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i2111110, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11113);
                        composerMo14944y.mo14902E(arrayList11113);
                        obj = arrayList11113;
                    }
                } else {
                    ArrayList arrayList11114 = new ArrayList();
                    arrayList11114.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5210b(Composer composer2, int i2111110) {
                            if ((i2111110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-139531073, i2111110, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                            }
                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11114);
                    composerMo14944y.mo14902E(arrayList11114);
                    obj = arrayList11114;
                }
                Function2 function2M19673b112 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy112 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d112 = composerMo14944y.mo14923d();
                Modifier modifierM16934e112 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion112 = ComposeUiNode.INSTANCE;
                function0M19969a = companion112.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy112, companion112.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d112, companion112.m19973e());
                function2M19970b = companion112.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e112, companion112.m19972d());
                function2M19673b112.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowRowOverflow3 = flowRowOverflow2;
                i21 = i19;
                vertical3 = vertical115;
                i22 = i211119;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i8 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                } else {
                    flowRowOverflowM5282a = flowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Vertical vertical116 = verticalM5027h;
                int i2111110 = i25;
                int i2111111 = i25;
                flowRowOverflow2 = flowRowOverflowM5282a;
                multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i2111110, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList11115 = new ArrayList();
                        arrayList11115.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i2111112) {
                                if ((i2111112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i2111112, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11115);
                        composerMo14944y.mo14902E(arrayList11115);
                        obj = arrayList11115;
                    }
                } else {
                    ArrayList arrayList11116 = new ArrayList();
                    arrayList11116.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5210b(Composer composer2, int i2111112) {
                            if ((i2111112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-139531073, i2111112, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                            }
                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11116);
                    composerMo14944y.mo14902E(arrayList11116);
                    obj = arrayList11116;
                }
                Function2 function2M19673b113 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy113 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d113 = composerMo14944y.mo14923d();
                Modifier modifierM16934e113 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion113 = ComposeUiNode.INSTANCE;
                function0M19969a = companion113.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy113, companion113.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d113, companion113.m19973e());
                function2M19970b = companion113.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e113, companion113.m19972d());
                function2M19673b113.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowRowOverflow3 = flowRowOverflow2;
                i21 = i19;
                vertical3 = vertical116;
                i22 = i2111111;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier15 = modifier3;
                final Arrangement.Horizontal horizontal13 = horizontalM5026g;
                final FlowRowOverflow flowRowOverflow15 = flowRowOverflow3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5209b(Composer composer2, int i2111112) {
                        FlowLayoutKt.m5189b(modifier15, horizontal13, vertical3, i21, i22, flowRowOverflow15, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5209b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 384;
        vertical2 = vertical;
        i10 = i6 & 8;
        if (i10 != 0) {
            if ((i5 & 3072) == 0) {
                i11 = i3;
                if (composerMo14944y.mo14940u(i11)) {
                    i12 = C13781a.f101803n;
                } else {
                    i12 = 1024;
                }
                i7 |= i12;
            }
            i13 = i6 & 16;
            if (i13 != 0) {
                if ((i5 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 32;
                if (i16 != 0) {
                    i7 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flowRowOverflow)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i7 |= i17;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i7 & 599187) == 599186) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical117 = verticalM5027h;
                    int i2111112 = i25;
                    int i2111113 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i2111112, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11117 = new ArrayList();
                            arrayList11117.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i2111114) {
                                    if ((i2111114 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i2111114, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11117);
                            composerMo14944y.mo14902E(arrayList11117);
                            obj = arrayList11117;
                        }
                    } else {
                        ArrayList arrayList11118 = new ArrayList();
                        arrayList11118.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i2111114) {
                                if ((i2111114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i2111114, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11118);
                        composerMo14944y.mo14902E(arrayList11118);
                        obj = arrayList11118;
                    }
                    Function2 function2M19673b114 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy114 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d114 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e114 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion114 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion114.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy114, companion114.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d114, companion114.m19973e());
                    function2M19970b = companion114.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e114, companion114.m19972d());
                    function2M19673b114.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical117;
                    i22 = i2111113;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i24 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i8 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i10 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i11;
                    }
                    if (i13 == 0) {
                    }
                    if (i16 != 0) {
                        flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                    } else {
                        flowRowOverflowM5282a = flowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i20 = i7 & 458752;
                    if (i20 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = flowRowOverflowM5282a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    Arrangement.Vertical vertical118 = verticalM5027h;
                    int i2111114 = i25;
                    int i2111115 = i25;
                    flowRowOverflow2 = flowRowOverflowM5282a;
                    multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i2111114, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                    if (i20 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((3670016 & i7) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z5) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11119 = new ArrayList();
                            arrayList11119.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5210b(Composer composer2, int i2111116) {
                                    if ((i2111116 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-139531073, i2111116, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                    }
                                    function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5210b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }));
                            flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList11119);
                            composerMo14944y.mo14902E(arrayList11119);
                            obj = arrayList11119;
                        }
                    } else {
                        ArrayList arrayList111110 = new ArrayList();
                        arrayList111110.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i2111116) {
                                if ((i2111116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i2111116, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111110);
                        composerMo14944y.mo14902E(arrayList111110);
                        obj = arrayList111110;
                    }
                    Function2 function2M19673b115 = LayoutKt.m19673b((List) obj);
                    zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy115 = (MeasurePolicy) objMo14909L3;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d115 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e115 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                    ComposeUiNode.Companion companion115 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion115.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy115, companion115.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d115, companion115.m19973e());
                    function2M19970b = companion115.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e115, companion115.m19972d());
                    function2M19673b115.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    flowRowOverflow3 = flowRowOverflow2;
                    i21 = i19;
                    vertical3 = vertical118;
                    i22 = i2111115;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier3;
                    final Arrangement.Horizontal horizontal14 = horizontalM5026g;
                    final FlowRowOverflow flowRowOverflow16 = flowRowOverflow3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5209b(Composer composer2, int i2111116) {
                            FlowLayoutKt.m5189b(modifier16, horizontal14, vertical3, i21, i22, flowRowOverflow16, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5209b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            i14 = i4;
            i16 = i6 & 32;
            if (i16 != 0) {
                i7 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14935p(flowRowOverflow)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i7 |= i17;
            }
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            if ((i7 & 599187) == 599186) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i8 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                } else {
                    flowRowOverflowM5282a = flowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Vertical vertical119 = verticalM5027h;
                int i2111116 = i25;
                int i2111117 = i25;
                flowRowOverflow2 = flowRowOverflowM5282a;
                multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i2111116, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111111 = new ArrayList();
                        arrayList111111.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i2111118) {
                                if ((i2111118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i2111118, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111111);
                        composerMo14944y.mo14902E(arrayList111111);
                        obj = arrayList111111;
                    }
                } else {
                    ArrayList arrayList111112 = new ArrayList();
                    arrayList111112.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5210b(Composer composer2, int i2111118) {
                            if ((i2111118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-139531073, i2111118, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                            }
                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111112);
                    composerMo14944y.mo14902E(arrayList111112);
                    obj = arrayList111112;
                }
                Function2 function2M19673b116 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy116 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d116 = composerMo14944y.mo14923d();
                Modifier modifierM16934e116 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion116 = ComposeUiNode.INSTANCE;
                function0M19969a = companion116.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy116, companion116.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d116, companion116.m19973e());
                function2M19970b = companion116.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e116, companion116.m19972d());
                function2M19673b116.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowRowOverflow3 = flowRowOverflow2;
                i21 = i19;
                vertical3 = vertical119;
                i22 = i2111117;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i8 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                } else {
                    flowRowOverflowM5282a = flowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Vertical vertical1110 = verticalM5027h;
                int i2111118 = i25;
                int i2111119 = i25;
                flowRowOverflow2 = flowRowOverflowM5282a;
                multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i2111118, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111113 = new ArrayList();
                        arrayList111113.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i21111110) {
                                if ((i21111110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i21111110, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111113);
                        composerMo14944y.mo14902E(arrayList111113);
                        obj = arrayList111113;
                    }
                } else {
                    ArrayList arrayList111114 = new ArrayList();
                    arrayList111114.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5210b(Composer composer2, int i21111110) {
                            if ((i21111110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-139531073, i21111110, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                            }
                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111114);
                    composerMo14944y.mo14902E(arrayList111114);
                    obj = arrayList111114;
                }
                Function2 function2M19673b117 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy117 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d117 = composerMo14944y.mo14923d();
                Modifier modifierM16934e117 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion117 = ComposeUiNode.INSTANCE;
                function0M19969a = companion117.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy117, companion117.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d117, companion117.m19973e());
                function2M19970b = companion117.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e117, companion117.m19972d());
                function2M19673b117.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowRowOverflow3 = flowRowOverflow2;
                i21 = i19;
                vertical3 = vertical1110;
                i22 = i2111119;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier3;
                final Arrangement.Horizontal horizontal15 = horizontalM5026g;
                final FlowRowOverflow flowRowOverflow17 = flowRowOverflow3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5209b(Composer composer2, int i21111110) {
                        FlowLayoutKt.m5189b(modifier17, horizontal15, vertical3, i21, i22, flowRowOverflow17, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5209b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 3072;
        i11 = i3;
        i13 = i6 & 16;
        if (i13 != 0) {
            if ((i5 & 24576) == 0) {
                i14 = i4;
                if (composerMo14944y.mo14940u(i14)) {
                    i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i15 = Segment.SIZE;
                }
                i7 |= i15;
            }
            i16 = i6 & 32;
            if (i16 != 0) {
                i7 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14935p(flowRowOverflow)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i7 |= i17;
            }
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            if ((i7 & 599187) == 599186) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i8 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                } else {
                    flowRowOverflowM5282a = flowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Vertical vertical1111 = verticalM5027h;
                int i21111110 = i25;
                int i21111111 = i25;
                flowRowOverflow2 = flowRowOverflowM5282a;
                multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i21111110, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111115 = new ArrayList();
                        arrayList111115.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i21111112) {
                                if ((i21111112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i21111112, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111115);
                        composerMo14944y.mo14902E(arrayList111115);
                        obj = arrayList111115;
                    }
                } else {
                    ArrayList arrayList111116 = new ArrayList();
                    arrayList111116.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5210b(Composer composer2, int i21111112) {
                            if ((i21111112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-139531073, i21111112, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                            }
                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111116);
                    composerMo14944y.mo14902E(arrayList111116);
                    obj = arrayList111116;
                }
                Function2 function2M19673b118 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy118 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d118 = composerMo14944y.mo14923d();
                Modifier modifierM16934e118 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion118 = ComposeUiNode.INSTANCE;
                function0M19969a = companion118.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy118, companion118.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d118, companion118.m19973e());
                function2M19970b = companion118.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e118, companion118.m19972d());
                function2M19673b118.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowRowOverflow3 = flowRowOverflow2;
                i21 = i19;
                vertical3 = vertical1111;
                i22 = i21111111;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i24 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i8 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i10 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i11;
                }
                if (i13 == 0) {
                }
                if (i16 != 0) {
                    flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
                } else {
                    flowRowOverflowM5282a = flowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i20 = i7 & 458752;
                if (i20 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = flowRowOverflowM5282a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                Arrangement.Vertical vertical1112 = verticalM5027h;
                int i21111112 = i25;
                int i21111113 = i25;
                flowRowOverflow2 = flowRowOverflowM5282a;
                multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i21111112, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
                if (i20 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((3670016 & i7) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z5) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111117 = new ArrayList();
                        arrayList111117.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5210b(Composer composer2, int i21111114) {
                                if ((i21111114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-139531073, i21111114, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                                }
                                function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5210b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111117);
                        composerMo14944y.mo14902E(arrayList111117);
                        obj = arrayList111117;
                    }
                } else {
                    ArrayList arrayList111118 = new ArrayList();
                    arrayList111118.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5210b(Composer composer2, int i21111114) {
                            if ((i21111114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-139531073, i21111114, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                            }
                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111118);
                    composerMo14944y.mo14902E(arrayList111118);
                    obj = arrayList111118;
                }
                Function2 function2M19673b119 = LayoutKt.m19673b((List) obj);
                zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                MeasurePolicy measurePolicy119 = (MeasurePolicy) objMo14909L3;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d119 = composerMo14944y.mo14923d();
                Modifier modifierM16934e119 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion119 = ComposeUiNode.INSTANCE;
                function0M19969a = companion119.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy119, companion119.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d119, companion119.m19973e());
                function2M19970b = companion119.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e119, companion119.m19972d());
                function2M19673b119.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                flowRowOverflow3 = flowRowOverflow2;
                i21 = i19;
                vertical3 = vertical1112;
                i22 = i21111113;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier3;
                final Arrangement.Horizontal horizontal16 = horizontalM5026g;
                final FlowRowOverflow flowRowOverflow18 = flowRowOverflow3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5209b(Composer composer2, int i21111114) {
                        FlowLayoutKt.m5189b(modifier18, horizontal16, vertical3, i21, i22, flowRowOverflow18, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5209b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 24576;
        i14 = i4;
        i16 = i6 & 32;
        if (i16 != 0) {
            i7 |= 196608;
        } else if ((i5 & 196608) == 0) {
            if (composerMo14944y.mo14935p(flowRowOverflow)) {
                i17 = 131072;
            } else {
                i17 = 65536;
            }
            i7 |= i17;
        }
        if ((i6 & 64) != 0) {
            i7 |= 1572864;
        } else if ((i5 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i18 = 524288;
            }
            i7 |= i18;
        }
        if ((i7 & 599187) == 599186) {
            if (i23 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i24 != 0) {
                horizontalM5026g = Arrangement.f7231a.m5026g();
            }
            if (i8 != 0) {
                verticalM5027h = Arrangement.f7231a.m5027h();
            } else {
                verticalM5027h = vertical2;
            }
            if (i10 != 0) {
                i19 = Integer.MAX_VALUE;
            } else {
                i19 = i11;
            }
            if (i13 == 0) {
            }
            if (i16 != 0) {
                flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
            } else {
                flowRowOverflowM5282a = flowRowOverflow;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
            }
            i20 = i7 & 458752;
            if (i20 == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = flowRowOverflowM5282a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = flowRowOverflowM5282a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            }
            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
            Arrangement.Vertical vertical1113 = verticalM5027h;
            int i21111114 = i25;
            int i21111115 = i25;
            flowRowOverflow2 = flowRowOverflowM5282a;
            multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i21111114, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
            if (i20 == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((3670016 & i7) == 1048576) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | z3;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z5) {
                obj = objMo14909L2;
                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    ArrayList arrayList111119 = new ArrayList();
                    arrayList111119.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5210b(Composer composer2, int i21111116) {
                            if ((i21111116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-139531073, i21111116, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                            }
                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList111119);
                    composerMo14944y.mo14902E(arrayList111119);
                    obj = arrayList111119;
                }
            } else {
                ArrayList arrayList1111110 = new ArrayList();
                arrayList1111110.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5210b(Composer composer2, int i21111116) {
                        if ((i21111116 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-139531073, i21111116, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                        }
                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1111110);
                composerMo14944y.mo14902E(arrayList1111110);
                obj = arrayList1111110;
            }
            Function2 function2M19673b1110 = LayoutKt.m19673b((List) obj);
            zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            MeasurePolicy measurePolicy1110 = (MeasurePolicy) objMo14909L3;
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1110 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1110 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
            ComposeUiNode.Companion companion1110 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1110.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy1110, companion1110.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1110, companion1110.m19973e());
            function2M19970b = companion1110.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1110, companion1110.m19972d());
            function2M19673b1110.invoke(composerMo14944y, 0);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            flowRowOverflow3 = flowRowOverflow2;
            i21 = i19;
            vertical3 = vertical1113;
            i22 = i21111115;
        } else {
            if (i23 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i24 != 0) {
                horizontalM5026g = Arrangement.f7231a.m5026g();
            }
            if (i8 != 0) {
                verticalM5027h = Arrangement.f7231a.m5027h();
            } else {
                verticalM5027h = vertical2;
            }
            if (i10 != 0) {
                i19 = Integer.MAX_VALUE;
            } else {
                i19 = i11;
            }
            if (i13 == 0) {
            }
            if (i16 != 0) {
                flowRowOverflowM5282a = FlowRowOverflow.INSTANCE.m5282a();
            } else {
                flowRowOverflowM5282a = flowRowOverflow;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(437853230, i7, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
            }
            i20 = i7 & 458752;
            if (i20 == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = flowRowOverflowM5282a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = flowRowOverflowM5282a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            }
            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
            Arrangement.Vertical vertical1114 = verticalM5027h;
            int i21111116 = i25;
            int i21111117 = i25;
            flowRowOverflow2 = flowRowOverflowM5282a;
            multiContentMeasurePolicyM5205r = m5205r(horizontalM5026g, verticalM5027h, i19, i21111116, flowLayoutOverflowState, composerMo14944y, (i7 >> 3) & 8190);
            if (i20 == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((3670016 & i7) == 1048576) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | z3;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z5) {
                obj = objMo14909L2;
                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    ArrayList arrayList1111111 = new ArrayList();
                    arrayList1111111.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5210b(Composer composer2, int i21111118) {
                            if ((i21111118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-139531073, i21111118, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                            }
                            function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5210b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1111111);
                    composerMo14944y.mo14902E(arrayList1111111);
                    obj = arrayList1111111;
                }
            } else {
                ArrayList arrayList1111112 = new ArrayList();
                arrayList1111112.add(ComposableLambdaKt.m16514c(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5210b(Composer composer2, int i21111118) {
                        if ((i21111118 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-139531073, i21111118, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                        }
                        function3.invoke(FlowRowScopeInstance.f7592b, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5210b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                flowRowOverflow2.m5216a(flowLayoutOverflowState, arrayList1111112);
                composerMo14944y.mo14902E(arrayList1111112);
                obj = arrayList1111112;
            }
            Function2 function2M19673b1111 = LayoutKt.m19673b((List) obj);
            zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicyM5205r);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicyM5205r);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            MeasurePolicy measurePolicy1111 = (MeasurePolicy) objMo14909L3;
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1111 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1111 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
            ComposeUiNode.Companion companion1111 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1111.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy1111, companion1111.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1111, companion1111.m19973e());
            function2M19970b = companion1111.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1111, companion1111.m19972d());
            function2M19673b1111.invoke(composerMo14944y, 0);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            flowRowOverflow3 = flowRowOverflow2;
            i21 = i19;
            vertical3 = vertical1114;
            i22 = i21111117;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier19 = modifier3;
            final Arrangement.Horizontal horizontal17 = horizontalM5026g;
            final FlowRowOverflow flowRowOverflow19 = flowRowOverflow3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5209b(Composer composer2, int i21111118) {
                    FlowLayoutKt.m5189b(modifier19, horizontal17, vertical3, i21, i22, flowRowOverflow19, function3, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m5209b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final MeasureResult m5193f(MeasureScope measureScope, FlowLineMeasurePolicy flowLineMeasurePolicy, Iterator it, float f3, float f4, long j3, int i3, int i4, FlowLayoutOverflowState flowLayoutOverflowState) {
        MutableIntObjectMap mutableIntObjectMap;
        ArrayList arrayList;
        int i5;
        int i6;
        int f27993b;
        int f27992a;
        long j4;
        IntIntPair intIntPairM2253a;
        IntIntPair intIntPairM2253a2;
        MutableIntList mutableIntList;
        int i7;
        int i8;
        MutableIntList mutableIntList2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo;
        int i16;
        int iD;
        Iterator it2 = it;
        MutableVector mutableVector = new MutableVector(new MeasureResult[16], 0);
        int iM23518l = Constraints.m23518l(j3);
        int iM23520n = Constraints.m23520n(j3);
        int iM23517k = Constraints.m23517k(j3);
        MutableIntObjectMap mutableIntObjectMapM2286c = IntObjectMapKt.m2286c();
        ArrayList arrayList2 = new ArrayList();
        int iCeil = (int) Math.ceil(measureScope.mo4383D1(f3));
        int iCeil2 = (int) Math.ceil(measureScope.mo4383D1(f4));
        long jM5371a = OrientationIndependentConstraints.m5371a(0, iM23518l, 0, iM23517k);
        long jM5378h = OrientationIndependentConstraints.m5378h(OrientationIndependentConstraints.m5375e(jM5371a, 0, 0, 0, 0, 14, null), flowLineMeasurePolicy.getIsHorizontal() ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList arrayList3 = arrayList2;
        int i17 = 0;
        FlowLineInfo flowLineInfo = it2 instanceof ContextualFlowItemIterator ? new FlowLineInfo(0, 0, measureScope.mo4394w(iM23518l), measureScope.mo4394w(iM23517k), null) : null;
        Measurable measurableM5206s = !it.hasNext() ? null : m5206s(it2, flowLineInfo);
        IntIntPair intIntPairM2253a3 = measurableM5206s != null ? IntIntPair.m2253a(m5202o(measurableM5206s, flowLineMeasurePolicy, jM5378h, new Function1<Placeable, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$nextSize$1$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5212b(Placeable placeable) {
                objectRef.f175969b = placeable;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5212b((Placeable) obj);
                return Unit.f175455a;
            }
        })) : null;
        Integer numValueOf = intIntPairM2253a3 != null ? Integer.valueOf(IntIntPair.m2257e(intIntPairM2253a3.getPackedValue())) : null;
        Integer numValueOf2 = intIntPairM2253a3 != null ? Integer.valueOf(IntIntPair.m2258f(intIntPairM2253a3.getPackedValue())) : null;
        long j5 = jM5378h;
        MutableIntList mutableIntList3 = new MutableIntList(0, 1, null);
        MutableIntList mutableIntList4 = new MutableIntList(0, 1, null);
        FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = new FlowLayoutBuildingBlocks(i3, flowLayoutOverflowState, j3, i4, iCeil, iCeil2, null);
        FlowLayoutBuildingBlocks.WrapInfo wrapInfoM5178b = flowLayoutBuildingBlocks.m5178b(it.hasNext(), 0, IntIntPair.m2254b(iM23518l, iM23517k), intIntPairM2253a3, 0, 0, 0, false, false);
        int i18 = iM23518l;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfoM5177a = wrapInfoM5178b.getIsLastItemInContainer() ? flowLayoutBuildingBlocks.m5177a(wrapInfoM5178b, intIntPairM2253a3 != null, -1, 0, iM23518l, 0) : null;
        Measurable measurable = measurableM5206s;
        int i19 = iM23520n;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (!wrapInfoM5178b.getIsLastItemInContainer() && measurable != null) {
            Intrinsics.m151741g(numValueOf);
            int iIntValue = numValueOf.intValue();
            Intrinsics.m151741g(numValueOf2);
            MutableIntList mutableIntList5 = mutableIntList4;
            int i25 = i23 + iIntValue;
            int iMax = Math.max(i24, numValueOf2.intValue());
            int i26 = i18 - iIntValue;
            int i27 = iM23518l;
            int i28 = i21 + 1;
            int i29 = i19;
            flowLayoutOverflowState.m5229k(i28);
            arrayList3.add(measurable);
            final Ref.ObjectRef objectRef2 = objectRef;
            mutableIntObjectMapM2286c.m2401t(i21, objectRef2.f175969b);
            int i30 = i28 - i22;
            boolean z2 = i30 < i3;
            if (flowLineInfo != 0) {
                int i31 = z2 ? i17 : i17 + 1;
                int i32 = z2 ? i30 : 0;
                if (z2) {
                    i16 = 0;
                    iD = RangesKt.m151903d(i26 - iCeil, 0);
                } else {
                    i16 = 0;
                    iD = i27;
                }
                flowLineInfo.m5239e(i31, i32, measureScope.mo4394w(iD), measureScope.mo4394w(z2 ? iM23517k : RangesKt.m151903d((iM23517k - iMax) - iCeil2, i16)));
            } else {
                i28 = i28;
                i22 = i22;
                mutableIntObjectMapM2286c = mutableIntObjectMapM2286c;
                arrayList3 = arrayList3;
            }
            Measurable measurableM5206s2 = !it.hasNext() ? null : m5206s(it2, flowLineInfo);
            objectRef2.f175969b = null;
            if (measurableM5206s2 != null) {
                j4 = j5;
                intIntPairM2253a = IntIntPair.m2253a(m5202o(measurableM5206s2, flowLineMeasurePolicy, j4, new Function1<Placeable, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5211b(Placeable placeable) {
                        objectRef2.f175969b = placeable;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m5211b((Placeable) obj);
                        return Unit.f175455a;
                    }
                }));
            } else {
                j4 = j5;
                intIntPairM2253a = null;
            }
            Integer numValueOf3 = intIntPairM2253a != null ? Integer.valueOf(IntIntPair.m2257e(intIntPairM2253a.getPackedValue()) + iCeil) : null;
            Integer numValueOf4 = intIntPairM2253a != null ? Integer.valueOf(IntIntPair.m2258f(intIntPairM2253a.getPackedValue())) : null;
            boolean zHasNext = it.hasNext();
            long jM2254b = IntIntPair.m2254b(i26, iM23517k);
            if (intIntPairM2253a == null) {
                intIntPairM2253a2 = null;
            } else {
                Intrinsics.m151741g(numValueOf3);
                int iIntValue2 = numValueOf3.intValue();
                Intrinsics.m151741g(numValueOf4);
                intIntPairM2253a2 = IntIntPair.m2253a(IntIntPair.m2254b(iIntValue2, numValueOf4.intValue()));
            }
            wrapInfoM5178b = flowLayoutBuildingBlocks.m5178b(zHasNext, i30, jM2254b, intIntPairM2253a2, i17, i20, iMax, false, false);
            if (wrapInfoM5178b.getIsLastItemInLine()) {
                int iMin = Math.min(Math.max(i29, i25), i27);
                int i33 = i20 + iMax;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfoM5177a2 = flowLayoutBuildingBlocks.m5177a(wrapInfoM5178b, intIntPairM2253a != null, i17, i33, i26, i30);
                mutableIntList = mutableIntList5;
                mutableIntList.m2378i(iMax);
                int i34 = (iM23517k - i33) - iCeil2;
                MutableIntList mutableIntList6 = mutableIntList3;
                i11 = i28;
                mutableIntList6.m2378i(i11);
                i17++;
                int i35 = i33 + iCeil2;
                i10 = i27;
                i9 = i34;
                i8 = i11;
                numValueOf = numValueOf3 != null ? Integer.valueOf(numValueOf3.intValue() - iCeil) : null;
                i12 = 0;
                i14 = iMin;
                mutableIntList2 = mutableIntList6;
                i13 = 0;
                i15 = i35;
                wrapEllipsisInfo = wrapEllipsisInfoM5177a2;
                i7 = i10;
            } else {
                mutableIntList = mutableIntList5;
                i7 = i27;
                i8 = i28;
                mutableIntList2 = mutableIntList3;
                i9 = iM23517k;
                i10 = i26;
                numValueOf = numValueOf3;
                i11 = i22;
                i12 = iMax;
                i13 = i25;
                i14 = i29;
                i15 = i20;
                wrapEllipsisInfo = wrapEllipsisInfoM5177a;
            }
            mutableIntList3 = mutableIntList2;
            wrapEllipsisInfoM5177a = wrapEllipsisInfo;
            i20 = i15;
            i22 = i11;
            numValueOf2 = numValueOf4;
            it2 = it;
            mutableIntList4 = mutableIntList;
            i19 = i14;
            i23 = i13;
            i24 = i12;
            j5 = j4;
            iM23517k = i9;
            mutableIntObjectMapM2286c = mutableIntObjectMapM2286c;
            arrayList3 = arrayList3;
            objectRef = objectRef2;
            measurable = measurableM5206s2;
            iM23518l = i7;
            i21 = i8;
            i18 = i10;
        }
        int i36 = i19;
        MutableIntObjectMap mutableIntObjectMap2 = mutableIntObjectMapM2286c;
        ArrayList arrayList4 = arrayList3;
        MutableIntList mutableIntList7 = mutableIntList4;
        MutableIntList mutableIntList8 = mutableIntList3;
        if (wrapEllipsisInfoM5177a != null) {
            arrayList = arrayList4;
            arrayList.add(wrapEllipsisInfoM5177a.getEllipsis());
            mutableIntObjectMap = mutableIntObjectMap2;
            mutableIntObjectMap.m2401t(arrayList.size() - 1, wrapEllipsisInfoM5177a.getPlaceable());
            int i37 = mutableIntList8._size - 1;
            if (wrapEllipsisInfoM5177a.getPlaceEllipsisOnLastContentLine()) {
                int i38 = mutableIntList8.get_size() - 1;
                mutableIntList7.m2384o(i37, Math.max(mutableIntList7.m2263a(i37), IntIntPair.m2258f(wrapEllipsisInfoM5177a.getEllipsisSize())));
                mutableIntList8.m2384o(i38, mutableIntList8.m2268g() + 1);
            } else {
                mutableIntList7.m2378i(IntIntPair.m2258f(wrapEllipsisInfoM5177a.getEllipsisSize()));
                mutableIntList8.m2378i(mutableIntList8.m2268g() + 1);
            }
        } else {
            mutableIntObjectMap = mutableIntObjectMap2;
            arrayList = arrayList4;
        }
        int size = arrayList.size();
        Placeable[] placeableArr = new Placeable[size];
        for (int i39 = 0; i39 < size; i39++) {
            placeableArr[i39] = mutableIntObjectMap.m2279c(i39);
        }
        int i40 = mutableIntList8.get_size();
        int[] iArr = new int[i40];
        for (int i41 = 0; i41 < i40; i41++) {
            iArr[i41] = 0;
        }
        int i42 = mutableIntList8.get_size();
        int[] iArr2 = new int[i42];
        for (int i43 = 0; i43 < i42; i43++) {
            iArr2[i43] = 0;
        }
        int[] iArr3 = mutableIntList8.content;
        int i44 = mutableIntList8._size;
        int iMax2 = i36;
        int i45 = 0;
        int i46 = 0;
        int i47 = 0;
        while (i45 < i44) {
            int i48 = iArr3[i45];
            MutableIntList mutableIntList9 = mutableIntList7;
            int i49 = iMax2;
            int i50 = i45;
            int i51 = i44;
            int[] iArr4 = iArr3;
            int i52 = i47;
            int[] iArr5 = iArr2;
            int[] iArr6 = iArr;
            ArrayList arrayList5 = arrayList;
            MeasureResult measureResultM5421a = RowColumnMeasurePolicyKt.m5421a(flowLineMeasurePolicy, iMax2, Constraints.m23519m(jM5371a), Constraints.m23518l(jM5371a), mutableIntList7.m2263a(i45), iCeil, measureScope, arrayList, placeableArr, i52, i48, iArr, i50);
            if (flowLineMeasurePolicy.getIsHorizontal()) {
                f27993b = measureResultM5421a.getWidth();
                f27992a = measureResultM5421a.getHeight();
            } else {
                f27993b = measureResultM5421a.getHeight();
                f27992a = measureResultM5421a.getWidth();
            }
            iArr5[i50] = f27992a;
            i46 += f27992a;
            iMax2 = Math.max(i49, f27993b);
            mutableVector.m16059b(measureResultM5421a);
            iArr2 = iArr5;
            i47 = i48;
            mutableIntList7 = mutableIntList9;
            i44 = i51;
            iArr3 = iArr4;
            iArr = iArr6;
            arrayList = arrayList5;
            i45 = i50 + 1;
        }
        int i53 = iMax2;
        int[] iArr7 = iArr2;
        int[] iArr8 = iArr;
        if (mutableVector.m16073p()) {
            i5 = 0;
            i6 = 0;
        } else {
            i5 = i53;
            i6 = i46;
        }
        return m5204q(measureScope, j3, i5, i6, iArr7, mutableVector, flowLineMeasurePolicy, iArr8);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX INFO: renamed from: g */
    public static final MultiContentMeasurePolicy m5194g(Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, int i3, int i4, FlowLayoutOverflowState flowLayoutOverflowState, Composer composer, int i5) {
        boolean z2;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(748776953, i5, -1, "androidx.compose.foundation.layout.columnMeasurementMultiContentHelper (FlowLayout.kt:474)");
        }
        if (((i5 & 14) ^ 6) > 4 && composer.mo14935p(vertical)) {
            z2 = true;
        } else if ((i5 & 6) == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zMo14935p = z2 | ((((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(horizontal)) || (i5 & 48) == 32) | ((((i5 & 896) ^ 384) > 256 && composer.mo14940u(i3)) || (i5 & 384) == 256) | ((((i5 & 7168) ^ 3072) > 2048 && composer.mo14940u(i4)) || (i5 & 3072) == 2048) | composer.mo14935p(flowLayoutOverflowState);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), f7464b, horizontal.getSpacing(), i3, i4, flowLayoutOverflowState, null);
            composer.mo14902E(objMo14909L);
        }
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return flowMeasurePolicy;
    }

    /* JADX INFO: renamed from: h */
    public static final int m5195h(IntrinsicMeasurable intrinsicMeasurable, boolean z2, int i3) {
        return z2 ? intrinsicMeasurable.mo19634W(i3) : intrinsicMeasurable.mo19635a0(i3);
    }

    /* JADX INFO: renamed from: i */
    public static final CrossAxisAlignment m5196i() {
        return f7464b;
    }

    /* JADX INFO: renamed from: j */
    public static final CrossAxisAlignment m5197j() {
        return f7463a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final long m5198k(List list, Function3 function3, Function3 function4, int i3, int i4, int i5, int i6, int i7, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i8;
        int i9;
        if (list.isEmpty()) {
            return IntIntPair.m2254b(0, 0);
        }
        FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = new FlowLayoutBuildingBlocks(i6, flowLayoutOverflowState, OrientationIndependentConstraints.m5371a(0, i3, 0, Integer.MAX_VALUE), i7, i4, i5, null);
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) CollectionsKt.m151154x0(list, 0);
        int iIntValue = intrinsicMeasurable != null ? ((Number) function4.invoke(intrinsicMeasurable, 0, Integer.valueOf(i3))).intValue() : 0;
        int iIntValue2 = intrinsicMeasurable != null ? ((Number) function3.invoke(intrinsicMeasurable, 0, Integer.valueOf(iIntValue))).intValue() : 0;
        int i10 = 0;
        int iM2258f = 0;
        int i11 = 0;
        if (flowLayoutBuildingBlocks.m5178b(list.size() > 1, 0, IntIntPair.m2254b(i3, Integer.MAX_VALUE), intrinsicMeasurable == null ? null : IntIntPair.m2253a(IntIntPair.m2254b(iIntValue2, iIntValue)), 0, 0, 0, false, false).getIsLastItemInContainer()) {
            IntIntPair intIntPairM5224f = flowLayoutOverflowState.m5224f(intrinsicMeasurable != null, 0, 0);
            return IntIntPair.m2254b(intIntPairM5224f != null ? IntIntPair.m2258f(intIntPairM5224f.getPackedValue()) : 0, 0);
        }
        int size = list.size();
        int i12 = i3;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < size) {
            int i16 = i12 - iIntValue2;
            i8 = i13 + 1;
            int iMax = Math.max(i11, iIntValue);
            IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) CollectionsKt.m151154x0(list, i8);
            int iIntValue3 = intrinsicMeasurable2 != null ? ((Number) function4.invoke(intrinsicMeasurable2, Integer.valueOf(i8), Integer.valueOf(i3))).intValue() : 0;
            int iIntValue4 = intrinsicMeasurable2 != null ? ((Number) function3.invoke(intrinsicMeasurable2, Integer.valueOf(i8), Integer.valueOf(iIntValue3))).intValue() + i4 : 0;
            boolean z2 = i13 + 2 < list.size();
            int i17 = i8 - i15;
            FlowLayoutBuildingBlocks.WrapInfo wrapInfoM5178b = flowLayoutBuildingBlocks.m5178b(z2, i17, IntIntPair.m2254b(i16, Integer.MAX_VALUE), intrinsicMeasurable2 == null ? null : IntIntPair.m2253a(IntIntPair.m2254b(iIntValue4, iIntValue3)), i10, iM2258f, iMax, false, false);
            if (wrapInfoM5178b.getIsLastItemInLine()) {
                iM2258f += iMax + i5;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfoM5177a = flowLayoutBuildingBlocks.m5177a(wrapInfoM5178b, intrinsicMeasurable2 != null, i10, iM2258f, i16, i17);
                int i18 = iIntValue4 - i4;
                i10++;
                if (wrapInfoM5178b.getIsLastItemInContainer()) {
                    if (wrapEllipsisInfoM5177a != null) {
                        long ellipsisSize = wrapEllipsisInfoM5177a.getEllipsisSize();
                        if (!wrapEllipsisInfoM5177a.getPlaceEllipsisOnLastContentLine()) {
                            iM2258f += IntIntPair.m2258f(ellipsisSize) + i5;
                        }
                    }
                    return IntIntPair.m2254b(iM2258f - i5, i8);
                }
                i9 = i3;
                iIntValue2 = i18;
                i15 = i8;
                i11 = 0;
            } else {
                i11 = iMax;
                i9 = i16;
                iIntValue2 = iIntValue4;
            }
            i13 = i8;
            i14 = i13;
            i12 = i9;
            iIntValue = iIntValue3;
        }
        i8 = i14;
        return IntIntPair.m2254b(iM2258f - i5, i8);
    }

    /* JADX INFO: renamed from: l */
    private static final long m5199l(List list, final int[] iArr, final int[] iArr2, int i3, int i4, int i5, int i6, int i7, FlowLayoutOverflowState flowLayoutOverflowState) {
        return m5198k(list, new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Integer m5213b(IntrinsicMeasurable intrinsicMeasurable, int i8, int i9) {
                return Integer.valueOf(iArr[i8]);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m5213b((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        }, new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Integer m5214b(IntrinsicMeasurable intrinsicMeasurable, int i8, int i9) {
                return Integer.valueOf(iArr2[i8]);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m5214b((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        }, i3, i4, i5, i6, i7, flowLayoutOverflowState);
    }

    /* JADX INFO: renamed from: m */
    public static final int m5200m(IntrinsicMeasurable intrinsicMeasurable, boolean z2, int i3) {
        return z2 ? intrinsicMeasurable.mo19635a0(i3) : intrinsicMeasurable.mo19634W(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final int m5201n(List list, Function3 function3, int i3, int i4, int i5) {
        int size = list.size();
        int i6 = 0;
        int iMax = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < size) {
            int iIntValue = ((Number) function3.invoke((IntrinsicMeasurable) list.get(i6), Integer.valueOf(i6), Integer.valueOf(i3))).intValue() + i4;
            int i9 = i6 + 1;
            if (i9 - i7 == i5 || i9 == list.size()) {
                iMax = Math.max(iMax, (i8 + iIntValue) - i4);
                i7 = i6;
                i8 = 0;
            } else {
                i8 += iIntValue;
            }
            i6 = i9;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: o */
    public static final long m5202o(Measurable measurable, FlowLineMeasurePolicy flowLineMeasurePolicy, long j3, Function1 function1) {
        FlowLayoutData flowLayoutData;
        if (RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(measurable)) == 0.0f) {
            RowColumnParentData rowColumnParentDataM5417c = RowColumnImplKt.m5417c(measurable);
            if (((rowColumnParentDataM5417c == null || (flowLayoutData = rowColumnParentDataM5417c.getFlowLayoutData()) == null) ? null : Float.valueOf(flowLayoutData.getFillCrossAxisFraction())) == null) {
                Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                function1.invoke(placeableMo19637f0);
                return IntIntPair.m2254b(flowLineMeasurePolicy.mo5103h(placeableMo19637f0), flowLineMeasurePolicy.mo5102e(placeableMo19637f0));
            }
        }
        int iM5200m = m5200m(measurable, flowLineMeasurePolicy.getIsHorizontal(), Integer.MAX_VALUE);
        return IntIntPair.m2254b(iM5200m, m5195h(measurable, flowLineMeasurePolicy.getIsHorizontal(), iM5200m));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final int m5203p(List list, Function3 function3, Function3 function4, int i3, int i4, int i5, int i6, int i7, FlowLayoutOverflowState flowLayoutOverflowState) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i8 = 0; i8 < size; i8++) {
            iArr[i8] = 0;
        }
        int size2 = list.size();
        int[] iArr2 = new int[size2];
        for (int i9 = 0; i9 < size2; i9++) {
            iArr2[i9] = 0;
        }
        int size3 = list.size();
        for (int i10 = 0; i10 < size3; i10++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) list.get(i10);
            int iIntValue = ((Number) function3.invoke(intrinsicMeasurable, Integer.valueOf(i10), Integer.valueOf(i3))).intValue();
            iArr[i10] = iIntValue;
            iArr2[i10] = ((Number) function4.invoke(intrinsicMeasurable, Integer.valueOf(i10), Integer.valueOf(iIntValue))).intValue();
        }
        int i11 = Integer.MAX_VALUE;
        if (i7 != Integer.MAX_VALUE && i6 != Integer.MAX_VALUE) {
            i11 = i6 * i7;
        }
        int iMin = Math.min(i11 - (((i11 >= list.size() || !(flowLayoutOverflowState.getType() == FlowLayoutOverflow.OverflowType.ExpandIndicator || flowLayoutOverflowState.getType() == FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator)) && (i11 < list.size() || i7 < flowLayoutOverflowState.getMinLinesToShowCollapse() || flowLayoutOverflowState.getType() != FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator)) ? 0 : 1), list.size());
        int iL1 = ArraysKt.m150987l1(iArr) + ((list.size() - 1) * i4);
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int iM2257e = iArr2[0];
        IntIterator it = new IntRange(1, ArraysKt.m151004u0(iArr2)).iterator();
        while (it.hasNext()) {
            int i12 = iArr2[it.mo2657a()];
            if (iM2257e < i12) {
                iM2257e = i12;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i13 = iArr[0];
        IntIterator it2 = new IntRange(1, ArraysKt.m151004u0(iArr)).iterator();
        while (it2.hasNext()) {
            int i14 = iArr[it2.mo2657a()];
            if (i13 < i14) {
                i13 = i14;
            }
        }
        int i15 = i13;
        int i16 = iL1;
        while (i15 <= i16 && iM2257e != i3) {
            iL1 = (i15 + i16) / 2;
            int i17 = i16;
            int i18 = i15;
            long jM5199l = m5199l(list, iArr, iArr2, iL1, i4, i5, i6, i7, flowLayoutOverflowState);
            iM2257e = IntIntPair.m2257e(jM5199l);
            int iM2258f = IntIntPair.m2258f(jM5199l);
            if (iM2257e > i3 || iM2258f < iMin) {
                i15 = iL1 + 1;
                if (i15 > i17) {
                    return i15;
                }
                i16 = i17;
            } else {
                if (iM2257e >= i3) {
                    return iL1;
                }
                i16 = iL1 - 1;
                i15 = i18;
            }
        }
        return iL1;
    }

    /* JADX INFO: renamed from: q */
    public static final MeasureResult m5204q(MeasureScope measureScope, long j3, int i3, int i4, int[] iArr, final MutableVector mutableVector, FlowLineMeasurePolicy flowLineMeasurePolicy, int[] iArr2) {
        int iM;
        boolean zMo5240f = flowLineMeasurePolicy.getIsHorizontal();
        Arrangement.Vertical verticalMo5242l = flowLineMeasurePolicy.getVerticalArrangement();
        Arrangement.Horizontal horizontalMo5244o = flowLineMeasurePolicy.getHorizontalArrangement();
        if (zMo5240f) {
            if (verticalMo5242l == null) {
                throw new IllegalArgumentException("null verticalArrangement");
            }
            iM = RangesKt.m151912m((measureScope.mo4391b1(verticalMo5242l.getSpacing()) * (mutableVector.getSize() - 1)) + i4, Constraints.m23519m(j3), Constraints.m23517k(j3));
            verticalMo5242l.mo5044c(measureScope, iM, iArr, iArr2);
        } else {
            if (horizontalMo5244o == null) {
                throw new IllegalArgumentException("null horizontalArrangement");
            }
            int iM2 = RangesKt.m151912m((measureScope.mo4391b1(horizontalMo5244o.getSpacing()) * (mutableVector.getSize() - 1)) + i4, Constraints.m23519m(j3), Constraints.m23517k(j3));
            horizontalMo5244o.mo5040b(measureScope, iM2, iArr, measureScope.getLayoutDirection(), iArr2);
            iM = iM2;
        }
        int iM3 = RangesKt.m151912m(i3, Constraints.m23520n(j3), Constraints.m23518l(j3));
        if (!zMo5240f) {
            int i5 = iM;
            iM = iM3;
            iM3 = i5;
        }
        return AbstractC1627e.m19872b(measureScope, iM3, iM, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$placeHelper$5
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5215b(Placeable.PlacementScope placementScope) {
                MutableVector mutableVector2 = mutableVector;
                int size = mutableVector2.getSize();
                if (size > 0) {
                    Object[] content = mutableVector2.getContent();
                    int i6 = 0;
                    do {
                        ((MeasureResult) content[i6]).mo5798p();
                        i6++;
                    } while (i6 < size);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5215b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX INFO: renamed from: r */
    public static final MultiContentMeasurePolicy m5205r(Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, int i3, int i4, FlowLayoutOverflowState flowLayoutOverflowState, Composer composer, int i5) {
        boolean z2;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-2134502475, i5, -1, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:413)");
        }
        if (((i5 & 14) ^ 6) > 4 && composer.mo14935p(horizontal)) {
            z2 = true;
        } else if ((i5 & 6) == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zMo14935p = z2 | ((((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(vertical)) || (i5 & 48) == 32) | ((((i5 & 896) ^ 384) > 256 && composer.mo14940u(i3)) || (i5 & 384) == 256) | ((((i5 & 7168) ^ 3072) > 2048 && composer.mo14940u(i4)) || (i5 & 3072) == 2048) | composer.mo14935p(flowLayoutOverflowState);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), f7463a, vertical.getSpacing(), i3, i4, flowLayoutOverflowState, null);
            composer.mo14902E(objMo14909L);
        }
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return flowMeasurePolicy;
    }

    /* JADX INFO: renamed from: s */
    private static final Measurable m5206s(Iterator it, FlowLineInfo flowLineInfo) {
        Measurable measurableM5121b;
        try {
            if (it instanceof ContextualFlowItemIterator) {
                Intrinsics.m151741g(flowLineInfo);
                measurableM5121b = ((ContextualFlowItemIterator) it).m5121b(flowLineInfo);
            } else {
                measurableM5121b = (Measurable) it.next();
            }
            return measurableM5121b;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }
}
