package androidx.compose.p005ui.node;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.MutableRect;
import androidx.compose.p005ui.geometry.MutableRectKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Matrix;
import androidx.compose.p005ui.graphics.Paint;
import androidx.compose.p005ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.semantics.SemanticsConfiguration;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.json.C14207w8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u0000 ¦\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004§\u0002¨\u0002B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0010\u001a\u00020\t2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011JG\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\u00182\b\b\u0002\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J@\u0010/\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100JH\u00102\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2\u0006\u00101\u001a\u00020\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103JH\u00104\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2\u0006\u00101\u001a\u00020\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00103J\u0013\u00105\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b5\u00106J\"\u0010:\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00002\u0006\u00109\u001a\u000208H\u0002ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\"\u0010<\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00002\u0006\u00109\u001a\u000208H\u0002ø\u0001\u0000¢\u0006\u0004\b<\u0010;J*\u0010?\u001a\u00020)2\u0006\u00107\u001a\u00020\u00002\u0006\u0010=\u001a\u00020)2\u0006\u0010>\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@J'\u0010D\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00002\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020\tH\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010G\u001a\u00020\u00182\u0006\u0010F\u001a\u00020A2\u0006\u0010C\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010HJ\u001a\u0010I\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u001e\u0010K\u001a\u0004\u0018\u00010\u000b2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\t¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0018H\u0010¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0018H&¢\u0006\u0004\bQ\u0010PJ\u001f\u0010U\u001a\u00020\u00182\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020RH\u0014¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0018H\u0000¢\u0006\u0004\bW\u0010PJ\r\u0010X\u001a\u00020\u0018¢\u0006\u0004\bX\u0010PJ=\u0010Y\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u0019H\u0014ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ*\u0010\\\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\u001bH\u0014ø\u0001\u0000¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u00020\u0018¢\u0006\u0004\b^\u0010PJE\u0010_\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\u0010[\u001a\u0004\u0018\u00010\u001bø\u0001\u0000¢\u0006\u0004\b_\u0010\u001eJ\u001f\u0010`\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b`\u0010#J!\u0010a\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\ba\u0010#J\r\u0010b\u001a\u00020\u0018¢\u0006\u0004\bb\u0010PJ2\u0010d\u001a\u00020\u00182\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\b\u0002\u0010c\u001a\u00020\t¢\u0006\u0004\bd\u0010eJ8\u0010f\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\bf\u0010gJ:\u0010h\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\bh\u0010gJ\r\u0010j\u001a\u00020i¢\u0006\u0004\bj\u0010kJ\u001a\u0010m\u001a\u00020)2\u0006\u0010l\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\bm\u0010JJ\u001a\u0010o\u001a\u00020)2\u0006\u0010n\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\bo\u0010JJ\u001a\u0010q\u001a\u00020)2\u0006\u0010p\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\bq\u0010JJ\"\u0010t\u001a\u00020)2\u0006\u0010r\u001a\u00020\u00032\u0006\u0010s\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\bt\u0010uJ*\u0010v\u001a\u00020)2\u0006\u0010r\u001a\u00020\u00032\u0006\u0010s\u001a\u00020)2\u0006\u0010>\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\bv\u0010wJ\"\u0010x\u001a\u00020\u00182\u0006\u0010r\u001a\u00020\u00032\u0006\u00109\u001a\u000208H\u0016ø\u0001\u0000¢\u0006\u0004\bx\u0010yJ\u001a\u0010z\u001a\u00020\u00182\u0006\u00109\u001a\u000208H\u0016ø\u0001\u0000¢\u0006\u0004\bz\u0010{J\u001f\u0010|\u001a\u00020i2\u0006\u0010r\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\tH\u0016¢\u0006\u0004\b|\u0010}J\u001a\u0010~\u001a\u00020)2\u0006\u0010p\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b~\u0010JJ%\u0010\u007f\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)2\b\b\u0002\u0010>\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0005\b\u007f\u0010\u0080\u0001J'\u0010\u0081\u0001\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)2\b\b\u0002\u0010>\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0080\u0001J$\u0010\u0084\u0001\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0004¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u000f\u0010\u0086\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u0086\u0001\u0010PJ\u000f\u0010\u0087\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u0087\u0001\u0010PJ-\u0010\u0089\u0001\u001a\u00020\u00182\u0006\u0010F\u001a\u00020A2\u0006\u0010C\u001a\u00020\t2\t\b\u0002\u0010\u0088\u0001\u001a\u00020\tH\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001d\u0010\u008b\u0001\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0004ø\u0001\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001d\u0010\u008d\u0001\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0004ø\u0001\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008c\u0001J\u0011\u0010\u008e\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b\u008e\u0001\u0010PJ\u0011\u0010\u008f\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b\u008f\u0001\u0010PJ\u001b\u0010\u0091\u0001\u001a\u00020\u00002\u0007\u0010\u0090\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u000f\u0010\u0093\u0001\u001a\u00020\t¢\u0006\u0005\b\u0093\u0001\u0010NJ\u001f\u0010\u0096\u0001\u001a\u00030\u0094\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0004ø\u0001\u0000¢\u0006\u0005\b\u0096\u0001\u0010JJ'\u0010\u0097\u0001\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)2\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0004ø\u0001\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001e\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R&\u0010 \u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010z\u001a\u0005\b\u009e\u0001\u0010N\"\u0005\b\u009f\u0001\u0010&R%\u0010£\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\bv\u0010z\u001a\u0005\b¡\u0001\u0010N\"\u0005\b¢\u0001\u0010&R+\u0010ª\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R+\u0010®\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b«\u0001\u0010¥\u0001\u001a\u0006\b¬\u0001\u0010§\u0001\"\u0006\b\u00ad\u0001\u0010©\u0001R\u0018\u0010°\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¯\u0001\u0010zR\u0017\u0010±\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010zRN\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\u001a\u0010²\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00198\u0004@BX\u0084\u000e¢\u0006\u000f\n\u0005\b|\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010¹\u0001\u001a\u00030¶\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001a\u0010½\u0001\u001a\u00030º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u0019\u0010À\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001b\u0010Ã\u0001\u001a\u0005\u0018\u00010Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010Â\u0001R)\u0010È\u0001\u001a\u0012\u0012\u0005\u0012\u00030Å\u0001\u0012\u0004\u0012\u00020R\u0018\u00010Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R7\u0010\u0013\u001a\u00020\u00122\u0007\u0010²\u0001\u001a\u00020\u00128\u0016@TX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R1\u0010\u0015\u001a\u00020\u00142\u0007\u0010²\u0001\u001a\u00020\u00148\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\b¿\u0001\u0010¿\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R\u001b\u0010Õ\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001c\u0010Ù\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R3\u0010Þ\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00180Ú\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\bÛ\u0001\u0010Ü\u0001\u0012\u0005\bÝ\u0001\u0010PR\u001e\u0010á\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010à\u0001R'\u0010ã\u0001\u001a\u00020\t2\u0007\u0010²\u0001\u001a\u00020\t8\u0000@BX\u0080\u000e¢\u0006\r\n\u0004\bt\u0010z\u001a\u0005\bâ\u0001\u0010NR/\u0010[\u001a\u0005\u0018\u00010ä\u00012\n\u0010²\u0001\u001a\u0005\u0018\u00010ä\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0018\u0010î\u0001\u001a\u00030ë\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bì\u0001\u0010í\u0001R\u0017\u0010ñ\u0001\u001a\u00020\u000b8&X¦\u0004¢\u0006\b\u001a\u0006\bï\u0001\u0010ð\u0001R\u0018\u0010ô\u0001\u001a\u00030º\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bò\u0001\u0010ó\u0001R\u0017\u0010ö\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\bõ\u0001\u0010Ð\u0001R\u0017\u0010ø\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\b÷\u0001\u0010Ð\u0001R\u0019\u0010û\u0001\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bù\u0001\u0010ú\u0001R\u0017\u0010þ\u0001\u001a\u00020\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bü\u0001\u0010ý\u0001R\u001b\u0010\u0081\u0002\u001a\u00030ÿ\u00018Fø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b\u0080\u0002\u0010Ì\u0001R\u0018\u0010\u0085\u0002\u001a\u00030\u0082\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0019\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0086\u0002\u0010ú\u0001R\u0016\u0010\u0089\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0002\u0010NR\u0016\u0010\u008b\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008a\u0002\u0010NR,\u0010\u0091\u0002\u001a\u00030Á\u00012\b\u0010\u008c\u0002\u001a\u00030Á\u00018P@PX\u0090\u000e¢\u0006\u0010\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002\"\u0006\b\u008f\u0002\u0010\u0090\u0002R0\u0010\u0097\u0002\u001a\u0005\u0018\u00010\u0092\u00022\n\u0010²\u0001\u001a\u0005\u0018\u00010\u0092\u00028&@dX¦\u000e¢\u0006\u0010\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002\"\u0006\b\u0095\u0002\u0010\u0096\u0002R\u001a\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0098\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010\u0099\u0002R\u0016\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\b\u001a\u0006\b¾\u0001\u0010ý\u0001R\u0016\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\b\u001a\u0006\bé\u0001\u0010ý\u0001R\u0017\u0010\u009f\u0002\u001a\u00020A8DX\u0084\u0004¢\u0006\b\u001a\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001e\u0010¢\u0002\u001a\u00030 \u00028@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b¡\u0002\u0010Ì\u0001R\u0016\u0010¤\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b£\u0002\u0010NR\u001b\u0010\u0095\u0001\u001a\u00030\u0094\u00018Fø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b¥\u0002\u0010Ì\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006©\u0002"}, m150671d2 = {"Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/node/OwnerScope;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "", "includeTail", "Landroidx/compose/ui/Modifier$Node;", "x2", "(Z)Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/NodeKind;", "type", "v2", "(I)Z", "Landroidx/compose/ui/unit/IntOffset;", C14170v8.h.f104147L, "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "explicitLayer", "O2", "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "graphicsLayer", "c2", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "invokeOnLayoutChange", "j3", "(Z)V", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "hitTestSource", "Landroidx/compose/ui/geometry/Offset;", "pointerPosition", "Landroidx/compose/ui/node/HitTestResult;", "hitTestResult", "isTouchEvent", "isInLayer", "y2", "(Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "distanceFromEdge", "z2", "(Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZF)V", "a3", "b3", "(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/node/NodeCoordinator;", "ancestor", "Landroidx/compose/ui/graphics/Matrix;", "matrix", "g3", "(Landroidx/compose/ui/node/NodeCoordinator;[F)V", "f3", "offset", "includeMotionFrameOfReference", "X1", "(Landroidx/compose/ui/node/NodeCoordinator;JZ)J", "Landroidx/compose/ui/geometry/MutableRect;", "rect", "clipBounds", "W1", "(Landroidx/compose/ui/node/NodeCoordinator;Landroidx/compose/ui/geometry/MutableRect;Z)V", "bounds", "h2", "(Landroidx/compose/ui/geometry/MutableRect;Z)V", "F2", "(J)J", "w2", "(I)Landroidx/compose/ui/Modifier$Node;", "E2", "()Z", "x1", "()V", "d2", "", "width", "height", "J2", "(II)V", "G2", "K2", "K0", "(JFLkotlin/jvm/functions/Function1;)V", "layer", "I0", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "S2", "P2", "a2", "N2", "L2", "forceUpdateLayerParameters", "h3", "(Lkotlin/jvm/functions/Function1;Z)V", "A2", "(Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "B2", "Landroidx/compose/ui/geometry/Rect;", "e3", "()Landroidx/compose/ui/geometry/Rect;", "relativeToScreen", "m", "relativeToWindow", "Q", "relativeToLocal", "x", "sourceCoordinates", "relativeToSource", "K", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "t", "(Landroidx/compose/ui/layout/LayoutCoordinates;JZ)J", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Landroidx/compose/ui/layout/LayoutCoordinates;[F)V", "Z", "([F)V", "y", "(Landroidx/compose/ui/layout/LayoutCoordinates;Z)Landroidx/compose/ui/geometry/Rect;", "C", "c3", "(JZ)J", "f2", "Landroidx/compose/ui/graphics/Paint;", "paint", "b2", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Paint;)V", "I2", "M2", "clipToMinimumTouchTargetSize", "Q2", "(Landroidx/compose/ui/geometry/MutableRect;ZZ)V", "l3", "(J)Z", "D2", "C2", "H2", "other", "e2", "(Landroidx/compose/ui/node/NodeCoordinator;)Landroidx/compose/ui/node/NodeCoordinator;", "Z2", "Landroidx/compose/ui/geometry/Size;", "minimumTouchTargetSize", "Y1", "Z1", "(JJ)F", "r", "Landroidx/compose/ui/node/LayoutNode;", "F0", "()Landroidx/compose/ui/node/LayoutNode;", "s", "getForcePlaceWithLookaheadOffset$ui_release", "U2", "forcePlaceWithLookaheadOffset", "j2", "T2", "forceMeasureWithLookaheadConstraints", "u", "Landroidx/compose/ui/node/NodeCoordinator;", "s2", "()Landroidx/compose/ui/node/NodeCoordinator;", "X2", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "wrapped", "v", "t2", "Y2", "wrappedBy", "w", "released", "isClipping", "<set-?>", "Lkotlin/jvm/functions/Function1;", "getLayerBlock", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/unit/Density;", "z", "Landroidx/compose/ui/unit/Density;", "layerDensity", "Landroidx/compose/ui/unit/LayoutDirection;", "A", "Landroidx/compose/ui/unit/LayoutDirection;", "layerLayoutDirection", "B", "F", "lastLayerAlpha", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureResult;", "_measureResult", "", "Landroidx/compose/ui/layout/AlignmentLine;", "D", "Ljava/util/Map;", "oldAlignmentLines", "E", "J", "m1", "()J", "W2", "(J)V", "u2", "()F", "setZIndex", "(F)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Landroidx/compose/ui/geometry/MutableRect;", "_rectCache", "Landroidx/compose/ui/node/LayerPositionalProperties;", "H", "Landroidx/compose/ui/node/LayerPositionalProperties;", "layerPositionalProperties", "Lkotlin/Function2;", "I", "Lkotlin/jvm/functions/Function2;", "getDrawBlock$annotations", "drawBlock", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "invalidateParentLayer", "k2", "lastLayerDrawingWasSkipped", "Landroidx/compose/ui/node/OwnedLayer;", "L", "Landroidx/compose/ui/node/OwnedLayer;", "m2", "()Landroidx/compose/ui/node/OwnedLayer;", "M", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "Landroidx/compose/ui/node/OwnerSnapshotObserver;", "q2", "()Landroidx/compose/ui/node/OwnerSnapshotObserver;", "snapshotObserver", "r2", "()Landroidx/compose/ui/Modifier$Node;", "tail", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "getDensity", "density", "C1", "fontScale", "i1", "()Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "parent", "Z0", "()Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "Landroidx/compose/ui/unit/IntSize;", "a", "size", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "i2", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "alignmentLinesOwner", "Y0", "child", "e1", "hasMeasureResult", "P", "isAttached", "value", "g1", "()Landroidx/compose/ui/layout/MeasureResult;", "V2", "(Landroidx/compose/ui/layout/MeasureResult;)V", "measureResult", "Landroidx/compose/ui/node/LookaheadDelegate;", "n2", "()Landroidx/compose/ui/node/LookaheadDelegate;", "setLookaheadDelegate", "(Landroidx/compose/ui/node/LookaheadDelegate;)V", "lookaheadDelegate", "", "()Ljava/lang/Object;", "parentData", "parentLayoutCoordinates", "parentCoordinates", "p2", "()Landroidx/compose/ui/geometry/MutableRect;", "rectCache", "Landroidx/compose/ui/unit/Constraints;", "l2", "lastMeasurementConstraints", "l0", "isValidOwnerScope", "o2", "N", "Companion", "HitTestSource", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class NodeCoordinator extends LookaheadCapablePlaceable implements Measurable, LayoutCoordinates, OwnerScope {

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: O */
    private static final Function1 f28554O = new Function1<NodeCoordinator, Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayerParams$1
        /* JADX INFO: renamed from: b */
        public final void m20627b(NodeCoordinator nodeCoordinator) {
            if (nodeCoordinator.mo19938l0()) {
                LayerPositionalProperties layerPositionalProperties = nodeCoordinator.layerPositionalProperties;
                if (layerPositionalProperties == null) {
                    NodeCoordinator.m20572k3(nodeCoordinator, false, 1, null);
                    return;
                }
                NodeCoordinator.f28557R.m20095b(layerPositionalProperties);
                NodeCoordinator.m20572k3(nodeCoordinator, false, 1, null);
                if (NodeCoordinator.f28557R.m20096c(layerPositionalProperties)) {
                    return;
                }
                LayoutNode layoutNode = nodeCoordinator.getLayoutNode();
                LayoutNodeLayoutDelegate layoutDelegate = layoutNode.getLayoutDelegate();
                if (layoutDelegate.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
                    if (layoutDelegate.getCoordinatesAccessedDuringModifierPlacement() || layoutDelegate.getCoordinatesAccessedDuringPlacement()) {
                        LayoutNode.m20134v1(layoutNode, false, 1, null);
                    }
                    layoutDelegate.getMeasurePassDelegate().m20387y1();
                }
                Owner owner = layoutNode.getOwner();
                if (owner != null) {
                    owner.mo20683c(layoutNode);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20627b((NodeCoordinator) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: P */
    private static final Function1 f28555P = new Function1<NodeCoordinator, Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayer$1
        /* JADX INFO: renamed from: b */
        public final void m20626b(NodeCoordinator nodeCoordinator) {
            OwnedLayer layer = nodeCoordinator.getLayer();
            if (layer != null) {
                layer.invalidate();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20626b((NodeCoordinator) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: Q */
    private static final ReusableGraphicsLayerScope f28556Q = new ReusableGraphicsLayerScope();

    /* JADX INFO: renamed from: R */
    private static final LayerPositionalProperties f28557R = new LayerPositionalProperties();

    /* JADX INFO: renamed from: S */
    private static final float[] f28558S = Matrix.m17995c(null, 1, null);

    /* JADX INFO: renamed from: T */
    private static final HitTestSource f28559T = new HitTestSource() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$PointerInputSource$1
        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        /* JADX INFO: renamed from: a */
        public int mo20622a() {
            return NodeKind.m20631a(16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [androidx.compose.ui.Modifier$Node] */
        /* JADX WARN: Type inference failed for: r10v1, types: [androidx.compose.ui.Modifier$Node] */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [androidx.compose.ui.Modifier$Node] */
        /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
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
        /* JADX WARN: Type inference failed for: r5v4 */
        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        /* JADX INFO: renamed from: b */
        public boolean mo20623b(Modifier.Node node) {
            int iM20631a = NodeKind.m20631a(16);
            ?? mutableVector = 0;
            while (node != 0) {
                if (node instanceof PointerInputModifierNode) {
                    if (((PointerInputModifierNode) node).mo3791W()) {
                        return true;
                    }
                } else if ((node.getKindSet() & iM20631a) != 0 && (node instanceof DelegatingNode)) {
                    Modifier.Node delegate = ((DelegatingNode) node).getDelegate();
                    int i3 = 0;
                    mutableVector = mutableVector;
                    node = node;
                    while (delegate != null) {
                        if ((delegate.getKindSet() & iM20631a) != 0) {
                            i3++;
                            mutableVector = mutableVector;
                            if (i3 == 1) {
                                node = delegate;
                            } else {
                                if (mutableVector == 0) {
                                    mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                }
                                if (node != 0) {
                                    mutableVector.m16059b(node);
                                    node = 0;
                                }
                                mutableVector.m16059b(delegate);
                            }
                        }
                        delegate = delegate.getChild();
                        mutableVector = mutableVector;
                        node = node;
                    }
                    if (i3 == 1) {
                    }
                }
                node = DelegatableNodeKt.m19990g(mutableVector);
            }
            return false;
        }

        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        /* JADX INFO: renamed from: c */
        public void mo20624c(LayoutNode layoutNode, long pointerPosition, HitTestResult hitTestResult, boolean isTouchEvent, boolean isInLayer) {
            layoutNode.m20239y0(pointerPosition, hitTestResult, isTouchEvent, isInLayer);
        }

        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        /* JADX INFO: renamed from: d */
        public boolean mo20625d(LayoutNode parentLayoutNode) {
            return true;
        }
    };

    /* JADX INFO: renamed from: U */
    private static final HitTestSource f28560U = new HitTestSource() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$SemanticsSource$1
        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        /* JADX INFO: renamed from: a */
        public int mo20622a() {
            return NodeKind.m20631a(8);
        }

        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        /* JADX INFO: renamed from: b */
        public boolean mo20623b(Modifier.Node node) {
            return false;
        }

        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        /* JADX INFO: renamed from: c */
        public void mo20624c(LayoutNode layoutNode, long pointerPosition, HitTestResult hitTestResult, boolean isTouchEvent, boolean isInLayer) {
            layoutNode.m20142A0(pointerPosition, hitTestResult, isTouchEvent, isInLayer);
        }

        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        /* JADX INFO: renamed from: d */
        public boolean mo20625d(LayoutNode parentLayoutNode) {
            SemanticsConfiguration semanticsConfigurationM20162I = parentLayoutNode.m20162I();
            boolean z2 = false;
            if (semanticsConfigurationM20162I != null && semanticsConfigurationM20162I.getIsClearingSemantics()) {
                z2 = true;
            }
            return !z2;
        }
    };

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private MeasureResult _measureResult;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private Map oldAlignmentLines;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private float zIndex;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private MutableRect _rectCache;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private LayerPositionalProperties layerPositionalProperties;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private boolean lastLayerDrawingWasSkipped;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private OwnedLayer layer;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private GraphicsLayer explicitLayer;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final LayoutNode layoutNode;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean forcePlaceWithLookaheadOffset;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean forceMeasureWithLookaheadConstraints;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private NodeCoordinator wrapped;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private NodeCoordinator wrappedBy;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private boolean released;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean isClipping;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private Function1 layerBlock;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Density layerDensity = getLayoutNode().getDensity();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private LayoutDirection layerLayoutDirection = getLayoutNode().getLayoutDirection();

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private float lastLayerAlpha = 0.8f;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private long position = IntOffset.INSTANCE.m23609a();

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final Function2 drawBlock = new Function2<Canvas, GraphicsLayer, Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$drawBlock$1
        {
            super(2);
        }

        /* JADX INFO: renamed from: b */
        public final void m20628b(final Canvas canvas, final GraphicsLayer graphicsLayer) {
            if (!this.f28585g.getLayoutNode().mo19670p()) {
                this.f28585g.lastLayerDrawingWasSkipped = true;
                return;
            }
            OwnerSnapshotObserver ownerSnapshotObserverM20573q2 = this.f28585g.m20573q2();
            NodeCoordinator nodeCoordinator = this.f28585g;
            Function1 function1 = NodeCoordinator.f28555P;
            final NodeCoordinator nodeCoordinator2 = this.f28585g;
            ownerSnapshotObserverM20573q2.m20707i(nodeCoordinator, function1, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$drawBlock$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168258invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168258invoke() {
                    nodeCoordinator2.m20564c2(canvas, graphicsLayer);
                }
            });
            this.f28585g.lastLayerDrawingWasSkipped = false;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m20628b((Canvas) obj, (GraphicsLayer) obj2);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final Function0 invalidateParentLayer = new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$invalidateParentLayer$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m168261invoke();
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m168261invoke() {
            NodeCoordinator wrappedBy = this.f28604g.getWrappedBy();
            if (wrappedBy != null) {
                wrappedBy.m20579C2();
            }
        }
    };

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/ui/node/NodeCoordinator$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "PointerInputSource", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "a", "()Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "SemanticsSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "ExpectAttachedLayoutCoordinates", "Ljava/lang/String;", "UnmeasuredError", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "graphicsLayerScope", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Lkotlin/Function1;", "Landroidx/compose/ui/node/NodeCoordinator;", "", "onCommitAffectingLayer", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingLayerParams", "Landroidx/compose/ui/node/LayerPositionalProperties;", "tmpLayerPositionalProperties", "Landroidx/compose/ui/node/LayerPositionalProperties;", "Landroidx/compose/ui/graphics/Matrix;", "tmpMatrix", "[F", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final HitTestSource m20620a() {
            return NodeCoordinator.f28559T;
        }

        /* JADX INFO: renamed from: b */
        public final HitTestSource m20621b() {
            return NodeCoordinator.f28560U;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ:\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H&ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017ø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "", "Landroidx/compose/ui/node/NodeKind;", "a", "()I", "Landroidx/compose/ui/Modifier$Node;", "node", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier$Node;)Z", "Landroidx/compose/ui/node/LayoutNode;", "parentLayoutNode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/node/LayoutNode;)Z", "layoutNode", "Landroidx/compose/ui/geometry/Offset;", "pointerPosition", "Landroidx/compose/ui/node/HitTestResult;", "hitTestResult", "isTouchEvent", "isInLayer", "", "c", "(Landroidx/compose/ui/node/LayoutNode;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface HitTestSource {
        /* JADX INFO: renamed from: a */
        int mo20622a();

        /* JADX INFO: renamed from: b */
        boolean mo20623b(Modifier.Node node);

        /* JADX INFO: renamed from: c */
        void mo20624c(LayoutNode layoutNode, long pointerPosition, HitTestResult hitTestResult, boolean isTouchEvent, boolean isInLayer);

        /* JADX INFO: renamed from: d */
        boolean mo20625d(LayoutNode parentLayoutNode);
    }

    public NodeCoordinator(LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
    }

    /* JADX INFO: renamed from: F2 */
    private final long m20545F2(long pointerPosition) {
        float fM17462m = Offset.m17462m(pointerPosition);
        float fMax = Math.max(0.0f, fM17462m < 0.0f ? -fM17462m : fM17462m - mo19791x0());
        float fM17463n = Offset.m17463n(pointerPosition);
        return OffsetKt.m17475a(fMax, Math.max(0.0f, fM17463n < 0.0f ? -fM17463n : fM17463n - mo19789u0()));
    }

    /* JADX INFO: renamed from: O2 */
    private final void m20551O2(long position, float zIndex, Function1 layerBlock, GraphicsLayer explicitLayer) {
        if (explicitLayer != null) {
            if (!(layerBlock == null)) {
                InlineClassHelperKt.m19568a("both ways to create layers shouldn't be used together");
            }
            if (this.explicitLayer != explicitLayer) {
                this.explicitLayer = null;
                m20570i3(this, null, false, 2, null);
                this.explicitLayer = explicitLayer;
            }
            if (this.layer == null) {
                OwnedLayer ownedLayerMo20686f = LayoutNodeKt.m20266b(getLayoutNode()).mo20686f(this.drawBlock, this.invalidateParentLayer, explicitLayer);
                ownedLayerMo20686f.mo20674f(getMeasuredSize());
                ownedLayerMo20686f.mo20678j(position);
                this.layer = ownedLayerMo20686f;
                getLayoutNode().m20148C1(true);
                this.invalidateParentLayer.invoke();
            }
        } else {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
                m20570i3(this, null, false, 2, null);
            }
            m20570i3(this, layerBlock, false, 2, null);
        }
        if (!IntOffset.m23600g(getPosition(), position)) {
            m20595W2(position);
            getLayoutNode().getLayoutDelegate().getMeasurePassDelegate().m20387y1();
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                ownedLayer.mo20678j(position);
            } else {
                NodeCoordinator nodeCoordinator = this.wrappedBy;
                if (nodeCoordinator != null) {
                    nodeCoordinator.m20579C2();
                }
            }
            m20414p1(this);
            Owner owner = getLayoutNode().getOwner();
            if (owner != null) {
                owner.mo20693u(getLayoutNode());
            }
        }
        this.zIndex = zIndex;
        if (getIsPlacingForAlignment()) {
            return;
        }
        m20405U0(mo20409g1());
    }

    /* JADX INFO: renamed from: R2 */
    public static /* synthetic */ void m20555R2(NodeCoordinator nodeCoordinator, MutableRect mutableRect, boolean z2, boolean z3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        nodeCoordinator.m20590Q2(mutableRect, z2, z3);
    }

    /* JADX INFO: renamed from: W1 */
    private final void m20560W1(NodeCoordinator ancestor, MutableRect rect, boolean clipBounds) {
        if (ancestor == this) {
            return;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            nodeCoordinator.m20560W1(ancestor, rect, clipBounds);
        }
        m20569h2(rect, clipBounds);
    }

    /* JADX INFO: renamed from: X1 */
    private final long m20561X1(NodeCoordinator ancestor, long offset, boolean includeMotionFrameOfReference) {
        if (ancestor == this) {
            return offset;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        return (nodeCoordinator == null || Intrinsics.m151739e(ancestor, nodeCoordinator)) ? m20606f2(offset, includeMotionFrameOfReference) : m20606f2(nodeCoordinator.m20561X1(ancestor, offset, includeMotionFrameOfReference), includeMotionFrameOfReference);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a3 */
    public final void m20562a3(final Modifier.Node node, final HitTestSource hitTestSource, final long j3, final HitTestResult hitTestResult, final boolean z2, final boolean z3, final float f3) {
        if (node == null) {
            mo20063B2(hitTestSource, j3, hitTestResult, z2, z3);
        } else if (hitTestSource.mo20623b(node)) {
            hitTestResult.m20041A(node, f3, z3, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$speculativeHit$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168262invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168262invoke() {
                    this.f28605g.m20562a3(NodeCoordinatorKt.m20630b(node, hitTestSource.mo20622a(), NodeKind.m20631a(2)), hitTestSource, j3, hitTestResult, z2, z3, f3);
                }
            });
        } else {
            m20562a3(NodeCoordinatorKt.m20630b(node, hitTestSource.mo20622a(), NodeKind.m20631a(2)), hitTestSource, j3, hitTestResult, z2, z3, f3);
        }
    }

    /* JADX INFO: renamed from: b3 */
    private final NodeCoordinator m20563b3(LayoutCoordinates layoutCoordinates) {
        NodeCoordinator nodeCoordinatorM19746b;
        LookaheadLayoutCoordinates lookaheadLayoutCoordinates = layoutCoordinates instanceof LookaheadLayoutCoordinates ? (LookaheadLayoutCoordinates) layoutCoordinates : null;
        if (lookaheadLayoutCoordinates != null && (nodeCoordinatorM19746b = lookaheadLayoutCoordinates.m19746b()) != null) {
            return nodeCoordinatorM19746b;
        }
        Intrinsics.m151742h(layoutCoordinates, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (NodeCoordinator) layoutCoordinates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c2 */
    public final void m20564c2(Canvas canvas, GraphicsLayer graphicsLayer) {
        Modifier.Node nodeM20619w2 = m20619w2(NodeKind.m20631a(4));
        if (nodeM20619w2 == null) {
            mo20064N2(canvas, graphicsLayer);
        } else {
            getLayoutNode().m20204c0().m20260m(canvas, IntSizeKt.m23646e(mo19651a()), this, nodeM20619w2, graphicsLayer);
        }
    }

    /* JADX INFO: renamed from: d3 */
    public static /* synthetic */ long m20565d3(NodeCoordinator nodeCoordinator, long j3, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return nodeCoordinator.m20603c3(j3, z2);
    }

    /* JADX INFO: renamed from: f3 */
    private final void m20566f3(NodeCoordinator ancestor, float[] matrix) {
        if (Intrinsics.m151739e(ancestor, this)) {
            return;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        Intrinsics.m151741g(nodeCoordinator);
        nodeCoordinator.m20566f3(ancestor, matrix);
        if (!IntOffset.m23600g(getPosition(), IntOffset.INSTANCE.m23609a())) {
            float[] fArr = f28558S;
            Matrix.m18000h(fArr);
            Matrix.m18009q(fArr, -IntOffset.m23601h(getPosition()), -IntOffset.m23602i(getPosition()), 0.0f, 4, null);
            Matrix.m18006n(matrix, fArr);
        }
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.mo20677i(matrix);
        }
    }

    /* JADX INFO: renamed from: g2 */
    public static /* synthetic */ long m20567g2(NodeCoordinator nodeCoordinator, long j3, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return nodeCoordinator.m20606f2(j3, z2);
    }

    /* JADX INFO: renamed from: g3 */
    private final void m20568g3(NodeCoordinator ancestor, float[] matrix) {
        NodeCoordinator nodeCoordinator = this;
        while (!Intrinsics.m151739e(nodeCoordinator, ancestor)) {
            OwnedLayer ownedLayer = nodeCoordinator.layer;
            if (ownedLayer != null) {
                ownedLayer.mo20671c(matrix);
            }
            long position = nodeCoordinator.getPosition();
            if (!IntOffset.m23600g(position, IntOffset.INSTANCE.m23609a())) {
                float[] fArr = f28558S;
                Matrix.m18000h(fArr);
                Matrix.m18009q(fArr, IntOffset.m23601h(position), IntOffset.m23602i(position), 0.0f, 4, null);
                Matrix.m18006n(matrix, fArr);
            }
            nodeCoordinator = nodeCoordinator.wrappedBy;
            Intrinsics.m151741g(nodeCoordinator);
        }
    }

    /* JADX INFO: renamed from: h2 */
    private final void m20569h2(MutableRect bounds, boolean clipBounds) {
        float fM23601h = IntOffset.m23601h(getPosition());
        bounds.m17446i(bounds.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String() - fM23601h);
        bounds.m17447j(bounds.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String() - fM23601h);
        float fM23602i = IntOffset.m23602i(getPosition());
        bounds.m17448k(bounds.getTop() - fM23602i);
        bounds.m17445h(bounds.getBottom() - fM23602i);
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.mo20672d(bounds, true);
            if (this.isClipping && clipBounds) {
                bounds.m17442e(0.0f, 0.0f, IntSize.m23637g(mo19651a()), IntSize.m23636f(mo19651a()));
                bounds.m17443f();
            }
        }
    }

    /* JADX INFO: renamed from: i3 */
    public static /* synthetic */ void m20570i3(NodeCoordinator nodeCoordinator, Function1 function1, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        nodeCoordinator.m20607h3(function1, z2);
    }

    /* JADX INFO: renamed from: j3 */
    private final void m20571j3(boolean invokeOnLayoutChange) {
        Owner owner;
        if (this.explicitLayer != null) {
            return;
        }
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer == null) {
            if (this.layerBlock == null) {
                return;
            }
            InlineClassHelperKt.m19569b("null layer with a non-null layerBlock");
            return;
        }
        final Function1 function1 = this.layerBlock;
        if (function1 == null) {
            InlineClassHelperKt.m19570c("updateLayerParameters requires a non-null layerBlock");
            throw new KotlinNothingValueException();
        }
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = f28556Q;
        reusableGraphicsLayerScope.m18099K();
        reusableGraphicsLayerScope.m18100M(getLayoutNode().getDensity());
        reusableGraphicsLayerScope.m18101O(getLayoutNode().getLayoutDirection());
        reusableGraphicsLayerScope.m18102P(IntSizeKt.m23646e(mo19651a()));
        m20573q2().m20707i(this, f28554O, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$updateLayerParameters$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168263invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168263invoke() {
                function1.invoke(NodeCoordinator.f28556Q);
                NodeCoordinator.f28556Q.m18103Q();
            }
        });
        LayerPositionalProperties layerPositionalProperties = this.layerPositionalProperties;
        if (layerPositionalProperties == null) {
            layerPositionalProperties = new LayerPositionalProperties();
            this.layerPositionalProperties = layerPositionalProperties;
        }
        layerPositionalProperties.m20094a(reusableGraphicsLayerScope);
        ownedLayer.mo20676h(reusableGraphicsLayerScope);
        this.isClipping = reusableGraphicsLayerScope.getClip();
        this.lastLayerAlpha = reusableGraphicsLayerScope.getAlpha();
        if (!invokeOnLayoutChange || (owner = getLayoutNode().getOwner()) == null) {
            return;
        }
        owner.mo20693u(getLayoutNode());
    }

    /* JADX INFO: renamed from: k3 */
    static /* synthetic */ void m20572k3(NodeCoordinator nodeCoordinator, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerParameters");
        }
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        nodeCoordinator.m20571j3(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q2 */
    public final OwnerSnapshotObserver m20573q2() {
        return LayoutNodeKt.m20266b(getLayoutNode()).getSnapshotObserver();
    }

    /* JADX INFO: renamed from: v2 */
    private final boolean m20574v2(int type) {
        Modifier.Node nodeM20575x2 = m20575x2(NodeKindKt.m20644i(type));
        return nodeM20575x2 != null && DelegatableNodeKt.m19988e(nodeM20575x2, type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x2 */
    public final Modifier.Node m20575x2(boolean includeTail) {
        Modifier.Node nodeMo20070r2;
        if (getLayoutNode().m20220n0() == this) {
            return getLayoutNode().getNodes().getHead();
        }
        if (includeTail) {
            NodeCoordinator nodeCoordinator = this.wrappedBy;
            if (nodeCoordinator != null && (nodeMo20070r2 = nodeCoordinator.mo20070r2()) != null) {
                return nodeMo20070r2.getChild();
            }
        } else {
            NodeCoordinator nodeCoordinator2 = this.wrappedBy;
            if (nodeCoordinator2 != null) {
                return nodeCoordinator2.mo20070r2();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y2 */
    public final void m20576y2(final Modifier.Node node, final HitTestSource hitTestSource, final long j3, final HitTestResult hitTestResult, final boolean z2, final boolean z3) {
        if (node == null) {
            mo20063B2(hitTestSource, j3, hitTestResult, z2, z3);
        } else {
            hitTestResult.m20048p(node, z3, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$hit$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168259invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168259invoke() {
                    this.f28589g.m20576y2(NodeCoordinatorKt.m20630b(node, hitTestSource.mo20622a(), NodeKind.m20631a(2)), hitTestSource, j3, hitTestResult, z2, z3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z2 */
    public final void m20577z2(final Modifier.Node node, final HitTestSource hitTestSource, final long j3, final HitTestResult hitTestResult, final boolean z2, final boolean z3, final float f3) {
        if (node == null) {
            mo20063B2(hitTestSource, j3, hitTestResult, z2, z3);
        } else {
            hitTestResult.m20049u(node, f3, z3, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$hitNear$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168260invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168260invoke() {
                    this.f28596g.m20577z2(NodeCoordinatorKt.m20630b(node, hitTestSource.mo20622a(), NodeKind.m20631a(2)), hitTestSource, j3, hitTestResult, z2, z3, f3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: A2 */
    public final void m20578A2(HitTestSource hitTestSource, long pointerPosition, HitTestResult hitTestResult, boolean isTouchEvent, boolean isInLayer) {
        Modifier.Node nodeM20619w2 = m20619w2(hitTestSource.mo20622a());
        if (!m20612l3(pointerPosition)) {
            if (isTouchEvent) {
                float fM20599Z1 = m20599Z1(pointerPosition, m20614o2());
                if (Float.isInfinite(fM20599Z1) || Float.isNaN(fM20599Z1) || !hitTestResult.m20051x(fM20599Z1, false)) {
                    return;
                }
                m20577z2(nodeM20619w2, hitTestSource, pointerPosition, hitTestResult, isTouchEvent, false, fM20599Z1);
                return;
            }
            return;
        }
        if (nodeM20619w2 == null) {
            mo20063B2(hitTestSource, pointerPosition, hitTestResult, isTouchEvent, isInLayer);
            return;
        }
        if (m20580D2(pointerPosition)) {
            m20576y2(nodeM20619w2, hitTestSource, pointerPosition, hitTestResult, isTouchEvent, isInLayer);
            return;
        }
        float fM20599Z2 = !isTouchEvent ? Float.POSITIVE_INFINITY : m20599Z1(pointerPosition, m20614o2());
        if (!Float.isInfinite(fM20599Z2) && !Float.isNaN(fM20599Z2)) {
            if (hitTestResult.m20051x(fM20599Z2, isInLayer)) {
                m20577z2(nodeM20619w2, hitTestSource, pointerPosition, hitTestResult, isTouchEvent, isInLayer, fM20599Z2);
                return;
            }
        }
        m20562a3(nodeM20619w2, hitTestSource, pointerPosition, hitTestResult, isTouchEvent, isInLayer, fM20599Z2);
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: B */
    public final LayoutCoordinates mo19643B() {
        if (!mo19647P()) {
            InlineClassHelperKt.m19569b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        m20582G2();
        return getLayoutNode().m20220n0().wrappedBy;
    }

    /* JADX INFO: renamed from: B2 */
    public void mo20063B2(HitTestSource hitTestSource, long pointerPosition, HitTestResult hitTestResult, boolean isTouchEvent, boolean isInLayer) {
        NodeCoordinator nodeCoordinator = this.wrapped;
        if (nodeCoordinator != null) {
            nodeCoordinator.m20578A2(hitTestSource, m20567g2(nodeCoordinator, pointerPosition, false, 2, null), hitTestResult, isTouchEvent, isInLayer);
        }
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: C */
    public long mo19644C(long relativeToLocal) {
        if (!mo19647P()) {
            InlineClassHelperKt.m19569b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        m20582G2();
        long jM20565d3 = relativeToLocal;
        for (NodeCoordinator nodeCoordinator = this; nodeCoordinator != null; nodeCoordinator = nodeCoordinator.wrappedBy) {
            jM20565d3 = m20565d3(nodeCoordinator, jM20565d3, false, 2, null);
        }
        return jM20565d3;
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: C1 */
    public float getFontScale() {
        return getLayoutNode().getDensity().getFontScale();
    }

    /* JADX INFO: renamed from: C2 */
    public void m20579C2() {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
            return;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            nodeCoordinator.m20579C2();
        }
    }

    /* JADX INFO: renamed from: D2 */
    protected final boolean m20580D2(long pointerPosition) {
        float fM17462m = Offset.m17462m(pointerPosition);
        float fM17463n = Offset.m17463n(pointerPosition);
        return fM17462m >= 0.0f && fM17463n >= 0.0f && fM17462m < ((float) mo19791x0()) && fM17463n < ((float) mo19789u0());
    }

    /* JADX INFO: renamed from: E2 */
    public final boolean m20581E2() {
        if (this.layer != null && this.lastLayerAlpha <= 0.0f) {
            return true;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            return nodeCoordinator.m20581E2();
        }
        return false;
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable, androidx.compose.p005ui.node.MeasureScopeWithLayoutNode
    /* JADX INFO: renamed from: F0, reason: from getter */
    public LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    /* JADX INFO: renamed from: G2 */
    public final void m20582G2() {
        getLayoutNode().getLayoutDelegate().m20303S();
    }

    /* JADX INFO: renamed from: H2 */
    public void m20583H2() {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.p005ui.layout.Placeable
    /* JADX INFO: renamed from: I0 */
    public void mo19784I0(long position, float zIndex, GraphicsLayer layer) {
        if (!this.forcePlaceWithLookaheadOffset) {
            m20551O2(position, zIndex, null, layer);
            return;
        }
        LookaheadDelegate lookaheadDelegateMo20068n2 = getLookaheadDelegate();
        Intrinsics.m151741g(lookaheadDelegateMo20068n2);
        m20551O2(lookaheadDelegateMo20068n2.getPosition(), zIndex, null, layer);
    }

    /* JADX INFO: renamed from: I2 */
    public final void m20584I2() {
        m20607h3(this.layerBlock, true);
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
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
    /* JADX INFO: renamed from: J2 */
    protected void m20585J2(int width, int height) {
        NodeCoordinator nodeCoordinator;
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.mo20674f(IntSizeKt.m23642a(width, height));
        } else if (getLayoutNode().mo19670p() && (nodeCoordinator = this.wrappedBy) != null) {
            nodeCoordinator.m20579C2();
        }
        m19785L0(IntSizeKt.m23642a(width, height));
        if (this.layerBlock != null) {
            m20571j3(false);
        }
        int iM20631a = NodeKind.m20631a(4);
        boolean zM20644i = NodeKindKt.m20644i(iM20631a);
        Modifier.Node nodeMo20070r2 = mo20070r2();
        if (zM20644i || (nodeMo20070r2 = nodeMo20070r2.getParent()) != null) {
            for (Modifier.Node nodeM20575x2 = m20575x2(zM20644i); nodeM20575x2 != null && (nodeM20575x2.getAggregateChildKindSet() & iM20631a) != 0; nodeM20575x2 = nodeM20575x2.getChild()) {
                if ((nodeM20575x2.getKindSet() & iM20631a) != 0) {
                    ?? M19990g = nodeM20575x2;
                    ?? mutableVector = 0;
                    while (M19990g != 0) {
                        if (M19990g instanceof DrawModifierNode) {
                            ((DrawModifierNode) M19990g).mo2973w0();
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
                    break;
                }
            }
        }
        Owner owner = getLayoutNode().getOwner();
        if (owner != null) {
            owner.mo20693u(getLayoutNode());
        }
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: K */
    public long mo19645K(LayoutCoordinates sourceCoordinates, long relativeToSource) {
        return mo19653t(sourceCoordinates, relativeToSource, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.p005ui.layout.Placeable
    /* JADX INFO: renamed from: K0 */
    public void mo19639K0(long position, float zIndex, Function1 layerBlock) {
        if (!this.forcePlaceWithLookaheadOffset) {
            m20551O2(position, zIndex, layerBlock, null);
            return;
        }
        LookaheadDelegate lookaheadDelegateMo20068n2 = getLookaheadDelegate();
        Intrinsics.m151741g(lookaheadDelegateMo20068n2);
        m20551O2(lookaheadDelegateMo20068n2.getPosition(), zIndex, layerBlock, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    /* JADX INFO: renamed from: K2 */
    public final void m20586K2() {
        Modifier.Node parent;
        if (m20574v2(NodeKind.m20631a(128))) {
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot snapshotM16668d = companion.m16668d();
            Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
            Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
            try {
                int iM20631a = NodeKind.m20631a(128);
                boolean zM20644i = NodeKindKt.m20644i(iM20631a);
                if (!zM20644i) {
                    parent = mo20070r2().getParent();
                    if (parent == null) {
                    }
                    Unit unit = Unit.f175455a;
                }
                parent = mo20070r2();
                for (Modifier.Node nodeM20575x2 = m20575x2(zM20644i); nodeM20575x2 != null && (nodeM20575x2.getAggregateChildKindSet() & iM20631a) != 0; nodeM20575x2 = nodeM20575x2.getChild()) {
                    if ((nodeM20575x2.getKindSet() & iM20631a) != 0) {
                        ?? mutableVector = 0;
                        ?? M19990g = nodeM20575x2;
                        while (M19990g != 0) {
                            if (M19990g instanceof LayoutAwareModifierNode) {
                                ((LayoutAwareModifierNode) M19990g).mo4376C(getMeasuredSize());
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
                    if (nodeM20575x2 == parent) {
                        break;
                    }
                }
                Unit unit2 = Unit.f175455a;
            } finally {
                companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            }
        }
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
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX INFO: renamed from: L2 */
    public final void m20587L2() {
        int iM20631a = NodeKind.m20631a(128);
        boolean zM20644i = NodeKindKt.m20644i(iM20631a);
        Modifier.Node nodeMo20070r2 = mo20070r2();
        if (!zM20644i && (nodeMo20070r2 = nodeMo20070r2.getParent()) == null) {
            return;
        }
        for (Modifier.Node nodeM20575x2 = m20575x2(zM20644i); nodeM20575x2 != null && (nodeM20575x2.getAggregateChildKindSet() & iM20631a) != 0; nodeM20575x2 = nodeM20575x2.getChild()) {
            if ((nodeM20575x2.getKindSet() & iM20631a) != 0) {
                ?? M19990g = nodeM20575x2;
                ?? mutableVector = 0;
                while (M19990g != 0) {
                    if (M19990g instanceof LayoutAwareModifierNode) {
                        ((LayoutAwareModifierNode) M19990g).mo4377n(this);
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

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: M */
    public final LayoutCoordinates mo19646M() {
        if (!mo19647P()) {
            InlineClassHelperKt.m19569b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        m20582G2();
        return this.wrappedBy;
    }

    /* JADX INFO: renamed from: M2 */
    public final void m20588M2() {
        this.released = true;
        this.invalidateParentLayer.invoke();
        m20591S2();
    }

    /* JADX INFO: renamed from: N2 */
    public void mo20064N2(Canvas canvas, GraphicsLayer graphicsLayer) {
        NodeCoordinator nodeCoordinator = this.wrapped;
        if (nodeCoordinator != null) {
            nodeCoordinator.m20601a2(canvas, graphicsLayer);
        }
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: P */
    public boolean mo19647P() {
        return mo20070r2().getIsAttached();
    }

    /* JADX INFO: renamed from: P2 */
    public final void m20589P2(long position, float zIndex, Function1 layerBlock, GraphicsLayer layer) {
        m20551O2(IntOffset.m23605l(position, getApparentToRealOffset()), zIndex, layerBlock, layer);
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: Q */
    public long mo19648Q(long relativeToWindow) {
        if (!mo19647P()) {
            InlineClassHelperKt.m19569b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        LayoutCoordinates layoutCoordinatesM19659d = LayoutCoordinatesKt.m19659d(this);
        return mo19645K(layoutCoordinatesM19659d, Offset.m17466q(LayoutNodeKt.m20266b(getLayoutNode()).mo20688k(relativeToWindow), LayoutCoordinatesKt.m19660e(layoutCoordinatesM19659d)));
    }

    /* JADX INFO: renamed from: Q2 */
    public final void m20590Q2(MutableRect bounds, boolean clipBounds, boolean clipToMinimumTouchTargetSize) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            if (this.isClipping) {
                if (clipToMinimumTouchTargetSize) {
                    long jM20614o2 = m20614o2();
                    float fM17537i = Size.m17537i(jM20614o2) / 2.0f;
                    float fM17535g = Size.m17535g(jM20614o2) / 2.0f;
                    bounds.m17442e(-fM17537i, -fM17535g, IntSize.m23637g(mo19651a()) + fM17537i, IntSize.m23636f(mo19651a()) + fM17535g);
                } else if (clipBounds) {
                    bounds.m17442e(0.0f, 0.0f, IntSize.m23637g(mo19651a()), IntSize.m23636f(mo19651a()));
                }
                if (bounds.m17443f()) {
                    return;
                }
            }
            ownedLayer.mo20672d(bounds, false);
        }
        float fM23601h = IntOffset.m23601h(getPosition());
        bounds.m17446i(bounds.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String() + fM23601h);
        bounds.m17447j(bounds.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String() + fM23601h);
        float fM23602i = IntOffset.m23602i(getPosition());
        bounds.m17448k(bounds.getTop() + fM23602i);
        bounds.m17445h(bounds.getBottom() + fM23602i);
    }

    /* JADX INFO: renamed from: S2 */
    public final void m20591S2() {
        if (this.layer != null) {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
            }
            m20570i3(this, null, false, 2, null);
            LayoutNode.m20134v1(getLayoutNode(), false, 1, null);
        }
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: T */
    public void mo19649T(LayoutCoordinates sourceCoordinates, float[] matrix) {
        NodeCoordinator nodeCoordinatorM20563b3 = m20563b3(sourceCoordinates);
        nodeCoordinatorM20563b3.m20582G2();
        NodeCoordinator nodeCoordinatorM20604e2 = m20604e2(nodeCoordinatorM20563b3);
        Matrix.m18000h(matrix);
        nodeCoordinatorM20563b3.m20568g3(nodeCoordinatorM20604e2, matrix);
        m20566f3(nodeCoordinatorM20604e2, matrix);
    }

    /* JADX INFO: renamed from: T2 */
    public final void m20592T2(boolean z2) {
        this.forceMeasureWithLookaheadConstraints = z2;
    }

    /* JADX INFO: renamed from: U2 */
    public final void m20593U2(boolean z2) {
        this.forcePlaceWithLookaheadOffset = z2;
    }

    /* JADX INFO: renamed from: V2 */
    public void m20594V2(MeasureResult measureResult) {
        MeasureResult measureResult2 = this._measureResult;
        if (measureResult != measureResult2) {
            this._measureResult = measureResult;
            if (measureResult2 == null || measureResult.getWidth() != measureResult2.getWidth() || measureResult.getHeight() != measureResult2.getHeight()) {
                m20585J2(measureResult.getWidth(), measureResult.getHeight());
            }
            Map map = this.oldAlignmentLines;
            if (((map == null || map.isEmpty()) && measureResult.getAlignmentLines().isEmpty()) || Intrinsics.m151739e(measureResult.getAlignmentLines(), this.oldAlignmentLines)) {
                return;
            }
            m20608i2().getAlignmentLines().m19915m();
            Map linkedHashMap = this.oldAlignmentLines;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.oldAlignmentLines = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(measureResult.getAlignmentLines());
        }
    }

    /* JADX INFO: renamed from: W2 */
    protected void m20595W2(long j3) {
        this.position = j3;
    }

    /* JADX INFO: renamed from: X2 */
    public final void m20596X2(NodeCoordinator nodeCoordinator) {
        this.wrapped = nodeCoordinator;
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: Y0 */
    public LookaheadCapablePlaceable mo20406Y0() {
        return this.wrapped;
    }

    /* JADX INFO: renamed from: Y1 */
    protected final long m20597Y1(long minimumTouchTargetSize) {
        return SizeKt.m17544a(Math.max(0.0f, (Size.m17537i(minimumTouchTargetSize) - mo19791x0()) / 2.0f), Math.max(0.0f, (Size.m17535g(minimumTouchTargetSize) - mo19789u0()) / 2.0f));
    }

    /* JADX INFO: renamed from: Y2 */
    public final void m20598Y2(NodeCoordinator nodeCoordinator) {
        this.wrappedBy = nodeCoordinator;
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: Z */
    public void mo19650Z(float[] matrix) {
        Owner ownerM20266b = LayoutNodeKt.m20266b(getLayoutNode());
        m20568g3(m20563b3(LayoutCoordinatesKt.m19659d(this)), matrix);
        ownerM20266b.mo19485n(matrix);
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: Z0 */
    public LayoutCoordinates mo20407Z0() {
        return this;
    }

    /* JADX INFO: renamed from: Z1 */
    protected final float m20599Z1(long pointerPosition, long minimumTouchTargetSize) {
        if (mo19791x0() >= Size.m17537i(minimumTouchTargetSize) && mo19789u0() >= Size.m17535g(minimumTouchTargetSize)) {
            return Float.POSITIVE_INFINITY;
        }
        long jM20597Y1 = m20597Y1(minimumTouchTargetSize);
        float fM17537i = Size.m17537i(jM20597Y1);
        float fM17535g = Size.m17535g(jM20597Y1);
        long jM20545F2 = m20545F2(pointerPosition);
        if ((fM17537i > 0.0f || fM17535g > 0.0f) && Offset.m17462m(jM20545F2) <= fM17537i && Offset.m17463n(jM20545F2) <= fM17535g) {
            return Offset.m17461l(jM20545F2);
        }
        return Float.POSITIVE_INFINITY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX INFO: renamed from: Z2 */
    public final boolean m20600Z2() {
        Modifier.Node nodeM20575x2 = m20575x2(NodeKindKt.m20644i(NodeKind.m20631a(16)));
        if (nodeM20575x2 != null && nodeM20575x2.getIsAttached()) {
            int iM20631a = NodeKind.m20631a(16);
            if (!nodeM20575x2.getNode().getIsAttached()) {
                InlineClassHelperKt.m19569b("visitLocalDescendants called on an unattached node");
            }
            Modifier.Node node = nodeM20575x2.getNode();
            if ((node.getAggregateChildKindSet() & iM20631a) != 0) {
                while (node != null) {
                    if ((node.getKindSet() & iM20631a) != 0) {
                        ?? M19990g = node;
                        ?? mutableVector = 0;
                        while (M19990g != 0) {
                            if (M19990g instanceof PointerInputModifierNode) {
                                if (((PointerInputModifierNode) M19990g).mo3780J1()) {
                                    return true;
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
                    node = node.getChild();
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: a */
    public final long mo19651a() {
        return getMeasuredSize();
    }

    /* JADX INFO: renamed from: a2 */
    public final void m20601a2(Canvas canvas, GraphicsLayer graphicsLayer) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.mo20670b(canvas, graphicsLayer);
            return;
        }
        float fM23601h = IntOffset.m23601h(getPosition());
        float fM23602i = IntOffset.m23602i(getPosition());
        canvas.mo17554b(fM23601h, fM23602i);
        m20564c2(canvas, graphicsLayer);
        canvas.mo17554b(-fM23601h, -fM23602i);
    }

    /* JADX INFO: renamed from: b2 */
    protected final void m20602b2(Canvas canvas, Paint paint) {
        canvas.mo17563l(new Rect(0.5f, 0.5f, IntSize.m23637g(getMeasuredSize()) - 0.5f, IntSize.m23636f(getMeasuredSize()) - 0.5f), paint);
    }

    /* JADX INFO: renamed from: c3 */
    public long m20603c3(long position, boolean includeMotionFrameOfReference) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            position = ownedLayer.mo20673e(position, false);
        }
        return (includeMotionFrameOfReference || !getIsPlacedUnderMotionFrameOfReference()) ? IntOffsetKt.m23612c(position, getPosition()) : position;
    }

    /* JADX INFO: renamed from: d2 */
    public abstract void mo20066d2();

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: e1 */
    public boolean mo20408e1() {
        return this._measureResult != null;
    }

    /* JADX INFO: renamed from: e2 */
    public final NodeCoordinator m20604e2(NodeCoordinator other) {
        LayoutNode layoutNode = other.getLayoutNode();
        LayoutNode layoutNode2 = getLayoutNode();
        if (layoutNode == layoutNode2) {
            Modifier.Node nodeMo20070r2 = other.mo20070r2();
            Modifier.Node nodeMo20070r3 = mo20070r2();
            int iM20631a = NodeKind.m20631a(2);
            if (!nodeMo20070r3.getNode().getIsAttached()) {
                InlineClassHelperKt.m19569b("visitLocalAncestors called on an unattached node");
            }
            for (Modifier.Node parent = nodeMo20070r3.getNode().getParent(); parent != null; parent = parent.getParent()) {
                if ((parent.getKindSet() & iM20631a) != 0 && parent == nodeMo20070r2) {
                    return other;
                }
            }
            return this;
        }
        while (layoutNode.getDepth() > layoutNode2.getDepth()) {
            layoutNode = layoutNode.m20224p0();
            Intrinsics.m151741g(layoutNode);
        }
        while (layoutNode2.getDepth() > layoutNode.getDepth()) {
            layoutNode2 = layoutNode2.m20224p0();
            Intrinsics.m151741g(layoutNode2);
        }
        while (layoutNode != layoutNode2) {
            layoutNode = layoutNode.m20224p0();
            layoutNode2 = layoutNode2.m20224p0();
            if (layoutNode == null || layoutNode2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (layoutNode2 == getLayoutNode()) {
            return this;
        }
        return layoutNode == other.getLayoutNode() ? other : layoutNode.m20182Q();
    }

    /* JADX INFO: renamed from: e3 */
    public final Rect m20605e3() {
        if (!mo19647P()) {
            return Rect.INSTANCE.m17508a();
        }
        LayoutCoordinates layoutCoordinatesM19659d = LayoutCoordinatesKt.m19659d(this);
        MutableRect mutableRectM20615p2 = m20615p2();
        long jM20597Y1 = m20597Y1(m20614o2());
        mutableRectM20615p2.m17446i(-Size.m17537i(jM20597Y1));
        mutableRectM20615p2.m17448k(-Size.m17535g(jM20597Y1));
        mutableRectM20615p2.m17447j(mo19791x0() + Size.m17537i(jM20597Y1));
        mutableRectM20615p2.m17445h(mo19789u0() + Size.m17535g(jM20597Y1));
        NodeCoordinator nodeCoordinator = this;
        while (nodeCoordinator != layoutCoordinatesM19659d) {
            nodeCoordinator.m20590Q2(mutableRectM20615p2, false, true);
            if (mutableRectM20615p2.m17443f()) {
                return Rect.INSTANCE.m17508a();
            }
            nodeCoordinator = nodeCoordinator.wrappedBy;
            Intrinsics.m151741g(nodeCoordinator);
        }
        return MutableRectKt.m17449a(mutableRectM20615p2);
    }

    /* JADX INFO: renamed from: f2 */
    public long m20606f2(long position, boolean includeMotionFrameOfReference) {
        if (includeMotionFrameOfReference || !getIsPlacedUnderMotionFrameOfReference()) {
            position = IntOffsetKt.m23611b(position, getPosition());
        }
        OwnedLayer ownedLayer = this.layer;
        return ownedLayer != null ? ownedLayer.mo20673e(position, true) : position;
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: g1 */
    public MeasureResult mo20409g1() {
        MeasureResult measureResult = this._measureResult;
        if (measureResult != null) {
            return measureResult;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // androidx.compose.p005ui.unit.Density
    public float getDensity() {
        return getLayoutNode().getDensity().getDensity();
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
    public LayoutDirection getLayoutDirection() {
        return getLayoutNode().getLayoutDirection();
    }

    /* JADX INFO: renamed from: h3 */
    public final void m20607h3(Function1 layerBlock, boolean forceUpdateLayerParameters) {
        Owner owner;
        if (!(layerBlock == null || this.explicitLayer == null)) {
            InlineClassHelperKt.m19568a("layerBlock can't be provided when explicitLayer is provided");
        }
        LayoutNode layoutNode = getLayoutNode();
        boolean z2 = (!forceUpdateLayerParameters && this.layerBlock == layerBlock && Intrinsics.m151739e(this.layerDensity, layoutNode.getDensity()) && this.layerLayoutDirection == layoutNode.getLayoutDirection()) ? false : true;
        this.layerDensity = layoutNode.getDensity();
        this.layerLayoutDirection = layoutNode.getLayoutDirection();
        if (!layoutNode.m20171L0() || layerBlock == null) {
            this.layerBlock = null;
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                ownedLayer.destroy();
                layoutNode.m20148C1(true);
                this.invalidateParentLayer.invoke();
                if (mo19647P() && (owner = layoutNode.getOwner()) != null) {
                    owner.mo20693u(layoutNode);
                }
            }
            this.layer = null;
            this.lastLayerDrawingWasSkipped = false;
            return;
        }
        this.layerBlock = layerBlock;
        if (this.layer != null) {
            if (z2) {
                m20572k3(this, false, 1, null);
                return;
            }
            return;
        }
        OwnedLayer ownedLayerM20757a = AbstractC1643d.m20757a(LayoutNodeKt.m20266b(layoutNode), this.drawBlock, this.invalidateParentLayer, null, 4, null);
        ownedLayerM20757a.mo20674f(getMeasuredSize());
        ownedLayerM20757a.mo20678j(getPosition());
        this.layer = ownedLayerM20757a;
        m20572k3(this, false, 1, null);
        layoutNode.m20148C1(true);
        this.invalidateParentLayer.invoke();
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: i1 */
    public LookaheadCapablePlaceable mo20410i1() {
        return this.wrappedBy;
    }

    /* JADX INFO: renamed from: i2 */
    public AlignmentLinesOwner m20608i2() {
        return getLayoutNode().getLayoutDelegate().m20313r();
    }

    /* JADX INFO: renamed from: j2, reason: from getter */
    public final boolean getForceMeasureWithLookaheadConstraints() {
        return this.forceMeasureWithLookaheadConstraints;
    }

    /* JADX INFO: renamed from: k2, reason: from getter */
    public final boolean getLastLayerDrawingWasSkipped() {
        return this.lastLayerDrawingWasSkipped;
    }

    @Override // androidx.compose.p005ui.node.OwnerScope
    /* JADX INFO: renamed from: l0 */
    public boolean mo19938l0() {
        return (this.layer == null || this.released || !getLayoutNode().m20171L0()) ? false : true;
    }

    /* JADX INFO: renamed from: l2 */
    public final long m20611l2() {
        return getMeasurementConstraints();
    }

    /* JADX INFO: renamed from: l3 */
    protected final boolean m20612l3(long pointerPosition) {
        if (!OffsetKt.m17476b(pointerPosition)) {
            return false;
        }
        OwnedLayer ownedLayer = this.layer;
        return ownedLayer == null || !this.isClipping || ownedLayer.mo20675g(pointerPosition);
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: m */
    public long mo19652m(long relativeToScreen) {
        if (!mo19647P()) {
            InlineClassHelperKt.m19569b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return mo19645K(LayoutCoordinatesKt.m19659d(this), LayoutNodeKt.m20266b(getLayoutNode()).mo19484m(relativeToScreen));
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: m1, reason: from getter */
    public long getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: m2, reason: from getter */
    public final OwnedLayer getLayer() {
        return this.layer;
    }

    /* JADX INFO: renamed from: n2 */
    public abstract LookaheadDelegate getLookaheadDelegate();

    /* JADX INFO: renamed from: o2 */
    public final long m20614o2() {
        return this.layerDensity.mo4384G0(getLayoutNode().getViewConfiguration().mo20251g());
    }

    /* JADX INFO: renamed from: p2 */
    protected final MutableRect m20615p2() {
        MutableRect mutableRect = this._rectCache;
        if (mutableRect != null) {
            return mutableRect;
        }
        MutableRect mutableRect2 = new MutableRect(0.0f, 0.0f, 0.0f, 0.0f);
        this._rectCache = mutableRect2;
        return mutableRect2;
    }

    /* JADX INFO: renamed from: r2 */
    public abstract Modifier.Node mo20070r2();

    /* JADX INFO: renamed from: s2, reason: from getter */
    public final NodeCoordinator getWrapped() {
        return this.wrapped;
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: t */
    public long mo19653t(LayoutCoordinates sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference) {
        if (sourceCoordinates instanceof LookaheadLayoutCoordinates) {
            ((LookaheadLayoutCoordinates) sourceCoordinates).m19746b().m20582G2();
            return Offset.m17470u(sourceCoordinates.mo19653t(this, Offset.m17470u(relativeToSource), includeMotionFrameOfReference));
        }
        NodeCoordinator nodeCoordinatorM20563b3 = m20563b3(sourceCoordinates);
        nodeCoordinatorM20563b3.m20582G2();
        NodeCoordinator nodeCoordinatorM20604e2 = m20604e2(nodeCoordinatorM20563b3);
        while (nodeCoordinatorM20563b3 != nodeCoordinatorM20604e2) {
            relativeToSource = nodeCoordinatorM20563b3.m20603c3(relativeToSource, includeMotionFrameOfReference);
            nodeCoordinatorM20563b3 = nodeCoordinatorM20563b3.wrappedBy;
            Intrinsics.m151741g(nodeCoordinatorM20563b3);
        }
        return m20561X1(nodeCoordinatorM20604e2, relativeToSource, includeMotionFrameOfReference);
    }

    /* JADX INFO: renamed from: t2, reason: from getter */
    public final NodeCoordinator getWrappedBy() {
        return this.wrappedBy;
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // androidx.compose.p005ui.layout.Placeable, androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: v */
    public Object getParentData() {
        if (!getLayoutNode().getNodes().m20520q(NodeKind.m20631a(64))) {
            return null;
        }
        mo20070r2();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (Modifier.Node tail = getLayoutNode().getNodes().getTail(); tail != null; tail = tail.getParent()) {
            if ((NodeKind.m20631a(64) & tail.getKindSet()) != 0) {
                int iM20631a = NodeKind.m20631a(64);
                ?? mutableVector = 0;
                ?? M19990g = tail;
                while (M19990g != 0) {
                    if (M19990g instanceof ParentDataModifierNode) {
                        objectRef.f175969b = ((ParentDataModifierNode) M19990g).mo5072x(getLayoutNode().getDensity(), objectRef.f175969b);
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
        }
        return objectRef.f175969b;
    }

    /* JADX INFO: renamed from: w2 */
    public final Modifier.Node m20619w2(int type) {
        boolean zM20644i = NodeKindKt.m20644i(type);
        Modifier.Node nodeMo20070r2 = mo20070r2();
        if (!zM20644i && (nodeMo20070r2 = nodeMo20070r2.getParent()) == null) {
            return null;
        }
        for (Modifier.Node nodeM20575x2 = m20575x2(zM20644i); nodeM20575x2 != null && (nodeM20575x2.getAggregateChildKindSet() & type) != 0; nodeM20575x2 = nodeM20575x2.getChild()) {
            if ((nodeM20575x2.getKindSet() & type) != 0) {
                return nodeM20575x2;
            }
            if (nodeM20575x2 == nodeMo20070r2) {
                return null;
            }
        }
        return null;
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: x */
    public long mo19654x(long relativeToLocal) {
        return LayoutNodeKt.m20266b(getLayoutNode()).mo20692t(mo19644C(relativeToLocal));
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: x1 */
    public void mo20418x1() {
        GraphicsLayer graphicsLayer = this.explicitLayer;
        if (graphicsLayer != null) {
            mo19784I0(getPosition(), this.zIndex, graphicsLayer);
        } else {
            mo19639K0(getPosition(), this.zIndex, this.layerBlock);
        }
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: y */
    public Rect mo19655y(LayoutCoordinates sourceCoordinates, boolean clipBounds) {
        if (!mo19647P()) {
            InlineClassHelperKt.m19569b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!sourceCoordinates.mo19647P()) {
            InlineClassHelperKt.m19569b("LayoutCoordinates " + sourceCoordinates + " is not attached!");
        }
        NodeCoordinator nodeCoordinatorM20563b3 = m20563b3(sourceCoordinates);
        nodeCoordinatorM20563b3.m20582G2();
        NodeCoordinator nodeCoordinatorM20604e2 = m20604e2(nodeCoordinatorM20563b3);
        MutableRect mutableRectM20615p2 = m20615p2();
        mutableRectM20615p2.m17446i(0.0f);
        mutableRectM20615p2.m17448k(0.0f);
        mutableRectM20615p2.m17447j(IntSize.m23637g(sourceCoordinates.mo19651a()));
        mutableRectM20615p2.m17445h(IntSize.m23636f(sourceCoordinates.mo19651a()));
        while (nodeCoordinatorM20563b3 != nodeCoordinatorM20604e2) {
            m20555R2(nodeCoordinatorM20563b3, mutableRectM20615p2, clipBounds, false, 4, null);
            if (mutableRectM20615p2.m17443f()) {
                return Rect.INSTANCE.m17508a();
            }
            nodeCoordinatorM20563b3 = nodeCoordinatorM20563b3.wrappedBy;
            Intrinsics.m151741g(nodeCoordinatorM20563b3);
        }
        m20560W1(nodeCoordinatorM20604e2, mutableRectM20615p2, clipBounds);
        return MutableRectKt.m17449a(mutableRectM20615p2);
    }
}
