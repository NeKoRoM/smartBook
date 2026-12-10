package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScatterSetWrapperKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotApplyResult;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 Ä\u00012\u00020\u0001:\nÅ\u0001Æ\u0001Ç\u0001È\u0001É\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0017\u001a\u00020\u00072\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ \u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0082@¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b&\u0010'JN\u00100\u001a\u00020\u00072<\u0010/\u001a8\b\u0001\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u00110 ¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070,\u0012\u0006\u0012\u0004\u0018\u00010-0(¢\u0006\u0002\b.H\u0082@¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b2\u0010\u001dJ)\u00105\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020-\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J3\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0014072\f\u00109\u001a\b\u0012\u0004\u0012\u000208072\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020-\u0018\u000103H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u001aJ#\u0010>\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00070=2\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b>\u0010?J3\u0010@\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00070=2\u0006\u0010\u001b\u001a\u00020\u00142\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020-\u0018\u000103H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\u0007H\u0086@¢\u0006\u0004\bF\u0010'J\r\u0010G\u001a\u00020\u0007¢\u0006\u0004\bG\u0010\u001aJ\r\u0010H\u001a\u00020\u0007¢\u0006\u0004\bH\u0010\u001aJ\u0010\u0010I\u001a\u00020\u0007H\u0086@¢\u0006\u0004\bI\u0010'J*\u0010M\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00142\u0011\u0010L\u001a\r\u0012\u0004\u0012\u00020\u00070J¢\u0006\u0002\bKH\u0010¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u0007¢\u0006\u0004\bO\u0010\u001aJ\r\u0010P\u001a\u00020\u0007¢\u0006\u0004\bP\u0010\u001aJ\u001d\u0010T\u001a\u00020\u00072\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0QH\u0010¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0010¢\u0006\u0004\bV\u0010\u001dJ\u0017\u0010W\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0010¢\u0006\u0004\bW\u0010\u001dJ\u0017\u0010Y\u001a\u00020\u00072\u0006\u0010X\u001a\u000208H\u0010¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u00072\u0006\u0010X\u001a\u000208H\u0010¢\u0006\u0004\b[\u0010ZJ\u001f\u0010^\u001a\u00020\u00072\u0006\u0010X\u001a\u0002082\u0006\u0010]\u001a\u00020\\H\u0010¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0010¢\u0006\u0004\b`\u0010\u001dJ\u0019\u0010a\u001a\u0004\u0018\u00010\\2\u0006\u0010X\u001a\u000208H\u0010¢\u0006\u0004\ba\u0010bR$\u0010h\u001a\u00020c2\u0006\u0010d\u001a\u00020c8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bM\u0010e\u001a\u0004\bf\u0010gR\u0014\u0010k\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010jR\u0014\u0010n\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010q\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010sR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00140u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u001e\u0010z\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010wR\u001c\u0010}\u001a\b\u0012\u0004\u0012\u00020-038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001c\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140u8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010wR\u001c\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u0002080u8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010wR2\u0010\u0089\u0001\u001a\u001e\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010-0\u0087\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002080u0\u0086\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bY\u0010\u0088\u0001R#\u0010\u008a\u0001\u001a\u000f\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\\0\u0086\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bW\u0010\u0088\u0001R\u001f\u0010\u008b\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010wR \u0010\u008d\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010\u008c\u0001R \u0010\u008f\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010\u008e\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0095\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b`\u0010\u0094\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0094\u0001R\u001e\u0010\u009f\u0001\u001a\n\u0012\u0005\u0012\u00030\u009d\u00010\u009c\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010\u009e\u0001R\u0018\u0010£\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001d\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0005\b\u007f\u0010¦\u0001R\u001c\u0010ª\u0001\u001a\u00070§\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001d\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\u0014078BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010¯\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b®\u0001\u0010\fR\u0016\u0010±\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010\fR\u0016\u0010³\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010\fR\u0016\u0010µ\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010\fR\u0016\u0010·\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010\fR\u0016\u0010¹\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010\fR\u0017\u0010º\u0001\u001a\u00020\u00028PX\u0090\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010¦\u0001R\u001c\u0010¾\u0001\u001a\n\u0012\u0005\u0012\u00030\u009d\u00010»\u00018F¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001R\u0017\u0010À\u0001\u001a\u00030\u0090\u00018PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b{\u0010¿\u0001R\u0015\u0010Á\u0001\u001a\u00020\n8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bo\u0010\fR\u0015\u0010Â\u0001\u001a\u00020\n8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0015\u0010Ã\u0001\u001a\u00020\n8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\f¨\u0006Ê\u0001"}, m150671d2 = {"Landroidx/compose/runtime/Recomposer;", "Landroidx/compose/runtime/CompositionContext;", "Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "Lkotlinx/coroutines/CancellableContinuation;", "", "k0", "()Lkotlinx/coroutines/CancellableContinuation;", "", "F0", "()Z", "Lkotlinx/coroutines/Job;", "callingJob", "H0", "(Lkotlinx/coroutines/Job;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Landroidx/compose/runtime/ControlledComposition;", "failedInitialComposition", "recoverable", "B0", "(Ljava/lang/Exception;Landroidx/compose/runtime/ControlledComposition;Z)V", "i0", "()V", "composition", "I0", "(Landroidx/compose/runtime/ControlledComposition;)V", "e0", "G0", "Landroidx/compose/runtime/MonotonicFrameClock;", "parentFrameClock", "Landroidx/compose/runtime/ProduceFrameSignal;", "frameSignal", "K0", "(Landroidx/compose/runtime/MonotonicFrameClock;Landroidx/compose/runtime/ProduceFrameSignal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/ParameterName;", "name", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "E0", "(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x0", "Landroidx/collection/MutableScatterSet;", "modifiedValues", "A0", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/collection/MutableScatterSet;)Landroidx/compose/runtime/ControlledComposition;", "", "Landroidx/compose/runtime/MovableContentStateReference;", "references", "z0", "(Ljava/util/List;Landroidx/collection/MutableScatterSet;)Ljava/util/List;", "l0", "Lkotlin/Function1;", "D0", "(Landroidx/compose/runtime/ControlledComposition;)Lkotlin/jvm/functions/Function1;", "M0", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/collection/MutableScatterSet;)Lkotlin/jvm/functions/Function1;", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "snapshot", "f0", "(Landroidx/compose/runtime/snapshots/MutableSnapshot;)V", "L0", "h0", "j0", "v0", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/runtime/ControlledComposition;Lkotlin/jvm/functions/Function2;)V", "w0", "J0", "", "Landroidx/compose/runtime/tooling/CompositionData;", C13832nb.f102275Q, TtmlNode.TAG_P, "(Ljava/util/Set;)V", "u", "m", "reference", "l", "(Landroidx/compose/runtime/MovableContentStateReference;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MovableContentState;", "data", C13832nb.f102296q, "(Landroidx/compose/runtime/MovableContentStateReference;Landroidx/compose/runtime/MovableContentState;)V", "r", "o", "(Landroidx/compose/runtime/MovableContentStateReference;)Landroidx/compose/runtime/MovableContentState;", "", "<set-?>", "J", "m0", "()J", "changeCount", "Landroidx/compose/runtime/BroadcastFrameClock;", "Landroidx/compose/runtime/BroadcastFrameClock;", "broadcastFrameClock", "c", "Ljava/lang/Object;", "stateLock", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/Job;", "runnerJob", "", "Ljava/lang/Throwable;", "closeCause", "", "f", "Ljava/util/List;", "_knownCompositions", "g", "_knownCompositionsCache", "h", "Landroidx/collection/MutableScatterSet;", "snapshotInvalidations", "Landroidx/compose/runtime/collection/MutableVector;", "i", "Landroidx/compose/runtime/collection/MutableVector;", "compositionInvalidations", "j", "compositionsAwaitingApply", CampaignEx.JSON_KEY_AD_K, "compositionValuesAwaitingInsert", "", "Landroidx/compose/runtime/MovableContent;", "Ljava/util/Map;", "compositionValuesRemoved", "compositionValueStatesAvailable", "failedCompositions", "Ljava/util/Set;", "compositionsRemoved", "Lkotlinx/coroutines/CancellableContinuation;", "workContinuation", "", CampaignEx.JSON_KEY_AD_Q, "I", "concurrentCompositionsOutstanding", "Z", "isClosed", "Landroidx/compose/runtime/Recomposer$RecomposerErrorState;", "s", "Landroidx/compose/runtime/Recomposer$RecomposerErrorState;", "errorState", "t", "frameClockPaused", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/compose/runtime/Recomposer$State;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_state", "Lkotlinx/coroutines/CompletableJob;", "v", "Lkotlinx/coroutines/CompletableJob;", "effectJob", "w", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "x", "Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "recomposerInfo", "t0", "()Ljava/util/List;", "knownCompositions", "p0", "hasBroadcastFrameClockAwaitersLocked", "o0", "hasBroadcastFrameClockAwaiters", "u0", "shouldKeepRecomposing", "s0", "hasSchedulingWork", "r0", "hasFrameWorkLocked", "q0", "hasConcurrentFrameWorkLocked", "recomposeCoroutineContext", "Lkotlinx/coroutines/flow/StateFlow;", "n0", "()Lkotlinx/coroutines/flow/StateFlow;", "currentState", "()I", "compoundHashKey", "collectingCallByInformation", "collectingParameterInformation", "collectingSourceInformation", "y", "Companion", "HotReloadable", "RecomposerErrorState", "RecomposerInfoImpl", "State", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Recomposer extends CompositionContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private long changeCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BroadcastFrameClock broadcastFrameClock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object stateLock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Job runnerJob;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Throwable closeCause;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List _knownCompositions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private List _knownCompositionsCache;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private MutableScatterSet snapshotInvalidations;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableVector compositionInvalidations;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final List compositionsAwaitingApply;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final List compositionValuesAwaitingInsert;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Map compositionValuesRemoved;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Map compositionValueStatesAvailable;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private List failedCompositions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Set compositionsRemoved;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private CancellableContinuation workContinuation;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int concurrentCompositionsOutstanding;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private RecomposerErrorState errorState;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean frameClockPaused;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final MutableStateFlow _state;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final CompletableJob effectJob;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final CoroutineContext effectCoroutineContext;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final RecomposerInfoImpl recomposerInfo;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z */
    public static final int f24894z = 8;

    /* JADX INFO: renamed from: A */
    private static final MutableStateFlow f24891A = StateFlowKt.m159308a(ExtensionsKt.m16114c());

    /* JADX INFO: renamed from: B */
    private static final AtomicReference f24892B = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tR4\u0010\u000f\u001a\"\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000bj\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0004R\u00020\u00050\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/runtime/Recomposer$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "Landroidx/compose/runtime/Recomposer;", "info", "", "c", "(Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/concurrent/atomic/AtomicReference;", "", "kotlin.jvm.PlatformType", "Landroidx/compose/runtime/AtomicReference;", "_hotReloadEnabled", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "_runningRecomposers", "Lkotlinx/coroutines/flow/MutableStateFlow;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final void m15506c(RecomposerInfoImpl info) {
            PersistentSet persistentSet;
            PersistentSet persistentSetAdd;
            do {
                persistentSet = (PersistentSet) Recomposer.f24891A.getValue();
                persistentSetAdd = persistentSet.add((Object) info);
                if (persistentSet == persistentSetAdd) {
                    return;
                }
            } while (!Recomposer.f24891A.compareAndSet(persistentSet, persistentSetAdd));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final void m15507d(RecomposerInfoImpl info) {
            PersistentSet persistentSet;
            PersistentSet persistentSetRemove;
            do {
                persistentSet = (PersistentSet) Recomposer.f24891A.getValue();
                persistentSetRemove = persistentSet.remove((Object) info);
                if (persistentSet == persistentSetRemove) {
                    return;
                }
            } while (!Recomposer.f24891A.compareAndSet(persistentSet, persistentSetRemove));
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Landroidx/compose/runtime/Recomposer$HotReloadable;", "", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class HotReloadable {
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/runtime/Recomposer$RecomposerErrorState;", "Landroidx/compose/runtime/RecomposerErrorInfo;", "", "recoverable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "<init>", "(ZLjava/lang/Exception;)V", "a", "Z", "getRecoverable", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class RecomposerErrorState implements RecomposerErrorInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean recoverable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Exception cause;

        public RecomposerErrorState(boolean z2, Exception exc) {
            this.recoverable = z2;
            this.cause = exc;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public Exception getCause() {
            return this.cause;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "Landroidx/compose/runtime/RecomposerInfo;", "<init>", "(Landroidx/compose/runtime/Recomposer;)V", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    final class RecomposerInfoImpl implements RecomposerInfo {
        public RecomposerInfoImpl() {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/runtime/Recomposer$State;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public enum State {
        ShutDown,
        ShuttingDown,
        Inactive,
        InactivePendingWork,
        Idle,
        PendingWork
    }

    public Recomposer(CoroutineContext coroutineContext) {
        BroadcastFrameClock broadcastFrameClock = new BroadcastFrameClock(new Function0<Unit>() { // from class: androidx.compose.runtime.Recomposer$broadcastFrameClock$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168233invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168233invoke() {
                CancellableContinuation cancellableContinuationM15479k0;
                Object obj = this.f24931g.stateLock;
                Recomposer recomposer = this.f24931g;
                synchronized (obj) {
                    cancellableContinuationM15479k0 = recomposer.m15479k0();
                    if (((Recomposer.State) recomposer._state.getValue()).compareTo(Recomposer.State.ShuttingDown) <= 0) {
                        throw ExceptionsKt.m158499a("Recomposer shutdown; frame clock awaiter will never resume", recomposer.closeCause);
                    }
                }
                if (cancellableContinuationM15479k0 != null) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationM15479k0.resumeWith(Result.m150685b(Unit.f175455a));
                }
            }
        });
        this.broadcastFrameClock = broadcastFrameClock;
        this.stateLock = new Object();
        this._knownCompositions = new ArrayList();
        this.snapshotInvalidations = new MutableScatterSet(0, 1, null);
        this.compositionInvalidations = new MutableVector(new ControlledComposition[16], 0);
        this.compositionsAwaitingApply = new ArrayList();
        this.compositionValuesAwaitingInsert = new ArrayList();
        this.compositionValuesRemoved = new LinkedHashMap();
        this.compositionValueStatesAvailable = new LinkedHashMap();
        this._state = StateFlowKt.m159308a(State.Inactive);
        CompletableJob completableJobM158522a = JobKt.m158522a((Job) coroutineContext.get(Job.INSTANCE));
        completableJobM158522a.mo148635r(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(final Throwable th) {
                CancellableContinuation cancellableContinuation;
                CancellableContinuation cancellableContinuation2;
                CancellationException cancellationExceptionM158499a = ExceptionsKt.m158499a("Recomposer effect job completed", th);
                Object obj = this.f24932g.stateLock;
                final Recomposer recomposer = this.f24932g;
                synchronized (obj) {
                    try {
                        Job job = recomposer.runnerJob;
                        cancellableContinuation = null;
                        if (job != null) {
                            recomposer._state.setValue(Recomposer.State.ShuttingDown);
                            if (recomposer.isClosed) {
                                if (recomposer.workContinuation != null) {
                                    cancellableContinuation2 = recomposer.workContinuation;
                                }
                                recomposer.workContinuation = null;
                                job.mo148635r(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        invoke((Throwable) obj2);
                                        return Unit.f175455a;
                                    }

                                    public final void invoke(Throwable th2) {
                                        Object obj2 = recomposer.stateLock;
                                        Recomposer recomposer2 = recomposer;
                                        Throwable th3 = th;
                                        synchronized (obj2) {
                                            if (th3 == null) {
                                                th3 = null;
                                            } else if (th2 != null) {
                                                try {
                                                    if (th2 instanceof CancellationException) {
                                                        th2 = null;
                                                    }
                                                    if (th2 != null) {
                                                        kotlin.ExceptionsKt.m150662a(th3, th2);
                                                    }
                                                } catch (Throwable th4) {
                                                    throw th4;
                                                }
                                            }
                                            recomposer2.closeCause = th3;
                                            recomposer2._state.setValue(Recomposer.State.ShutDown);
                                            Unit unit = Unit.f175455a;
                                        }
                                    }
                                });
                                cancellableContinuation = cancellableContinuation2;
                            } else {
                                job.mo148631c(cancellationExceptionM158499a);
                            }
                            cancellableContinuation2 = null;
                            recomposer.workContinuation = null;
                            job.mo148635r(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((Throwable) obj2);
                                    return Unit.f175455a;
                                }

                                public final void invoke(Throwable th2) {
                                    Object obj2 = recomposer.stateLock;
                                    Recomposer recomposer2 = recomposer;
                                    Throwable th3 = th;
                                    synchronized (obj2) {
                                        if (th3 == null) {
                                            th3 = null;
                                        } else if (th2 != null) {
                                            try {
                                                if (th2 instanceof CancellationException) {
                                                    th2 = null;
                                                }
                                                if (th2 != null) {
                                                    kotlin.ExceptionsKt.m150662a(th3, th2);
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                        recomposer2.closeCause = th3;
                                        recomposer2._state.setValue(Recomposer.State.ShutDown);
                                        Unit unit = Unit.f175455a;
                                    }
                                }
                            });
                            cancellableContinuation = cancellableContinuation2;
                        } else {
                            recomposer.closeCause = cancellationExceptionM158499a;
                            recomposer._state.setValue(Recomposer.State.ShutDown);
                            Unit unit = Unit.f175455a;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (cancellableContinuation != null) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m150685b(Unit.f175455a));
                }
            }
        });
        this.effectJob = completableJobM158522a;
        this.effectCoroutineContext = coroutineContext.plus(broadcastFrameClock).plus(completableJobM158522a);
        this.recomposerInfo = new RecomposerInfoImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public final ControlledComposition m15435A0(final ControlledComposition composition, final MutableScatterSet modifiedValues) {
        Set set;
        if (composition.mo15143w() || composition.getDisposed() || ((set = this.compositionsRemoved) != null && set.contains(composition))) {
            return null;
        }
        MutableSnapshot mutableSnapshotM16677p = Snapshot.INSTANCE.m16677p(m15441D0(composition), m15457M0(composition, modifiedValues));
        try {
            Snapshot snapshotM16654l = mutableSnapshotM16677p.m16654l();
            if (modifiedValues != null) {
                try {
                    if (modifiedValues.m2618f()) {
                        composition.mo15140t(new Function0<Unit>() { // from class: androidx.compose.runtime.Recomposer$performRecompose$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168234invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168234invoke() {
                                MutableScatterSet mutableScatterSet = modifiedValues;
                                ControlledComposition controlledComposition = composition;
                                Object[] objArr = mutableScatterSet.elements;
                                long[] jArr = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    return;
                                }
                                int i3 = 0;
                                while (true) {
                                    long j3 = jArr[i3];
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                                        for (int i5 = 0; i5 < i4; i5++) {
                                            if ((255 & j3) < 128) {
                                                controlledComposition.mo15144x(objArr[(i3 << 3) + i5]);
                                            }
                                            j3 >>= 8;
                                        }
                                        if (i4 != 8) {
                                            return;
                                        }
                                    }
                                    if (i3 == length) {
                                        return;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    mutableSnapshotM16677p.m16656s(snapshotM16654l);
                    throw th;
                }
            }
            boolean zMo15139s = composition.mo15139s();
            mutableSnapshotM16677p.m16656s(snapshotM16654l);
            m15476f0(mutableSnapshotM16677p);
            if (zMo15139s) {
                return composition;
            }
            return null;
        } catch (Throwable th2) {
            m15476f0(mutableSnapshotM16677p);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: B0 */
    private final void m15437B0(Exception e3, ControlledComposition failedInitialComposition, boolean recoverable) throws Exception {
        int i3 = 0;
        if (!((Boolean) f24892B.get()).booleanValue() || (e3 instanceof ComposeRuntimeError)) {
            synchronized (this.stateLock) {
                RecomposerErrorState recomposerErrorState = this.errorState;
                if (recomposerErrorState != null) {
                    throw recomposerErrorState.getCause();
                }
                this.errorState = new RecomposerErrorState(false, e3);
                Unit unit = Unit.f175455a;
            }
            throw e3;
        }
        synchronized (this.stateLock) {
            try {
                ActualAndroid_androidKt.m14849f("Error was captured in composition while live edit was enabled.", e3);
                this.compositionsAwaitingApply.clear();
                this.compositionInvalidations.m16065h();
                this.snapshotInvalidations = new MutableScatterSet(i3, 1, null);
                this.compositionValuesAwaitingInsert.clear();
                this.compositionValuesRemoved.clear();
                this.compositionValueStatesAvailable.clear();
                this.errorState = new RecomposerErrorState(recoverable, e3);
                if (failedInitialComposition != null) {
                    m15447G0(failedInitialComposition);
                }
                m15479k0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    static /* synthetic */ void m15439C0(Recomposer recomposer, Exception exc, ControlledComposition controlledComposition, boolean z2, int i3, Object obj) throws Exception {
        if ((i3 & 2) != 0) {
            controlledComposition = null;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        recomposer.m15437B0(exc, controlledComposition, z2);
    }

    /* JADX INFO: renamed from: D0 */
    private final Function1 m15441D0(final ControlledComposition composition) {
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.Recomposer$readObserverOf$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m15512b(Object obj) {
                composition.mo15128a(obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m15512b(obj);
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: E0 */
    private final Object m15443E0(Function3 function3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(this.broadcastFrameClock, new Recomposer$recompositionRunner$2(this, function3, MonotonicFrameClockKt.m15289a(continuation.getContext()), null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public final boolean m15445F0() {
        List listM15486t0;
        boolean zM15484r0;
        int i3 = 1;
        synchronized (this.stateLock) {
            if (this.snapshotInvalidations.m2617e()) {
                return m15484r0();
            }
            Set setM16094a = ScatterSetWrapperKt.m16094a(this.snapshotInvalidations);
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i4 = 0;
            this.snapshotInvalidations = new MutableScatterSet(i4, i3, defaultConstructorMarker);
            synchronized (this.stateLock) {
                listM15486t0 = m15486t0();
            }
            try {
                int size = listM15486t0.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((ControlledComposition) listM15486t0.get(i5)).mo15141u(setM16094a);
                    if (((State) this._state.getValue()).compareTo(State.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.stateLock) {
                    this.snapshotInvalidations = new MutableScatterSet(i4, i3, defaultConstructorMarker);
                    Unit unit = Unit.f175455a;
                }
                synchronized (this.stateLock) {
                    if (m15479k0() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zM15484r0 = m15484r0();
                }
                return zM15484r0;
            } catch (Throwable th) {
                synchronized (this.stateLock) {
                    this.snapshotInvalidations.m2537k(setM16094a);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public final void m15447G0(ControlledComposition composition) {
        List arrayList = this.failedCompositions;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.failedCompositions = arrayList;
        }
        if (!arrayList.contains(composition)) {
            arrayList.add(composition);
        }
        m15451I0(composition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public final void m15449H0(Job callingJob) {
        synchronized (this.stateLock) {
            Throwable th = this.closeCause;
            if (th != null) {
                throw th;
            }
            if (((State) this._state.getValue()).compareTo(State.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (this.runnerJob != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            this.runnerJob = callingJob;
            m15479k0();
        }
    }

    /* JADX INFO: renamed from: I0 */
    private final void m15451I0(ControlledComposition composition) {
        this._knownCompositions.remove(composition);
        this._knownCompositionsCache = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a2 -> B:13:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: K0 */
    public final java.lang.Object m15454K0(androidx.compose.runtime.MonotonicFrameClock r8, androidx.compose.runtime.ProduceFrameSignal r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof androidx.compose.runtime.Recomposer$runFrameLoop$1
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.runtime.Recomposer$runFrameLoop$1 r0 = (androidx.compose.runtime.Recomposer$runFrameLoop$1) r0
            int r1 = r0.f24958s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24958s = r1
            goto L18
        L13:
            androidx.compose.runtime.Recomposer$runFrameLoop$1 r0 = new androidx.compose.runtime.Recomposer$runFrameLoop$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f24956q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f24958s
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L65
            if (r2 == r4) goto L4d
            if (r2 != r3) goto L45
            java.lang.Object r8 = r0.f24955p
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r0.f24954o
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r2 = r0.f24953n
            androidx.compose.runtime.ProduceFrameSignal r2 = (androidx.compose.runtime.ProduceFrameSignal) r2
            java.lang.Object r5 = r0.f24952m
            androidx.compose.runtime.MonotonicFrameClock r5 = (androidx.compose.runtime.MonotonicFrameClock) r5
            java.lang.Object r6 = r0.f24951l
            androidx.compose.runtime.Recomposer r6 = (androidx.compose.runtime.Recomposer) r6
            kotlin.ResultKt.m150695b(r10)
        L3f:
            r10 = r9
            r9 = r2
            r2 = r8
            r8 = r5
            r5 = r6
            goto L73
        L45:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4d:
            java.lang.Object r8 = r0.f24955p
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r0.f24954o
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r2 = r0.f24953n
            androidx.compose.runtime.ProduceFrameSignal r2 = (androidx.compose.runtime.ProduceFrameSignal) r2
            java.lang.Object r5 = r0.f24952m
            androidx.compose.runtime.MonotonicFrameClock r5 = (androidx.compose.runtime.MonotonicFrameClock) r5
            java.lang.Object r6 = r0.f24951l
            androidx.compose.runtime.Recomposer r6 = (androidx.compose.runtime.Recomposer) r6
            kotlin.ResultKt.m150695b(r10)
            goto L8d
        L65:
            kotlin.ResultKt.m150695b(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r5 = r7
        L73:
            java.lang.Object r6 = r5.stateLock
            r0.f24951l = r5
            r0.f24952m = r8
            r0.f24953n = r9
            r0.f24954o = r10
            r0.f24955p = r2
            r0.f24958s = r4
            java.lang.Object r6 = r9.m15378c(r6, r0)
            if (r6 != r1) goto L88
            return r1
        L88:
            r6 = r5
            r5 = r8
            r8 = r2
            r2 = r9
            r9 = r10
        L8d:
            androidx.compose.runtime.Recomposer$runFrameLoop$2 r10 = new androidx.compose.runtime.Recomposer$runFrameLoop$2
            r10.<init>()
            r0.f24951l = r6
            r0.f24952m = r5
            r0.f24953n = r2
            r0.f24954o = r9
            r0.f24955p = r8
            r0.f24958s = r3
            java.lang.Object r10 = r5.mo14881q(r10, r0)
            if (r10 != r1) goto L3f
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.m15454K0(androidx.compose.runtime.MonotonicFrameClock, androidx.compose.runtime.ProduceFrameSignal, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: M0 */
    private final Function1 m15457M0(final ControlledComposition composition, final MutableScatterSet modifiedValues) {
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.Recomposer$writeObserverOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m15522b(Object obj) {
                composition.mo15144x(obj);
                MutableScatterSet mutableScatterSet = modifiedValues;
                if (mutableScatterSet != null) {
                    mutableScatterSet.m2535i(obj);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m15522b(obj);
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: e0 */
    private final void m15475e0(ControlledComposition composition) {
        this._knownCompositions.add(composition);
        this._knownCompositionsCache = null;
    }

    /* JADX INFO: renamed from: f0 */
    private final void m15476f0(MutableSnapshot snapshot) {
        try {
            if (snapshot.mo16593E() instanceof SnapshotApplyResult.Failure) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            snapshot.mo16597d();
        } catch (Throwable th) {
            snapshot.mo16597d();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final Object m15477g0(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl;
        if (m15485s0()) {
            return Unit.f175455a;
        }
        CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl2.m158328C();
        synchronized (this.stateLock) {
            if (m15485s0()) {
                cancellableContinuationImpl = cancellableContinuationImpl2;
            } else {
                this.workContinuation = cancellableContinuationImpl2;
                cancellableContinuationImpl = null;
            }
        }
        if (cancellableContinuationImpl != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m150685b(Unit.f175455a));
        }
        Object objM158345v = cancellableContinuationImpl2.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
    }

    /* JADX INFO: renamed from: i0 */
    private final void m15478i0() {
        this._knownCompositions.clear();
        this._knownCompositionsCache = CollectionsKt.m151042n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public final CancellableContinuation m15479k0() {
        State state;
        int i3 = 0;
        int i4 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (((State) this._state.getValue()).compareTo(State.ShuttingDown) <= 0) {
            m15478i0();
            this.snapshotInvalidations = new MutableScatterSet(i3, i4, defaultConstructorMarker);
            this.compositionInvalidations.m16065h();
            this.compositionsAwaitingApply.clear();
            this.compositionValuesAwaitingInsert.clear();
            this.failedCompositions = null;
            CancellableContinuation cancellableContinuation = this.workContinuation;
            if (cancellableContinuation != null) {
                CancellableContinuation.DefaultImpls.m158306a(cancellableContinuation, null, 1, null);
            }
            this.workContinuation = null;
            this.errorState = null;
            return null;
        }
        if (this.errorState != null) {
            state = State.Inactive;
        } else if (this.runnerJob == null) {
            this.snapshotInvalidations = new MutableScatterSet(i3, i4, defaultConstructorMarker);
            this.compositionInvalidations.m16065h();
            state = m15482p0() ? State.InactivePendingWork : State.Inactive;
        } else {
            state = (this.compositionInvalidations.m16074q() || this.snapshotInvalidations.m2618f() || !this.compositionsAwaitingApply.isEmpty() || !this.compositionValuesAwaitingInsert.isEmpty() || this.concurrentCompositionsOutstanding > 0 || m15482p0()) ? State.PendingWork : State.Idle;
        }
        this._state.setValue(state);
        if (state != State.PendingWork) {
            return null;
        }
        CancellableContinuation cancellableContinuation2 = this.workContinuation;
        this.workContinuation = null;
        return cancellableContinuation2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public final void m15480l0() {
        int i3;
        List listN;
        synchronized (this.stateLock) {
            try {
                if (this.compositionValuesRemoved.isEmpty()) {
                    listN = CollectionsKt.m151042n();
                } else {
                    List listA = CollectionsKt.m151054A(this.compositionValuesRemoved.values());
                    this.compositionValuesRemoved.clear();
                    listN = new ArrayList(listA.size());
                    int size = listA.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        MovableContentStateReference movableContentStateReference = (MovableContentStateReference) listA.get(i4);
                        listN.add(TuplesKt.m150704a(movableContentStateReference, this.compositionValueStatesAvailable.get(movableContentStateReference)));
                    }
                    this.compositionValueStatesAvailable.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size2 = listN.size();
        for (i3 = 0; i3 < size2; i3++) {
            Pair pair = (Pair) listN.get(i3);
            MovableContentStateReference movableContentStateReference2 = (MovableContentStateReference) pair.getFirst();
            MovableContentState movableContentState = (MovableContentState) pair.getSecond();
            if (movableContentState != null) {
                movableContentStateReference2.getComposition().mo15130c(movableContentState);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public final boolean m15481o0() {
        boolean zM15482p0;
        synchronized (this.stateLock) {
            zM15482p0 = m15482p0();
        }
        return zM15482p0;
    }

    /* JADX INFO: renamed from: p0 */
    private final boolean m15482p0() {
        return !this.frameClockPaused && this.broadcastFrameClock.m14882u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public final boolean m15483q0() {
        return !this.compositionsAwaitingApply.isEmpty() || m15482p0();
    }

    /* JADX INFO: renamed from: r0 */
    private final boolean m15484r0() {
        return this.compositionInvalidations.m16074q() || m15482p0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public final boolean m15485s0() {
        boolean z2;
        synchronized (this.stateLock) {
            z2 = this.snapshotInvalidations.m2618f() || this.compositionInvalidations.m16074q() || m15482p0();
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public final List m15486t0() {
        List listN = this._knownCompositionsCache;
        if (listN == null) {
            List list = this._knownCompositions;
            listN = list.isEmpty() ? CollectionsKt.m151042n() : new ArrayList(list);
            this._knownCompositionsCache = listN;
        }
        return listN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public final boolean m15487u0() {
        boolean z2;
        synchronized (this.stateLock) {
            z2 = this.isClosed;
        }
        if (z2) {
            Iterator f182958a = this.effectJob.mo148629a().getF180295a();
            while (f182958a.hasNext()) {
                if (((Job) f182958a.next()).isActive()) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: x0 */
    private final void m15491x0(ControlledComposition composition) {
        synchronized (this.stateLock) {
            List list = this.compositionValuesAwaitingInsert;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (Intrinsics.m151739e(((MovableContentStateReference) list.get(i3)).getComposition(), composition)) {
                    Unit unit = Unit.f175455a;
                    ArrayList arrayList = new ArrayList();
                    m15493y0(arrayList, this, composition);
                    while (!arrayList.isEmpty()) {
                        m15495z0(arrayList, null);
                        m15493y0(arrayList, this, composition);
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    private static final void m15493y0(List list, Recomposer recomposer, ControlledComposition controlledComposition) {
        list.clear();
        synchronized (recomposer.stateLock) {
            try {
                Iterator it = recomposer.compositionValuesAwaitingInsert.iterator();
                while (it.hasNext()) {
                    MovableContentStateReference movableContentStateReference = (MovableContentStateReference) it.next();
                    if (Intrinsics.m151739e(movableContentStateReference.getComposition(), controlledComposition)) {
                        list.add(movableContentStateReference);
                        it.remove();
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public final List m15495z0(List references, MutableScatterSet modifiedValues) {
        ArrayList arrayList;
        HashMap map = new HashMap(references.size());
        int size = references.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = references.get(i3);
            ControlledComposition controlledCompositionM15315b = ((MovableContentStateReference) obj).getComposition();
            Object arrayList2 = map.get(controlledCompositionM15315b);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(controlledCompositionM15315b, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            ControlledComposition controlledComposition = (ControlledComposition) entry.getKey();
            List list = (List) entry.getValue();
            ComposerKt.m15076Q(!controlledComposition.mo15143w());
            MutableSnapshot mutableSnapshotM16677p = Snapshot.INSTANCE.m16677p(m15441D0(controlledComposition), m15457M0(controlledComposition, modifiedValues));
            try {
                Snapshot snapshotM16654l = mutableSnapshotM16677p.m16654l();
                try {
                    synchronized (this.stateLock) {
                        arrayList = new ArrayList(list.size());
                        int size2 = list.size();
                        for (int i4 = 0; i4 < size2; i4++) {
                            MovableContentStateReference movableContentStateReference = (MovableContentStateReference) list.get(i4);
                            arrayList.add(TuplesKt.m150704a(movableContentStateReference, RecomposerKt.m15526d(this.compositionValuesRemoved, movableContentStateReference.getContent())));
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        if (((Pair) arrayList.get(i5)).m150682f() != null) {
                            int size4 = arrayList.size();
                            for (int i6 = 0; i6 < size4; i6++) {
                                if (((Pair) arrayList.get(i6)).m150682f() == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i7 = 0; i7 < size5; i7++) {
                                        Pair pair = (Pair) arrayList.get(i7);
                                        MovableContentStateReference movableContentStateReference2 = pair.m150682f() == null ? (MovableContentStateReference) pair.m150681e() : null;
                                        if (movableContentStateReference2 != null) {
                                            arrayList3.add(movableContentStateReference2);
                                        }
                                    }
                                    synchronized (this.stateLock) {
                                        CollectionsKt.m151060E(this.compositionValuesAwaitingInsert, arrayList3);
                                        Unit unit = Unit.f175455a;
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i8 = 0; i8 < size6; i8++) {
                                        Object obj2 = arrayList.get(i8);
                                        if (((Pair) obj2).m150682f() != null) {
                                            arrayList4.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    controlledComposition.mo15137n(arrayList);
                    Unit unit2 = Unit.f175455a;
                    mutableSnapshotM16677p.m16656s(snapshotM16654l);
                    m15476f0(mutableSnapshotM16677p);
                } catch (Throwable th) {
                    mutableSnapshotM16677p.m16656s(snapshotM16654l);
                    throw th;
                }
            } catch (Throwable th2) {
                m15476f0(mutableSnapshotM16677p);
                throw th2;
            }
        }
        return CollectionsKt.m151137o1(map.keySet());
    }

    /* JADX INFO: renamed from: J0 */
    public final void m15496J0() {
        CancellableContinuation cancellableContinuationM15479k0;
        synchronized (this.stateLock) {
            if (this.frameClockPaused) {
                this.frameClockPaused = false;
                cancellableContinuationM15479k0 = m15479k0();
            } else {
                cancellableContinuationM15479k0 = null;
            }
        }
        if (cancellableContinuationM15479k0 != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationM15479k0.resumeWith(Result.m150685b(Unit.f175455a));
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final Object m15497L0(Continuation continuation) {
        Object objM15443E0 = m15443E0(new Recomposer$runRecomposeAndApplyChanges$2(this, null), continuation);
        return objM15443E0 == IntrinsicsKt.m151432f() ? objM15443E0 : Unit.f175455a;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: a */
    public void mo15033a(ControlledComposition composition, Function2 content) throws Exception {
        boolean zMo15143w = composition.mo15143w();
        try {
            Snapshot.Companion companion = Snapshot.INSTANCE;
            MutableSnapshot mutableSnapshotM16677p = companion.m16677p(m15441D0(composition), m15457M0(composition, null));
            try {
                Snapshot snapshotM16654l = mutableSnapshotM16677p.m16654l();
                try {
                    composition.mo15135l(content);
                    Unit unit = Unit.f175455a;
                    mutableSnapshotM16677p.m16656s(snapshotM16654l);
                    m15476f0(mutableSnapshotM16677p);
                    if (!zMo15143w) {
                        companion.m16671g();
                    }
                    synchronized (this.stateLock) {
                        if (((State) this._state.getValue()).compareTo(State.ShuttingDown) > 0 && !m15486t0().contains(composition)) {
                            m15475e0(composition);
                        }
                    }
                    try {
                        m15491x0(composition);
                        try {
                            composition.mo15142v();
                            composition.mo15136m();
                            if (zMo15143w) {
                                return;
                            }
                            companion.m16671g();
                        } catch (Exception e3) {
                            m15439C0(this, e3, null, false, 6, null);
                        }
                    } catch (Exception e4) {
                        m15437B0(e4, composition, true);
                    }
                } catch (Throwable th) {
                    mutableSnapshotM16677p.m16656s(snapshotM16654l);
                    throw th;
                }
            } catch (Throwable th2) {
                m15476f0(mutableSnapshotM16677p);
                throw th2;
            }
        } catch (Exception e5) {
            m15437B0(e5, composition, true);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: b */
    public void mo15034b(MovableContentStateReference reference) {
        synchronized (this.stateLock) {
            RecomposerKt.m15525c(this.compositionValuesRemoved, reference.getContent(), reference);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: d */
    public boolean mo15036d() {
        return ((Boolean) f24892B.get()).booleanValue();
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: e */
    public boolean mo15037e() {
        return false;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: f */
    public boolean mo15038f() {
        return false;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: h */
    public int mo15040h() {
        return 1000;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m15498h0() {
        synchronized (this.stateLock) {
            try {
                if (((State) this._state.getValue()).compareTo(State.Idle) >= 0) {
                    this._state.setValue(State.ShuttingDown);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Job.DefaultImpls.m158513a(this.effectJob, null, 1, null);
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: i, reason: from getter */
    public CoroutineContext getEffectCoroutineContext() {
        return this.effectCoroutineContext;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m15499j0() {
        if (this.effectJob.mo158363b()) {
            synchronized (this.stateLock) {
                this.isClosed = true;
                Unit unit = Unit.f175455a;
            }
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: k */
    public CoroutineContext mo15043k() {
        return EmptyCoroutineContext.f175698b;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: l */
    public void mo15044l(MovableContentStateReference reference) {
        CancellableContinuation cancellableContinuationM15479k0;
        synchronized (this.stateLock) {
            this.compositionValuesAwaitingInsert.add(reference);
            cancellableContinuationM15479k0 = m15479k0();
        }
        if (cancellableContinuationM15479k0 != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationM15479k0.resumeWith(Result.m150685b(Unit.f175455a));
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: m */
    public void mo15045m(ControlledComposition composition) {
        CancellableContinuation cancellableContinuationM15479k0;
        synchronized (this.stateLock) {
            if (this.compositionInvalidations.m16066i(composition)) {
                cancellableContinuationM15479k0 = null;
            } else {
                this.compositionInvalidations.m16059b(composition);
                cancellableContinuationM15479k0 = m15479k0();
            }
        }
        if (cancellableContinuationM15479k0 != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationM15479k0.resumeWith(Result.m150685b(Unit.f175455a));
        }
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public final long getChangeCount() {
        return this.changeCount;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: n */
    public void mo15046n(MovableContentStateReference reference, MovableContentState data) {
        synchronized (this.stateLock) {
            this.compositionValueStatesAvailable.put(reference, data);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final StateFlow m15501n0() {
        return this._state;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: o */
    public MovableContentState mo15047o(MovableContentStateReference reference) {
        MovableContentState movableContentState;
        synchronized (this.stateLock) {
            movableContentState = (MovableContentState) this.compositionValueStatesAvailable.remove(reference);
        }
        return movableContentState;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: p */
    public void mo15048p(Set table) {
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: r */
    public void mo15050r(ControlledComposition composition) {
        synchronized (this.stateLock) {
            try {
                Set linkedHashSet = this.compositionsRemoved;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.compositionsRemoved = linkedHashSet;
                }
                linkedHashSet.add(composition);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: u */
    public void mo15053u(ControlledComposition composition) {
        synchronized (this.stateLock) {
            m15451I0(composition);
            this.compositionInvalidations.m16077t(composition);
            this.compositionsAwaitingApply.remove(composition);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final Object m15502v0(Continuation continuation) {
        Object objM159070B = FlowKt.m159070B(m15501n0(), new Recomposer$join$2(null), continuation);
        return objM159070B == IntrinsicsKt.m151432f() ? objM159070B : Unit.f175455a;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m15503w0() {
        synchronized (this.stateLock) {
            this.frameClockPaused = true;
            Unit unit = Unit.f175455a;
        }
    }
}
