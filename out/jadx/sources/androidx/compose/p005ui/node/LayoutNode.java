package androidx.compose.p005ui.node;

import android.view.View;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.CacheDrawModifierNode;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutInfo;
import androidx.compose.p005ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.layout.Remeasurement;
import androidx.compose.p005ui.platform.AbstractC1738t0;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.JvmActuals_jvmKt;
import androidx.compose.p005ui.platform.ViewConfiguration;
import androidx.compose.p005ui.semantics.SemanticsConfiguration;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DpSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.viewinterop.AndroidViewHolder;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.json.C13832nb;
import com.json.C14207w8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Comparator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 ¢\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\bæ\u0002ç\u0002è\u0002é\u0002B\u001b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010\u0010J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010\u0010J\u000f\u0010$\u001a\u00020\u000eH\u0000¢\u0006\u0004\b$\u0010\u0010J\u0017\u0010'\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&H\u0017¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u0000H\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000eH\u0000¢\u0006\u0004\b-\u0010\u0010J\u001f\u0010/\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\n2\u0006\u0010.\u001a\u00020\nH\u0000¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000eH\u0000¢\u0006\u0004\b1\u0010\u0010J'\u00104\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\n2\u0006\u0010.\u001a\u00020\nH\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000eH\u0000¢\u0006\u0004\b6\u0010\u0010J\u0017\u00109\u001a\u00020\u000e2\u0006\u00108\u001a\u000207H\u0000¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u000eH\u0000¢\u0006\u0004\b;\u0010\u0010J\u000f\u0010<\u001a\u00020\u0016H\u0016¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n¢\u0006\u0004\bB\u0010@J\u0015\u0010C\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\bC\u0010@J\u0015\u0010D\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n¢\u0006\u0004\bD\u0010@J\u0015\u0010E\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\bE\u0010@J\u0015\u0010F\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n¢\u0006\u0004\bF\u0010@J\u0015\u0010G\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\bG\u0010@J\u0015\u0010H\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n¢\u0006\u0004\bH\u0010@J\u000f\u0010I\u001a\u00020\u000eH\u0000¢\u0006\u0004\bI\u0010\u0010J\u000f\u0010J\u001a\u00020\u000eH\u0000¢\u0006\u0004\bJ\u0010\u0010J\u001f\u0010L\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010K\u001a\u00020\nH\u0000¢\u0006\u0004\bL\u00100J\u000f\u0010M\u001a\u00020\u000eH\u0000¢\u0006\u0004\bM\u0010\u0010J\u000f\u0010N\u001a\u00020\u000eH\u0000¢\u0006\u0004\bN\u0010\u0010J!\u0010S\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020O2\b\u0010R\u001a\u0004\u0018\u00010QH\u0000¢\u0006\u0004\bS\u0010TJ6\u0010[\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020U2\u0006\u0010X\u001a\u00020W2\b\b\u0002\u0010Y\u001a\u00020\b2\b\b\u0002\u0010Z\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b[\u0010\\J6\u0010^\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020U2\u0006\u0010]\u001a\u00020W2\b\b\u0002\u0010Y\u001a\u00020\b2\b\b\u0002\u0010Z\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b^\u0010\\J\u0017\u0010`\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\u0000H\u0000¢\u0006\u0004\b`\u0010\u0014J-\u0010d\u001a\u00020\u000e2\b\b\u0002\u0010a\u001a\u00020\b2\b\b\u0002\u0010b\u001a\u00020\b2\b\b\u0002\u0010c\u001a\u00020\bH\u0000¢\u0006\u0004\bd\u0010eJ-\u0010f\u001a\u00020\u000e2\b\b\u0002\u0010a\u001a\u00020\b2\b\b\u0002\u0010b\u001a\u00020\b2\b\b\u0002\u0010c\u001a\u00020\bH\u0000¢\u0006\u0004\bf\u0010eJ\u000f\u0010g\u001a\u00020\u000eH\u0000¢\u0006\u0004\bg\u0010\u0010J\u000f\u0010h\u001a\u00020\u000eH\u0000¢\u0006\u0004\bh\u0010\u0010J\u0019\u0010i\u001a\u00020\u000e2\b\b\u0002\u0010a\u001a\u00020\bH\u0000¢\u0006\u0004\bi\u0010jJ\u0019\u0010k\u001a\u00020\u000e2\b\b\u0002\u0010a\u001a\u00020\bH\u0000¢\u0006\u0004\bk\u0010jJ\u000f\u0010l\u001a\u00020\u000eH\u0000¢\u0006\u0004\bl\u0010\u0010J\u000f\u0010m\u001a\u00020\u000eH\u0000¢\u0006\u0004\bm\u0010\u0010J\u001e\u0010p\u001a\u00020\b2\n\b\u0002\u0010o\u001a\u0004\u0018\u00010nH\u0000ø\u0001\u0000¢\u0006\u0004\bp\u0010qJ\u001e\u0010r\u001a\u00020\b2\n\b\u0002\u0010o\u001a\u0004\u0018\u00010nH\u0000ø\u0001\u0000¢\u0006\u0004\br\u0010qJ\u000f\u0010s\u001a\u00020\u000eH\u0000¢\u0006\u0004\bs\u0010\u0010J\u000f\u0010t\u001a\u00020\u000eH\u0000¢\u0006\u0004\bt\u0010\u0010J\u000f\u0010u\u001a\u00020\u000eH\u0000¢\u0006\u0004\bu\u0010\u0010J\u000f\u0010v\u001a\u00020\u000eH\u0000¢\u0006\u0004\bv\u0010\u0010J\u000f\u0010w\u001a\u00020\u000eH\u0016¢\u0006\u0004\bw\u0010\u0010J\u000f\u0010x\u001a\u00020\u000eH\u0016¢\u0006\u0004\bx\u0010\u0010J\u000f\u0010y\u001a\u00020\u000eH\u0000¢\u0006\u0004\by\u0010\u0010J\u000f\u0010z\u001a\u00020\u000eH\u0000¢\u0006\u0004\bz\u0010\u0010J\u000f\u0010{\u001a\u00020\u000eH\u0016¢\u0006\u0004\b{\u0010\u0010J\u000f\u0010|\u001a\u00020\u000eH\u0016¢\u0006\u0004\b|\u0010\u0010J\u000f\u0010}\u001a\u00020\u000eH\u0016¢\u0006\u0004\b}\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R'\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R9\u0010\u0089\u0001\u001a\u00020\n2\u0007\u0010\u0085\u0001\u001a\u00020\n8W@WX\u0097\u000e¢\u0006\u001f\n\u0006\b\u0086\u0001\u0010\u0080\u0001\u0012\u0005\b\u0088\u0001\u0010\u0010\u001a\u0006\b\u0087\u0001\u0010\u0082\u0001\"\u0006\b\u0086\u0001\u0010\u0084\u0001R&\u0010\u008d\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\bw\u0010~\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0005\b\u008c\u0001\u0010jR5\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00002\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00008\u0000@BX\u0080\u000e¢\u0006\u0017\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0005\b\u0093\u0001\u0010\u0014R\u0019\u0010\u0096\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0080\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\"\u0010\u009e\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010\u009f\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010~R\u001a\u0010 \u0001\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bx\u0010\u0090\u0001R-\u00108\u001a\u0004\u0018\u0001072\t\u0010\u0085\u0001\u001a\u0004\u0018\u0001078\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R3\u0010\u00ad\u0001\u001a\f\u0018\u00010¥\u0001j\u0005\u0018\u0001`¦\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R(\u0010\u0015\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010\u0080\u0001\u001a\u0006\b¯\u0001\u0010\u0082\u0001\"\u0006\b°\u0001\u0010\u0084\u0001R\u0018\u0010²\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010~R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001e\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010\u009d\u0001R\u0018\u0010º\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¹\u0001\u0010~R3\u0010Á\u0001\u001a\u00030»\u00012\b\u0010¼\u0001\u001a\u00030»\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b\u001f\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\b\u008f\u0001\u0010À\u0001R\u001a\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b9\u0010Â\u0001R2\u0010É\u0001\u001a\u00030Ä\u00012\b\u0010¼\u0001\u001a\u00030Ä\u00018\u0016@VX\u0096\u000e¢\u0006\u0016\n\u0005\by\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0005\b\u007f\u0010È\u0001R3\u0010Ð\u0001\u001a\u00030Ê\u00012\b\u0010¼\u0001\u001a\u00030Ê\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b#\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R3\u0010Ö\u0001\u001a\u00030Ñ\u00012\b\u0010¼\u0001\u001a\u00030Ñ\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b\u0017\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\b\u009c\u0001\u0010Õ\u0001R3\u0010Ü\u0001\u001a\u00030×\u00012\b\u0010¼\u0001\u001a\u00030×\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\bK\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\b\u0098\u0001\u0010Û\u0001R)\u0010ã\u0001\u001a\u00030Ý\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b;\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R\u0019\u0010ä\u0001\u001a\u00030Ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bl\u0010Þ\u0001R-\u0010è\u0001\u001a\u00020\b8\u0000@\u0000X\u0081\u000e¢\u0006\u001c\n\u0004\bS\u0010~\u0012\u0005\bç\u0001\u0010\u0010\u001a\u0006\bå\u0001\u0010\u008b\u0001\"\u0005\bæ\u0001\u0010jR \u0010î\u0001\u001a\u00030é\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001R \u0010ô\u0001\u001a\u00030ï\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001R,\u0010û\u0001\u001a\u0005\u0018\u00010õ\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bå\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001\"\u0006\bù\u0001\u0010ú\u0001R\u001c\u0010ÿ\u0001\u001a\u0005\u0018\u00010ü\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R'\u0010\u0083\u0002\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0080\u0002\u0010~\u001a\u0006\b\u0081\u0002\u0010\u008b\u0001\"\u0005\b\u0082\u0002\u0010jR\u0019\u0010\u0086\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u001b\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0085\u0002R8\u0010\u008e\u0002\u001a\u0011\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0088\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0089\u0002\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002\"\u0006\b\u008c\u0002\u0010\u008d\u0002R8\u0010\u0091\u0002\u001a\u0011\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0088\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010\u0089\u0002\u001a\u0006\b\u008f\u0002\u0010\u008b\u0002\"\u0006\b\u0090\u0002\u0010\u008d\u0002R'\u0010\u0094\u0002\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bÆ\u0001\u0010~\u001a\u0006\b\u0092\u0002\u0010\u008b\u0001\"\u0005\b\u0093\u0002\u0010jR)\u0010\u0096\u0002\u001a\u00020\b2\u0007\u0010\u0085\u0001\u001a\u00020\b8\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0005\b¯\u0001\u0010~\u001a\u0006\b\u0095\u0002\u0010\u008b\u0001R\u0018\u0010\u009a\u0002\u001a\u00030\u0097\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002R\u001a\u0010\u009d\u0002\u001a\u0005\u0018\u00010ü\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002R\u0016\u0010 \u0002\u001a\u0004\u0018\u00010\b8F¢\u0006\b\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002R\u001e\u0010¤\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000¡\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b¢\u0002\u0010£\u0002R\u001f\u0010¦\u0002\u001a\n\u0012\u0005\u0012\u00030¥\u00020¡\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0080\u0002\u0010£\u0002R\u001f\u0010§\u0002\u001a\n\u0012\u0005\u0012\u00030¥\u00020¡\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bý\u0001\u0010£\u0002R\u001e\u0010ª\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000\u009b\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¨\u0002\u0010©\u0002R\u001e\u0010«\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000¡\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0084\u0002\u0010£\u0002R\u0019\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\b¬\u0002\u0010\u0092\u0001R\u0017\u0010¯\u0002\u001a\u00020\b8VX\u0096\u0004¢\u0006\b\u001a\u0006\b®\u0002\u0010\u008b\u0001R\u0018\u0010³\u0002\u001a\u00030°\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b±\u0002\u0010²\u0002R\u001f\u0010·\u0002\u001a\n\u0018\u00010´\u0002R\u00030ï\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bµ\u0002\u0010¶\u0002R\u001d\u0010»\u0002\u001a\b0¸\u0002R\u00030ï\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¹\u0002\u0010º\u0002R\u001a\u0010½\u0002\u001a\u0005\u0018\u00010³\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010¼\u0002R%\u0010À\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000\u009b\u00018@X\u0081\u0004¢\u0006\u000f\u0012\u0005\b¿\u0002\u0010\u0010\u001a\u0006\b¾\u0002\u0010©\u0002R\u0017\u0010Â\u0002\u001a\u00020\b8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÁ\u0002\u0010\u008b\u0001R\u0017\u0010Ä\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÃ\u0002\u0010\u008b\u0001R\u0016\u0010A\u001a\u00020\n8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÅ\u0002\u0010\u0082\u0001R\u0016\u0010>\u001a\u00020\n8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÆ\u0002\u0010\u0082\u0001R\u0017\u0010Ç\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bê\u0001\u0010\u008b\u0001R\u0018\u0010Ë\u0002\u001a\u00030È\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÉ\u0002\u0010Ê\u0002R\u0017\u0010Ì\u0002\u001a\u00020\b8VX\u0096\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010\u008b\u0001R\u0014\u0010Î\u0002\u001a\u00020\b8F¢\u0006\b\u001a\u0006\bÍ\u0002\u0010\u008b\u0001R\u0017\u0010Ð\u0002\u001a\u00020\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÏ\u0002\u0010\u0082\u0001R\u0018\u0010Ò\u0002\u001a\u00030Ý\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÑ\u0002\u0010à\u0001R\u0018\u0010Ô\u0002\u001a\u00030Ý\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÓ\u0002\u0010à\u0001R\u0018\u0010Ö\u0002\u001a\u00030ü\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÕ\u0002\u0010\u009c\u0002R\u0018\u0010Ø\u0002\u001a\u00030ü\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b×\u0002\u0010\u009c\u0002R\u0017\u0010Ù\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bð\u0001\u0010\u008b\u0001R(\u0010\u001e\u001a\u00020\u001d2\u0007\u0010¼\u0001\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bÚ\u0002\u0010Û\u0002\"\u0005\b\u0095\u0001\u0010 R\u0018\u0010Þ\u0002\u001a\u00030Ü\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010Ý\u0002R\u0017\u0010à\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bß\u0002\u0010\u008b\u0001R\u0017\u0010â\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bá\u0002\u0010\u008b\u0001R\u0016\u0010ã\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b~\u0010\u008b\u0001R\u0017\u0010å\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bä\u0002\u0010\u008b\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006ê\u0002"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "Landroidx/compose/ui/layout/Remeasurement;", "Landroidx/compose/ui/node/OwnerScope;", "Landroidx/compose/ui/layout/LayoutInfo;", "Landroidx/compose/ui/node/ComposeUiNode;", "Landroidx/compose/ui/node/InteroperableComposeUiNode;", "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "", "isVirtual", "", "semanticsId", "<init>", "(ZI)V", "", "k1", "()V", "K0", "child", "g1", "(Landroidx/compose/ui/node/LayoutNode;)V", "depth", "", "x", "(I)Ljava/lang/String;", "Landroidx/compose/ui/node/IntrinsicsPolicy;", "m0", "()Landroidx/compose/ui/node/IntrinsicsPolicy;", "h1", "Landroidx/compose/ui/Modifier;", "modifier", "t", "(Landroidx/compose/ui/Modifier;)V", "z1", "D0", "w", "M1", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "S", "()Landroid/view/View;", "index", C13467f5.f100128o, "C0", "(ILandroidx/compose/ui/node/LayoutNode;)V", "i1", "count", "o1", "(II)V", "n1", "from", "to", "f1", "(III)V", "J0", "Landroidx/compose/ui/node/Owner;", "owner", "u", "(Landroidx/compose/ui/node/Owner;)V", "z", "toString", "()Ljava/lang/String;", "height", "e1", "(I)I", "width", "d1", "a1", "Z0", "c1", "b1", "Y0", "X0", "E0", "I0", "y", "j1", "p1", "S0", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "graphicsLayer", "B", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Landroidx/compose/ui/geometry/Offset;", "pointerPosition", "Landroidx/compose/ui/node/HitTestResult;", "hitTestResult", "isTouchEvent", "isInLayer", "y0", "(JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "hitSemanticsEntities", "A0", "it", "y1", "forceRequest", "scheduleMeasureAndLayout", "invalidateIntrinsics", "w1", "(ZZZ)V", "s1", "G0", "H0", "u1", "(Z)V", "q1", "A", "F0", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Q0", "(Landroidx/compose/ui/unit/Constraints;)Z", "l1", "T0", "W0", "U0", "V0", "f", "l", "v", "A1", CampaignEx.JSON_KEY_AD_K, "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "I", "r0", "()I", "J1", "(I)V", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "getCompositeKeyHash$annotations", "compositeKeyHash", "P0", "()Z", "L1", "isVirtualLookaheadRoot", "newRoot", "g", "Landroidx/compose/ui/node/LayoutNode;", "b0", "()Landroidx/compose/ui/node/LayoutNode;", "F1", "lookaheadRoot", "h", "virtualChildrenCount", "Landroidx/compose/ui/node/MutableVectorWithMutationTracking;", "i", "Landroidx/compose/ui/node/MutableVectorWithMutationTracking;", "_foldedChildren", "Landroidx/compose/runtime/collection/MutableVector;", "j", "Landroidx/compose/runtime/collection/MutableVector;", "_unfoldedChildren", "unfoldedVirtualChildrenListDirty", "_foldedParent", "m", "Landroidx/compose/ui/node/Owner;", "o0", "()Landroidx/compose/ui/node/Owner;", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/viewinterop/InteropViewFactoryHolder;", C13832nb.f102296q, "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "D1", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V", "interopViewFactoryHolder", "o", "M", "setDepth$ui_release", TtmlNode.TAG_P, "ignoreRemeasureRequests", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "_collapsedSemantics", "r", "_zSortedChildren", "s", "zSortedChildrenInvalidated", "Landroidx/compose/ui/layout/MeasurePolicy;", "value", "Landroidx/compose/ui/layout/MeasurePolicy;", "f0", "()Landroidx/compose/ui/layout/MeasurePolicy;", "(Landroidx/compose/ui/layout/MeasurePolicy;)V", "measurePolicy", "Landroidx/compose/ui/node/IntrinsicsPolicy;", "intrinsicsPolicy", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Density;", "L", "()Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/unit/Density;)V", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "a", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layoutDirection", "Landroidx/compose/ui/platform/ViewConfiguration;", "Landroidx/compose/ui/platform/ViewConfiguration;", "t0", "()Landroidx/compose/ui/platform/ViewConfiguration;", "(Landroidx/compose/ui/platform/ViewConfiguration;)V", "viewConfiguration", "Landroidx/compose/runtime/CompositionLocalMap;", "Landroidx/compose/runtime/CompositionLocalMap;", "K", "()Landroidx/compose/runtime/CompositionLocalMap;", "(Landroidx/compose/runtime/CompositionLocalMap;)V", "compositionLocalMap", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "U", "()Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "E1", "(Landroidx/compose/ui/node/LayoutNode$UsageByParent;)V", "intrinsicsUsageByParent", "previousIntrinsicsUsageByParent", "E", "B1", "getCanMultiMeasure$ui_release$annotations", "canMultiMeasure", "Landroidx/compose/ui/node/NodeChain;", "C", "Landroidx/compose/ui/node/NodeChain;", "k0", "()Landroidx/compose/ui/node/NodeChain;", "nodes", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "D", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "V", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "layoutDelegate", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "s0", "()Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "K1", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "subcompositionsState", "Landroidx/compose/ui/node/NodeCoordinator;", "F", "Landroidx/compose/ui/node/NodeCoordinator;", "_innerLayerCoordinator", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "getInnerLayerCoordinatorIsDirty$ui_release", "C1", "innerLayerCoordinatorIsDirty", "H", "Landroidx/compose/ui/Modifier;", "_modifier", "pendingModifier", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnAttach$ui_release", "()Lkotlin/jvm/functions/Function1;", "H1", "(Lkotlin/jvm/functions/Function1;)V", "onAttach", "getOnDetach$ui_release", "I1", "onDetach", "j0", "G1", "needsOnPositionedDispatch", "M0", "isDeactivated", "", "v0", "()F", "zIndex", "R", "()Landroidx/compose/ui/node/NodeCoordinator;", "innerLayerCoordinator", "O0", "()Ljava/lang/Boolean;", "isPlacedInLookahead", "", "N", "()Ljava/util/List;", "foldedChildren", "Landroidx/compose/ui/layout/Measurable;", "childMeasurables", "childLookaheadMeasurables", "x0", "()Landroidx/compose/runtime/collection/MutableVector;", "_children", "children", "p0", "parent", "L0", "isAttached", "Landroidx/compose/ui/node/LayoutNode$LayoutState;", "X", "()Landroidx/compose/ui/node/LayoutNode$LayoutState;", "layoutState", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "a0", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "lookaheadPassDelegate", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "d0", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "measurePassDelegate", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "collapsedSemantics", "w0", "getZSortedChildren$annotations", "zSortedChildren", "l0", "isValidOwnerScope", "O", "hasFixedInnerContentConstraints", "u0", "P", "alignmentLinesRequired", "Landroidx/compose/ui/node/LayoutNodeDrawScope;", "c0", "()Landroidx/compose/ui/node/LayoutNodeDrawScope;", "mDrawScope", "isPlaced", "N0", "isPlacedByParent", "q0", "placeOrder", "g0", "measuredByParent", "h0", "measuredByParentInLookahead", "Q", "innerCoordinator", "n0", "outerCoordinator", "applyingModifierOnAttach", "i0", "()Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "()Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "e0", "measurePending", "W", "layoutPending", "lookaheadMeasurePending", "Y", "lookaheadLayoutPending", "Companion", "LayoutState", "NoIntrinsicsMeasurePolicy", "UsageByParent", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutNode implements ComposeNodeLifecycleCallback, Remeasurement, OwnerScope, LayoutInfo, ComposeUiNode, InteroperableComposeUiNode, Owner.OnLayoutCompletedListener {

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: O */
    public static final int f28330O = 8;

    /* JADX INFO: renamed from: P */
    private static final NoIntrinsicsMeasurePolicy f28331P = new NoIntrinsicsMeasurePolicy() { // from class: androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1
        @Override // androidx.compose.p005ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
            return (MeasureResult) m20253j(measureScope, list, j3);
        }

        /* JADX INFO: renamed from: j */
        public Void m20253j(MeasureScope measureScope, List list, long j3) {
            throw new IllegalStateException("Undefined measure and it is required");
        }
    };

    /* JADX INFO: renamed from: Q */
    private static final Function0 f28332Q = new Function0<LayoutNode>() { // from class: androidx.compose.ui.node.LayoutNode$Companion$Constructor$1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LayoutNode invoke() {
            return new LayoutNode(false, 0 == true ? 1 : 0, 3, null);
        }
    };

    /* JADX INFO: renamed from: R */
    private static final ViewConfiguration f28333R = new ViewConfiguration() { // from class: androidx.compose.ui.node.LayoutNode$Companion$DummyViewConfiguration$1
        @Override // androidx.compose.p005ui.platform.ViewConfiguration
        /* JADX INFO: renamed from: a */
        public long mo20245a() {
            return 40L;
        }

        @Override // androidx.compose.p005ui.platform.ViewConfiguration
        /* JADX INFO: renamed from: b */
        public /* synthetic */ float mo20246b() {
            return AbstractC1738t0.m21573b(this);
        }

        @Override // androidx.compose.p005ui.platform.ViewConfiguration
        /* JADX INFO: renamed from: c */
        public float mo20247c() {
            return 16.0f;
        }

        @Override // androidx.compose.p005ui.platform.ViewConfiguration
        /* JADX INFO: renamed from: d */
        public /* synthetic */ float mo20248d() {
            return AbstractC1738t0.m21572a(this);
        }

        @Override // androidx.compose.p005ui.platform.ViewConfiguration
        /* JADX INFO: renamed from: e */
        public long mo20249e() {
            return 300L;
        }

        @Override // androidx.compose.p005ui.platform.ViewConfiguration
        /* JADX INFO: renamed from: f */
        public long mo20250f() {
            return 400L;
        }

        @Override // androidx.compose.p005ui.platform.ViewConfiguration
        /* JADX INFO: renamed from: g */
        public long mo20251g() {
            return DpSize.INSTANCE.m23591b();
        }

        @Override // androidx.compose.p005ui.platform.ViewConfiguration
        /* JADX INFO: renamed from: h */
        public /* synthetic */ float mo20252h() {
            return AbstractC1738t0.m21574c(this);
        }
    };

    /* JADX INFO: renamed from: S */
    private static final Comparator f28334S = new Comparator() { // from class: androidx.compose.ui.node.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return LayoutNode.m20126n((LayoutNode) obj, (LayoutNode) obj2);
        }
    };

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private UsageByParent previousIntrinsicsUsageByParent;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean canMultiMeasure;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final NodeChain nodes;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final LayoutNodeLayoutDelegate layoutDelegate;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private LayoutNodeSubcompositionsState subcompositionsState;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private NodeCoordinator _innerLayerCoordinator;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean innerLayerCoordinatorIsDirty;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private Modifier _modifier;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private Modifier pendingModifier;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private Function1 onAttach;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private Function1 onDetach;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean needsOnPositionedDispatch;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private boolean isDeactivated;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isVirtual;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int semanticsId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int compositeKeyHash;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isVirtualLookaheadRoot;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private LayoutNode lookaheadRoot;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int virtualChildrenCount;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableVectorWithMutationTracking _foldedChildren;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private MutableVector _unfoldedChildren;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean unfoldedVirtualChildrenListDirty;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private LayoutNode _foldedParent;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Owner owner;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private AndroidViewHolder interopViewFactoryHolder;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int depth;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean ignoreRemeasureRequests;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private SemanticsConfiguration _collapsedSemantics;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final MutableVector _zSortedChildren;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean zSortedChildrenInvalidated;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private MeasurePolicy measurePolicy;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private IntrinsicsPolicy intrinsicsPolicy;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private Density density;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private LayoutDirection layoutDirection;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private ViewConfiguration viewConfiguration;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private CompositionLocalMap compositionLocalMap;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private UsageByParent intrinsicsUsageByParent;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNode$Companion;", "", "<init>", "()V", "Lkotlin/Function0;", "Landroidx/compose/ui/node/LayoutNode;", "Constructor", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "Ljava/util/Comparator;", "ZComparator", "Ljava/util/Comparator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Comparator;", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "ErrorMeasurePolicy", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Function0 m20242a() {
            return LayoutNode.f28332Q;
        }

        /* JADX INFO: renamed from: b */
        public final Comparator m20243b() {
            return LayoutNode.f28334S;
        }
    }

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNode$LayoutState;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public enum LayoutState {
        Measuring,
        LookaheadMeasuring,
        LayingOut,
        LookaheadLayingOut,
        Idle
    }

    /* JADX INFO: loaded from: classes6.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\t\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ)\u0010\u0011\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ)\u0010\u0012\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "", "error", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "measurables", "", "height", "", "i", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)Ljava/lang/Void;", "width", "h", "f", "e", "a", "Ljava/lang/String;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static abstract class NoIntrinsicsMeasurePolicy implements MeasurePolicy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String error;

        public NoIntrinsicsMeasurePolicy(String str) {
            this.error = str;
        }

        @Override // androidx.compose.p005ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            return ((Number) m20257h(intrinsicMeasureScope, list, i3)).intValue();
        }

        @Override // androidx.compose.p005ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            return ((Number) m20258i(intrinsicMeasureScope, list, i3)).intValue();
        }

        @Override // androidx.compose.p005ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            return ((Number) m20255e(intrinsicMeasureScope, list, i3)).intValue();
        }

        /* JADX INFO: renamed from: e */
        public Void m20255e(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            throw new IllegalStateException(this.error.toString());
        }

        /* JADX INFO: renamed from: f */
        public Void m20256f(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            throw new IllegalStateException(this.error.toString());
        }

        @Override // androidx.compose.p005ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: g */
        public /* bridge */ /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            return ((Number) m20256f(intrinsicMeasureScope, list, i3)).intValue();
        }

        /* JADX INFO: renamed from: h */
        public Void m20257h(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            throw new IllegalStateException(this.error.toString());
        }

        /* JADX INFO: renamed from: i */
        public Void m20258i(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            throw new IllegalStateException(this.error.toString());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public enum UsageByParent {
        InMeasureBlock,
        InLayoutBlock,
        NotUsed
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28384a;

        static {
            int[] iArr = new int[LayoutState.values().length];
            try {
                iArr[LayoutState.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f28384a = iArr;
        }
    }

    public LayoutNode(boolean z2, int i3) {
        this.isVirtual = z2;
        this.semanticsId = i3;
        this._foldedChildren = new MutableVectorWithMutationTracking(new MutableVector(new LayoutNode[16], 0), new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNode$_foldedChildren$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168249invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168249invoke() {
                this.f28385g.getLayoutDelegate().m20298N();
            }
        });
        this._zSortedChildren = new MutableVector(new LayoutNode[16], 0);
        this.zSortedChildrenInvalidated = true;
        this.measurePolicy = f28331P;
        this.density = LayoutNodeKt.f28390a;
        this.layoutDirection = LayoutDirection.Ltr;
        this.viewConfiguration = f28333R;
        this.compositionLocalMap = CompositionLocalMap.INSTANCE.m15179a();
        UsageByParent usageByParent = UsageByParent.NotUsed;
        this.intrinsicsUsageByParent = usageByParent;
        this.previousIntrinsicsUsageByParent = usageByParent;
        this.nodes = new NodeChain(this);
        this.layoutDelegate = new LayoutNodeLayoutDelegate(this);
        this.innerLayerCoordinatorIsDirty = true;
        this._modifier = Modifier.INSTANCE;
    }

    public /* synthetic */ LayoutNode(boolean z2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z2, (i4 & 2) != 0 ? SemanticsModifierKt.m21746b() : i3);
    }

    /* JADX INFO: renamed from: D0 */
    private final void m20115D0() {
        if (this.nodes.m20519p(NodeKind.m20631a(1024) | NodeKind.m20631a(C13781a.f101803n) | NodeKind.m20631a(4096))) {
            for (Modifier.Node head = this.nodes.getHead(); head != null; head = head.getChild()) {
                if (((NodeKind.m20631a(1024) & head.getKindSet()) != 0) | ((NodeKind.m20631a(C13781a.f101803n) & head.getKindSet()) != 0) | ((NodeKind.m20631a(4096) & head.getKindSet()) != 0)) {
                    NodeKindKt.m20636a(head);
                }
            }
        }
    }

    /* JADX INFO: renamed from: F1 */
    private final void m20116F1(LayoutNode layoutNode) {
        if (Intrinsics.m151739e(layoutNode, this.lookaheadRoot)) {
            return;
        }
        this.lookaheadRoot = layoutNode;
        if (layoutNode != null) {
            this.layoutDelegate.m20312q();
            NodeCoordinator wrapped = m20182Q().getWrapped();
            for (NodeCoordinator nodeCoordinatorM20220n0 = m20220n0(); !Intrinsics.m151739e(nodeCoordinatorM20220n0, wrapped) && nodeCoordinatorM20220n0 != null; nodeCoordinatorM20220n0 = nodeCoordinatorM20220n0.getWrapped()) {
                nodeCoordinatorM20220n0.mo20066d2();
            }
        }
        m20157G0();
    }

    /* JADX INFO: renamed from: K0 */
    private final void m20117K0() {
        LayoutNode layoutNode;
        if (this.virtualChildrenCount > 0) {
            this.unfoldedVirtualChildrenListDirty = true;
        }
        if (!this.isVirtual || (layoutNode = this._foldedParent) == null) {
            return;
        }
        layoutNode.m20117K0();
    }

    /* JADX INFO: renamed from: R */
    private final NodeCoordinator m20118R() {
        if (this.innerLayerCoordinatorIsDirty) {
            NodeCoordinator nodeCoordinatorM20182Q = m20182Q();
            NodeCoordinator wrappedBy = m20220n0().getWrappedBy();
            this._innerLayerCoordinator = null;
            while (!Intrinsics.m151739e(nodeCoordinatorM20182Q, wrappedBy)) {
                if ((nodeCoordinatorM20182Q != null ? nodeCoordinatorM20182Q.getLayer() : null) != null) {
                    this._innerLayerCoordinator = nodeCoordinatorM20182Q;
                    break;
                }
                nodeCoordinatorM20182Q = nodeCoordinatorM20182Q != null ? nodeCoordinatorM20182Q.getWrappedBy() : null;
            }
        }
        NodeCoordinator nodeCoordinator = this._innerLayerCoordinator;
        if (nodeCoordinator == null || nodeCoordinator.getLayer() != null) {
            return nodeCoordinator;
        }
        InlineClassHelperKt.m19570c("layer was not set");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: R0 */
    public static /* synthetic */ boolean m20119R0(LayoutNode layoutNode, Constraints constraints, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            constraints = layoutNode.layoutDelegate.m20321z();
        }
        return layoutNode.m20183Q0(constraints);
    }

    /* JADX INFO: renamed from: g1 */
    private final void m20120g1(LayoutNode child) {
        if (child.layoutDelegate.m20314s() > 0) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.layoutDelegate;
            layoutNodeLayoutDelegate.m20305W(layoutNodeLayoutDelegate.m20314s() - 1);
        }
        if (this.owner != null) {
            child.m20241z();
        }
        child._foldedParent = null;
        child.m20220n0().m20598Y2(null);
        if (child.isVirtual) {
            this.virtualChildrenCount--;
            MutableVector mutableVectorM20480f = child._foldedChildren.getVector();
            int iM16071n = mutableVectorM20480f.getSize();
            if (iM16071n > 0) {
                Object[] objArrM16070m = mutableVectorM20480f.getContent();
                int i3 = 0;
                do {
                    ((LayoutNode) objArrM16070m[i3]).m20220n0().m20598Y2(null);
                    i3++;
                } while (i3 < iM16071n);
            }
        }
        m20117K0();
        m20215i1();
    }

    /* JADX INFO: renamed from: h1 */
    private final void m20121h1() {
        m20157G0();
        LayoutNode layoutNodeM20224p0 = m20224p0();
        if (layoutNodeM20224p0 != null) {
            layoutNodeM20224p0.m20152E0();
        }
        m20155F0();
    }

    /* JADX INFO: renamed from: k1 */
    private final void m20122k1() {
        if (this.unfoldedVirtualChildrenListDirty) {
            int i3 = 0;
            this.unfoldedVirtualChildrenListDirty = false;
            MutableVector mutableVector = this._unfoldedChildren;
            if (mutableVector == null) {
                mutableVector = new MutableVector(new LayoutNode[16], 0);
                this._unfoldedChildren = mutableVector;
            }
            mutableVector.m16065h();
            MutableVector mutableVectorM20480f = this._foldedChildren.getVector();
            int iM16071n = mutableVectorM20480f.getSize();
            if (iM16071n > 0) {
                Object[] objArrM16070m = mutableVectorM20480f.getContent();
                do {
                    LayoutNode layoutNode = (LayoutNode) objArrM16070m[i3];
                    if (layoutNode.isVirtual) {
                        mutableVector.m16060c(mutableVector.getSize(), layoutNode.m20238x0());
                    } else {
                        mutableVector.m16059b(layoutNode);
                    }
                    i3++;
                } while (i3 < iM16071n);
            }
            this.layoutDelegate.m20298N();
        }
    }

    /* JADX INFO: renamed from: m0 */
    private final IntrinsicsPolicy m20124m0() {
        IntrinsicsPolicy intrinsicsPolicy = this.intrinsicsPolicy;
        if (intrinsicsPolicy != null) {
            return intrinsicsPolicy;
        }
        IntrinsicsPolicy intrinsicsPolicy2 = new IntrinsicsPolicy(this, getMeasurePolicy());
        this.intrinsicsPolicy = intrinsicsPolicy2;
        return intrinsicsPolicy2;
    }

    /* JADX INFO: renamed from: m1 */
    public static /* synthetic */ boolean m20125m1(LayoutNode layoutNode, Constraints constraints, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            constraints = layoutNode.layoutDelegate.m20320y();
        }
        return layoutNode.m20219l1(constraints);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final int m20126n(LayoutNode layoutNode, LayoutNode layoutNode2) {
        return layoutNode.m20133v0() == layoutNode2.m20133v0() ? Intrinsics.m151746l(layoutNode.m20226q0(), layoutNode2.m20226q0()) : Float.compare(layoutNode.m20133v0(), layoutNode2.m20133v0());
    }

    /* JADX INFO: renamed from: r1 */
    public static /* synthetic */ void m20129r1(LayoutNode layoutNode, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        layoutNode.m20227q1(z2);
    }

    /* JADX INFO: renamed from: t */
    private final void m20131t(Modifier modifier) {
        this._modifier = modifier;
        this.nodes.m20513E(modifier);
        this.layoutDelegate.m20311c0();
        if (this.lookaheadRoot == null && this.nodes.m20520q(NodeKind.m20631a(512))) {
            m20116F1(this);
        }
    }

    /* JADX INFO: renamed from: t1 */
    public static /* synthetic */ void m20132t1(LayoutNode layoutNode, boolean z2, boolean z3, boolean z4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        if ((i3 & 2) != 0) {
            z3 = true;
        }
        if ((i3 & 4) != 0) {
            z4 = true;
        }
        layoutNode.m20230s1(z2, z3, z4);
    }

    /* JADX INFO: renamed from: v0 */
    private final float m20133v0() {
        return m20206d0().m20382p1();
    }

    /* JADX INFO: renamed from: v1 */
    public static /* synthetic */ void m20134v1(LayoutNode layoutNode, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        layoutNode.m20234u1(z2);
    }

    /* JADX INFO: renamed from: w */
    private final void m20135w() {
        this.previousIntrinsicsUsageByParent = this.intrinsicsUsageByParent;
        this.intrinsicsUsageByParent = UsageByParent.NotUsed;
        MutableVector mutableVectorM20238x0 = m20238x0();
        int iM16071n = mutableVectorM20238x0.getSize();
        if (iM16071n > 0) {
            Object[] objArrM16070m = mutableVectorM20238x0.getContent();
            int i3 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) objArrM16070m[i3];
                if (layoutNode.intrinsicsUsageByParent == UsageByParent.InLayoutBlock) {
                    layoutNode.m20135w();
                }
                i3++;
            } while (i3 < iM16071n);
        }
    }

    /* JADX INFO: renamed from: x */
    private final String m20136x(int depth) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < depth; i3++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        MutableVector mutableVectorM20238x0 = m20238x0();
        int iM16071n = mutableVectorM20238x0.getSize();
        if (iM16071n > 0) {
            Object[] objArrM16070m = mutableVectorM20238x0.getContent();
            int i4 = 0;
            do {
                sb.append(((LayoutNode) objArrM16070m[i4]).m20136x(depth + 1));
                i4++;
            } while (i4 < iM16071n);
        }
        String string = sb.toString();
        if (depth != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: x1 */
    public static /* synthetic */ void m20137x1(LayoutNode layoutNode, boolean z2, boolean z3, boolean z4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        if ((i3 & 2) != 0) {
            z3 = true;
        }
        if ((i3 & 4) != 0) {
            z4 = true;
        }
        layoutNode.m20237w1(z2, z3, z4);
    }

    /* JADX INFO: renamed from: y */
    static /* synthetic */ String m20138y(LayoutNode layoutNode, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return layoutNode.m20136x(i3);
    }

    /* JADX INFO: renamed from: z1 */
    private final void m20140z1() {
        this.nodes.m20523x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX INFO: renamed from: A */
    public final void m20141A() {
        if (m20194X() != LayoutState.Idle || m20192W() || m20208e0() || getIsDeactivated() || !mo19670p()) {
            return;
        }
        NodeChain nodeChain = this.nodes;
        int iM20631a = NodeKind.m20631a(256);
        if ((nodeChain.m20506i() & iM20631a) != 0) {
            for (Modifier.Node head = nodeChain.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iM20631a) != 0) {
                    ?? M19990g = head;
                    ?? mutableVector = 0;
                    while (M19990g != 0) {
                        if (M19990g instanceof GlobalPositionAwareModifierNode) {
                            GlobalPositionAwareModifierNode globalPositionAwareModifierNode = (GlobalPositionAwareModifierNode) M19990g;
                            globalPositionAwareModifierNode.mo4068K(DelegatableNodeKt.m19991h(globalPositionAwareModifierNode, NodeKind.m20631a(256)));
                        } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                            Modifier.Node nodeM20002s2 = ((DelegatingNode) M19990g).getDelegate();
                            int i3 = 0;
                            M19990g = M19990g;
                            mutableVector = mutableVector;
                            while (nodeM20002s2 != null) {
                                if ((nodeM20002s2.getKindSet() & iM20631a) != 0) {
                                    i3++;
                                    mutableVector = mutableVector;
                                    if (i3 == 1) {
                                        M19990g = nodeM20002s2;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                        }
                                        if (M19990g != 0) {
                                            mutableVector.m16059b(M19990g);
                                            M19990g = 0;
                                        }
                                        mutableVector.m16059b(nodeM20002s2);
                                    }
                                }
                                nodeM20002s2 = nodeM20002s2.getChild();
                                M19990g = M19990g;
                                mutableVector = mutableVector;
                            }
                            if (i3 == 1) {
                            }
                        }
                        M19990g = DelegatableNodeKt.m19990g(mutableVector);
                    }
                }
                if ((head.getAggregateChildKindSet() & iM20631a) == 0) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: A0 */
    public final void m20142A0(long pointerPosition, HitTestResult hitSemanticsEntities, boolean isTouchEvent, boolean isInLayer) {
        m20220n0().m20578A2(NodeCoordinator.INSTANCE.m20621b(), NodeCoordinator.m20567g2(m20220n0(), pointerPosition, false, 2, null), hitSemanticsEntities, true, isInLayer);
    }

    /* JADX INFO: renamed from: A1 */
    public final void m20143A1() {
        MutableVector mutableVectorM20238x0 = m20238x0();
        int iM16071n = mutableVectorM20238x0.getSize();
        if (iM16071n > 0) {
            Object[] objArrM16070m = mutableVectorM20238x0.getContent();
            int i3 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) objArrM16070m[i3];
                UsageByParent usageByParent = layoutNode.previousIntrinsicsUsageByParent;
                layoutNode.intrinsicsUsageByParent = usageByParent;
                if (usageByParent != UsageByParent.NotUsed) {
                    layoutNode.m20143A1();
                }
                i3++;
            } while (i3 < iM16071n);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m20144B(Canvas canvas, GraphicsLayer graphicsLayer) {
        m20220n0().m20601a2(canvas, graphicsLayer);
    }

    /* JADX INFO: renamed from: B1 */
    public final void m20145B1(boolean z2) {
        this.canMultiMeasure = z2;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m20146C() {
        AlignmentLines alignmentLinesMo19930n;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.layoutDelegate;
        if (layoutNodeLayoutDelegate.m20313r().mo19930n().m19913k()) {
            return true;
        }
        AlignmentLinesOwner alignmentLinesOwnerM20287C = layoutNodeLayoutDelegate.m20287C();
        return (alignmentLinesOwnerM20287C == null || (alignmentLinesMo19930n = alignmentLinesOwnerM20287C.mo19930n()) == null || !alignmentLinesMo19930n.m19913k()) ? false : true;
    }

    /* JADX INFO: renamed from: C0 */
    public final void m20147C0(int index, LayoutNode instance) {
        if (!(instance._foldedParent == null)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot insert ");
            sb.append(instance);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(m20138y(this, 0, 1, null));
            sb.append(" Other tree: ");
            LayoutNode layoutNode = instance._foldedParent;
            sb.append(layoutNode != null ? m20138y(layoutNode, 0, 1, null) : null);
            InlineClassHelperKt.m19569b(sb.toString());
        }
        if (!(instance.owner == null)) {
            InlineClassHelperKt.m19569b("Cannot insert " + instance + " because it already has an owner. This tree: " + m20138y(this, 0, 1, null) + " Other tree: " + m20138y(instance, 0, 1, null));
        }
        instance._foldedParent = this;
        this._foldedChildren.m20475a(index, instance);
        m20215i1();
        if (instance.isVirtual) {
            this.virtualChildrenCount++;
        }
        m20117K0();
        Owner owner = this.owner;
        if (owner != null) {
            instance.m20232u(owner);
        }
        if (instance.layoutDelegate.m20314s() > 0) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.layoutDelegate;
            layoutNodeLayoutDelegate.m20305W(layoutNodeLayoutDelegate.m20314s() + 1);
        }
    }

    /* JADX INFO: renamed from: C1 */
    public final void m20148C1(boolean z2) {
        this.innerLayerCoordinatorIsDirty = z2;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m20149D() {
        return this.pendingModifier != null;
    }

    /* JADX INFO: renamed from: D1 */
    public final void m20150D1(AndroidViewHolder androidViewHolder) {
        this.interopViewFactoryHolder = androidViewHolder;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getCanMultiMeasure() {
        return this.canMultiMeasure;
    }

    /* JADX INFO: renamed from: E0 */
    public final void m20152E0() {
        NodeCoordinator nodeCoordinatorM20118R = m20118R();
        if (nodeCoordinatorM20118R != null) {
            nodeCoordinatorM20118R.m20579C2();
            return;
        }
        LayoutNode layoutNodeM20224p0 = m20224p0();
        if (layoutNodeM20224p0 != null) {
            layoutNodeM20224p0.m20152E0();
        }
    }

    /* JADX INFO: renamed from: E1 */
    public final void m20153E1(UsageByParent usageByParent) {
        this.intrinsicsUsageByParent = usageByParent;
    }

    /* JADX INFO: renamed from: F */
    public final List m20154F() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = m20200a0();
        Intrinsics.m151741g(lookaheadPassDelegateM20200a0);
        return lookaheadPassDelegateM20200a0.m20338W0();
    }

    /* JADX INFO: renamed from: F0 */
    public final void m20155F0() {
        NodeCoordinator nodeCoordinatorM20220n0 = m20220n0();
        NodeCoordinator nodeCoordinatorM20182Q = m20182Q();
        while (nodeCoordinatorM20220n0 != nodeCoordinatorM20182Q) {
            Intrinsics.m151742h(nodeCoordinatorM20220n0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) nodeCoordinatorM20220n0;
            OwnedLayer layer = layoutModifierNodeCoordinator.getLayer();
            if (layer != null) {
                layer.invalidate();
            }
            nodeCoordinatorM20220n0 = layoutModifierNodeCoordinator.getWrapped();
        }
        OwnedLayer layer2 = m20182Q().getLayer();
        if (layer2 != null) {
            layer2.invalidate();
        }
    }

    /* JADX INFO: renamed from: G */
    public final List m20156G() {
        return m20206d0().m20377g1();
    }

    /* JADX INFO: renamed from: G0 */
    public final void m20157G0() {
        if (this.lookaheadRoot != null) {
            m20132t1(this, false, false, false, 7, null);
        } else {
            m20137x1(this, false, false, false, 7, null);
        }
    }

    /* JADX INFO: renamed from: G1 */
    public final void m20158G1(boolean z2) {
        this.needsOnPositionedDispatch = z2;
    }

    /* JADX INFO: renamed from: H */
    public final List m20159H() {
        return m20238x0().m16064g();
    }

    /* JADX INFO: renamed from: H0 */
    public final void m20160H0() {
        if (m20192W() || m20208e0() || this.needsOnPositionedDispatch) {
            return;
        }
        LayoutNodeKt.m20266b(this).mo20683c(this);
    }

    /* JADX INFO: renamed from: H1 */
    public final void m20161H1(Function1 function1) {
        this.onAttach = function1;
    }

    /* JADX INFO: renamed from: I */
    public final SemanticsConfiguration m20162I() {
        if (!m20171L0() || getIsDeactivated()) {
            return null;
        }
        if (!this.nodes.m20520q(NodeKind.m20631a(8)) || this._collapsedSemantics != null) {
            return this._collapsedSemantics;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f175969b = new SemanticsConfiguration();
        LayoutNodeKt.m20266b(this).getSnapshotObserver().m20708j(this, new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNode$collapsedSemantics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168250invoke();
                return Unit.f175455a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0 */
            /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r4v10 */
            /* JADX WARN: Type inference failed for: r4v11 */
            /* JADX WARN: Type inference failed for: r4v3 */
            /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v6 */
            /* JADX WARN: Type inference failed for: r4v7 */
            /* JADX WARN: Type inference failed for: r4v8 */
            /* JADX WARN: Type inference failed for: r4v9 */
            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v1 */
            /* JADX WARN: Type inference failed for: r5v10 */
            /* JADX WARN: Type inference failed for: r5v11 */
            /* JADX WARN: Type inference failed for: r5v2 */
            /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference failed for: r5v5 */
            /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
            /* JADX WARN: Type inference failed for: r5v8 */
            /* JADX WARN: Type inference failed for: r5v9 */
            /* JADX WARN: Type inference failed for: r6v11 */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168250invoke() {
                NodeChain nodes = this.f28386g.getNodes();
                int iM20631a = NodeKind.m20631a(8);
                Ref.ObjectRef objectRef2 = objectRef;
                if ((nodes.m20506i() & iM20631a) != 0) {
                    for (Modifier.Node tail = nodes.getTail(); tail != null; tail = tail.getParent()) {
                        if ((tail.getKindSet() & iM20631a) != 0) {
                            ?? M19990g = tail;
                            ?? mutableVector = 0;
                            while (M19990g != 0) {
                                if (M19990g instanceof SemanticsModifierNode) {
                                    SemanticsModifierNode semanticsModifierNode = (SemanticsModifierNode) M19990g;
                                    if (semanticsModifierNode.getIsClearingSemantics()) {
                                        SemanticsConfiguration semanticsConfiguration = new SemanticsConfiguration();
                                        objectRef2.f175969b = semanticsConfiguration;
                                        semanticsConfiguration.m21742o(true);
                                    }
                                    if (semanticsModifierNode.getMergeDescendants()) {
                                        ((SemanticsConfiguration) objectRef2.f175969b).m21743p(true);
                                    }
                                    semanticsModifierNode.mo3785M((SemanticsConfiguration) objectRef2.f175969b);
                                } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                                    Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                                    int i3 = 0;
                                    M19990g = M19990g;
                                    mutableVector = mutableVector;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM20631a) != 0) {
                                            i3++;
                                            mutableVector = mutableVector;
                                            if (i3 == 1) {
                                                M19990g = delegate;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (M19990g != 0) {
                                                    mutableVector.m16059b(M19990g);
                                                    M19990g = 0;
                                                }
                                                mutableVector.m16059b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        M19990g = M19990g;
                                        mutableVector = mutableVector;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                M19990g = DelegatableNodeKt.m19990g(mutableVector);
                            }
                        }
                    }
                }
            }
        });
        Object obj = objectRef.f175969b;
        this._collapsedSemantics = (SemanticsConfiguration) obj;
        return (SemanticsConfiguration) obj;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m20163I0() {
        this.layoutDelegate.m20297M();
    }

    /* JADX INFO: renamed from: I1 */
    public final void m20164I1(Function1 function1) {
        this.onDetach = function1;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public int getCompositeKeyHash() {
        return this.compositeKeyHash;
    }

    /* JADX INFO: renamed from: J0 */
    public final void m20166J0() {
        this._collapsedSemantics = null;
        LayoutNodeKt.m20266b(this).mo20681B();
    }

    /* JADX INFO: renamed from: J1 */
    public void m20167J1(int i3) {
        this.semanticsId = i3;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public CompositionLocalMap getCompositionLocalMap() {
        return this.compositionLocalMap;
    }

    /* JADX INFO: renamed from: K1 */
    public final void m20169K1(LayoutNodeSubcompositionsState layoutNodeSubcompositionsState) {
        this.subcompositionsState = layoutNodeSubcompositionsState;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public Density getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: L0 */
    public boolean m20171L0() {
        return this.owner != null;
    }

    /* JADX INFO: renamed from: L1 */
    public final void m20172L1(boolean z2) {
        this.isVirtualLookaheadRoot = z2;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final int getDepth() {
        return this.depth;
    }

    /* JADX INFO: renamed from: M0, reason: from getter */
    public boolean getIsDeactivated() {
        return this.isDeactivated;
    }

    /* JADX INFO: renamed from: M1 */
    public final void m20175M1() {
        if (this.virtualChildrenCount > 0) {
            m20122k1();
        }
    }

    /* JADX INFO: renamed from: N */
    public final List m20176N() {
        return this._foldedChildren.m20476b();
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m20177N0() {
        return m20206d0().m20385u1();
    }

    /* JADX INFO: renamed from: O */
    public final boolean m20178O() {
        long jM20611l2 = m20182Q().m20611l2();
        return Constraints.m23516j(jM20611l2) && Constraints.m23515i(jM20611l2);
    }

    /* JADX INFO: renamed from: O0 */
    public final Boolean m20179O0() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = m20200a0();
        if (lookaheadPassDelegateM20200a0 != null) {
            return Boolean.valueOf(lookaheadPassDelegateM20200a0.mo19931p());
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    public int m20180P() {
        return this.layoutDelegate.m20319x();
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public final boolean getIsVirtualLookaheadRoot() {
        return this.isVirtualLookaheadRoot;
    }

    /* JADX INFO: renamed from: Q */
    public final NodeCoordinator m20182Q() {
        return this.nodes.getInnerCoordinator();
    }

    /* JADX INFO: renamed from: Q0 */
    public final boolean m20183Q0(Constraints constraints) {
        if (constraints == null || this.lookaheadRoot == null) {
            return false;
        }
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = m20200a0();
        Intrinsics.m151741g(lookaheadPassDelegateM20200a0);
        return lookaheadPassDelegateM20200a0.m20350y1(constraints.getValue());
    }

    /* JADX INFO: renamed from: S */
    public View m20184S() {
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            return androidViewHolder.getInteropView();
        }
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m20185S0() {
        if (this.intrinsicsUsageByParent == UsageByParent.NotUsed) {
            m20135w();
        }
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = m20200a0();
        Intrinsics.m151741g(lookaheadPassDelegateM20200a0);
        lookaheadPassDelegateM20200a0.m20332A1();
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final AndroidViewHolder getInteropViewFactoryHolder() {
        return this.interopViewFactoryHolder;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m20187T0() {
        this.layoutDelegate.m20299O();
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final UsageByParent getIntrinsicsUsageByParent() {
        return this.intrinsicsUsageByParent;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m20189U0() {
        this.layoutDelegate.m20300P();
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final LayoutNodeLayoutDelegate getLayoutDelegate() {
        return this.layoutDelegate;
    }

    /* JADX INFO: renamed from: V0 */
    public final void m20191V0() {
        this.layoutDelegate.m20301Q();
    }

    /* JADX INFO: renamed from: W */
    public final boolean m20192W() {
        return this.layoutDelegate.m20285A();
    }

    /* JADX INFO: renamed from: W0 */
    public final void m20193W0() {
        this.layoutDelegate.m20302R();
    }

    /* JADX INFO: renamed from: X */
    public final LayoutState m20194X() {
        return this.layoutDelegate.m20286B();
    }

    /* JADX INFO: renamed from: X0 */
    public final int m20195X0(int width) {
        return m20124m0().m20085b(width);
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m20196Y() {
        return this.layoutDelegate.m20290F();
    }

    /* JADX INFO: renamed from: Y0 */
    public final int m20197Y0(int height) {
        return m20124m0().m20086c(height);
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m20198Z() {
        return this.layoutDelegate.m20291G();
    }

    /* JADX INFO: renamed from: Z0 */
    public final int m20199Z0(int width) {
        return m20124m0().m20087d(width);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // androidx.compose.p005ui.node.ComposeUiNode
    /* JADX INFO: renamed from: a */
    public void mo19962a(LayoutDirection layoutDirection) {
        if (this.layoutDirection != layoutDirection) {
            this.layoutDirection = layoutDirection;
            m20121h1();
            NodeChain nodeChain = this.nodes;
            int iM20631a = NodeKind.m20631a(4);
            if ((nodeChain.m20506i() & iM20631a) != 0) {
                for (Modifier.Node head = nodeChain.getHead(); head != null; head = head.getChild()) {
                    if ((head.getKindSet() & iM20631a) != 0) {
                        ?? M19990g = head;
                        ?? mutableVector = 0;
                        while (M19990g != 0) {
                            if (M19990g instanceof DrawModifierNode) {
                                DrawModifierNode drawModifierNode = (DrawModifierNode) M19990g;
                                if (drawModifierNode instanceof CacheDrawModifierNode) {
                                    ((CacheDrawModifierNode) drawModifierNode).mo17114m1();
                                }
                            } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                                Modifier.Node nodeM20002s2 = ((DelegatingNode) M19990g).getDelegate();
                                int i3 = 0;
                                M19990g = M19990g;
                                mutableVector = mutableVector;
                                while (nodeM20002s2 != null) {
                                    if ((nodeM20002s2.getKindSet() & iM20631a) != 0) {
                                        i3++;
                                        mutableVector = mutableVector;
                                        if (i3 == 1) {
                                            M19990g = nodeM20002s2;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (M19990g != 0) {
                                                mutableVector.m16059b(M19990g);
                                                M19990g = 0;
                                            }
                                            mutableVector.m16059b(nodeM20002s2);
                                        }
                                    }
                                    nodeM20002s2 = nodeM20002s2.getChild();
                                    M19990g = M19990g;
                                    mutableVector = mutableVector;
                                }
                                if (i3 == 1) {
                                }
                            }
                            M19990g = DelegatableNodeKt.m19990g(mutableVector);
                        }
                    }
                    if ((head.getAggregateChildKindSet() & iM20631a) == 0) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final LayoutNodeLayoutDelegate.LookaheadPassDelegate m20200a0() {
        return this.layoutDelegate.m20292H();
    }

    /* JADX INFO: renamed from: a1 */
    public final int m20201a1(int height) {
        return m20124m0().m20088e(height);
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    /* JADX INFO: renamed from: b */
    public void mo14895b() {
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            androidViewHolder.mo14895b();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.subcompositionsState;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.mo14895b();
        }
        NodeCoordinator wrapped = m20182Q().getWrapped();
        for (NodeCoordinator nodeCoordinatorM20220n0 = m20220n0(); !Intrinsics.m151739e(nodeCoordinatorM20220n0, wrapped) && nodeCoordinatorM20220n0 != null; nodeCoordinatorM20220n0 = nodeCoordinatorM20220n0.getWrapped()) {
            nodeCoordinatorM20220n0.m20588M2();
        }
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final LayoutNode getLookaheadRoot() {
        return this.lookaheadRoot;
    }

    /* JADX INFO: renamed from: b1 */
    public final int m20203b1(int width) {
        return m20124m0().m20089f(width);
    }

    @Override // androidx.compose.p005ui.node.ComposeUiNode
    /* JADX INFO: renamed from: c */
    public void mo19963c(Density density) {
        if (Intrinsics.m151739e(this.density, density)) {
            return;
        }
        this.density = density;
        m20121h1();
        for (Modifier.Node head = this.nodes.getHead(); head != null; head = head.getChild()) {
            if ((NodeKind.m20631a(16) & head.getKindSet()) != 0) {
                ((PointerInputModifierNode) head).mo3774A1();
            } else if (head instanceof CacheDrawModifierNode) {
                ((CacheDrawModifierNode) head).mo17114m1();
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final LayoutNodeDrawScope m20204c0() {
        return LayoutNodeKt.m20266b(this).getSharedDrawScope();
    }

    /* JADX INFO: renamed from: c1 */
    public final int m20205c1(int height) {
        return m20124m0().m20090g(height);
    }

    @Override // androidx.compose.p005ui.node.ComposeUiNode
    /* JADX INFO: renamed from: d */
    public void mo19964d(int i3) {
        this.compositeKeyHash = i3;
    }

    /* JADX INFO: renamed from: d0 */
    public final LayoutNodeLayoutDelegate.MeasurePassDelegate m20206d0() {
        return this.layoutDelegate.m20293I();
    }

    /* JADX INFO: renamed from: d1 */
    public final int m20207d1(int width) {
        return m20124m0().m20091h(width);
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    /* JADX INFO: renamed from: e */
    public void mo14896e() {
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            androidViewHolder.mo14896e();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.subcompositionsState;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.mo14896e();
        }
        this.isDeactivated = true;
        m20140z1();
        if (m20171L0()) {
            m20166J0();
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m20208e0() {
        return this.layoutDelegate.m20294J();
    }

    /* JADX INFO: renamed from: e1 */
    public final int m20209e1(int height) {
        return m20124m0().m20092i(height);
    }

    @Override // androidx.compose.p005ui.layout.Remeasurement
    /* JADX INFO: renamed from: f */
    public void mo19823f() {
        if (this.lookaheadRoot != null) {
            m20132t1(this, false, false, false, 5, null);
        } else {
            m20137x1(this, false, false, false, 5, null);
        }
        Constraints constraintsM20320y = this.layoutDelegate.m20320y();
        if (constraintsM20320y != null) {
            Owner owner = this.owner;
            if (owner != null) {
                owner.mo20687h(this, constraintsM20320y.getValue());
                return;
            }
            return;
        }
        Owner owner2 = this.owner;
        if (owner2 != null) {
            AbstractC1643d.m20759c(owner2, false, 1, null);
        }
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public MeasurePolicy getMeasurePolicy() {
        return this.measurePolicy;
    }

    /* JADX INFO: renamed from: f1 */
    public final void m20211f1(int from, int to, int count) {
        if (from == to) {
            return;
        }
        for (int i3 = 0; i3 < count; i3++) {
            this._foldedChildren.m20475a(from > to ? to + i3 : (to + count) - 2, (LayoutNode) this._foldedChildren.m20481g(from > to ? from + i3 : from));
        }
        m20215i1();
        m20117K0();
        m20157G0();
    }

    @Override // androidx.compose.p005ui.node.ComposeUiNode
    /* JADX INFO: renamed from: g */
    public void mo19965g(MeasurePolicy measurePolicy) {
        if (Intrinsics.m151739e(this.measurePolicy, measurePolicy)) {
            return;
        }
        this.measurePolicy = measurePolicy;
        IntrinsicsPolicy intrinsicsPolicy = this.intrinsicsPolicy;
        if (intrinsicsPolicy != null) {
            intrinsicsPolicy.m20093k(getMeasurePolicy());
        }
        m20157G0();
    }

    /* JADX INFO: renamed from: g0 */
    public final UsageByParent m20212g0() {
        return m20206d0().m20380m1();
    }

    @Override // androidx.compose.p005ui.layout.LayoutInfo
    public LayoutDirection getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // androidx.compose.p005ui.node.ComposeUiNode
    /* JADX INFO: renamed from: h */
    public void mo19966h(Modifier modifier) {
        if (!(!this.isVirtual || get_modifier() == Modifier.INSTANCE)) {
            InlineClassHelperKt.m19568a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (getIsDeactivated()) {
            InlineClassHelperKt.m19568a("modifier is updated when deactivated");
        }
        if (m20171L0()) {
            m20131t(modifier);
        } else {
            this.pendingModifier = modifier;
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final UsageByParent m20213h0() {
        UsageByParent usageByParentM20342g1;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = m20200a0();
        return (lookaheadPassDelegateM20200a0 == null || (usageByParentM20342g1 = lookaheadPassDelegateM20200a0.m20342g1()) == null) ? UsageByParent.NotUsed : usageByParentM20342g1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // androidx.compose.p005ui.node.ComposeUiNode
    /* JADX INFO: renamed from: i */
    public void mo19967i(CompositionLocalMap compositionLocalMap) {
        this.compositionLocalMap = compositionLocalMap;
        mo19963c((Density) compositionLocalMap.mo15178a(CompositionLocalsKt.m21159e()));
        mo19962a((LayoutDirection) compositionLocalMap.mo15178a(CompositionLocalsKt.m21165k()));
        mo19968j((ViewConfiguration) compositionLocalMap.mo15178a(CompositionLocalsKt.m21172r()));
        NodeChain nodeChain = this.nodes;
        int iM20631a = NodeKind.m20631a(32768);
        if ((nodeChain.m20506i() & iM20631a) != 0) {
            for (Modifier.Node head = nodeChain.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iM20631a) != 0) {
                    ?? M19990g = head;
                    ?? mutableVector = 0;
                    while (M19990g != 0) {
                        if (M19990g instanceof CompositionLocalConsumerModifierNode) {
                            Modifier.Node node = ((CompositionLocalConsumerModifierNode) M19990g).getNode();
                            if (node.getIsAttached()) {
                                NodeKindKt.m20640e(node);
                            } else {
                                node.m16964o2(true);
                            }
                        } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                            Modifier.Node nodeM20002s2 = ((DelegatingNode) M19990g).getDelegate();
                            int i3 = 0;
                            M19990g = M19990g;
                            mutableVector = mutableVector;
                            while (nodeM20002s2 != null) {
                                if ((nodeM20002s2.getKindSet() & iM20631a) != 0) {
                                    i3++;
                                    mutableVector = mutableVector;
                                    if (i3 == 1) {
                                        M19990g = nodeM20002s2;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                        }
                                        if (M19990g != 0) {
                                            mutableVector.m16059b(M19990g);
                                            M19990g = 0;
                                        }
                                        mutableVector.m16059b(nodeM20002s2);
                                    }
                                }
                                nodeM20002s2 = nodeM20002s2.getChild();
                                M19990g = M19990g;
                                mutableVector = mutableVector;
                            }
                            if (i3 == 1) {
                            }
                        }
                        M19990g = DelegatableNodeKt.m19990g(mutableVector);
                    }
                }
                if ((head.getAggregateChildKindSet() & iM20631a) == 0) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public Modifier get_modifier() {
        return this._modifier;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m20215i1() {
        if (!this.isVirtual) {
            this.zSortedChildrenInvalidated = true;
            return;
        }
        LayoutNode layoutNodeM20224p0 = m20224p0();
        if (layoutNodeM20224p0 != null) {
            layoutNodeM20224p0.m20215i1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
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
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // androidx.compose.p005ui.node.ComposeUiNode
    /* JADX INFO: renamed from: j */
    public void mo19968j(ViewConfiguration viewConfiguration) {
        if (Intrinsics.m151739e(this.viewConfiguration, viewConfiguration)) {
            return;
        }
        this.viewConfiguration = viewConfiguration;
        NodeChain nodeChain = this.nodes;
        int iM20631a = NodeKind.m20631a(16);
        if ((nodeChain.m20506i() & iM20631a) != 0) {
            for (Modifier.Node head = nodeChain.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iM20631a) != 0) {
                    ?? M19990g = head;
                    ?? mutableVector = 0;
                    while (M19990g != 0) {
                        if (M19990g instanceof PointerInputModifierNode) {
                            ((PointerInputModifierNode) M19990g).mo3783L1();
                        } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                            Modifier.Node nodeM20002s2 = ((DelegatingNode) M19990g).getDelegate();
                            int i3 = 0;
                            M19990g = M19990g;
                            mutableVector = mutableVector;
                            while (nodeM20002s2 != null) {
                                if ((nodeM20002s2.getKindSet() & iM20631a) != 0) {
                                    i3++;
                                    mutableVector = mutableVector;
                                    if (i3 == 1) {
                                        M19990g = nodeM20002s2;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                        }
                                        if (M19990g != 0) {
                                            mutableVector.m16059b(M19990g);
                                            M19990g = 0;
                                        }
                                        mutableVector.m16059b(nodeM20002s2);
                                    }
                                }
                                nodeM20002s2 = nodeM20002s2.getChild();
                                M19990g = M19990g;
                                mutableVector = mutableVector;
                            }
                            if (i3 == 1) {
                            }
                        }
                        M19990g = DelegatableNodeKt.m19990g(mutableVector);
                    }
                }
                if ((head.getAggregateChildKindSet() & iM20631a) == 0) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final boolean getNeedsOnPositionedDispatch() {
        return this.needsOnPositionedDispatch;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m20217j1(int x2, int y2) {
        Placeable.PlacementScope placementScope;
        NodeCoordinator nodeCoordinatorM20182Q;
        if (this.intrinsicsUsageByParent == UsageByParent.NotUsed) {
            m20135w();
        }
        LayoutNode layoutNodeM20224p0 = m20224p0();
        if (layoutNodeM20224p0 == null || (nodeCoordinatorM20182Q = layoutNodeM20224p0.m20182Q()) == null || (placementScope = nodeCoordinatorM20182Q.getPlacementScope()) == null) {
            placementScope = LayoutNodeKt.m20266b(this).getPlacementScope();
        }
        Placeable.PlacementScope.m19800m(placementScope, m20206d0(), x2, y2, 0.0f, 4, null);
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    /* JADX INFO: renamed from: k */
    public void mo14897k() {
        if (!m20171L0()) {
            InlineClassHelperKt.m19568a("onReuse is only expected on attached node");
        }
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            androidViewHolder.mo14897k();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.subcompositionsState;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.mo14897k();
        }
        if (getIsDeactivated()) {
            this.isDeactivated = false;
            m20166J0();
        } else {
            m20140z1();
        }
        m20167J1(SemanticsModifierKt.m21746b());
        this.nodes.m20521s();
        this.nodes.m20524y();
        m20240y1(this);
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public final NodeChain getNodes() {
        return this.nodes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // androidx.compose.ui.node.Owner.OnLayoutCompletedListener
    /* JADX INFO: renamed from: l */
    public void mo19944l() {
        NodeCoordinator nodeCoordinatorM20182Q = m20182Q();
        int iM20631a = NodeKind.m20631a(128);
        boolean zM20644i = NodeKindKt.m20644i(iM20631a);
        Modifier.Node nodeMo20070r2 = nodeCoordinatorM20182Q.mo20070r2();
        if (!zM20644i && (nodeMo20070r2 = nodeMo20070r2.getParent()) == null) {
            return;
        }
        for (Modifier.Node nodeM20575x2 = nodeCoordinatorM20182Q.m20575x2(zM20644i); nodeM20575x2 != null && (nodeM20575x2.getAggregateChildKindSet() & iM20631a) != 0; nodeM20575x2 = nodeM20575x2.getChild()) {
            if ((nodeM20575x2.getKindSet() & iM20631a) != 0) {
                ?? M19990g = nodeM20575x2;
                ?? mutableVector = 0;
                while (M19990g != 0) {
                    if (M19990g instanceof LayoutAwareModifierNode) {
                        ((LayoutAwareModifierNode) M19990g).mo4377n(m20182Q());
                    } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                        Modifier.Node nodeM20002s2 = ((DelegatingNode) M19990g).getDelegate();
                        int i3 = 0;
                        M19990g = M19990g;
                        mutableVector = mutableVector;
                        while (nodeM20002s2 != null) {
                            if ((nodeM20002s2.getKindSet() & iM20631a) != 0) {
                                i3++;
                                mutableVector = mutableVector;
                                if (i3 == 1) {
                                    M19990g = nodeM20002s2;
                                } else {
                                    if (mutableVector == 0) {
                                        mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                    }
                                    if (M19990g != 0) {
                                        mutableVector.m16059b(M19990g);
                                        M19990g = 0;
                                    }
                                    mutableVector.m16059b(nodeM20002s2);
                                }
                            }
                            nodeM20002s2 = nodeM20002s2.getChild();
                            M19990g = M19990g;
                            mutableVector = mutableVector;
                        }
                        if (i3 == 1) {
                        }
                    }
                    M19990g = DelegatableNodeKt.m19990g(mutableVector);
                }
            }
            if (nodeM20575x2 == nodeMo20070r2) {
                return;
            }
        }
    }

    @Override // androidx.compose.p005ui.node.OwnerScope
    /* JADX INFO: renamed from: l0 */
    public boolean mo19938l0() {
        return m20171L0();
    }

    /* JADX INFO: renamed from: l1 */
    public final boolean m20219l1(Constraints constraints) {
        if (constraints == null) {
            return false;
        }
        if (this.intrinsicsUsageByParent == UsageByParent.NotUsed) {
            m20235v();
        }
        return m20206d0().m20371N1(constraints.getValue());
    }

    /* JADX INFO: renamed from: n0 */
    public final NodeCoordinator m20220n0() {
        return this.nodes.getOuterCoordinator();
    }

    /* JADX INFO: renamed from: n1 */
    public final void m20221n1() {
        int iM20479e = this._foldedChildren.m20479e();
        while (true) {
            iM20479e--;
            if (-1 >= iM20479e) {
                this._foldedChildren.m20477c();
                return;
            }
            m20120g1((LayoutNode) this._foldedChildren.m20478d(iM20479e));
        }
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public final Owner getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m20223o1(int index, int count) {
        if (!(count >= 0)) {
            InlineClassHelperKt.m19568a("count (" + count + ") must be greater than 0");
        }
        int i3 = (count + index) - 1;
        if (index > i3) {
            return;
        }
        while (true) {
            m20120g1((LayoutNode) this._foldedChildren.m20478d(i3));
            if (i3 == index) {
                return;
            } else {
                i3--;
            }
        }
    }

    @Override // androidx.compose.p005ui.layout.LayoutInfo
    /* JADX INFO: renamed from: p */
    public boolean mo19670p() {
        return m20206d0().mo19931p();
    }

    /* JADX INFO: renamed from: p0 */
    public final LayoutNode m20224p0() {
        LayoutNode layoutNode = this._foldedParent;
        while (layoutNode != null && layoutNode.isVirtual) {
            layoutNode = layoutNode._foldedParent;
        }
        return layoutNode;
    }

    /* JADX INFO: renamed from: p1 */
    public final void m20225p1() {
        if (this.intrinsicsUsageByParent == UsageByParent.NotUsed) {
            m20135w();
        }
        m20206d0().m20372O1();
    }

    @Override // androidx.compose.p005ui.layout.LayoutInfo
    /* JADX INFO: renamed from: q */
    public LayoutCoordinates mo19671q() {
        return m20182Q();
    }

    /* JADX INFO: renamed from: q0 */
    public final int m20226q0() {
        return m20206d0().m20381n1();
    }

    /* JADX INFO: renamed from: q1 */
    public final void m20227q1(boolean forceRequest) {
        Owner owner;
        if (this.isVirtual || (owner = this.owner) == null) {
            return;
        }
        owner.mo20691s(this, true, forceRequest);
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public int getSemanticsId() {
        return this.semanticsId;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final LayoutNodeSubcompositionsState getSubcompositionsState() {
        return this.subcompositionsState;
    }

    /* JADX INFO: renamed from: s1 */
    public final void m20230s1(boolean forceRequest, boolean scheduleMeasureAndLayout, boolean invalidateIntrinsics) {
        if (!(this.lookaheadRoot != null)) {
            InlineClassHelperKt.m19569b("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
        }
        Owner owner = this.owner;
        if (owner == null || this.ignoreRemeasureRequests || this.isVirtual) {
            return;
        }
        owner.mo20689l(this, true, forceRequest, scheduleMeasureAndLayout);
        if (invalidateIntrinsics) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = m20200a0();
            Intrinsics.m151741g(lookaheadPassDelegateM20200a0);
            lookaheadPassDelegateM20200a0.m20345j1(forceRequest);
        }
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public ViewConfiguration getViewConfiguration() {
        return this.viewConfiguration;
    }

    public String toString() {
        return JvmActuals_jvmKt.m21308a(this, null) + " children: " + m20159H().size() + " measurePolicy: " + getMeasurePolicy();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX INFO: renamed from: u */
    public final void m20232u(Owner owner) {
        boolean z2;
        LayoutNode layoutNode;
        int i3 = 0;
        if (!(this.owner == null)) {
            InlineClassHelperKt.m19569b("Cannot attach " + this + " as it already is attached.  Tree: " + m20138y(this, 0, 1, null));
        }
        LayoutNode layoutNode2 = this._foldedParent;
        if (layoutNode2 == null) {
            z2 = true;
        } else if (Intrinsics.m151739e(layoutNode2 != null ? layoutNode2.owner : null, owner)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            StringBuilder sb = new StringBuilder();
            sb.append("Attaching to a different owner(");
            sb.append(owner);
            sb.append(") than the parent's owner(");
            LayoutNode layoutNodeM20224p0 = m20224p0();
            sb.append(layoutNodeM20224p0 != null ? layoutNodeM20224p0.owner : null);
            sb.append("). This tree: ");
            sb.append(m20138y(this, 0, 1, null));
            sb.append(" Parent tree: ");
            LayoutNode layoutNode3 = this._foldedParent;
            sb.append(layoutNode3 != null ? m20138y(layoutNode3, 0, 1, null) : null);
            InlineClassHelperKt.m19569b(sb.toString());
        }
        LayoutNode layoutNodeM20224p1 = m20224p0();
        if (layoutNodeM20224p1 == null) {
            m20206d0().m20375R1(true);
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = m20200a0();
            if (lookaheadPassDelegateM20200a0 != null) {
                lookaheadPassDelegateM20200a0.m20336L1(true);
            }
        }
        m20220n0().m20598Y2(layoutNodeM20224p1 != null ? layoutNodeM20224p1.m20182Q() : null);
        this.owner = owner;
        this.depth = (layoutNodeM20224p1 != null ? layoutNodeM20224p1.depth : -1) + 1;
        Modifier modifier = this.pendingModifier;
        if (modifier != null) {
            m20131t(modifier);
        }
        this.pendingModifier = null;
        if (this.nodes.m20520q(NodeKind.m20631a(8))) {
            m20166J0();
        }
        owner.mo20696x(this);
        if (this.isVirtualLookaheadRoot) {
            m20116F1(this);
        } else {
            LayoutNode layoutNode4 = this._foldedParent;
            if (layoutNode4 == null || (layoutNode = layoutNode4.lookaheadRoot) == null) {
                layoutNode = this.lookaheadRoot;
            }
            m20116F1(layoutNode);
            if (this.lookaheadRoot == null && this.nodes.m20520q(NodeKind.m20631a(512))) {
                m20116F1(this);
            }
        }
        if (!getIsDeactivated()) {
            this.nodes.m20521s();
        }
        MutableVector mutableVectorM20480f = this._foldedChildren.getVector();
        int iM16071n = mutableVectorM20480f.getSize();
        if (iM16071n > 0) {
            Object[] objArrM16070m = mutableVectorM20480f.getContent();
            do {
                ((LayoutNode) objArrM16070m[i3]).m20232u(owner);
                i3++;
            } while (i3 < iM16071n);
        }
        if (!getIsDeactivated()) {
            this.nodes.m20524y();
        }
        m20157G0();
        if (layoutNodeM20224p1 != null) {
            layoutNodeM20224p1.m20157G0();
        }
        NodeCoordinator wrapped = m20182Q().getWrapped();
        for (NodeCoordinator nodeCoordinatorM20220n0 = m20220n0(); !Intrinsics.m151739e(nodeCoordinatorM20220n0, wrapped) && nodeCoordinatorM20220n0 != null; nodeCoordinatorM20220n0 = nodeCoordinatorM20220n0.getWrapped()) {
            nodeCoordinatorM20220n0.m20584I2();
        }
        Function1 function1 = this.onAttach;
        if (function1 != null) {
            function1.invoke(owner);
        }
        this.layoutDelegate.m20311c0();
        if (getIsDeactivated()) {
            return;
        }
        m20115D0();
    }

    /* JADX INFO: renamed from: u0 */
    public int m20233u0() {
        return this.layoutDelegate.m20296L();
    }

    /* JADX INFO: renamed from: u1 */
    public final void m20234u1(boolean forceRequest) {
        Owner owner;
        if (this.isVirtual || (owner = this.owner) == null) {
            return;
        }
        AbstractC1643d.m20761e(owner, this, false, forceRequest, 2, null);
    }

    /* JADX INFO: renamed from: v */
    public final void m20235v() {
        this.previousIntrinsicsUsageByParent = this.intrinsicsUsageByParent;
        this.intrinsicsUsageByParent = UsageByParent.NotUsed;
        MutableVector mutableVectorM20238x0 = m20238x0();
        int iM16071n = mutableVectorM20238x0.getSize();
        if (iM16071n > 0) {
            Object[] objArrM16070m = mutableVectorM20238x0.getContent();
            int i3 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) objArrM16070m[i3];
                if (layoutNode.intrinsicsUsageByParent != UsageByParent.NotUsed) {
                    layoutNode.m20235v();
                }
                i3++;
            } while (i3 < iM16071n);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final MutableVector m20236w0() {
        if (this.zSortedChildrenInvalidated) {
            this._zSortedChildren.m16065h();
            MutableVector mutableVector = this._zSortedChildren;
            mutableVector.m16060c(mutableVector.getSize(), m20238x0());
            this._zSortedChildren.m16057A(f28334S);
            this.zSortedChildrenInvalidated = false;
        }
        return this._zSortedChildren;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m20237w1(boolean forceRequest, boolean scheduleMeasureAndLayout, boolean invalidateIntrinsics) {
        Owner owner;
        if (this.ignoreRemeasureRequests || this.isVirtual || (owner = this.owner) == null) {
            return;
        }
        AbstractC1643d.m20760d(owner, this, false, forceRequest, scheduleMeasureAndLayout, 2, null);
        if (invalidateIntrinsics) {
            m20206d0().m20383r1(forceRequest);
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final MutableVector m20238x0() {
        m20175M1();
        if (this.virtualChildrenCount == 0) {
            return this._foldedChildren.getVector();
        }
        MutableVector mutableVector = this._unfoldedChildren;
        Intrinsics.m151741g(mutableVector);
        return mutableVector;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m20239y0(long pointerPosition, HitTestResult hitTestResult, boolean isTouchEvent, boolean isInLayer) {
        m20220n0().m20578A2(NodeCoordinator.INSTANCE.m20620a(), NodeCoordinator.m20567g2(m20220n0(), pointerPosition, false, 2, null), hitTestResult, isTouchEvent, isInLayer);
    }

    /* JADX INFO: renamed from: y1 */
    public final void m20240y1(LayoutNode it) {
        if (WhenMappings.f28384a[it.m20194X().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + it.m20194X());
        }
        if (it.m20198Z()) {
            m20132t1(it, true, false, false, 6, null);
            return;
        }
        if (it.m20196Y()) {
            it.m20227q1(true);
        }
        if (it.m20208e0()) {
            m20137x1(it, true, false, false, 6, null);
        } else if (it.m20192W()) {
            it.m20234u1(true);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m20241z() {
        Owner owner = this.owner;
        if (owner == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot detach node that is already detached!  Tree: ");
            LayoutNode layoutNodeM20224p0 = m20224p0();
            sb.append(layoutNodeM20224p0 != null ? m20138y(layoutNodeM20224p0, 0, 1, null) : null);
            InlineClassHelperKt.m19570c(sb.toString());
            throw new KotlinNothingValueException();
        }
        LayoutNode layoutNodeM20224p1 = m20224p0();
        if (layoutNodeM20224p1 != null) {
            layoutNodeM20224p1.m20152E0();
            layoutNodeM20224p1.m20157G0();
            LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegateM20206d0 = m20206d0();
            UsageByParent usageByParent = UsageByParent.NotUsed;
            measurePassDelegateM20206d0.m20374Q1(usageByParent);
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = m20200a0();
            if (lookaheadPassDelegateM20200a0 != null) {
                lookaheadPassDelegateM20200a0.m20334E1(usageByParent);
            }
        }
        this.layoutDelegate.m20304V();
        Function1 function1 = this.onDetach;
        if (function1 != null) {
            function1.invoke(owner);
        }
        if (this.nodes.m20520q(NodeKind.m20631a(8))) {
            m20166J0();
        }
        this.nodes.m20525z();
        this.ignoreRemeasureRequests = true;
        MutableVector mutableVectorM20480f = this._foldedChildren.getVector();
        int iM16071n = mutableVectorM20480f.getSize();
        if (iM16071n > 0) {
            Object[] objArrM16070m = mutableVectorM20480f.getContent();
            int i3 = 0;
            do {
                ((LayoutNode) objArrM16070m[i3]).m20241z();
                i3++;
            } while (i3 < iM16071n);
        }
        this.ignoreRemeasureRequests = false;
        this.nodes.m20522t();
        owner.mo20697y(this);
        this.owner = null;
        m20116F1(null);
        this.depth = 0;
        m20206d0().m20369E1();
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a1 = m20200a0();
        if (lookaheadPassDelegateM20200a1 != null) {
            lookaheadPassDelegateM20200a1.m20348v1();
        }
    }
}
