package kotlinx.coroutines.channels;

import androidx.concurrent.futures.AbstractC1864a;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14128u3;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectClause1Impl;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectClause2Impl;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.TrySelectDetailedResult;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0004í\u0001î\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0011H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010%J\u001b\u0010(\u001a\u00020\u001e*\u00020\u001c2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J=\u0010-\u001a\u00118\u0000¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b-\u0010.J)\u0010/\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b/\u0010\u0017J\u001d\u00100\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b0\u00101J4\u00103\u001a\b\u0012\u0004\u0012\u00028\u0000022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b3\u0010.J#\u00104\u001a\u00020\u00062\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000020\u0018H\u0002¢\u0006\u0004\b4\u00101J9\u00105\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b5\u00106J9\u00107\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b7\u00106J)\u00108\u001a\u00020\u001e*\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010;J-\u0010=\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0004\b=\u0010>J-\u0010?\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0004\b?\u0010>J\u0019\u0010A\u001a\u00020\u00062\b\b\u0002\u0010@\u001a\u00020\u0011H\u0002¢\u0006\u0004\bA\u0010BJ#\u0010E\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\n\u0010D\u001a\u0006\u0012\u0002\b\u00030CH\u0002¢\u0006\u0004\bE\u0010FJ%\u0010I\u001a\u0004\u0018\u00010\u001c2\b\u0010G\u001a\u0004\u0018\u00010\u001c2\b\u0010H\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bI\u0010JJ%\u0010K\u001a\u00020\u00062\n\u0010D\u001a\u0006\u0012\u0002\b\u00030C2\b\u0010G\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bK\u0010LJ\u001b\u0010M\u001a\u00020\u00062\n\u0010D\u001a\u0006\u0012\u0002\b\u00030CH\u0002¢\u0006\u0004\bM\u0010NJ%\u0010O\u001a\u0004\u0018\u00010\u001c2\b\u0010G\u001a\u0004\u0018\u00010\u001c2\b\u0010H\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bO\u0010JJ%\u0010P\u001a\u0004\u0018\u00010\u001c2\b\u0010G\u001a\u0004\u0018\u00010\u001c2\b\u0010H\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bP\u0010JJ%\u0010Q\u001a\u0004\u0018\u00010\u001c2\b\u0010G\u001a\u0004\u0018\u00010\u001c2\b\u0010H\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bQ\u0010JJ\u000f\u0010R\u001a\u00020\u0006H\u0002¢\u0006\u0004\bR\u0010;J\u000f\u0010S\u001a\u00020\u0006H\u0002¢\u0006\u0004\bS\u0010;J\u000f\u0010T\u001a\u00020\u0006H\u0002¢\u0006\u0004\bT\u0010;J\u000f\u0010U\u001a\u00020\u0006H\u0002¢\u0006\u0004\bU\u0010;J\u000f\u0010V\u001a\u00020\u0006H\u0002¢\u0006\u0004\bV\u0010;J\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010W\u001a\u00020\u0011H\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u0011H\u0002¢\u0006\u0004\bZ\u0010BJ\u0015\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b[\u0010\\J\u001d\u0010^\u001a\u00020\u00112\f\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b^\u0010_J\u001d\u0010`\u001a\u00020\u00062\f\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b`\u0010aJ%\u0010c\u001a\u00020\u00062\f\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010b\u001a\u00020\u0011H\u0002¢\u0006\u0004\bc\u0010dJ\u0013\u0010e\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\be\u0010fJ\u0013\u0010g\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\bg\u0010fJ\u001b\u0010i\u001a\u00020\u0006*\u00020\u00152\u0006\u0010h\u001a\u00020\u001eH\u0002¢\u0006\u0004\bi\u0010jJ\u001f\u0010m\u001a\u00020\u001e2\u0006\u0010k\u001a\u00020\u00112\u0006\u0010l\u001a\u00020\u001eH\u0002¢\u0006\u0004\bm\u0010nJ-\u0010p\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010o\u001a\u00020\u0011H\u0002¢\u0006\u0004\bp\u0010>J-\u0010s\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010q\u001a\u00020\u00112\f\u0010r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bs\u0010tJ-\u0010u\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010q\u001a\u00020\u00112\f\u0010r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bu\u0010tJ5\u0010w\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010q\u001a\u00020\u00112\f\u0010r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010v\u001a\u00020\u0011H\u0002¢\u0006\u0004\bw\u0010xJ%\u0010y\u001a\u00020\u00062\u0006\u0010q\u001a\u00020\u00112\f\u0010r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020\u00062\u0006\u0010{\u001a\u00020\u0011H\u0002¢\u0006\u0004\b|\u0010BJ\u0017\u0010}\u001a\u00020\u00062\u0006\u0010{\u001a\u00020\u0011H\u0002¢\u0006\u0004\b}\u0010BJK\u0010\u0081\u0001\u001a!\u0012\u0004\u0012\u00020\u007f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000002\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0004\u0012\u00020\u00060~*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J3\u0010\u0085\u0001\u001a\u00020\u00062\u0007\u0010\u0083\u0001\u001a\u00020\u007f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u0000022\b\u0010\u0084\u0001\u001a\u00030\u0080\u0001H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001JP\u0010\u0088\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u007f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0004\u0012\u00020\u00060\u0087\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001JE\u0010\u008a\u0001\u001a\u001b\u0012\u0004\u0012\u00020\u007f\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0004\u0012\u00020\u00060~*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u0082\u0001J-\u0010\u008b\u0001\u001a\u00020\u00062\u0007\u0010\u0083\u0001\u001a\u00020\u007f2\u0006\u0010\u000b\u001a\u00028\u00002\b\u0010\u0084\u0001\u001a\u00030\u0080\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u0086\u0001J\u001a\u0010\u008c\u0001\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0005\b\u008c\u0001\u0010\rJ \u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006022\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001a\u0010\u008f\u0001\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00028\u0000H\u0090@¢\u0006\u0005\b\u008f\u0001\u0010\rJ \u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006022\u0006\u0010\u000b\u001a\u00028\u0000H\u0004¢\u0006\u0006\b\u0090\u0001\u0010\u008e\u0001J\u0012\u0010\u0091\u0001\u001a\u00020\u001eH\u0010¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0011\u0010\u0093\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0093\u0001\u0010;J\u0011\u0010\u0094\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0094\u0001\u0010;J\u0013\u0010\u0095\u0001\u001a\u00028\u0000H\u0096@¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00028\u000002H\u0096@¢\u0006\u0006\b\u0097\u0001\u0010\u0096\u0001J\u0018\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00028\u000002H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001a\u0010\u009b\u0001\u001a\u00020\u00062\u0007\u0010\u009a\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b\u009b\u0001\u0010BJ\u0019\u0010\u009c\u0001\u001a\u00020\u00062\u0006\u0010o\u001a\u00020\u0011H\u0000¢\u0006\u0005\b\u009c\u0001\u0010BJ'\u0010\u009d\u0001\u001a\u00020\u00062\n\u0010D\u001a\u0006\u0012\u0002\b\u00030C2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0005\b\u009d\u0001\u0010LJ\u001a\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u009e\u0001H\u0096\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0011\u0010¡\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b¡\u0001\u0010;J\u001d\u0010¢\u0001\u001a\u00020\u001e2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u007fH\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J#\u0010¦\u0001\u001a\u00020\u00062\u0011\u0010\u0083\u0001\u001a\f\u0018\u00010¤\u0001j\u0005\u0018\u0001`¥\u0001¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001d\u0010¨\u0001\u001a\u00020\u001e2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u007fH\u0010¢\u0006\u0006\b¨\u0001\u0010£\u0001J&\u0010ª\u0001\u001a\u00020\u001e2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u007f2\u0007\u0010©\u0001\u001a\u00020\u001eH\u0014¢\u0006\u0006\bª\u0001\u0010«\u0001J9\u0010\u00ad\u0001\u001a\u00020\u00062%\u0010¬\u0001\u001a \u0012\u0016\u0012\u0014\u0018\u00010\u007f¢\u0006\r\b+\u0012\t\b,\u0012\u0005\b\b(\u0083\u0001\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0012\u0010¯\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0006\b¯\u0001\u0010\u0092\u0001J\u0013\u0010±\u0001\u001a\u00030°\u0001H\u0016¢\u0006\u0006\b±\u0001\u0010²\u0001R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b<\u0010³\u0001R0\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010´\u0001R\u0093\u0001\u0010»\u0001\u001aw\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030C¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(D\u0012\u0016\u0012\u0014\u0018\u00010\u001c¢\u0006\r\b+\u0012\t\b,\u0012\u0005\b\b(µ\u0001\u0012\u0016\u0012\u0014\u0018\u00010\u001c¢\u0006\r\b+\u0012\t\b,\u0012\u0005\b\b(¶\u0001\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u007f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0004\u0012\u00020\u00060\u0087\u0001\u0018\u00010\u0087\u0001j\u0005\u0018\u0001`·\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b¸\u0001\u0010¹\u0001\u0012\u0005\bº\u0001\u0010;R\u0017\u0010¾\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001R\u0017\u0010À\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010\u0092\u0001R\u0017\u0010Ã\u0001\u001a\u00020\u007f8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u001a\u0010Å\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010%R\u001a\u0010Ç\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÆ\u0001\u0010%R\u0016\u0010b\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010½\u0001R\u0017\u0010Ê\u0001\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\bÉ\u0001\u0010½\u0001R1\u0010Ï\u0001\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000Ë\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÎ\u0001\u0010;\u001a\u0006\bÌ\u0001\u0010Í\u0001R%\u0010Ô\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000Ð\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÓ\u0001\u0010;\u001a\u0006\bÑ\u0001\u0010Ò\u0001R+\u0010×\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000020Ð\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÖ\u0001\u0010;\u001a\u0006\bÕ\u0001\u0010Ò\u0001R\u0019\u0010Ù\u0001\u001a\u0004\u0018\u00010\u007f8DX\u0084\u0004¢\u0006\b\u001a\u0006\bØ\u0001\u0010Â\u0001R\u0017\u0010Û\u0001\u001a\u00020\u007f8DX\u0084\u0004¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Â\u0001R\u0017\u0010Ý\u0001\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\b\u001a\u0006\bÜ\u0001\u0010\u0092\u0001R\u001d\u0010ß\u0001\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000e\u0012\u0005\bÞ\u0001\u0010;\u001a\u0005\b\u0001\u0010\u0092\u0001R\u001d\u0010l\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bá\u0001\u0010;\u001a\u0006\bà\u0001\u0010\u0092\u0001R\r\u0010ã\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004R\r\u0010ä\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004R\r\u0010å\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004R\r\u0010æ\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004R\u0019\u0010è\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0ç\u00018\u0002X\u0082\u0004R\u0019\u0010é\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0ç\u00018\u0002X\u0082\u0004R\u0019\u0010ê\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0ç\u00018\u0002X\u0082\u0004R\u0015\u0010ë\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0ç\u00018\u0002X\u0082\u0004R\u0015\u0010ì\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0ç\u00018\u0002X\u0082\u0004¨\u0006ï\u0001"}, m150671d2 = {"Lkotlinx/coroutines/channels/BufferedChannel;", "E", "Lkotlinx/coroutines/channels/Channel;", "", "capacity", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "element", "U0", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ChannelSegment;", C14128u3.f103866i, "index", "", "s", "t1", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/Waiter;", "b1", "(Lkotlinx/coroutines/Waiter;Lkotlinx/coroutines/channels/ChannelSegment;I)V", "Lkotlinx/coroutines/CancellableContinuation;", "cont", "V0", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "", "waiter", "", "closed", "D1", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLjava/lang/Object;Z)I", "E1", "curSendersAndCloseStatus", "u1", "(J)Z", "curSenders", "V", "w1", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "r", "Lkotlin/ParameterName;", "name", "j1", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a1", "R0", "(Lkotlinx/coroutines/CancellableContinuation;)V", "Lkotlinx/coroutines/channels/ChannelResult;", "i1", "Q0", "B1", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLjava/lang/Object;)Ljava/lang/Object;", "C1", "x1", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/ChannelSegment;I)Z", "e0", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "z1", "(Lkotlinx/coroutines/channels/ChannelSegment;IJ)Z", "A1", "nAttempts", "y0", "(J)V", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "T0", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)V", "ignoredParam", "selectResult", "f1", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "k1", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", "S0", "(Lkotlinx/coroutines/selects/SelectInstance;)V", "c1", "e1", "d1", "A0", "L0", "K0", "J0", "c0", "sendersCur", "b0", "(J)Lkotlinx/coroutines/channels/ChannelSegment;", "a0", "Y", "()Lkotlinx/coroutines/channels/ChannelSegment;", "lastSegment", "I0", "(Lkotlinx/coroutines/channels/ChannelSegment;)J", "m1", "(Lkotlinx/coroutines/channels/ChannelSegment;)V", "sendersCounter", "X", "(Lkotlinx/coroutines/channels/ChannelSegment;J)V", "n1", "(Lkotlinx/coroutines/Waiter;)V", "o1", "receiver", "p1", "(Lkotlinx/coroutines/Waiter;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "C0", "(JZ)Z", "globalIndex", "B0", "id", "startFrom", "h0", "(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", "g0", "currentBufferEndCounter", "f0", "(JLkotlinx/coroutines/channels/ChannelSegment;J)Lkotlinx/coroutines/channels/ChannelSegment;", "M0", "(JLkotlinx/coroutines/channels/ChannelSegment;)V", "value", "G1", "F1", "Lkotlin/reflect/KFunction3;", "", "Lkotlin/coroutines/CoroutineContext;", "U", "(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/KFunction;", "cause", "context", "N0", "(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/Function3;", "R", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lkotlin/jvm/functions/Function3;", "S", "O0", "H", "A", "(Ljava/lang/Object;)Ljava/lang/Object;", "r1", "y1", "v1", "()Z", "X0", "W0", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D", "C", "()Ljava/lang/Object;", "globalCellIndex", "d0", "H1", "l1", "Lkotlinx/coroutines/channels/ChannelIterator;", "iterator", "()Lkotlinx/coroutines/channels/ChannelIterator;", "P0", "f", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "c", "(Ljava/util/concurrent/CancellationException;)V", "W", "cancel", "Z", "(Ljava/lang/Throwable;Z)Z", "handler", "z", "(Lkotlin/jvm/functions/Function1;)V", "x0", "", "toString", "()Ljava/lang/String;", "I", "Lkotlin/jvm/functions/Function1;", "param", "internalResult", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function3;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "onUndeliveredElementReceiveCancellationConstructor", "j0", "()J", "bufferEndCounter", "H0", "isRendezvousOrUnlimited", "o0", "()Ljava/lang/Throwable;", "receiveException", "F0", "isClosedForSend0", "E0", "isClosedForReceive0", "v0", "r0", "receiversCounter", "Lkotlinx/coroutines/selects/SelectClause2;", "o", "()Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend$annotations", "onSend", "Lkotlinx/coroutines/selects/SelectClause1;", "F", "()Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive$annotations", "onReceive", "B", "getOnReceiveCatching$annotations", "onReceiveCatching", "l0", "closeCause", "s0", "sendException", "G0", "isConflatedDropOldest", "isClosedForSend$annotations", "isClosedForSend", "D0", "isClosedForReceive$annotations", "Lkotlinx/atomicfu/AtomicLong;", "sendersAndCloseStatus", "receivers", "bufferEnd", "completedExpandBuffersAndPauseFlag", "Lkotlinx/atomicfu/AtomicRef;", "sendSegment", "receiveSegment", "bufferEndSegment", "_closeCause", "closeHandler", "SendBroadcast", "BufferedChannelIterator", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class BufferedChannel<E> implements Channel<E> {

    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ AtomicLongFieldUpdater f180867f = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: g */
    private static final /* synthetic */ AtomicLongFieldUpdater f180868g = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers$volatile");

    /* JADX INFO: renamed from: h */
    private static final /* synthetic */ AtomicLongFieldUpdater f180869h = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ AtomicLongFieldUpdater f180870i = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: j */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180871j = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: k */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180872k = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: l */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180873l = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: m */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180874m = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180875n = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int capacity;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1 onUndeliveredElement;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function3 onUndeliveredElementReceiveCancellationConstructor;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000e\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005H\u0096B¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0012R\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;", "Lkotlinx/coroutines/channels/ChannelIterator;", "Lkotlinx/coroutines/Waiter;", "<init>", "(Lkotlinx/coroutines/channels/BufferedChannel;)V", "", "g", "()Z", "Lkotlinx/coroutines/channels/ChannelSegment;", C14128u3.f103866i, "", "index", "", "r", "f", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "h", "()V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Segment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/internal/Segment;I)V", "next", "()Ljava/lang/Object;", "element", "i", "(Ljava/lang/Object;)Z", "j", "", "Ljava/lang/Object;", "receiveResult", "Lkotlinx/coroutines/CancellableContinuationImpl;", "c", "Lkotlinx/coroutines/CancellableContinuationImpl;", "continuation", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class BufferedChannelIterator implements ChannelIterator<E>, Waiter {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private Object receiveResult = BufferedChannelKt.f180919p;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private CancellableContinuationImpl continuation;

        public BufferedChannelIterator() {
        }

        /* JADX INFO: renamed from: f */
        private final Object m158837f(ChannelSegment channelSegment, int i3, long j3, Continuation continuation) {
            Boolean boolM151433a;
            BufferedChannel bufferedChannel = BufferedChannel.this;
            CancellableContinuationImpl cancellableContinuationImplM158348b = CancellableContinuationKt.m158348b(IntrinsicsKt.m151429c(continuation));
            try {
                this.continuation = cancellableContinuationImplM158348b;
                Object objM158708B1 = bufferedChannel.m158708B1(channelSegment, i3, j3, this);
                if (objM158708B1 != BufferedChannelKt.f180916m) {
                    Function3 function3M158735R = null;
                    if (objM158708B1 == BufferedChannelKt.f180918o) {
                        if (j3 < bufferedChannel.m158830v0()) {
                            channelSegment.m159383b();
                        }
                        ChannelSegment channelSegment2 = (ChannelSegment) BufferedChannel.m158789p0().get(bufferedChannel);
                        while (true) {
                            if (bufferedChannel.m158814D0()) {
                                m158839h();
                                break;
                            }
                            long andIncrement = BufferedChannel.m158792q0().getAndIncrement(bufferedChannel);
                            int i4 = BufferedChannelKt.f180905b;
                            long j4 = andIncrement / ((long) i4);
                            int i5 = (int) (andIncrement % ((long) i4));
                            if (channelSegment2.id != j4) {
                                ChannelSegment channelSegmentM158765g0 = bufferedChannel.m158765g0(j4, channelSegment2);
                                if (channelSegmentM158765g0 != null) {
                                    channelSegment2 = channelSegmentM158765g0;
                                }
                            }
                            Object objM158708B2 = bufferedChannel.m158708B1(channelSegment2, i5, andIncrement, this);
                            if (objM158708B2 == BufferedChannelKt.f180916m) {
                                bufferedChannel.m158751a1(this, channelSegment2, i5);
                                break;
                            }
                            if (objM158708B2 == BufferedChannelKt.f180918o) {
                                if (andIncrement < bufferedChannel.m158830v0()) {
                                    channelSegment2.m159383b();
                                }
                            } else {
                                if (objM158708B2 == BufferedChannelKt.f180917n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                channelSegment2.m159383b();
                                this.receiveResult = objM158708B2;
                                this.continuation = null;
                                boolM151433a = Boxing.m151433a(true);
                                Function1 function1 = bufferedChannel.onUndeliveredElement;
                                if (function1 != null) {
                                    function3M158735R = bufferedChannel.m158735R(function1, objM158708B2);
                                }
                            }
                        }
                    } else {
                        channelSegment.m159383b();
                        this.receiveResult = objM158708B1;
                        this.continuation = null;
                        boolM151433a = Boxing.m151433a(true);
                        Function1 function2 = bufferedChannel.onUndeliveredElement;
                        if (function2 != null) {
                            function3M158735R = bufferedChannel.m158735R(function2, objM158708B1);
                        }
                    }
                    cancellableContinuationImplM158348b.mo158296I(boolM151433a, function3M158735R);
                    break;
                }
                bufferedChannel.m158751a1(this, channelSegment, i3);
                Object objM158345v = cancellableContinuationImplM158348b.m158345v();
                if (objM158345v == IntrinsicsKt.m151432f()) {
                    DebugProbesKt.m151451c(continuation);
                }
                return objM158345v;
            } catch (Throwable th) {
                cancellableContinuationImplM158348b.m158332L();
                throw th;
            }
        }

        /* JADX INFO: renamed from: g */
        private final boolean m158838g() throws Throwable {
            this.receiveResult = BufferedChannelKt.m158884z();
            Throwable thM158825l0 = BufferedChannel.this.m158825l0();
            if (thM158825l0 == null) {
                return false;
            }
            throw StackTraceRecoveryKt.m159511a(thM158825l0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final void m158839h() {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            Intrinsics.m151741g(cancellableContinuationImpl);
            this.continuation = null;
            this.receiveResult = BufferedChannelKt.m158884z();
            Throwable thM158825l0 = BufferedChannel.this.m158825l0();
            if (thM158825l0 == null) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationImpl.resumeWith(Result.m150685b(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuationImpl.resumeWith(Result.m150685b(ResultKt.m150694a(thM158825l0)));
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        /* JADX INFO: renamed from: a */
        public Object mo158840a(Continuation continuation) throws Throwable {
            boolean zM158838g = true;
            if (this.receiveResult == BufferedChannelKt.f180919p || this.receiveResult == BufferedChannelKt.m158884z()) {
                BufferedChannel bufferedChannel = BufferedChannel.this;
                ChannelSegment channelSegment = (ChannelSegment) BufferedChannel.m158789p0().get(bufferedChannel);
                while (!bufferedChannel.m158814D0()) {
                    long andIncrement = BufferedChannel.m158792q0().getAndIncrement(bufferedChannel);
                    int i3 = BufferedChannelKt.f180905b;
                    long j3 = andIncrement / ((long) i3);
                    int i4 = (int) (andIncrement % ((long) i3));
                    if (channelSegment.id != j3) {
                        ChannelSegment channelSegmentM158765g0 = bufferedChannel.m158765g0(j3, channelSegment);
                        if (channelSegmentM158765g0 == null) {
                            continue;
                        } else {
                            channelSegment = channelSegmentM158765g0;
                        }
                    }
                    Object objM158708B1 = bufferedChannel.m158708B1(channelSegment, i4, andIncrement, null);
                    if (objM158708B1 == BufferedChannelKt.f180916m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objM158708B1 == BufferedChannelKt.f180918o) {
                        if (andIncrement < bufferedChannel.m158830v0()) {
                            channelSegment.m159383b();
                        }
                    } else {
                        if (objM158708B1 == BufferedChannelKt.f180917n) {
                            return m158837f(channelSegment, i4, andIncrement, continuation);
                        }
                        channelSegment.m159383b();
                        this.receiveResult = objM158708B1;
                    }
                }
                zM158838g = m158838g();
            }
            return Boxing.m151433a(zM158838g);
        }

        @Override // kotlinx.coroutines.Waiter
        /* JADX INFO: renamed from: b */
        public void mo158336b(Segment segment, int index) {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.mo158336b(segment, index);
            }
        }

        /* JADX INFO: renamed from: i */
        public final boolean m158841i(Object element) {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            Intrinsics.m151741g(cancellableContinuationImpl);
            this.continuation = null;
            this.receiveResult = element;
            Boolean bool = Boolean.TRUE;
            BufferedChannel bufferedChannel = BufferedChannel.this;
            Function1 function1 = bufferedChannel.onUndeliveredElement;
            return BufferedChannelKt.m158857B(cancellableContinuationImpl, bool, function1 != null ? bufferedChannel.m158735R(function1, element) : null);
        }

        /* JADX INFO: renamed from: j */
        public final void m158842j() {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            Intrinsics.m151741g(cancellableContinuationImpl);
            this.continuation = null;
            this.receiveResult = BufferedChannelKt.m158884z();
            Throwable thM158825l0 = BufferedChannel.this.m158825l0();
            if (thM158825l0 == null) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationImpl.resumeWith(Result.m150685b(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuationImpl.resumeWith(Result.m150685b(ResultKt.m150694a(thM158825l0)));
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public Object next() throws Throwable {
            Object obj = this.receiveResult;
            if (obj == BufferedChannelKt.f180919p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.receiveResult = BufferedChannelKt.f180919p;
            if (obj != BufferedChannelKt.m158884z()) {
                return obj;
            }
            throw StackTraceRecoveryKt.m159511a(BufferedChannel.this.m158786o0());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\f\u001a\u00020\u000b2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$SendBroadcast;", "Lkotlinx/coroutines/Waiter;", "Lkotlinx/coroutines/CancellableContinuation;", "", "cont", "<init>", "(Lkotlinx/coroutines/CancellableContinuation;)V", "Lkotlinx/coroutines/internal/Segment;", C14128u3.f103866i, "", "index", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/internal/Segment;I)V", "c", "Lkotlinx/coroutines/CancellableContinuation;", "a", "()Lkotlinx/coroutines/CancellableContinuation;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private static final class SendBroadcast implements Waiter {

        /* JADX INFO: renamed from: b */
        private final /* synthetic */ CancellableContinuationImpl f180882b;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final CancellableContinuation cont;

        public SendBroadcast(CancellableContinuation cancellableContinuation) {
            Intrinsics.m151742h(cancellableContinuation, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
            this.f180882b = (CancellableContinuationImpl) cancellableContinuation;
            this.cont = cancellableContinuation;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CancellableContinuation getCont() {
            return this.cont;
        }

        @Override // kotlinx.coroutines.Waiter
        /* JADX INFO: renamed from: b */
        public void mo158336b(Segment segment, int index) {
            this.f180882b.mo158336b(segment, index);
        }
    }

    public BufferedChannel(int i3, Function1 function1) {
        this.capacity = i3;
        this.onUndeliveredElement = function1;
        if (i3 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i3 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = BufferedChannelKt.m158856A(i3);
        this.completedExpandBuffersAndPauseFlag$volatile = m158774j0();
        ChannelSegment channelSegment = new ChannelSegment(0L, null, this, 3);
        this.sendSegment$volatile = channelSegment;
        this.receiveSegment$volatile = channelSegment;
        if (m158717H0()) {
            channelSegment = BufferedChannelKt.f180904a;
            Intrinsics.m151742h(channelSegment, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = channelSegment;
        this.onUndeliveredElementReceiveCancellationConstructor = function1 != null ? new Function3() { // from class: kotlinx.coroutines.channels.a
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BufferedChannel.m158747Y0(this.f181182b, (SelectInstance) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = BufferedChannelKt.f180922s;
    }

    public /* synthetic */ BufferedChannel(int i3, Function1 function1, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, (i4 & 2) != 0 ? null : function1);
    }

    /* JADX INFO: renamed from: A0 */
    private final void m158705A0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180875n;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!AbstractC1864a.m23946a(atomicReferenceFieldUpdater, this, obj, obj == null ? BufferedChannelKt.f180920q : BufferedChannelKt.f180921r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(m158825l0());
    }

    /* JADX INFO: renamed from: A1 */
    private final boolean m158706A1(ChannelSegment segment, int index, long b3) {
        while (true) {
            Object objM158911B = segment.m158911B(index);
            if (objM158911B instanceof Waiter) {
                if (b3 < f180868g.get(this)) {
                    if (segment.m158918v(index, objM158911B, new WaiterEB((Waiter) objM158911B))) {
                        return true;
                    }
                } else if (segment.m158918v(index, objM158911B, BufferedChannelKt.f180910g)) {
                    if (m158807x1(objM158911B, segment, index)) {
                        segment.m158914F(index, BufferedChannelKt.f180907d);
                        return true;
                    }
                    segment.m158914F(index, BufferedChannelKt.f180913j);
                    segment.m158912C(index, false);
                    return false;
                }
            } else {
                if (objM158911B == BufferedChannelKt.f180913j) {
                    return false;
                }
                if (objM158911B == null) {
                    if (segment.m158918v(index, objM158911B, BufferedChannelKt.f180908e)) {
                        return true;
                    }
                } else {
                    if (objM158911B == BufferedChannelKt.f180907d || objM158911B == BufferedChannelKt.f180911h || objM158911B == BufferedChannelKt.f180912i || objM158911B == BufferedChannelKt.f180914k || objM158911B == BufferedChannelKt.m158884z()) {
                        return true;
                    }
                    if (objM158911B != BufferedChannelKt.f180909f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objM158911B).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    private final boolean m158707B0(ChannelSegment segment, int index, long globalIndex) {
        Object objM158911B;
        do {
            objM158911B = segment.m158911B(index);
            if (objM158911B != null && objM158911B != BufferedChannelKt.f180908e) {
                if (objM158911B == BufferedChannelKt.f180907d) {
                    return true;
                }
                if (objM158911B == BufferedChannelKt.f180913j || objM158911B == BufferedChannelKt.m158884z() || objM158911B == BufferedChannelKt.f180912i || objM158911B == BufferedChannelKt.f180911h) {
                    return false;
                }
                if (objM158911B == BufferedChannelKt.f180910g) {
                    return true;
                }
                return objM158911B != BufferedChannelKt.f180909f && globalIndex == m158827r0();
            }
        } while (!segment.m158918v(index, objM158911B, BufferedChannelKt.f180911h));
        m158760e0();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B1 */
    public final Object m158708B1(ChannelSegment segment, int index, long r2, Object waiter) {
        Object objM158911B = segment.m158911B(index);
        if (objM158911B == null) {
            if (r2 >= (f180867f.get(this) & 1152921504606846975L)) {
                if (waiter == null) {
                    return BufferedChannelKt.f180917n;
                }
                if (segment.m158918v(index, objM158911B, waiter)) {
                    m158760e0();
                    return BufferedChannelKt.f180916m;
                }
            }
        } else if (objM158911B == BufferedChannelKt.f180907d && segment.m158918v(index, objM158911B, BufferedChannelKt.f180912i)) {
            m158760e0();
            return segment.m158913D(index);
        }
        return m158710C1(segment, index, r2, waiter);
    }

    /* JADX INFO: renamed from: C0 */
    private final boolean m158709C0(long sendersAndCloseStatusCur, boolean isClosedForReceive) {
        int i3 = (int) (sendersAndCloseStatusCur >> 60);
        if (i3 == 0 || i3 == 1) {
            return false;
        }
        if (i3 == 2) {
            m158753b0(sendersAndCloseStatusCur & 1152921504606846975L);
            if (isClosedForReceive && m158832x0()) {
                return false;
            }
        } else {
            if (i3 != 3) {
                throw new IllegalStateException(("unexpected close status: " + i3).toString());
            }
            m158750a0(sendersAndCloseStatusCur & 1152921504606846975L);
        }
        return true;
    }

    /* JADX INFO: renamed from: C1 */
    private final Object m158710C1(ChannelSegment segment, int index, long r2, Object waiter) {
        while (true) {
            Object objM158911B = segment.m158911B(index);
            if (objM158911B == null || objM158911B == BufferedChannelKt.f180908e) {
                if (r2 < (f180867f.get(this) & 1152921504606846975L)) {
                    if (segment.m158918v(index, objM158911B, BufferedChannelKt.f180911h)) {
                        m158760e0();
                        return BufferedChannelKt.f180918o;
                    }
                } else {
                    if (waiter == null) {
                        return BufferedChannelKt.f180917n;
                    }
                    if (segment.m158918v(index, objM158911B, waiter)) {
                        m158760e0();
                        return BufferedChannelKt.f180916m;
                    }
                }
            } else {
                if (objM158911B != BufferedChannelKt.f180907d) {
                    if (objM158911B != BufferedChannelKt.f180913j && objM158911B != BufferedChannelKt.f180911h) {
                        if (objM158911B == BufferedChannelKt.m158884z()) {
                            m158760e0();
                            return BufferedChannelKt.f180918o;
                        }
                        if (objM158911B != BufferedChannelKt.f180910g && segment.m158918v(index, objM158911B, BufferedChannelKt.f180909f)) {
                            boolean z2 = objM158911B instanceof WaiterEB;
                            if (z2) {
                                objM158911B = ((WaiterEB) objM158911B).waiter;
                            }
                            if (m158807x1(objM158911B, segment, index)) {
                                segment.m158914F(index, BufferedChannelKt.f180912i);
                                m158760e0();
                                return segment.m158913D(index);
                            }
                            segment.m158914F(index, BufferedChannelKt.f180913j);
                            segment.m158912C(index, false);
                            if (z2) {
                                m158760e0();
                            }
                            return BufferedChannelKt.f180918o;
                        }
                    }
                    return BufferedChannelKt.f180918o;
                }
                if (segment.m158918v(index, objM158911B, BufferedChannelKt.f180912i)) {
                    m158760e0();
                    return segment.m158913D(index);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D1 */
    public final int m158711D1(ChannelSegment segment, int index, Object element, long s2, Object waiter, boolean closed) {
        segment.m158915G(index, element);
        if (closed) {
            return m158713E1(segment, index, element, s2, waiter, closed);
        }
        Object objM158911B = segment.m158911B(index);
        if (objM158911B == null) {
            if (m158743V(s2)) {
                if (segment.m158918v(index, null, BufferedChannelKt.f180907d)) {
                    return 1;
                }
            } else {
                if (waiter == null) {
                    return 3;
                }
                if (segment.m158918v(index, null, waiter)) {
                    return 2;
                }
            }
        } else if (objM158911B instanceof Waiter) {
            segment.m158919w(index);
            if (m158805w1(objM158911B, element)) {
                segment.m158914F(index, BufferedChannelKt.f180912i);
                m158820W0();
                return 0;
            }
            if (segment.m158920x(index, BufferedChannelKt.f180914k) != BufferedChannelKt.f180914k) {
                segment.m158912C(index, true);
            }
            return 5;
        }
        return m158713E1(segment, index, element, s2, waiter, closed);
    }

    /* JADX INFO: renamed from: E0 */
    private final boolean m158712E0(long j3) {
        return m158709C0(j3, true);
    }

    /* JADX INFO: renamed from: E1 */
    private final int m158713E1(ChannelSegment segment, int index, Object element, long s2, Object waiter, boolean closed) {
        while (true) {
            Object objM158911B = segment.m158911B(index);
            if (objM158911B == null) {
                if (!m158743V(s2) || closed) {
                    if (closed) {
                        if (segment.m158918v(index, null, BufferedChannelKt.f180913j)) {
                            segment.m158912C(index, false);
                            return 4;
                        }
                    } else {
                        if (waiter == null) {
                            return 3;
                        }
                        if (segment.m158918v(index, null, waiter)) {
                            return 2;
                        }
                    }
                } else if (segment.m158918v(index, null, BufferedChannelKt.f180907d)) {
                    return 1;
                }
            } else {
                if (objM158911B != BufferedChannelKt.f180908e) {
                    if (objM158911B == BufferedChannelKt.f180914k) {
                        segment.m158919w(index);
                        return 5;
                    }
                    if (objM158911B == BufferedChannelKt.f180911h) {
                        segment.m158919w(index);
                        return 5;
                    }
                    if (objM158911B == BufferedChannelKt.m158884z()) {
                        segment.m158919w(index);
                        m158755c0();
                        return 4;
                    }
                    segment.m158919w(index);
                    if (objM158911B instanceof WaiterEB) {
                        objM158911B = ((WaiterEB) objM158911B).waiter;
                    }
                    if (m158805w1(objM158911B, element)) {
                        segment.m158914F(index, BufferedChannelKt.f180912i);
                        m158820W0();
                        return 0;
                    }
                    if (segment.m158920x(index, BufferedChannelKt.f180914k) != BufferedChannelKt.f180914k) {
                        segment.m158912C(index, true);
                    }
                    return 5;
                }
                if (segment.m158918v(index, objM158911B, BufferedChannelKt.f180907d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public final boolean m158714F0(long j3) {
        return m158709C0(j3, false);
    }

    /* JADX INFO: renamed from: F1 */
    private final void m158715F1(long value) {
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f180868g;
        do {
            j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= value) {
                return;
            }
        } while (!f180868g.compareAndSet(this, j3, value));
    }

    /* JADX INFO: renamed from: G1 */
    private final void m158716G1(long value) {
        long j3;
        long j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f180867f;
        do {
            j3 = atomicLongFieldUpdater.get(this);
            j4 = 1152921504606846975L & j3;
            if (j4 >= value) {
                return;
            }
        } while (!f180867f.compareAndSet(this, j3, BufferedChannelKt.m158881w(j4, (int) (j3 >> 60))));
    }

    /* JADX INFO: renamed from: H0 */
    private final boolean m158717H0() {
        long jM158774j0 = m158774j0();
        return jM158774j0 == 0 || jM158774j0 == Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: I0 */
    private final long m158719I0(ChannelSegment lastSegment) {
        do {
            int i3 = BufferedChannelKt.f180905b;
            while (true) {
                i3--;
                if (-1 < i3) {
                    long j3 = (lastSegment.id * ((long) BufferedChannelKt.f180905b)) + ((long) i3);
                    if (j3 >= m158827r0()) {
                        while (true) {
                            Object objM158911B = lastSegment.m158911B(i3);
                            if (objM158911B != null && objM158911B != BufferedChannelKt.f180908e) {
                                if (objM158911B != BufferedChannelKt.f180907d) {
                                    break;
                                }
                                return j3;
                            }
                            if (lastSegment.m158918v(i3, objM158911B, BufferedChannelKt.m158884z())) {
                                lastSegment.m159502t();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            lastSegment = (ChannelSegment) lastSegment.m159385h();
        } while (lastSegment != null);
        return -1L;
    }

    /* JADX INFO: renamed from: J0 */
    private final void m158721J0() {
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f180867f;
        do {
            j3 = atomicLongFieldUpdater.get(this);
            if (((int) (j3 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, BufferedChannelKt.m158881w(1152921504606846975L & j3, 1)));
    }

    /* JADX INFO: renamed from: K0 */
    private final void m158723K0() {
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f180867f;
        do {
            j3 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, BufferedChannelKt.m158881w(1152921504606846975L & j3, 3)));
    }

    /* JADX INFO: renamed from: L0 */
    private final void m158725L0() {
        long j3;
        long jM158881w;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f180867f;
        do {
            j3 = atomicLongFieldUpdater.get(this);
            int i3 = (int) (j3 >> 60);
            if (i3 == 0) {
                jM158881w = BufferedChannelKt.m158881w(j3 & 1152921504606846975L, 2);
            } else if (i3 != 1) {
                return;
            } else {
                jM158881w = BufferedChannelKt.m158881w(j3 & 1152921504606846975L, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, jM158881w));
    }

    /* JADX INFO: renamed from: M0 */
    private final void m158727M0(long id, ChannelSegment startFrom) {
        ChannelSegment channelSegment;
        ChannelSegment channelSegment2;
        while (startFrom.id < id && (channelSegment2 = (ChannelSegment) startFrom.m159384f()) != null) {
            startFrom = channelSegment2;
        }
        while (true) {
            if (!startFrom.mo159386k() || (channelSegment = (ChannelSegment) startFrom.m159384f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180873l;
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= startFrom.id) {
                        return;
                    }
                    if (!startFrom.m159503u()) {
                        break;
                    }
                    if (AbstractC1864a.m23946a(atomicReferenceFieldUpdater, this, segment, startFrom)) {
                        if (segment.m159501p()) {
                            segment.m159389n();
                            return;
                        }
                        return;
                    } else if (startFrom.m159501p()) {
                        startFrom.m159389n();
                    }
                }
            } else {
                startFrom = channelSegment;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public final void m158729N0(Throwable cause, Object element, CoroutineContext context) {
        Function1 function1 = this.onUndeliveredElement;
        Intrinsics.m151741g(function1);
        Object objM158897f = ChannelResult.m158897f(element);
        Intrinsics.m151741g(objM158897f);
        OnUndeliveredElementKt.m159494a(function1, objM158897f, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public final void m158731O0(Throwable cause, Object element, CoroutineContext context) {
        Function1 function1 = this.onUndeliveredElement;
        Intrinsics.m151741g(function1);
        OnUndeliveredElementKt.m159494a(function1, element, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public final void m158734Q0(CancellableContinuation cont) {
        Result.Companion companion = Result.INSTANCE;
        cont.resumeWith(Result.m150685b(ChannelResult.m158893b(ChannelResult.INSTANCE.m158905a(m158825l0()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final Function3 m158735R(final Function1 function1, final Object obj) {
        return new Function3() { // from class: kotlinx.coroutines.channels.b
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return BufferedChannel.m158739T(function1, obj, (Throwable) obj2, obj3, (CoroutineContext) obj4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public final void m158736R0(CancellableContinuation cont) {
        Result.Companion companion = Result.INSTANCE;
        cont.resumeWith(Result.m150685b(ResultKt.m150694a(m158786o0())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final KFunction m158737S(Function1 function1) {
        return new BufferedChannel$bindCancellationFun$2(this);
    }

    /* JADX INFO: renamed from: S0 */
    private final void m158738S0(SelectInstance select) {
        select.mo159667d(BufferedChannelKt.m158884z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final Unit m158739T(Function1 function1, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        OnUndeliveredElementKt.m159494a(function1, obj, coroutineContext);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: T0 */
    private final void m158740T0(Object element, SelectInstance select) {
        Function1 function1 = this.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElementKt.m159494a(function1, element, select.getContext());
        }
        select.mo159667d(BufferedChannelKt.m158884z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final KFunction m158741U(Function1 function1) {
        return new BufferedChannel$bindCancellationFunResult$1(this);
    }

    /* JADX INFO: renamed from: U0 */
    private final Object m158742U0(Object obj, Continuation continuation) {
        UndeliveredElementException undeliveredElementExceptionM159496c;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        Function1 function1 = this.onUndeliveredElement;
        if (function1 == null || (undeliveredElementExceptionM159496c = OnUndeliveredElementKt.m159496c(function1, obj, null, 2, null)) == null) {
            Throwable thM158829s0 = m158829s0();
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m150685b(ResultKt.m150694a(thM158829s0)));
        } else {
            ExceptionsKt.m150662a(undeliveredElementExceptionM159496c, m158829s0());
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m150685b(ResultKt.m150694a(undeliveredElementExceptionM159496c)));
        }
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
    }

    /* JADX INFO: renamed from: V */
    private final boolean m158743V(long curSenders) {
        return curSenders < m158774j0() || curSenders < m158827r0() + ((long) this.capacity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public final void m158744V0(Object element, CancellableContinuation cont) {
        Function1 function1 = this.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElementKt.m159494a(function1, element, cont.getContext());
        }
        Throwable thM158829s0 = m158829s0();
        Result.Companion companion = Result.INSTANCE;
        cont.resumeWith(Result.m150685b(ResultKt.m150694a(thM158829s0)));
    }

    /* JADX INFO: renamed from: X */
    private final void m158745X(ChannelSegment lastSegment, long sendersCounter) {
        Object objM159428b = InlineList.m159428b(null, 1, null);
        loop0: while (lastSegment != null) {
            for (int i3 = BufferedChannelKt.f180905b - 1; -1 < i3; i3--) {
                if ((lastSegment.id * ((long) BufferedChannelKt.f180905b)) + ((long) i3) < sendersCounter) {
                    break loop0;
                }
                while (true) {
                    Object objM158911B = lastSegment.m158911B(i3);
                    if (objM158911B != null && objM158911B != BufferedChannelKt.f180908e) {
                        if (!(objM158911B instanceof WaiterEB)) {
                            if (!(objM158911B instanceof Waiter)) {
                                break;
                            }
                            if (lastSegment.m158918v(i3, objM158911B, BufferedChannelKt.m158884z())) {
                                objM159428b = InlineList.m159431e(objM159428b, objM158911B);
                                lastSegment.m158912C(i3, true);
                                break;
                            }
                        } else {
                            if (lastSegment.m158918v(i3, objM158911B, BufferedChannelKt.m158884z())) {
                                objM159428b = InlineList.m159431e(objM159428b, ((WaiterEB) objM158911B).waiter);
                                lastSegment.m158912C(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (lastSegment.m158918v(i3, objM158911B, BufferedChannelKt.m158884z())) {
                            lastSegment.m159502t();
                            break;
                        }
                    }
                }
            }
            lastSegment = (ChannelSegment) lastSegment.m159385h();
        }
        if (objM159428b != null) {
            if (!(objM159428b instanceof ArrayList)) {
                m158785n1((Waiter) objM159428b);
                return;
            }
            Intrinsics.m151742h(objM159428b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objM159428b;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m158785n1((Waiter) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    private final ChannelSegment m158746Y() {
        Object obj = f180873l.get(this);
        ChannelSegment channelSegment = (ChannelSegment) f180871j.get(this);
        if (channelSegment.id > ((ChannelSegment) obj).id) {
            obj = channelSegment;
        }
        ChannelSegment channelSegment2 = (ChannelSegment) f180872k.get(this);
        if (channelSegment2.id > ((ChannelSegment) obj).id) {
            obj = channelSegment2;
        }
        return (ChannelSegment) ConcurrentLinkedListKt.m159375b((ConcurrentLinkedListNode) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public static final Function3 m158747Y0(final BufferedChannel bufferedChannel, final SelectInstance selectInstance, Object obj, final Object obj2) {
        return new Function3() { // from class: kotlinx.coroutines.channels.c
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return BufferedChannel.m158748Z0(obj2, bufferedChannel, selectInstance, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static final Unit m158748Z0(Object obj, BufferedChannel bufferedChannel, SelectInstance selectInstance, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        if (obj != BufferedChannelKt.m158884z()) {
            OnUndeliveredElementKt.m159494a(bufferedChannel.onUndeliveredElement, obj, selectInstance.getContext());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: a0 */
    private final void m158750a0(long sendersCur) {
        m158782m1(m158753b0(sendersCur));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public final void m158751a1(Waiter waiter, ChannelSegment channelSegment, int i3) {
        m158821X0();
        waiter.mo158336b(channelSegment, i3);
    }

    /* JADX INFO: renamed from: b0 */
    private final ChannelSegment m158753b0(long sendersCur) {
        ChannelSegment channelSegmentM158746Y = m158746Y();
        if (mo158817G0()) {
            long jM158719I0 = m158719I0(channelSegmentM158746Y);
            if (jM158719I0 != -1) {
                m158824d0(jM158719I0);
            }
        }
        m158745X(channelSegmentM158746Y, sendersCur);
        return channelSegmentM158746Y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public final void m158754b1(Waiter waiter, ChannelSegment channelSegment, int i3) {
        waiter.mo158336b(channelSegment, i3 + BufferedChannelKt.f180905b);
    }

    /* JADX INFO: renamed from: c0 */
    private final void m158755c0() {
        mo147630E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public final Object m158756c1(Object ignoredParam, Object selectResult) throws Throwable {
        if (selectResult != BufferedChannelKt.m158884z()) {
            return selectResult;
        }
        throw m158786o0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public final Object m158758d1(Object ignoredParam, Object selectResult) {
        return ChannelResult.m158893b(selectResult == BufferedChannelKt.m158884z() ? ChannelResult.INSTANCE.m158905a(m158825l0()) : ChannelResult.INSTANCE.m158907c(selectResult));
    }

    /* JADX INFO: renamed from: e0 */
    private final void m158760e0() {
        if (m158717H0()) {
            return;
        }
        ChannelSegment channelSegment = (ChannelSegment) f180873l.get(this);
        while (true) {
            long andIncrement = f180869h.getAndIncrement(this);
            int i3 = BufferedChannelKt.f180905b;
            long j3 = andIncrement / ((long) i3);
            if (m158830v0() <= andIncrement) {
                if (channelSegment.id < j3 && channelSegment.m159384f() != null) {
                    m158727M0(j3, channelSegment);
                }
                m158809z0(this, 0L, 1, null);
                return;
            }
            if (channelSegment.id != j3) {
                ChannelSegment channelSegmentM158762f0 = m158762f0(j3, channelSegment, andIncrement);
                if (channelSegmentM158762f0 == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentM158762f0;
                }
            }
            if (m158810z1(channelSegment, (int) (andIncrement % ((long) i3)), andIncrement)) {
                m158809z0(this, 0L, 1, null);
                return;
            }
            m158809z0(this, 0L, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public final Object m158761e1(Object ignoredParam, Object selectResult) throws Throwable {
        if (selectResult != BufferedChannelKt.m158884z()) {
            return selectResult;
        }
        if (m158825l0() == null) {
            return null;
        }
        throw m158786o0();
    }

    /* JADX INFO: renamed from: f0 */
    private final ChannelSegment m158762f0(long id, ChannelSegment startFrom, long currentBufferEndCounter) {
        Object objM159376c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180873l;
        Function2 function2 = (Function2) BufferedChannelKt.m158883y();
        loop0: while (true) {
            objM159376c = ConcurrentLinkedListKt.m159376c(startFrom, id, function2);
            if (!SegmentOrClosed.m159508e(objM159376c)) {
                Segment segmentM159506c = SegmentOrClosed.m159506c(objM159376c);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= segmentM159506c.id) {
                        break loop0;
                    }
                    if (!segmentM159506c.m159503u()) {
                        break;
                    }
                    if (AbstractC1864a.m23946a(atomicReferenceFieldUpdater, this, segment, segmentM159506c)) {
                        if (!segment.m159501p()) {
                            break loop0;
                        }
                        segment.m159389n();
                        break loop0;
                    }
                    if (segmentM159506c.m159501p()) {
                        segmentM159506c.m159389n();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.m159508e(objM159376c)) {
            m158755c0();
            m158727M0(id, startFrom);
            m158809z0(this, 0L, 1, null);
            return null;
        }
        ChannelSegment channelSegment = (ChannelSegment) SegmentOrClosed.m159506c(objM159376c);
        if (channelSegment.id <= id) {
            return channelSegment;
        }
        long j3 = channelSegment.id;
        int i3 = BufferedChannelKt.f180905b;
        if (f180869h.compareAndSet(this, currentBufferEndCounter + 1, j3 * ((long) i3))) {
            m158808y0((channelSegment.id * ((long) i3)) - currentBufferEndCounter);
            return null;
        }
        m158809z0(this, 0L, 1, null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public final Object m158763f1(Object ignoredParam, Object selectResult) throws Throwable {
        if (selectResult != BufferedChannelKt.m158884z()) {
            return this;
        }
        throw m158829s0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final ChannelSegment m158765g0(long id, ChannelSegment startFrom) {
        Object objM159376c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180872k;
        Function2 function2 = (Function2) BufferedChannelKt.m158883y();
        loop0: while (true) {
            objM159376c = ConcurrentLinkedListKt.m159376c(startFrom, id, function2);
            if (!SegmentOrClosed.m159508e(objM159376c)) {
                Segment segmentM159506c = SegmentOrClosed.m159506c(objM159376c);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= segmentM159506c.id) {
                        break loop0;
                    }
                    if (!segmentM159506c.m159503u()) {
                        break;
                    }
                    if (AbstractC1864a.m23946a(atomicReferenceFieldUpdater, this, segment, segmentM159506c)) {
                        if (!segment.m159501p()) {
                            break loop0;
                        }
                        segment.m159389n();
                        break loop0;
                    }
                    if (segmentM159506c.m159501p()) {
                        segmentM159506c.m159389n();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.m159508e(objM159376c)) {
            m158755c0();
            if (startFrom.id * ((long) BufferedChannelKt.f180905b) >= m158830v0()) {
                return null;
            }
            startFrom.m159383b();
            return null;
        }
        ChannelSegment channelSegment = (ChannelSegment) SegmentOrClosed.m159506c(objM159376c);
        if (!m158717H0() && id <= m158774j0() / ((long) BufferedChannelKt.f180905b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f180873l;
            while (true) {
                Segment segment2 = (Segment) atomicReferenceFieldUpdater2.get(this);
                if (segment2.id >= channelSegment.id || !channelSegment.m159503u()) {
                    break;
                }
                if (AbstractC1864a.m23946a(atomicReferenceFieldUpdater2, this, segment2, channelSegment)) {
                    if (!segment2.m159501p()) {
                        break;
                    }
                    segment2.m159389n();
                    break;
                }
                if (channelSegment.m159501p()) {
                    channelSegment.m159389n();
                }
            }
        }
        long j3 = channelSegment.id;
        if (j3 <= id) {
            return channelSegment;
        }
        int i3 = BufferedChannelKt.f180905b;
        m158715F1(j3 * ((long) i3));
        if (channelSegment.id * ((long) i3) >= m158830v0()) {
            return null;
        }
        channelSegment.m159383b();
        return null;
    }

    /* JADX INFO: renamed from: g1 */
    static /* synthetic */ Object m158766g1(BufferedChannel bufferedChannel, Continuation continuation) throws Throwable {
        ChannelSegment channelSegment = (ChannelSegment) m158789p0().get(bufferedChannel);
        while (!bufferedChannel.m158814D0()) {
            long andIncrement = m158792q0().getAndIncrement(bufferedChannel);
            int i3 = BufferedChannelKt.f180905b;
            long j3 = andIncrement / ((long) i3);
            int i4 = (int) (andIncrement % ((long) i3));
            if (channelSegment.id != j3) {
                ChannelSegment channelSegmentM158765g0 = bufferedChannel.m158765g0(j3, channelSegment);
                if (channelSegmentM158765g0 == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentM158765g0;
                }
            }
            Object objM158708B1 = bufferedChannel.m158708B1(channelSegment, i4, andIncrement, null);
            if (objM158708B1 == BufferedChannelKt.f180916m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM158708B1 != BufferedChannelKt.f180918o) {
                if (objM158708B1 == BufferedChannelKt.f180917n) {
                    return bufferedChannel.m158775j1(channelSegment, i4, andIncrement, continuation);
                }
                channelSegment.m159383b();
                return objM158708B1;
            }
            if (andIncrement < bufferedChannel.m158830v0()) {
                channelSegment.m159383b();
            }
        }
        throw StackTraceRecoveryKt.m159511a(bufferedChannel.m158786o0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final ChannelSegment m158768h0(long id, ChannelSegment startFrom) {
        Object objM159376c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180871j;
        Function2 function2 = (Function2) BufferedChannelKt.m158883y();
        loop0: while (true) {
            objM159376c = ConcurrentLinkedListKt.m159376c(startFrom, id, function2);
            if (!SegmentOrClosed.m159508e(objM159376c)) {
                Segment segmentM159506c = SegmentOrClosed.m159506c(objM159376c);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= segmentM159506c.id) {
                        break loop0;
                    }
                    if (!segmentM159506c.m159503u()) {
                        break;
                    }
                    if (AbstractC1864a.m23946a(atomicReferenceFieldUpdater, this, segment, segmentM159506c)) {
                        if (!segment.m159501p()) {
                            break loop0;
                        }
                        segment.m159389n();
                        break loop0;
                    }
                    if (segmentM159506c.m159501p()) {
                        segmentM159506c.m159389n();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.m159508e(objM159376c)) {
            m158755c0();
            if (startFrom.id * ((long) BufferedChannelKt.f180905b) >= m158827r0()) {
                return null;
            }
            startFrom.m159383b();
            return null;
        }
        ChannelSegment channelSegment = (ChannelSegment) SegmentOrClosed.m159506c(objM159376c);
        long j3 = channelSegment.id;
        if (j3 <= id) {
            return channelSegment;
        }
        int i3 = BufferedChannelKt.f180905b;
        m158716G1(j3 * ((long) i3));
        if (channelSegment.id * ((long) i3) >= m158827r0()) {
            return null;
        }
        channelSegment.m159383b();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: h1 */
    static /* synthetic */ Object m158769h1(BufferedChannel bufferedChannel, Continuation continuation) {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        if (continuation instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) continuation;
            int i3 = bufferedChannel$receiveCatching$1.f180894n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatching$1.f180894n = i3 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, continuation);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, continuation);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.f180892l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bufferedChannel$receiveCatching$2.f180894n;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            return ((ChannelResult) obj).getHolder();
        }
        ResultKt.m150695b(obj);
        ChannelSegment channelSegment = (ChannelSegment) m158789p0().get(bufferedChannel);
        while (!bufferedChannel.m158814D0()) {
            long andIncrement = m158792q0().getAndIncrement(bufferedChannel);
            int i5 = BufferedChannelKt.f180905b;
            long j3 = andIncrement / ((long) i5);
            int i6 = (int) (andIncrement % ((long) i5));
            if (channelSegment.id != j3) {
                ChannelSegment channelSegmentM158765g0 = bufferedChannel.m158765g0(j3, channelSegment);
                if (channelSegmentM158765g0 == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentM158765g0;
                }
            }
            Object objM158708B1 = bufferedChannel.m158708B1(channelSegment, i6, andIncrement, null);
            if (objM158708B1 == BufferedChannelKt.f180916m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM158708B1 != BufferedChannelKt.f180918o) {
                if (objM158708B1 != BufferedChannelKt.f180917n) {
                    channelSegment.m159383b();
                    return ChannelResult.INSTANCE.m158907c(objM158708B1);
                }
                bufferedChannel$receiveCatching$2.f180894n = 1;
                Object objM158772i1 = bufferedChannel.m158772i1(channelSegment, i6, andIncrement, bufferedChannel$receiveCatching$2);
                return objM158772i1 == objF ? objF : objM158772i1;
            }
            if (andIncrement < bufferedChannel.m158830v0()) {
                channelSegment.m159383b();
            }
        }
        return ChannelResult.INSTANCE.m158905a(bufferedChannel.m158825l0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i1 */
    public final Object m158772i1(ChannelSegment channelSegment, int i3, long j3, Continuation continuation) {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        ChannelResult channelResultM158893b;
        Function3 function3;
        if (continuation instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) continuation;
            int i4 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f180901r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f180901r = i4 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuation);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuation);
        }
        Object objM158345v = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f180899p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f180901r;
        if (i5 == 0) {
            ResultKt.m150695b(objM158345v);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f180895l = this;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f180896m = channelSegment;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f180897n = i3;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f180898o = j3;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f180901r = 1;
            CancellableContinuationImpl cancellableContinuationImplM158348b = CancellableContinuationKt.m158348b(IntrinsicsKt.m151429c(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                Intrinsics.m151742h(cancellableContinuationImplM158348b, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$38>>");
                ReceiveCatching receiveCatching = new ReceiveCatching(cancellableContinuationImplM158348b);
                Object objM158708B1 = m158708B1(channelSegment, i3, j3, receiveCatching);
                if (objM158708B1 != BufferedChannelKt.f180916m) {
                    if (objM158708B1 == BufferedChannelKt.f180918o) {
                        if (j3 < m158830v0()) {
                            channelSegment.m159383b();
                        }
                        ChannelSegment channelSegment2 = (ChannelSegment) m158789p0().get(this);
                        while (true) {
                            if (m158814D0()) {
                                m158734Q0(cancellableContinuationImplM158348b);
                                break;
                            }
                            long andIncrement = m158792q0().getAndIncrement(this);
                            int i6 = BufferedChannelKt.f180905b;
                            long j4 = andIncrement / ((long) i6);
                            int i7 = (int) (andIncrement % ((long) i6));
                            if (channelSegment2.id != j4) {
                                ChannelSegment channelSegmentM158765g0 = m158765g0(j4, channelSegment2);
                                if (channelSegmentM158765g0 != null) {
                                    channelSegment2 = channelSegmentM158765g0;
                                }
                            }
                            Object objM158708B2 = m158708B1(channelSegment2, i7, andIncrement, receiveCatching);
                            if (objM158708B2 == BufferedChannelKt.f180916m) {
                                m158751a1(receiveCatching, channelSegment2, i7);
                                break;
                            }
                            if (objM158708B2 == BufferedChannelKt.f180918o) {
                                if (andIncrement < m158830v0()) {
                                    channelSegment2.m159383b();
                                }
                            } else {
                                if (objM158708B2 == BufferedChannelKt.f180917n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                channelSegment2.m159383b();
                                channelResultM158893b = ChannelResult.m158893b(ChannelResult.INSTANCE.m158907c(objM158708B2));
                                Function1 function1 = this.onUndeliveredElement;
                                function3 = (Function3) (function1 != null ? m158741U(function1) : null);
                            }
                        }
                    } else {
                        channelSegment.m159383b();
                        channelResultM158893b = ChannelResult.m158893b(ChannelResult.INSTANCE.m158907c(objM158708B1));
                        Function1 function2 = this.onUndeliveredElement;
                        function3 = (Function3) (function2 != null ? m158741U(function2) : null);
                    }
                    cancellableContinuationImplM158348b.mo158296I(channelResultM158893b, function3);
                    break;
                }
                m158751a1(receiveCatching, channelSegment, i3);
                objM158345v = cancellableContinuationImplM158348b.m158345v();
                if (objM158345v == IntrinsicsKt.m151432f()) {
                    DebugProbesKt.m151451c(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1);
                }
                if (objM158345v == objF) {
                    return objF;
                }
            } catch (Throwable th) {
                cancellableContinuationImplM158348b.m158332L();
                throw th;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM158345v);
        }
        return ((ChannelResult) objM158345v).getHolder();
    }

    /* JADX INFO: renamed from: j0 */
    private final long m158774j0() {
        return f180869h.get(this);
    }

    /* JADX INFO: renamed from: j1 */
    private final Object m158775j1(ChannelSegment channelSegment, int i3, long j3, Continuation continuation) {
        Function3 function3;
        CancellableContinuationImpl cancellableContinuationImplM158348b = CancellableContinuationKt.m158348b(IntrinsicsKt.m151429c(continuation));
        try {
            Object objM158708B1 = m158708B1(channelSegment, i3, j3, cancellableContinuationImplM158348b);
            if (objM158708B1 != BufferedChannelKt.f180916m) {
                if (objM158708B1 == BufferedChannelKt.f180918o) {
                    if (j3 < m158830v0()) {
                        channelSegment.m159383b();
                    }
                    ChannelSegment channelSegment2 = (ChannelSegment) m158789p0().get(this);
                    while (true) {
                        if (m158814D0()) {
                            m158736R0(cancellableContinuationImplM158348b);
                            break;
                        }
                        long andIncrement = m158792q0().getAndIncrement(this);
                        int i4 = BufferedChannelKt.f180905b;
                        long j4 = andIncrement / ((long) i4);
                        int i5 = (int) (andIncrement % ((long) i4));
                        if (channelSegment2.id != j4) {
                            ChannelSegment channelSegmentM158765g0 = m158765g0(j4, channelSegment2);
                            if (channelSegmentM158765g0 != null) {
                                channelSegment2 = channelSegmentM158765g0;
                            }
                        }
                        objM158708B1 = m158708B1(channelSegment2, i5, andIncrement, cancellableContinuationImplM158348b);
                        if (objM158708B1 == BufferedChannelKt.f180916m) {
                            CancellableContinuationImpl cancellableContinuationImpl = cancellableContinuationImplM158348b instanceof Waiter ? cancellableContinuationImplM158348b : null;
                            if (cancellableContinuationImpl == null) {
                                break;
                            }
                            m158751a1(cancellableContinuationImpl, channelSegment2, i5);
                            break;
                        }
                        if (objM158708B1 == BufferedChannelKt.f180918o) {
                            if (andIncrement < m158830v0()) {
                                channelSegment2.m159383b();
                            }
                        } else {
                            if (objM158708B1 == BufferedChannelKt.f180917n) {
                                throw new IllegalStateException("unexpected");
                            }
                            channelSegment2.m159383b();
                            Function1 function1 = this.onUndeliveredElement;
                            function3 = (Function3) (function1 != null ? m158737S(function1) : null);
                        }
                    }
                } else {
                    channelSegment.m159383b();
                    Function1 function2 = this.onUndeliveredElement;
                    function3 = (Function3) (function2 != null ? m158737S(function2) : null);
                }
                cancellableContinuationImplM158348b.mo158296I(objM158708B1, function3);
                break;
            }
            m158751a1(cancellableContinuationImplM158348b, channelSegment, i3);
            Object objM158345v = cancellableContinuationImplM158348b.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(continuation);
            }
            return objM158345v;
        } catch (Throwable th) {
            cancellableContinuationImplM158348b.m158332L();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public final void m158778k1(SelectInstance select, Object ignoredParam) {
        ChannelSegment channelSegment = (ChannelSegment) m158789p0().get(this);
        while (!m158814D0()) {
            long andIncrement = m158792q0().getAndIncrement(this);
            int i3 = BufferedChannelKt.f180905b;
            long j3 = andIncrement / ((long) i3);
            int i4 = (int) (andIncrement % ((long) i3));
            if (channelSegment.id != j3) {
                ChannelSegment channelSegmentM158765g0 = m158765g0(j3, channelSegment);
                if (channelSegmentM158765g0 == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentM158765g0;
                }
            }
            Object objM158708B1 = m158708B1(channelSegment, i4, andIncrement, select);
            if (objM158708B1 == BufferedChannelKt.f180916m) {
                Waiter waiter = select instanceof Waiter ? (Waiter) select : null;
                if (waiter != null) {
                    m158751a1(waiter, channelSegment, i4);
                    return;
                }
                return;
            }
            if (objM158708B1 != BufferedChannelKt.f180918o) {
                if (objM158708B1 == BufferedChannelKt.f180917n) {
                    throw new IllegalStateException("unexpected");
                }
                channelSegment.m159383b();
                select.mo159667d(objM158708B1);
                return;
            }
            if (andIncrement < m158830v0()) {
                channelSegment.m159383b();
            }
        }
        m158738S0(select);
    }

    /* JADX INFO: renamed from: m1 */
    private final void m158782m1(ChannelSegment lastSegment) {
        Function1 function1 = this.onUndeliveredElement;
        UndeliveredElementException undeliveredElementExceptionM159495b = null;
        Object objM159428b = InlineList.m159428b(null, 1, null);
        loop0: do {
            for (int i3 = BufferedChannelKt.f180905b - 1; -1 < i3; i3--) {
                long j3 = (lastSegment.id * ((long) BufferedChannelKt.f180905b)) + ((long) i3);
                while (true) {
                    Object objM158911B = lastSegment.m158911B(i3);
                    if (objM158911B == BufferedChannelKt.f180912i) {
                        break loop0;
                    }
                    if (objM158911B != BufferedChannelKt.f180907d) {
                        if (objM158911B != BufferedChannelKt.f180908e && objM158911B != null) {
                            if (!(objM158911B instanceof Waiter) && !(objM158911B instanceof WaiterEB)) {
                                if (objM158911B != BufferedChannelKt.f180910g && objM158911B != BufferedChannelKt.f180909f) {
                                    if (objM158911B != BufferedChannelKt.f180910g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j3 < m158827r0()) {
                                    break loop0;
                                }
                                Waiter waiter = objM158911B instanceof WaiterEB ? ((WaiterEB) objM158911B).waiter : (Waiter) objM158911B;
                                if (lastSegment.m158918v(i3, objM158911B, BufferedChannelKt.m158884z())) {
                                    if (function1 != null) {
                                        undeliveredElementExceptionM159495b = OnUndeliveredElementKt.m159495b(function1, lastSegment.m158910A(i3), undeliveredElementExceptionM159495b);
                                    }
                                    objM159428b = InlineList.m159431e(objM159428b, waiter);
                                    lastSegment.m158919w(i3);
                                    lastSegment.m159502t();
                                    break;
                                }
                            }
                        } else {
                            if (lastSegment.m158918v(i3, objM158911B, BufferedChannelKt.m158884z())) {
                                lastSegment.m159502t();
                                break;
                            }
                        }
                    } else {
                        if (j3 < m158827r0()) {
                            break loop0;
                        }
                        if (lastSegment.m158918v(i3, objM158911B, BufferedChannelKt.m158884z())) {
                            if (function1 != null) {
                                undeliveredElementExceptionM159495b = OnUndeliveredElementKt.m159495b(function1, lastSegment.m158910A(i3), undeliveredElementExceptionM159495b);
                            }
                            lastSegment.m158919w(i3);
                            lastSegment.m159502t();
                            break;
                        }
                    }
                }
            }
            lastSegment = (ChannelSegment) lastSegment.m159385h();
        } while (lastSegment != null);
        if (objM159428b != null) {
            if (objM159428b instanceof ArrayList) {
                Intrinsics.m151742h(objM159428b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objM159428b;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m158787o1((Waiter) arrayList.get(size));
                }
            } else {
                m158787o1((Waiter) objM159428b);
            }
        }
        if (undeliveredElementExceptionM159495b != null) {
            throw undeliveredElementExceptionM159495b;
        }
    }

    /* JADX INFO: renamed from: n1 */
    private final void m158785n1(Waiter waiter) {
        m158790p1(waiter, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public final Throwable m158786o0() {
        Throwable thM158825l0 = m158825l0();
        return thM158825l0 == null ? new ClosedReceiveChannelException("Channel was closed") : thM158825l0;
    }

    /* JADX INFO: renamed from: o1 */
    private final void m158787o1(Waiter waiter) {
        m158790p1(waiter, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m158789p0() {
        return f180872k;
    }

    /* JADX INFO: renamed from: p1 */
    private final void m158790p1(Waiter waiter, boolean z2) {
        if (waiter instanceof SendBroadcast) {
            CancellableContinuation cont = ((SendBroadcast) waiter).getCont();
            Result.Companion companion = Result.INSTANCE;
            cont.resumeWith(Result.m150685b(Boolean.FALSE));
            return;
        }
        if (waiter instanceof CancellableContinuation) {
            Continuation continuation = (Continuation) waiter;
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m150685b(ResultKt.m150694a(z2 ? m158786o0() : m158829s0())));
        } else if (waiter instanceof ReceiveCatching) {
            CancellableContinuationImpl cancellableContinuationImpl = ((ReceiveCatching) waiter).cont;
            Result.Companion companion3 = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m150685b(ChannelResult.m158893b(ChannelResult.INSTANCE.m158905a(m158825l0()))));
        } else if (waiter instanceof BufferedChannelIterator) {
            ((BufferedChannelIterator) waiter).m158842j();
        } else {
            if (waiter instanceof SelectInstance) {
                ((SelectInstance) waiter).mo159669f(this, BufferedChannelKt.m158884z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + waiter).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m158792q0() {
        return f180868g;
    }

    /* JADX INFO: renamed from: q1 */
    static /* synthetic */ Object m158793q1(BufferedChannel bufferedChannel, Object obj, Continuation continuation) {
        ChannelSegment channelSegment = (ChannelSegment) f180871j.get(bufferedChannel);
        while (true) {
            long andIncrement = f180867f.getAndIncrement(bufferedChannel);
            long j3 = 1152921504606846975L & andIncrement;
            boolean zM158714F0 = bufferedChannel.m158714F0(andIncrement);
            int i3 = BufferedChannelKt.f180905b;
            long j4 = j3 / ((long) i3);
            int i4 = (int) (j3 % ((long) i3));
            if (channelSegment.id != j4) {
                ChannelSegment channelSegmentM158768h0 = bufferedChannel.m158768h0(j4, channelSegment);
                if (channelSegmentM158768h0 != null) {
                    channelSegment = channelSegmentM158768h0;
                } else if (zM158714F0) {
                    Object objM158742U0 = bufferedChannel.m158742U0(obj, continuation);
                    if (objM158742U0 != IntrinsicsKt.m151432f()) {
                        break;
                    }
                    return objM158742U0;
                }
            }
            int iM158711D1 = bufferedChannel.m158711D1(channelSegment, i4, obj, j3, null, zM158714F0);
            if (iM158711D1 == 0) {
                channelSegment.m159383b();
                break;
            }
            if (iM158711D1 != 1) {
                if (iM158711D1 == 2) {
                    if (!zM158714F0) {
                        break;
                    }
                    channelSegment.m159502t();
                    Object objM158742U1 = bufferedChannel.m158742U0(obj, continuation);
                    if (objM158742U1 != IntrinsicsKt.m151432f()) {
                        break;
                    }
                    return objM158742U1;
                }
                if (iM158711D1 == 3) {
                    Object objM158798t1 = bufferedChannel.m158798t1(channelSegment, i4, obj, j3, continuation);
                    if (objM158798t1 != IntrinsicsKt.m151432f()) {
                        break;
                    }
                    return objM158798t1;
                }
                if (iM158711D1 == 4) {
                    if (j3 < bufferedChannel.m158827r0()) {
                        channelSegment.m159383b();
                    }
                    Object objM158742U2 = bufferedChannel.m158742U0(obj, continuation);
                    if (objM158742U2 != IntrinsicsKt.m151432f()) {
                        break;
                    }
                    return objM158742U2;
                }
                if (iM158711D1 == 5) {
                    channelSegment.m159383b();
                }
            } else {
                break;
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: s1 */
    static /* synthetic */ Object m158796s1(BufferedChannel bufferedChannel, Object obj, Continuation continuation) {
        ChannelSegment channelSegment;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        if (bufferedChannel.onUndeliveredElement != null) {
            throw new IllegalStateException("the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`");
        }
        SendBroadcast sendBroadcast = new SendBroadcast(cancellableContinuationImpl);
        ChannelSegment channelSegment2 = (ChannelSegment) f180871j.get(bufferedChannel);
        while (true) {
            long andIncrement = f180867f.getAndIncrement(bufferedChannel);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zM158714F0 = bufferedChannel.m158714F0(andIncrement);
            int i3 = BufferedChannelKt.f180905b;
            long j4 = j3 / ((long) i3);
            int i4 = (int) (j3 % ((long) i3));
            if (channelSegment2.id != j4) {
                ChannelSegment channelSegmentM158768h0 = bufferedChannel.m158768h0(j4, channelSegment2);
                if (channelSegmentM158768h0 != null) {
                    channelSegment = channelSegmentM158768h0;
                } else if (zM158714F0) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationImpl.resumeWith(Result.m150685b(Boxing.m151433a(false)));
                    break;
                }
            } else {
                channelSegment = channelSegment2;
            }
            ChannelSegment channelSegment3 = channelSegment;
            int iM158711D1 = bufferedChannel.m158711D1(channelSegment, i4, obj, j3, sendBroadcast, zM158714F0);
            if (iM158711D1 == 0) {
                channelSegment3.m159383b();
            } else if (iM158711D1 != 1) {
                if (iM158711D1 == 2) {
                    if (!zM158714F0) {
                        bufferedChannel.m158754b1(sendBroadcast, channelSegment3, i4);
                        break;
                    }
                    channelSegment3.m159502t();
                } else {
                    if (iM158711D1 == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iM158711D1 != 4) {
                        if (iM158711D1 == 5) {
                            channelSegment3.m159383b();
                        }
                        channelSegment2 = channelSegment3;
                    } else if (j3 < bufferedChannel.m158827r0()) {
                        channelSegment3.m159383b();
                    }
                }
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuationImpl.resumeWith(Result.m150685b(Boxing.m151433a(false)));
                break;
            }
            Result.Companion companion3 = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m150685b(Boxing.m151433a(true)));
            break;
        }
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0114  */
    /* JADX WARN: Code duplicated, block: B:65:0x011d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x011e  */
    /* JADX INFO: renamed from: t1 */
    private final Object m158798t1(ChannelSegment channelSegment, int i3, Object obj, long j3, Continuation continuation) {
        Object objM150685b;
        Object objM158345v;
        ChannelSegment channelSegment2;
        CancellableContinuationImpl cancellableContinuationImplM158348b = CancellableContinuationKt.m158348b(IntrinsicsKt.m151429c(continuation));
        try {
            int iM158711D1 = m158711D1(channelSegment, i3, obj, j3, cancellableContinuationImplM158348b, false);
            if (iM158711D1 == 0) {
                channelSegment.m159383b();
                Result.Companion companion = Result.INSTANCE;
                objM150685b = Result.m150685b(Unit.f175455a);
            } else {
                if (iM158711D1 != 1) {
                    if (iM158711D1 != 2) {
                        if (iM158711D1 != 4) {
                            if (iM158711D1 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            channelSegment.m159383b();
                            ChannelSegment channelSegment3 = (ChannelSegment) f180871j.get(this);
                            while (true) {
                                long andIncrement = f180867f.getAndIncrement(this);
                                long j4 = andIncrement & 1152921504606846975L;
                                boolean zM158714F0 = m158714F0(andIncrement);
                                int i4 = BufferedChannelKt.f180905b;
                                long j5 = j4 / ((long) i4);
                                int i5 = (int) (j4 % ((long) i4));
                                if (channelSegment3.id != j5) {
                                    ChannelSegment channelSegmentM158768h0 = m158768h0(j5, channelSegment3);
                                    if (channelSegmentM158768h0 != null) {
                                        channelSegment2 = channelSegmentM158768h0;
                                    } else if (zM158714F0) {
                                    }
                                } else {
                                    channelSegment2 = channelSegment3;
                                }
                                ChannelSegment channelSegment4 = channelSegment2;
                                int iM158711D2 = m158711D1(channelSegment2, i5, obj, j4, cancellableContinuationImplM158348b, zM158714F0);
                                if (iM158711D2 == 0) {
                                    channelSegment4.m159383b();
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM150685b = Result.m150685b(Unit.f175455a);
                                } else if (iM158711D2 == 1) {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    objM150685b = Result.m150685b(Unit.f175455a);
                                } else if (iM158711D2 == 2) {
                                    if (!zM158714F0) {
                                        CancellableContinuationImpl cancellableContinuationImpl = cancellableContinuationImplM158348b instanceof Waiter ? cancellableContinuationImplM158348b : null;
                                        if (cancellableContinuationImpl == null) {
                                            break;
                                        }
                                        m158754b1(cancellableContinuationImpl, channelSegment4, i5);
                                        break;
                                    }
                                    channelSegment4.m159502t();
                                } else {
                                    if (iM158711D2 == 3) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    if (iM158711D2 != 4) {
                                        if (iM158711D2 == 5) {
                                            channelSegment4.m159383b();
                                        }
                                        channelSegment3 = channelSegment4;
                                    } else if (j4 < m158827r0()) {
                                        channelSegment4.m159383b();
                                    }
                                }
                            }
                        } else if (j3 < m158827r0()) {
                            channelSegment.m159383b();
                        }
                        m158744V0(obj, cancellableContinuationImplM158348b);
                        break;
                    } else {
                        m158754b1(cancellableContinuationImplM158348b, channelSegment, i3);
                    }
                    objM158345v = cancellableContinuationImplM158348b.m158345v();
                    if (objM158345v == IntrinsicsKt.m151432f()) {
                        DebugProbesKt.m151451c(continuation);
                    }
                    if (objM158345v == IntrinsicsKt.m151432f()) {
                        return objM158345v;
                    }
                    return Unit.f175455a;
                }
                Result.Companion companion4 = Result.INSTANCE;
                objM150685b = Result.m150685b(Unit.f175455a);
            }
            cancellableContinuationImplM158348b.resumeWith(objM150685b);
            objM158345v = cancellableContinuationImplM158348b.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(continuation);
            }
            if (objM158345v == IntrinsicsKt.m151432f()) {
                return objM158345v;
            }
            return Unit.f175455a;
        } catch (Throwable th) {
            cancellableContinuationImplM158348b.m158332L();
            throw th;
        }
    }

    /* JADX INFO: renamed from: u1 */
    private final boolean m158801u1(long curSendersAndCloseStatus) {
        if (m158714F0(curSendersAndCloseStatus)) {
            return false;
        }
        return !m158743V(curSendersAndCloseStatus & 1152921504606846975L);
    }

    /* JADX INFO: renamed from: w1 */
    private final boolean m158805w1(Object obj, Object obj2) {
        if (obj instanceof SelectInstance) {
            return ((SelectInstance) obj).mo159669f(this, obj2);
        }
        if (obj instanceof ReceiveCatching) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            CancellableContinuationImpl cancellableContinuationImpl = ((ReceiveCatching) obj).cont;
            ChannelResult channelResultM158893b = ChannelResult.m158893b(ChannelResult.INSTANCE.m158907c(obj2));
            Function1 function1 = this.onUndeliveredElement;
            return BufferedChannelKt.m158857B(cancellableContinuationImpl, channelResultM158893b, (Function3) (function1 != null ? m158741U(function1) : null));
        }
        if (obj instanceof BufferedChannelIterator) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((BufferedChannelIterator) obj).m158841i(obj2);
        }
        if (obj instanceof CancellableContinuation) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            CancellableContinuation cancellableContinuation = (CancellableContinuation) obj;
            Function1 function2 = this.onUndeliveredElement;
            return BufferedChannelKt.m158857B(cancellableContinuation, obj2, (Function3) (function2 != null ? m158737S(function2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* JADX INFO: renamed from: x1 */
    private final boolean m158807x1(Object obj, ChannelSegment channelSegment, int i3) {
        if (obj instanceof CancellableContinuation) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return BufferedChannelKt.m158858C((CancellableContinuation) obj, Unit.f175455a, null, 2, null);
        }
        if (obj instanceof SelectInstance) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            TrySelectDetailedResult trySelectDetailedResultM159672z = ((SelectImplementation) obj).m159672z(this, Unit.f175455a);
            if (trySelectDetailedResultM159672z == TrySelectDetailedResult.REREGISTER) {
                channelSegment.m158919w(i3);
            }
            return trySelectDetailedResultM159672z == TrySelectDetailedResult.SUCCESSFUL;
        }
        if (obj instanceof SendBroadcast) {
            return BufferedChannelKt.m158858C(((SendBroadcast) obj).getCont(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: renamed from: y0 */
    private final void m158808y0(long nAttempts) {
        if ((f180870i.addAndGet(this, nAttempts) & 4611686018427387904L) != 0) {
            while ((f180870i.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    static /* synthetic */ void m158809z0(BufferedChannel bufferedChannel, long j3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i3 & 1) != 0) {
            j3 = 1;
        }
        bufferedChannel.m158808y0(j3);
    }

    /* JADX INFO: renamed from: z1 */
    private final boolean m158810z1(ChannelSegment segment, int index, long b3) {
        Object objM158911B = segment.m158911B(index);
        if (!(objM158911B instanceof Waiter) || b3 < f180868g.get(this) || !segment.m158918v(index, objM158911B, BufferedChannelKt.f180910g)) {
            return m158706A1(segment, index, b3);
        }
        if (m158807x1(objM158911B, segment, index)) {
            segment.m158914F(index, BufferedChannelKt.f180907d);
            return true;
        }
        segment.m158914F(index, BufferedChannelKt.f180913j);
        segment.m158912C(index, false);
        return false;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: A */
    public Object mo147629A(Object element) {
        ChannelSegment channelSegment;
        if (m158801u1(f180867f.get(this))) {
            return ChannelResult.INSTANCE.m158906b();
        }
        Object obj = BufferedChannelKt.f180913j;
        ChannelSegment channelSegment2 = (ChannelSegment) f180871j.get(this);
        while (true) {
            long andIncrement = f180867f.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zM158714F0 = m158714F0(andIncrement);
            int i3 = BufferedChannelKt.f180905b;
            long j4 = j3 / ((long) i3);
            int i4 = (int) (j3 % ((long) i3));
            if (channelSegment2.id != j4) {
                ChannelSegment channelSegmentM158768h0 = m158768h0(j4, channelSegment2);
                if (channelSegmentM158768h0 != null) {
                    channelSegment = channelSegmentM158768h0;
                } else if (zM158714F0) {
                    break;
                }
            } else {
                channelSegment = channelSegment2;
            }
            int iM158711D1 = m158711D1(channelSegment, i4, element, j3, obj, zM158714F0);
            if (iM158711D1 == 0) {
                channelSegment.m159383b();
            } else if (iM158711D1 != 1) {
                if (iM158711D1 == 2) {
                    if (zM158714F0) {
                        channelSegment.m159502t();
                        break;
                    }
                    Waiter waiter = obj instanceof Waiter ? (Waiter) obj : null;
                    if (waiter != null) {
                        m158754b1(waiter, channelSegment, i4);
                    }
                    channelSegment.m159502t();
                    return ChannelResult.INSTANCE.m158906b();
                }
                if (iM158711D1 == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iM158711D1 == 4) {
                    if (j3 >= m158827r0()) {
                        break;
                    }
                    channelSegment.m159383b();
                    break;
                }
                if (iM158711D1 == 5) {
                    channelSegment.m159383b();
                }
                channelSegment2 = channelSegment;
            }
            return ChannelResult.INSTANCE.m158907c(Unit.f175455a);
        }
        return ChannelResult.INSTANCE.m158905a(m158829s0());
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* JADX INFO: renamed from: B */
    public SelectClause1 mo158811B() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.f180886b;
        Intrinsics.m151742h(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.m151802f(bufferedChannel$onReceiveCatching$1, 3);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.f180887b;
        Intrinsics.m151742h(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new SelectClause1Impl(this, function3, (Function3) TypeIntrinsics.m151802f(bufferedChannel$onReceiveCatching$2, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* JADX INFO: renamed from: C */
    public Object mo158812C() {
        ChannelSegment channelSegment;
        long j3 = f180868g.get(this);
        long j4 = f180867f.get(this);
        if (m158712E0(j4)) {
            return ChannelResult.INSTANCE.m158905a(m158825l0());
        }
        if (j3 >= (j4 & 1152921504606846975L)) {
            return ChannelResult.INSTANCE.m158906b();
        }
        Object obj = BufferedChannelKt.f180914k;
        ChannelSegment channelSegment2 = (ChannelSegment) m158789p0().get(this);
        while (!m158814D0()) {
            long andIncrement = m158792q0().getAndIncrement(this);
            int i3 = BufferedChannelKt.f180905b;
            long j5 = andIncrement / ((long) i3);
            int i4 = (int) (andIncrement % ((long) i3));
            if (channelSegment2.id != j5) {
                ChannelSegment channelSegmentM158765g0 = m158765g0(j5, channelSegment2);
                if (channelSegmentM158765g0 == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentM158765g0;
                }
            } else {
                channelSegment = channelSegment2;
            }
            Object objM158708B1 = m158708B1(channelSegment, i4, andIncrement, obj);
            if (objM158708B1 == BufferedChannelKt.f180916m) {
                Waiter waiter = obj instanceof Waiter ? (Waiter) obj : null;
                if (waiter != null) {
                    m158751a1(waiter, channelSegment, i4);
                }
                m158818H1(andIncrement);
                channelSegment.m159502t();
                return ChannelResult.INSTANCE.m158906b();
            }
            if (objM158708B1 != BufferedChannelKt.f180918o) {
                if (objM158708B1 == BufferedChannelKt.f180917n) {
                    throw new IllegalStateException("unexpected");
                }
                channelSegment.m159383b();
                return ChannelResult.INSTANCE.m158907c(objM158708B1);
            }
            if (andIncrement < m158830v0()) {
                channelSegment.m159383b();
            }
            channelSegment2 = channelSegment;
        }
        return ChannelResult.INSTANCE.m158905a(m158825l0());
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* JADX INFO: renamed from: D */
    public Object mo158813D(Continuation continuation) {
        return m158769h1(this, continuation);
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m158814D0() {
        return m158712E0(f180867f.get(this));
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: E */
    public boolean mo147630E() {
        return m158714F0(f180867f.get(this));
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* JADX INFO: renamed from: F */
    public SelectClause1 mo158815F() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.f180884b;
        Intrinsics.m151742h(bufferedChannel$onReceive$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.m151802f(bufferedChannel$onReceive$1, 3);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.f180885b;
        Intrinsics.m151742h(bufferedChannel$onReceive$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new SelectClause1Impl(this, function3, (Function3) TypeIntrinsics.m151802f(bufferedChannel$onReceive$2, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* JADX INFO: renamed from: G */
    public Object mo158816G(Continuation continuation) {
        return m158766g1(this, continuation);
    }

    /* JADX INFO: renamed from: G0 */
    protected boolean mo158817G0() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: H */
    public Object mo147631H(Object obj, Continuation continuation) {
        return m158793q1(this, obj, continuation);
    }

    /* JADX INFO: renamed from: H1 */
    public final void m158818H1(long globalIndex) {
        long j3;
        long j4;
        if (m158717H0()) {
            return;
        }
        while (m158774j0() <= globalIndex) {
        }
        int i3 = BufferedChannelKt.f180906c;
        for (int i4 = 0; i4 < i3; i4++) {
            long jM158774j0 = m158774j0();
            if (jM158774j0 == (f180870i.get(this) & 4611686018427387903L) && jM158774j0 == m158774j0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f180870i;
        do {
            j3 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, BufferedChannelKt.m158880v(j3 & 4611686018427387903L, true)));
        while (true) {
            long jM158774j1 = m158774j0();
            long j5 = f180870i.get(this);
            long j6 = j5 & 4611686018427387903L;
            boolean z2 = (4611686018427387904L & j5) != 0;
            if (jM158774j1 == j6 && jM158774j1 == m158774j0()) {
                break;
            } else if (!z2) {
                f180870i.compareAndSet(this, j5, BufferedChannelKt.m158880v(j6, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f180870i;
        do {
            j4 = atomicLongFieldUpdater2.get(this);
        } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, BufferedChannelKt.m158880v(j4 & 4611686018427387903L, false)));
    }

    /* JADX INFO: renamed from: P0 */
    protected void m158819P0() {
    }

    /* JADX INFO: renamed from: W */
    public boolean mo158696W(Throwable cause) {
        if (cause == null) {
            cause = new CancellationException("Channel was cancelled");
        }
        return m158822Z(cause, true);
    }

    /* JADX INFO: renamed from: W0 */
    protected void m158820W0() {
    }

    /* JADX INFO: renamed from: X0 */
    protected void m158821X0() {
    }

    /* JADX INFO: renamed from: Z */
    protected boolean m158822Z(Throwable cause, boolean cancel) {
        if (cancel) {
            m158721J0();
        }
        boolean zM23946a = AbstractC1864a.m23946a(f180874m, this, BufferedChannelKt.f180922s, cause);
        if (cancel) {
            m158723K0();
        } else {
            m158725L0();
        }
        m158755c0();
        m158819P0();
        if (zM23946a) {
            m158705A0();
        }
        return zM23946a;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* JADX INFO: renamed from: c */
    public final void mo158823c(CancellationException cause) {
        mo158696W(cause);
    }

    /* JADX INFO: renamed from: d0 */
    protected final void m158824d0(long globalCellIndex) {
        UndeliveredElementException undeliveredElementExceptionM159496c;
        ChannelSegment channelSegment = (ChannelSegment) f180872k.get(this);
        while (true) {
            long j3 = f180868g.get(this);
            if (globalCellIndex < Math.max(((long) this.capacity) + j3, m158774j0())) {
                return;
            }
            if (f180868g.compareAndSet(this, j3, j3 + 1)) {
                int i3 = BufferedChannelKt.f180905b;
                long j4 = j3 / ((long) i3);
                int i4 = (int) (j3 % ((long) i3));
                if (channelSegment.id != j4) {
                    ChannelSegment channelSegmentM158765g0 = m158765g0(j4, channelSegment);
                    if (channelSegmentM158765g0 == null) {
                        continue;
                    } else {
                        channelSegment = channelSegmentM158765g0;
                    }
                }
                Object objM158708B1 = m158708B1(channelSegment, i4, j3, null);
                if (objM158708B1 != BufferedChannelKt.f180918o) {
                    channelSegment.m159383b();
                    Function1 function1 = this.onUndeliveredElement;
                    if (function1 != null && (undeliveredElementExceptionM159496c = OnUndeliveredElementKt.m159496c(function1, objM158708B1, null, 2, null)) != null) {
                        throw undeliveredElementExceptionM159496c;
                    }
                } else if (j3 < m158830v0()) {
                    channelSegment.m159383b();
                }
            }
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: f */
    public boolean mo147634f(Throwable cause) {
        return m158822Z(cause, false);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public ChannelIterator iterator() {
        return new BufferedChannelIterator();
    }

    /* JADX INFO: renamed from: l0 */
    protected final Throwable m158825l0() {
        return (Throwable) f180874m.get(this);
    }

    /* JADX INFO: renamed from: l1 */
    protected void mo158697l1(SelectInstance select, Object element) {
        ChannelSegment channelSegment = (ChannelSegment) f180871j.get(this);
        while (true) {
            long andIncrement = f180867f.getAndIncrement(this);
            long j3 = 1152921504606846975L & andIncrement;
            boolean zM158714F0 = m158714F0(andIncrement);
            int i3 = BufferedChannelKt.f180905b;
            long j4 = j3 / ((long) i3);
            int i4 = (int) (j3 % ((long) i3));
            if (channelSegment.id != j4) {
                ChannelSegment channelSegmentM158768h0 = m158768h0(j4, channelSegment);
                if (channelSegmentM158768h0 != null) {
                    channelSegment = channelSegmentM158768h0;
                } else if (zM158714F0) {
                    break;
                }
            }
            int iM158711D1 = m158711D1(channelSegment, i4, element, j3, select, zM158714F0);
            if (iM158711D1 == 0) {
                channelSegment.m159383b();
            } else if (iM158711D1 != 1) {
                if (iM158711D1 == 2) {
                    if (zM158714F0) {
                        channelSegment.m159502t();
                        break;
                    }
                    Waiter waiter = select instanceof Waiter ? (Waiter) select : null;
                    if (waiter != null) {
                        m158754b1(waiter, channelSegment, i4);
                        return;
                    }
                    return;
                }
                if (iM158711D1 == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iM158711D1 == 4) {
                    if (j3 >= m158827r0()) {
                        break;
                    }
                    channelSegment.m159383b();
                    break;
                } else if (iM158711D1 == 5) {
                    channelSegment.m159383b();
                }
            }
            select.mo159667d(Unit.f175455a);
            return;
        }
        m158740T0(element, select);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: o */
    public SelectClause2 mo158826o() {
        BufferedChannel$onSend$1 bufferedChannel$onSend$1 = BufferedChannel$onSend$1.f180890b;
        Intrinsics.m151742h(bufferedChannel$onSend$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.m151802f(bufferedChannel$onSend$1, 3);
        BufferedChannel$onSend$2 bufferedChannel$onSend$2 = BufferedChannel$onSend$2.f180891b;
        Intrinsics.m151742h(bufferedChannel$onSend$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new SelectClause2Impl(this, function3, (Function3) TypeIntrinsics.m151802f(bufferedChannel$onSend$2, 3), null, 8, null);
    }

    /* JADX INFO: renamed from: r0 */
    public final long m158827r0() {
        return f180868g.get(this);
    }

    /* JADX INFO: renamed from: r1 */
    public Object mo158828r1(Object obj, Continuation continuation) {
        return m158796s1(this, obj, continuation);
    }

    /* JADX INFO: renamed from: s0 */
    protected final Throwable m158829s0() {
        Throwable thM158825l0 = m158825l0();
        return thM158825l0 == null ? new ClosedSendChannelException("Channel was closed") : thM158825l0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i3 = (int) (f180867f.get(this) >> 60);
        if (i3 == 2) {
            sb.append("closed,");
        } else if (i3 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.capacity + ',');
        sb.append("data=[");
        List listQ = CollectionsKt.m151045q(f180872k.get(this), f180871j.get(this), f180873l.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((ChannelSegment) obj) != BufferedChannelKt.f180904a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j3 = ((ChannelSegment) next).id;
            do {
                Object next2 = it.next();
                long j4 = ((ChannelSegment) next2).id;
                if (j3 > j4) {
                    next = next2;
                    j3 = j4;
                }
            } while (it.hasNext());
        }
        ChannelSegment channelSegment = (ChannelSegment) next;
        long jM158827r0 = m158827r0();
        long jM158830v0 = m158830v0();
        loop2: do {
            int i4 = BufferedChannelKt.f180905b;
            for (int i5 = 0; i5 < i4; i5++) {
                long j5 = (channelSegment.id * ((long) BufferedChannelKt.f180905b)) + ((long) i5);
                if (j5 >= jM158830v0 && j5 >= jM158827r0) {
                    break loop2;
                }
                Object objM158911B = channelSegment.m158911B(i5);
                Object objM158910A = channelSegment.m158910A(i5);
                if (objM158911B instanceof CancellableContinuation) {
                    string = (j5 >= jM158827r0 || j5 < jM158830v0) ? (j5 >= jM158830v0 || j5 < jM158827r0) ? "cont" : "send" : "receive";
                } else if (objM158911B instanceof SelectInstance) {
                    string = (j5 >= jM158827r0 || j5 < jM158830v0) ? (j5 >= jM158830v0 || j5 < jM158827r0) ? "select" : "onSend" : "onReceive";
                } else if (objM158911B instanceof ReceiveCatching) {
                    string = "receiveCatching";
                } else if (objM158911B instanceof SendBroadcast) {
                    string = "sendBroadcast";
                } else if (objM158911B instanceof WaiterEB) {
                    string = "EB(" + objM158911B + ')';
                } else if (Intrinsics.m151739e(objM158911B, BufferedChannelKt.f180909f) || Intrinsics.m151739e(objM158911B, BufferedChannelKt.f180910g)) {
                    string = "resuming_sender";
                } else {
                    if (objM158911B != null && !Intrinsics.m151739e(objM158911B, BufferedChannelKt.f180908e) && !Intrinsics.m151739e(objM158911B, BufferedChannelKt.f180912i) && !Intrinsics.m151739e(objM158911B, BufferedChannelKt.f180911h) && !Intrinsics.m151739e(objM158911B, BufferedChannelKt.f180914k) && !Intrinsics.m151739e(objM158911B, BufferedChannelKt.f180913j) && !Intrinsics.m151739e(objM158911B, BufferedChannelKt.m158884z())) {
                        string = objM158911B.toString();
                    }
                }
                if (objM158910A != null) {
                    sb.append('(' + string + ',' + objM158910A + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            channelSegment = (ChannelSegment) channelSegment.m159384f();
        } while (channelSegment != null);
        if (StringsKt.m158065A1(sb) == ',') {
            Intrinsics.m151743i(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }

    /* JADX INFO: renamed from: v0 */
    public final long m158830v0() {
        return f180867f.get(this) & 1152921504606846975L;
    }

    /* JADX INFO: renamed from: v1 */
    public boolean mo158831v1() {
        return m158801u1(f180867f.get(this));
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m158832x0() {
        while (true) {
            ChannelSegment channelSegmentM158765g0 = (ChannelSegment) f180872k.get(this);
            long jM158827r0 = m158827r0();
            if (m158830v0() <= jM158827r0) {
                return false;
            }
            int i3 = BufferedChannelKt.f180905b;
            long j3 = jM158827r0 / ((long) i3);
            if (channelSegmentM158765g0.id == j3 || (channelSegmentM158765g0 = m158765g0(j3, channelSegmentM158765g0)) != null) {
                channelSegmentM158765g0.m159383b();
                if (m158707B0(channelSegmentM158765g0, (int) (jM158827r0 % ((long) i3)), jM158827r0)) {
                    return true;
                }
                f180868g.compareAndSet(this, jM158827r0, 1 + jM158827r0);
            } else if (((ChannelSegment) f180872k.get(this)).id < j3) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: y1 */
    protected final Object m158833y1(Object element) {
        ChannelSegment channelSegment;
        Object obj = BufferedChannelKt.f180907d;
        ChannelSegment channelSegment2 = (ChannelSegment) f180871j.get(this);
        while (true) {
            long andIncrement = f180867f.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zM158714F0 = m158714F0(andIncrement);
            int i3 = BufferedChannelKt.f180905b;
            long j4 = j3 / ((long) i3);
            int i4 = (int) (j3 % ((long) i3));
            if (channelSegment2.id != j4) {
                ChannelSegment channelSegmentM158768h0 = m158768h0(j4, channelSegment2);
                if (channelSegmentM158768h0 != null) {
                    channelSegment = channelSegmentM158768h0;
                } else if (zM158714F0) {
                    return ChannelResult.INSTANCE.m158905a(m158829s0());
                }
            } else {
                channelSegment = channelSegment2;
            }
            int iM158711D1 = m158711D1(channelSegment, i4, element, j3, obj, zM158714F0);
            if (iM158711D1 == 0) {
                channelSegment.m159383b();
                return ChannelResult.INSTANCE.m158907c(Unit.f175455a);
            }
            if (iM158711D1 == 1) {
                return ChannelResult.INSTANCE.m158907c(Unit.f175455a);
            }
            if (iM158711D1 == 2) {
                if (zM158714F0) {
                    channelSegment.m159502t();
                    return ChannelResult.INSTANCE.m158905a(m158829s0());
                }
                Waiter waiter = obj instanceof Waiter ? (Waiter) obj : null;
                if (waiter != null) {
                    m158754b1(waiter, channelSegment, i4);
                }
                m158824d0((channelSegment.id * ((long) i3)) + ((long) i4));
                return ChannelResult.INSTANCE.m158907c(Unit.f175455a);
            }
            if (iM158711D1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM158711D1 == 4) {
                if (j3 < m158827r0()) {
                    channelSegment.m159383b();
                }
                return ChannelResult.INSTANCE.m158905a(m158829s0());
            }
            if (iM158711D1 == 5) {
                channelSegment.m159383b();
            }
            channelSegment2 = channelSegment;
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: z */
    public void mo147637z(Function1 handler) {
        if (AbstractC1864a.m23946a(f180875n, this, null, handler)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180875n;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != BufferedChannelKt.f180920q) {
                if (obj == BufferedChannelKt.f180921r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!AbstractC1864a.m23946a(f180875n, this, BufferedChannelKt.f180920q, BufferedChannelKt.f180921r));
        handler.invoke(m158825l0());
    }
}
