package androidx.compose.p005ui.input.pointer;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.node.AbstractC1644e;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.platform.ViewConfiguration;
import androidx.compose.p005ui.unit.AbstractC1841a;
import androidx.compose.p005ui.unit.AbstractC1842b;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001_B^\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b\u0012'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J`\u0010\u0017\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\rH\u0000¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u0019J*\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\u0019J?\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"2'\u0010$\u001a#\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b%\u0010&R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\"\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R7\u0010.\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\"\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u000307R\u00020\u0000068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u000307R\u00020\u0000068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00104R\u001c\u0010A\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HRf\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\r2'\u0010J\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0014\u0010R\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010T\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010QR\u0014\u0010X\u001a\u00020U8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u001a\u0010[\u001a\u00020\u001d8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u001a\u0010^\u001a\u00020\\8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b]\u0010Z\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006`"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "Landroidx/compose/ui/unit/Density;", "", "key1", "key2", "", "keys", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "pointerInputHandler", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "pass", "u2", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;)V", "w2", "c2", "()V", "A1", "L1", "i1", "Landroidx/compose/ui/unit/IntSize;", "bounds", "R0", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "u0", "R", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "block", "P0", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_Q, "r", "[Ljava/lang/Object;", "s", "Lkotlin/jvm/functions/Function2;", "_pointerInputHandler", "Lkotlinx/coroutines/Job;", "t", "Lkotlinx/coroutines/Job;", "pointerInputJob", "u", "Landroidx/compose/ui/input/pointer/PointerEvent;", "currentEvent", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine;", "v", "Landroidx/compose/runtime/collection/MutableVector;", "pointerHandlers", "w", "dispatchingPointerHandlers", "x", "lastPointerEvent", "y", "J", "boundsSize", "", "z", "Z", "getInterceptOutOfBoundsChildEvents", "()Z", "h1", "(Z)V", "interceptOutOfBoundsChildEvents", "value", "v2", "()Lkotlin/jvm/functions/Function2;", "setPointerInputHandler", "(Lkotlin/jvm/functions/Function2;)V", "", "getDensity", "()F", "density", "C1", "fontScale", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "viewConfiguration", "a", "()J", "size", "Landroidx/compose/ui/geometry/Size;", "X0", "extendedTouchPadding", "PointerEventHandlerCoroutine", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SuspendingPointerInputModifierNodeImpl extends Modifier.Node implements SuspendingPointerInputModifierNode, PointerInputScope, Density {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Object key1;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Object key2;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Object[] keys;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Function2 _pointerInputHandler;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Job pointerInputJob;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private PointerEvent lastPointerEvent;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean interceptOutOfBoundsChildEvents;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private PointerEvent currentEvent = SuspendingPointerInputFilterKt.f27920a;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final MutableVector pointerHandlers = new MutableVector(new PointerEventHandlerCoroutine[16], 0);

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final MutableVector dispatchingPointerHandlers = new MutableVector(new PointerEventHandlerCoroutine[16], 0);

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private long boundsSize = IntSize.INSTANCE.m23641a();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b*\u00020\u0011H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\b*\u00020\tH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0001\u001a\u00020\u0017*\u00020\u0016H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u0011*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\u0011*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\u0016*\u00020\u0017H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\f*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001e\u001a\u00020\f*\u00020\u0011H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001dJ\u001d\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020#2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\u00020#2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0016¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0096@¢\u0006\u0004\b.\u0010/JI\u00107\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u001002\u0006\u00102\u001a\u0002012'\u00106\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010403¢\u0006\u0002\b5H\u0096@¢\u0006\u0004\b7\u00108JG\u00109\u001a\u00028\u0001\"\u0004\b\u0001\u001002\u0006\u00102\u001a\u0002012'\u00106\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010403¢\u0006\u0002\b5H\u0096@¢\u0006\u0004\b9\u00108R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010H\u001a\u00020C8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020\u00118\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\u00118\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0014\u0010P\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u001a\u0010T\u001a\u00020Q8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u001a\u0010Z\u001a\u00020\u00168VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bY\u0010S\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006["}, m150671d2 = {"Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine;", "R", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/coroutines/Continuation;", "completion", "<init>", "(Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;Lkotlin/coroutines/Continuation;)V", "Landroidx/compose/ui/unit/Dp;", "", "b1", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "H1", "(J)I", "S", "(J)F", "", "z0", "(F)F", "w", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "(J)J", "D1", "f1", "G0", "O0", "(F)J", "U", "Landroidx/compose/ui/input/pointer/PointerEvent;", NotificationCompat.CATEGORY_EVENT, "Landroidx/compose/ui/input/pointer/PointerEventPass;", "pass", "", "B", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;)V", "", "cause", "y", "(Ljava/lang/Throwable;)V", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "k1", "(Landroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "timeMillis", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "block", "S0", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e0", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/CancellableContinuation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/CancellableContinuation;", "pointerAwaiter", "f", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "awaitPass", "Lkotlin/coroutines/CoroutineContext;", "g", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "getDensity", "()F", "density", "C1", "fontScale", "l1", "()Landroidx/compose/ui/input/pointer/PointerEvent;", "currentEvent", "Landroidx/compose/ui/unit/IntSize;", "a", "()J", "size", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "viewConfiguration", "X0", "extendedTouchPadding", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    final class PointerEventHandlerCoroutine<R> implements AwaitPointerEventScope, Density, Continuation<R> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Continuation completion;

        /* JADX INFO: renamed from: c */
        private final /* synthetic */ SuspendingPointerInputModifierNodeImpl f27934c;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private CancellableContinuation pointerAwaiter;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private PointerEventPass awaitPass = PointerEventPass.Main;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final CoroutineContext context = EmptyCoroutineContext.f175698b;

        public PointerEventHandlerCoroutine(Continuation continuation) {
            this.completion = continuation;
            this.f27934c = SuspendingPointerInputModifierNodeImpl.this;
        }

        /* JADX INFO: renamed from: B */
        public final void m19516B(PointerEvent event, PointerEventPass pass) {
            CancellableContinuation cancellableContinuation;
            if (pass != this.awaitPass || (cancellableContinuation = this.pointerAwaiter) == null) {
                return;
            }
            this.pointerAwaiter = null;
            cancellableContinuation.resumeWith(Result.m150685b(event));
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: C1 */
        public float getFontScale() {
            return this.f27934c.getFontScale();
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: D1 */
        public float mo4383D1(float f3) {
            return this.f27934c.mo4383D1(f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: G0 */
        public long mo4384G0(long j3) {
            return this.f27934c.mo4384G0(j3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: H1 */
        public int mo4385H1(long j3) {
            return this.f27934c.mo4385H1(j3);
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: O0 */
        public long mo4386O0(float f3) {
            return this.f27934c.mo4386O0(f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: R */
        public long mo4388R(long j3) {
            return this.f27934c.mo4388R(j3);
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: S */
        public float mo4389S(long j3) {
            return this.f27934c.mo4389S(j3);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // androidx.compose.p005ui.input.pointer.AwaitPointerEventScope
        /* JADX INFO: renamed from: S0 */
        public Object mo19263S0(long j3, Function2 function2, Continuation continuation) {
            C1612x2677a771 c1612x2677a771;
            if (continuation instanceof C1612x2677a771) {
                c1612x2677a771 = (C1612x2677a771) continuation;
                int i3 = c1612x2677a771.f27948n;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c1612x2677a771.f27948n = i3 - Integer.MIN_VALUE;
                } else {
                    c1612x2677a771 = new C1612x2677a771(this, continuation);
                }
            } else {
                c1612x2677a771 = new C1612x2677a771(this, continuation);
            }
            Object objMo19266e0 = c1612x2677a771.f27946l;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = c1612x2677a771.f27948n;
            try {
                if (i4 == 0) {
                    ResultKt.m150695b(objMo19266e0);
                    c1612x2677a771.f27948n = 1;
                    objMo19266e0 = mo19266e0(j3, function2, c1612x2677a771);
                    if (objMo19266e0 == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(objMo19266e0);
                }
                return objMo19266e0;
            } catch (PointerEventTimeoutCancellationException unused) {
                return null;
            }
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: U */
        public long mo4390U(float f3) {
            return this.f27934c.mo4390U(f3);
        }

        @Override // androidx.compose.p005ui.input.pointer.AwaitPointerEventScope
        /* JADX INFO: renamed from: X0 */
        public long mo19264X0() {
            return SuspendingPointerInputModifierNodeImpl.this.m19509X0();
        }

        @Override // androidx.compose.p005ui.input.pointer.AwaitPointerEventScope
        /* JADX INFO: renamed from: a */
        public long mo19265a() {
            return SuspendingPointerInputModifierNodeImpl.this.boundsSize;
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: b1 */
        public int mo4391b1(float f3) {
            return this.f27934c.mo4391b1(f3);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0, types: [long] */
        /* JADX WARN: Type inference failed for: r11v1, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r11v3, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function2] */
        @Override // androidx.compose.p005ui.input.pointer.AwaitPointerEventScope
        /* JADX INFO: renamed from: e0 */
        public Object mo19266e0(long j3, Function2 function2, Continuation continuation) {
            C1610x647a7347 c1610x647a7347;
            CancellableContinuation cancellableContinuation;
            if (continuation instanceof C1610x647a7347) {
                c1610x647a7347 = (C1610x647a7347) continuation;
                int i3 = c1610x647a7347.f27942o;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c1610x647a7347.f27942o = i3 - Integer.MIN_VALUE;
                } else {
                    c1610x647a7347 = new C1610x647a7347(this, continuation);
                }
            } else {
                c1610x647a7347 = new C1610x647a7347(this, continuation);
            }
            Object objInvoke = c1610x647a7347.f27940m;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = c1610x647a7347.f27942o;
            try {
                if (i4 == 0) {
                    ResultKt.m150695b(objInvoke);
                    if (j3 <= 0 && (cancellableContinuation = this.pointerAwaiter) != null) {
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m150685b(ResultKt.m150694a(new PointerEventTimeoutCancellationException(j3))));
                    }
                    Job jobM158294d = BuildersKt__Builders_commonKt.m158294d(SuspendingPointerInputModifierNodeImpl.this.m16944R1(), null, null, new C1611xf3489d20(j3, this, null), 3, null);
                    c1610x647a7347.f27939l = jobM158294d;
                    c1610x647a7347.f27942o = 1;
                    objInvoke = function2.invoke(this, c1610x647a7347);
                    j3 = jobM158294d;
                    if (objInvoke == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Job job = (Job) c1610x647a7347.f27939l;
                    ResultKt.m150695b(objInvoke);
                    j3 = job;
                }
                j3.mo148631c(CancelTimeoutCancellationException.f27774b);
                return objInvoke;
            } catch (Throwable th) {
                j3.mo148631c(CancelTimeoutCancellationException.f27774b);
                throw th;
            }
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: f1 */
        public float mo4392f1(long j3) {
            return this.f27934c.mo4392f1(j3);
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return this.context;
        }

        @Override // androidx.compose.p005ui.unit.Density
        public float getDensity() {
            return this.f27934c.getDensity();
        }

        @Override // androidx.compose.p005ui.input.pointer.AwaitPointerEventScope
        public ViewConfiguration getViewConfiguration() {
            return SuspendingPointerInputModifierNodeImpl.this.getViewConfiguration();
        }

        @Override // androidx.compose.p005ui.input.pointer.AwaitPointerEventScope
        /* JADX INFO: renamed from: k1 */
        public Object mo19267k1(PointerEventPass pointerEventPass, Continuation continuation) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
            cancellableContinuationImpl.m158328C();
            this.awaitPass = pointerEventPass;
            this.pointerAwaiter = cancellableContinuationImpl;
            Object objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(continuation);
            }
            return objM158345v;
        }

        @Override // androidx.compose.p005ui.input.pointer.AwaitPointerEventScope
        /* JADX INFO: renamed from: l1 */
        public PointerEvent mo19268l1() {
            return SuspendingPointerInputModifierNodeImpl.this.currentEvent;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object result) {
            MutableVector mutableVector = SuspendingPointerInputModifierNodeImpl.this.pointerHandlers;
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = SuspendingPointerInputModifierNodeImpl.this;
            synchronized (mutableVector) {
                suspendingPointerInputModifierNodeImpl.pointerHandlers.m16077t(this);
                Unit unit = Unit.f175455a;
            }
            this.completion.resumeWith(result);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: w */
        public float mo4394w(int i3) {
            return this.f27934c.mo4394w(i3);
        }

        /* JADX INFO: renamed from: y */
        public final void m19517y(Throwable cause) {
            CancellableContinuation cancellableContinuation = this.pointerAwaiter;
            if (cancellableContinuation != null) {
                cancellableContinuation.mo158302m(cause);
            }
            this.pointerAwaiter = null;
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: z0 */
        public float mo4395z0(float f3) {
            return this.f27934c.mo4395z0(f3);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27949a;

        static {
            int[] iArr = new int[PointerEventPass.values().length];
            try {
                iArr[PointerEventPass.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PointerEventPass.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PointerEventPass.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27949a = iArr;
        }
    }

    public SuspendingPointerInputModifierNodeImpl(Object obj, Object obj2, Object[] objArr, Function2 function2) {
        this.key1 = obj;
        this.key2 = obj2;
        this.keys = objArr;
        this._pointerInputHandler = function2;
    }

    /* JADX INFO: renamed from: u2 */
    private final void m19508u2(PointerEvent pointerEvent, PointerEventPass pass) {
        MutableVector mutableVector;
        int size;
        synchronized (this.pointerHandlers) {
            MutableVector mutableVector2 = this.dispatchingPointerHandlers;
            mutableVector2.m16060c(mutableVector2.getSize(), this.pointerHandlers);
        }
        try {
            int i3 = WhenMappings.f27949a[pass.ordinal()];
            if (i3 == 1 || i3 == 2) {
                MutableVector mutableVector3 = this.dispatchingPointerHandlers;
                int size2 = mutableVector3.getSize();
                if (size2 > 0) {
                    Object[] content = mutableVector3.getContent();
                    int i4 = 0;
                    do {
                        ((PointerEventHandlerCoroutine) content[i4]).m19516B(pointerEvent, pass);
                        i4++;
                    } while (i4 < size2);
                }
            } else if (i3 == 3 && (size = (mutableVector = this.dispatchingPointerHandlers).getSize()) > 0) {
                int i5 = size - 1;
                Object[] content2 = mutableVector.getContent();
                do {
                    ((PointerEventHandlerCoroutine) content2[i5]).m19516B(pointerEvent, pass);
                    i5--;
                } while (i5 >= 0);
            }
        } finally {
            this.dispatchingPointerHandlers.m16065h();
        }
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: A1 */
    public void mo3774A1() {
        mo19504i1();
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: C1 */
    public float getFontScale() {
        return DelegatableNodeKt.m19996m(this).getDensity().getFontScale();
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: D1 */
    public /* synthetic */ float mo4383D1(float f3) {
        return AbstractC1841a.m23707g(this, f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: G0 */
    public /* synthetic */ long mo4384G0(long j3) {
        return AbstractC1841a.m23708h(this, j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: H1 */
    public /* synthetic */ int mo4385H1(long j3) {
        return AbstractC1841a.m23701a(this, j3);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: J1 */
    public /* synthetic */ boolean mo3780J1() {
        return AbstractC1644e.m20765d(this);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: L1 */
    public void mo3783L1() {
        mo19504i1();
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: O0 */
    public /* synthetic */ long mo4386O0(float f3) {
        return AbstractC1842b.m23711b(this, f3);
    }

    @Override // androidx.compose.p005ui.input.pointer.PointerInputScope
    /* JADX INFO: renamed from: P0 */
    public Object mo4387P0(Function2 function2, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        final PointerEventHandlerCoroutine pointerEventHandlerCoroutine = new PointerEventHandlerCoroutine(cancellableContinuationImpl);
        synchronized (this.pointerHandlers) {
            this.pointerHandlers.m16059b(pointerEventHandlerCoroutine);
            Continuation continuationM151417a = ContinuationKt.m151417a(function2, pointerEventHandlerCoroutine, pointerEventHandlerCoroutine);
            Result.Companion companion = Result.INSTANCE;
            continuationM151417a.resumeWith(Result.m150685b(Unit.f175455a));
        }
        cancellableContinuationImpl.mo158298O(new Function1<Throwable, Unit>() { // from class: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$awaitPointerEventScope$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                pointerEventHandlerCoroutine.m19517y(th);
            }
        });
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: R */
    public /* synthetic */ long mo4388R(long j3) {
        return AbstractC1841a.m23705e(this, j3);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: R0 */
    public void mo3789R0(PointerEvent pointerEvent, PointerEventPass pass, long bounds) {
        this.boundsSize = bounds;
        if (pass == PointerEventPass.Initial) {
            this.currentEvent = pointerEvent;
        }
        if (this.pointerInputJob == null) {
            this.pointerInputJob = BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, CoroutineStart.UNDISPATCHED, new SuspendingPointerInputModifierNodeImpl$onPointerEvent$1(this, null), 1, null);
        }
        m19508u2(pointerEvent, pass);
        List changes = pointerEvent.getChanges();
        int size = changes.size();
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z2 = true;
                break;
            } else if (!PointerEventKt.m19325d((PointerInputChange) changes.get(i3))) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            pointerEvent = null;
        }
        this.lastPointerEvent = pointerEvent;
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

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: W */
    public /* synthetic */ boolean mo3791W() {
        return AbstractC1644e.m20762a(this);
    }

    /* JADX INFO: renamed from: X0 */
    public long m19509X0() {
        long jMo4384G0 = mo4384G0(getViewConfiguration().mo20251g());
        long boundsSize = getBoundsSize();
        return SizeKt.m17544a(Math.max(0.0f, Size.m17537i(jMo4384G0) - IntSize.m23637g(boundsSize)) / 2.0f, Math.max(0.0f, Size.m17535g(jMo4384G0) - IntSize.m23636f(boundsSize)) / 2.0f);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getBoundsSize() {
        return this.boundsSize;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: b1 */
    public /* synthetic */ int mo4391b1(float f3) {
        return AbstractC1841a.m23702b(this, f3);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        mo19504i1();
        super.mo2965c2();
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: f1 */
    public /* synthetic */ float mo4392f1(long j3) {
        return AbstractC1841a.m23706f(this, j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    public float getDensity() {
        return DelegatableNodeKt.m19996m(this).getDensity().getDensity();
    }

    @Override // androidx.compose.p005ui.input.pointer.PointerInputScope
    public ViewConfiguration getViewConfiguration() {
        return DelegatableNodeKt.m19996m(this).getViewConfiguration();
    }

    @Override // androidx.compose.p005ui.input.pointer.PointerInputScope
    /* JADX INFO: renamed from: h1 */
    public void mo4393h1(boolean z2) {
        this.interceptOutOfBoundsChildEvents = z2;
    }

    @Override // androidx.compose.p005ui.input.pointer.SuspendingPointerInputModifierNode
    /* JADX INFO: renamed from: i1 */
    public void mo19504i1() {
        Job job = this.pointerInputJob;
        if (job != null) {
            job.mo148631c(new PointerInputResetException());
            this.pointerInputJob = null;
        }
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: u0 */
    public void mo3794u0() {
        PointerEvent pointerEvent = this.lastPointerEvent;
        if (pointerEvent == null) {
            return;
        }
        List changes = pointerEvent.getChanges();
        int size = changes.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((PointerInputChange) changes.get(i3)).getPressed()) {
                List changes2 = pointerEvent.getChanges();
                ArrayList arrayList = new ArrayList(changes2.size());
                int size2 = changes2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    PointerInputChange pointerInputChange = (PointerInputChange) changes2.get(i4);
                    long id = pointerInputChange.getId();
                    long position = pointerInputChange.getPosition();
                    arrayList.add(new PointerInputChange(id, pointerInputChange.getUptimeMillis(), position, false, pointerInputChange.getPressure(), pointerInputChange.getUptimeMillis(), pointerInputChange.getPosition(), pointerInputChange.getPressed(), pointerInputChange.getPressed(), 0, 0L, 1536, (DefaultConstructorMarker) null));
                }
                PointerEvent pointerEvent2 = new PointerEvent(arrayList);
                this.currentEvent = pointerEvent2;
                m19508u2(pointerEvent2, PointerEventPass.Initial);
                m19508u2(pointerEvent2, PointerEventPass.Main);
                m19508u2(pointerEvent2, PointerEventPass.Final);
                this.lastPointerEvent = null;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public Function2 get_pointerInputHandler() {
        return this._pointerInputHandler;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: w */
    public /* synthetic */ float mo4394w(int i3) {
        return AbstractC1841a.m23704d(this, i3);
    }

    /* JADX INFO: renamed from: w2 */
    public final void m19512w2(Object key1, Object key2, Object[] keys, Function2 pointerInputHandler) {
        boolean z2 = !Intrinsics.m151739e(this.key1, key1);
        this.key1 = key1;
        if (!Intrinsics.m151739e(this.key2, key2)) {
            z2 = true;
        }
        this.key2 = key2;
        Object[] objArr = this.keys;
        if (objArr != null && keys == null) {
            z2 = true;
        }
        if (objArr == null && keys != null) {
            z2 = true;
        }
        boolean z3 = (objArr == null || keys == null || Arrays.equals(keys, objArr)) ? z2 : true;
        this.keys = keys;
        if (z3) {
            mo19504i1();
        }
        this._pointerInputHandler = pointerInputHandler;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: z0 */
    public /* synthetic */ float mo4395z0(float f3) {
        return AbstractC1841a.m23703c(this, f3);
    }
}
