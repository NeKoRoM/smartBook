package kotlinx.coroutines.selects;

import androidx.concurrent.futures.AbstractC1864a;
import com.json.C13832nb;
import com.json.C14128u3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancelHandler;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.internal.Segment;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001SB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0091@¢\u0006\u0004\b\t\u0010\nJ2\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012JD\u0010\u0016\u001a\u00020\u0010\"\u0004\b\u0001\u0010\u0013*\b\u0012\u0004\u0012\u00028\u00010\u00142\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0015H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\u0010*\f0\u0018R\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010%\u001a\u00020\u00102\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b(\u0010)J!\u0010,\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020.2\u0006\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00102\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b5\u0010\nJ\u0017\u00106\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b6\u0010)J\u0010\u00107\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b7\u0010\nJ\u0017\u00108\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b8\u0010)J!\u00109\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b9\u0010:J#\u0010;\u001a\u000e\u0018\u00010\u0018R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b=\u0010\nJ,\u0010?\u001a\u00028\u00002\u0010\u0010>\u001a\f0\u0018R\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010'\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b?\u0010@J!\u0010B\u001a\u00020\u00102\u0010\u0010A\u001a\f0\u0018R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\bB\u0010CR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010D\u001a\u0004\bE\u0010FR(\u0010I\u001a\u0014\u0012\u000e\u0012\f0\u0018R\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010JR\u0016\u0010M\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010LR\u0018\u0010'\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010JR\u0014\u0010P\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0011\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000e0Q8\u0002X\u0082\u0004¨\u0006T"}, m150671d2 = {"Lkotlinx/coroutines/selects/SelectImplementation;", "R", "Lkotlinx/coroutines/CancelHandler;", "Lkotlinx/coroutines/selects/SelectBuilder;", "Lkotlinx/coroutines/selects/SelectInstanceInternal;", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", TtmlNode.TAG_P, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectClause0;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "", "a", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "g", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", "Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;", "", "reregister", "w", "(Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;Z)V", "Lkotlinx/coroutines/DisposableHandle;", "disposableHandle", "e", "(Lkotlinx/coroutines/DisposableHandle;)V", "Lkotlinx/coroutines/internal/Segment;", C14128u3.f103866i, "", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/internal/Segment;I)V", "internalResult", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)V", "clauseObject", "result", "f", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/selects/TrySelectDetailedResult;", "z", "(Ljava/lang/Object;Ljava/lang/Object;)Lkotlinx/coroutines/selects/TrySelectDetailedResult;", "", "cause", "c", "(Ljava/lang/Throwable;)V", "r", "m", "B", "y", "A", "(Ljava/lang/Object;Ljava/lang/Object;)I", "s", "(Ljava/lang/Object;)Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;", "o", "clause", "v", "(Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectedClause", C13832nb.f102296q, "(Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;)V", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "", "Ljava/util/List;", "clauses", "Ljava/lang/Object;", "disposableHandleOrSegment", "I", "indexInSegment", "u", "()Z", "isSelected", "Lkotlinx/atomicfu/AtomicRef;", "state", "ClauseData", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@PublishedApi
@SourceDebugExtension
public class SelectImplementation<R> implements CancelHandler, SelectBuilder<R>, SelectInstanceInternal<R> {

    /* JADX INFO: renamed from: h */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182386h = AtomicReferenceFieldUpdater.newUpdater(SelectImplementation.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineContext context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Object disposableHandleOrSegment;
    private volatile /* synthetic */ Object state$volatile = SelectKt.f182409b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List clauses = new ArrayList(2);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int indexInSegment = -1;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Object internalResult = SelectKt.f182412e;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001BÆ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012U\u0010\u000b\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003j\u0002`\n\u0012U\u0010\u000e\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\r\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u000f\u001a\u00020\u0001\u0012u\u0010\u0014\u001aq\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0010\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0003\u0018\u00010\u0003j\u0004\u0018\u0001`\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00182\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00028\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\"J?\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t\u0018\u00010\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010%Rc\u0010\u000b\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003j\u0002`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&Rc\u0010\u000e\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0014\u0010\u000f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0083\u0001\u0010\u0014\u001aq\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0010\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0003\u0018\u00010\u0003j\u0004\u0018\u0001`\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010%R\u0016\u0010-\u001a\u00020*8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, m150671d2 = {"Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;", "", "clauseObject", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "param", "", "Lkotlinx/coroutines/selects/RegistrationFunction;", "regFunc", "clauseResult", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "processResFunc", "block", "internalResult", "", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "onCancellationConstructor", "<init>", "(Lkotlinx/coroutines/selects/SelectImplementation;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "Lkotlinx/coroutines/selects/SelectImplementation;", "", "e", "(Lkotlinx/coroutines/selects/SelectImplementation;)Z", "result", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Ljava/lang/Object;", "argument", "c", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "a", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)Lkotlin/jvm/functions/Function3;", "Ljava/lang/Object;", "Lkotlin/jvm/functions/Function3;", "f", "g", "disposableHandleOrSegment", "", "h", "I", "indexInSegment", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public final class ClauseData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Object clauseObject;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function3 regFunc;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Function3 processResFunc;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Object param;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Object block;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Function3 onCancellationConstructor;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public Object disposableHandleOrSegment;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int indexInSegment = -1;

        public ClauseData(Object obj, Function3 function3, Function3 function4, Object obj2, Object obj3, Function3 function5) {
            this.clauseObject = obj;
            this.regFunc = function3;
            this.processResFunc = function4;
            this.param = obj2;
            this.block = obj3;
            this.onCancellationConstructor = function5;
        }

        /* JADX INFO: renamed from: a */
        public final Function3 m159673a(SelectInstance select, Object internalResult) {
            Function3 function3 = this.onCancellationConstructor;
            if (function3 != null) {
                return (Function3) function3.invoke(select, this.param, internalResult);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final void m159674b() {
            Object obj = this.disposableHandleOrSegment;
            SelectImplementation selectImplementation = SelectImplementation.this;
            if (obj instanceof Segment) {
                ((Segment) obj).mo158917s(this.indexInSegment, null, selectImplementation.getContext());
                return;
            }
            DisposableHandle disposableHandle = obj instanceof DisposableHandle ? (DisposableHandle) obj : null;
            if (disposableHandle != null) {
                disposableHandle.dispose();
            }
        }

        /* JADX INFO: renamed from: c */
        public final Object m159675c(Object obj, Continuation continuation) {
            Object obj2 = this.block;
            if (this.param == SelectKt.m159686i()) {
                Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
                return ((Function1) obj2).invoke(continuation);
            }
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((Function2) obj2).invoke(obj, continuation);
        }

        /* JADX INFO: renamed from: d */
        public final Object m159676d(Object result) {
            return this.processResFunc.invoke(this.clauseObject, this.param, result);
        }

        /* JADX INFO: renamed from: e */
        public final boolean m159677e(SelectImplementation select) {
            this.regFunc.invoke(this.clauseObject, select, this.param);
            return select.internalResult == SelectKt.f182412e;
        }
    }

    public SelectImplementation(CoroutineContext coroutineContext) {
        this.context = coroutineContext;
    }

    /* JADX INFO: renamed from: A */
    private final int m159649A(Object clauseObject, Object internalResult) {
        while (true) {
            Object obj = f182386h.get(this);
            if (obj instanceof CancellableContinuation) {
                ClauseData clauseDataM159661s = m159661s(clauseObject);
                if (clauseDataM159661s == null) {
                    continue;
                } else {
                    Function3 function3M159673a = clauseDataM159661s.m159673a(this, internalResult);
                    if (AbstractC1864a.m23946a(f182386h, this, obj, clauseDataM159661s)) {
                        this.internalResult = internalResult;
                        if (SelectKt.m159687j((CancellableContinuation) obj, function3M159673a)) {
                            return 0;
                        }
                        this.internalResult = SelectKt.f182412e;
                        return 2;
                    }
                }
            } else {
                if (Intrinsics.m151739e(obj, SelectKt.f182410c) || (obj instanceof ClauseData)) {
                    return 3;
                }
                if (Intrinsics.m151739e(obj, SelectKt.f182411d)) {
                    return 2;
                }
                if (Intrinsics.m151739e(obj, SelectKt.f182409b)) {
                    if (AbstractC1864a.m23946a(f182386h, this, obj, CollectionsKt.m151033e(clauseObject))) {
                        return 1;
                    }
                } else {
                    if (!(obj instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj).toString());
                    }
                    if (AbstractC1864a.m23946a(f182386h, this, obj, CollectionsKt.m151107U0((Collection) obj, clauseObject))) {
                        return 1;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    private final Object m159650B(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterM159662t = m159662t();
        while (true) {
            Object obj = atomicReferenceFieldUpdaterM159662t.get(this);
            if (obj == SelectKt.f182409b) {
                if (AbstractC1864a.m23946a(m159662t(), this, obj, cancellableContinuationImpl)) {
                    CancellableContinuationKt.m158349c(cancellableContinuationImpl, this);
                    break;
                }
            } else {
                if (!(obj instanceof List)) {
                    if (obj instanceof ClauseData) {
                        cancellableContinuationImpl.mo158296I(Unit.f175455a, ((ClauseData) obj).m159673a(this, this.internalResult));
                        break;
                    }
                    throw new IllegalStateException(("unexpected state: " + obj).toString());
                }
                if (AbstractC1864a.m23946a(m159662t(), this, obj, SelectKt.f182409b)) {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        m159666y(it.next());
                    }
                }
            }
        }
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
    }

    /* JADX INFO: renamed from: m */
    private final void m159656m(Object clauseObject) {
        List list = this.clauses;
        Intrinsics.m151741g(list);
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((ClauseData) it.next()).clauseObject == clauseObject) {
                throw new IllegalStateException(("Cannot use select clauses on the same object: " + clauseObject).toString());
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m159657n(ClauseData selectedClause) {
        List<ClauseData> list = this.clauses;
        if (list == null) {
            return;
        }
        for (ClauseData clauseData : list) {
            if (clauseData != selectedClause) {
                clauseData.m159674b();
            }
        }
        f182386h.set(this, SelectKt.f182410c);
        this.internalResult = SelectKt.f182412e;
        this.clauses = null;
    }

    /* JADX INFO: renamed from: o */
    private final Object m159658o(Continuation continuation) {
        Object obj = f182386h.get(this);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        ClauseData clauseData = (ClauseData) obj;
        Object obj2 = this.internalResult;
        m159657n(clauseData);
        return clauseData.m159675c(clauseData.m159676d(obj2), continuation);
    }

    /* JADX INFO: renamed from: q */
    static /* synthetic */ Object m159659q(SelectImplementation selectImplementation, Continuation continuation) {
        return selectImplementation.m159663u() ? selectImplementation.m159658o(continuation) : selectImplementation.m159660r(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r */
    public final Object m159660r(Continuation continuation) {
        SelectImplementation$doSelectSuspend$1 selectImplementation$doSelectSuspend$1;
        SelectImplementation<R> selectImplementation;
        if (continuation instanceof SelectImplementation$doSelectSuspend$1) {
            selectImplementation$doSelectSuspend$1 = (SelectImplementation$doSelectSuspend$1) continuation;
            int i3 = selectImplementation$doSelectSuspend$1.f182404o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                selectImplementation$doSelectSuspend$1.f182404o = i3 - Integer.MIN_VALUE;
            } else {
                selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuation);
            }
        } else {
            selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuation);
        }
        Object objM159658o = selectImplementation$doSelectSuspend$1.f182402m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = selectImplementation$doSelectSuspend$1.f182404o;
        if (i4 != 0) {
            if (i4 == 1) {
                selectImplementation = (SelectImplementation) selectImplementation$doSelectSuspend$1.f182401l;
                ResultKt.m150695b(objM159658o);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM159658o);
            }
        }
        ResultKt.m150695b(objM159658o);
        selectImplementation$doSelectSuspend$1.f182401l = this;
        selectImplementation$doSelectSuspend$1.f182404o = 1;
        if (m159650B(selectImplementation$doSelectSuspend$1) == objF) {
            return objF;
        }
        selectImplementation = this;
        selectImplementation$doSelectSuspend$1.f182401l = null;
        selectImplementation$doSelectSuspend$1.f182404o = 2;
        objM159658o = selectImplementation.m159658o(selectImplementation$doSelectSuspend$1);
        return objM159658o == objF ? objF : objM159658o;
    }

    /* JADX INFO: renamed from: s */
    private final ClauseData m159661s(Object clauseObject) {
        List list = this.clauses;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((ClauseData) obj2).clauseObject == clauseObject) {
                obj = obj2;
                break;
            }
        }
        ClauseData clauseData = (ClauseData) obj;
        if (clauseData != null) {
            return clauseData;
        }
        throw new IllegalStateException(("Clause with object " + clauseObject + " is not found").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m159662t() {
        return f182386h;
    }

    /* JADX INFO: renamed from: u */
    private final boolean m159663u() {
        return f182386h.get(this) instanceof ClauseData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public final Object m159664v(ClauseData clauseData, Object obj, Continuation continuation) {
        C25237xf491fb2a c25237xf491fb2a;
        if (continuation instanceof C25237xf491fb2a) {
            c25237xf491fb2a = (C25237xf491fb2a) continuation;
            int i3 = c25237xf491fb2a.f182407n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c25237xf491fb2a.f182407n = i3 - Integer.MIN_VALUE;
            } else {
                c25237xf491fb2a = new C25237xf491fb2a(this, continuation);
            }
        } else {
            c25237xf491fb2a = new C25237xf491fb2a(this, continuation);
        }
        Object objM159675c = c25237xf491fb2a.f182405l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c25237xf491fb2a.f182407n;
        if (i4 == 0) {
            ResultKt.m150695b(objM159675c);
            Object objM159676d = clauseData.m159676d(obj);
            c25237xf491fb2a.f182407n = 1;
            objM159675c = clauseData.m159675c(objM159676d, c25237xf491fb2a);
            if (objM159675c == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM159675c);
        }
        return objM159675c;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m159665x(SelectImplementation selectImplementation, ClauseData clauseData, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        selectImplementation.m159671w(clauseData, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final void m159666y(Object clauseObject) {
        ClauseData clauseDataM159661s = m159661s(clauseObject);
        Intrinsics.m151741g(clauseDataM159661s);
        clauseDataM159661s.disposableHandleOrSegment = null;
        clauseDataM159661s.indexInSegment = -1;
        m159671w(clauseDataM159661s, true);
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* JADX INFO: renamed from: a */
    public void mo159640a(SelectClause0 selectClause0, Function1 function1) {
        m159665x(this, new ClauseData(selectClause0.getClauseObject(), selectClause0.getRegFunc(), selectClause0.getProcessResFunc(), SelectKt.m159686i(), function1, selectClause0.getOnCancellationConstructor()), false, 1, null);
    }

    @Override // kotlinx.coroutines.Waiter
    /* JADX INFO: renamed from: b */
    public void mo158336b(Segment segment, int index) {
        this.disposableHandleOrSegment = segment;
        this.indexInSegment = index;
    }

    @Override // kotlinx.coroutines.CancelHandler
    /* JADX INFO: renamed from: c */
    public void mo158273c(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182386h;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == SelectKt.f182410c) {
                return;
            }
        } while (!AbstractC1864a.m23946a(atomicReferenceFieldUpdater, this, obj, SelectKt.f182411d));
        List list = this.clauses;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ClauseData) it.next()).m159674b();
        }
        this.internalResult = SelectKt.f182412e;
        this.clauses = null;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* JADX INFO: renamed from: d */
    public void mo159667d(Object internalResult) {
        this.internalResult = internalResult;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* JADX INFO: renamed from: e */
    public void mo159668e(DisposableHandle disposableHandle) {
        this.disposableHandleOrSegment = disposableHandle;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* JADX INFO: renamed from: f */
    public boolean mo159669f(Object clauseObject, Object result) {
        return m159649A(clauseObject, result) == 0;
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* JADX INFO: renamed from: g */
    public void mo159641g(SelectClause1 selectClause1, Function2 function2) {
        m159665x(this, new ClauseData(selectClause1.getClauseObject(), selectClause1.getRegFunc(), selectClause1.getProcessResFunc(), null, function2, selectClause1.getOnCancellationConstructor()), false, 1, null);
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public CoroutineContext getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: p */
    public Object mo159670p(Continuation continuation) {
        return m159659q(this, continuation);
    }

    /* JADX INFO: renamed from: w */
    public final void m159671w(ClauseData clauseData, boolean z2) {
        if (f182386h.get(this) instanceof ClauseData) {
            return;
        }
        if (!z2) {
            m159656m(clauseData.clauseObject);
        }
        if (!clauseData.m159677e(this)) {
            f182386h.set(this, clauseData);
            return;
        }
        if (!z2) {
            List list = this.clauses;
            Intrinsics.m151741g(list);
            list.add(clauseData);
        }
        clauseData.disposableHandleOrSegment = this.disposableHandleOrSegment;
        clauseData.indexInSegment = this.indexInSegment;
        this.disposableHandleOrSegment = null;
        this.indexInSegment = -1;
    }

    /* JADX INFO: renamed from: z */
    public final TrySelectDetailedResult m159672z(Object clauseObject, Object result) {
        return SelectKt.m159678a(m159649A(clauseObject, result));
    }
}
