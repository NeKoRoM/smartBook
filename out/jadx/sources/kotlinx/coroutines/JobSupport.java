package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractC1864a;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.selects.SelectClause0;
import kotlinx.coroutines.selects.SelectClause0Impl;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectClause1Impl;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\n½\u0001¾\u0001¿\u0001À\u0001Á\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u0014*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\u00142\n\u00103\u001a\u0006\u0012\u0002\b\u0003022\b\u00104\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b5\u00106J\u001b\u00107\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b9\u0010:J\u001b\u0010;\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b;\u00108J\u0019\u0010<\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010?J%\u0010@\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b@\u0010AJ#\u0010B\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bB\u0010CJ*\u0010F\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010E\u001a\u00020D2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082\u0010¢\u0006\u0004\bF\u0010GJ)\u0010I\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010H\u001a\u00020D2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u0004\u0018\u00010D*\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020N2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bO\u0010PJ\u0012\u0010Q\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\bQ\u00101J%\u0010R\u001a\u00020\u00142\n\u00103\u001a\u0006\u0012\u0002\b\u0003022\b\u00104\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bR\u00106J%\u0010T\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n2\b\u0010S\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bT\u0010AJ\u0019\u0010V\u001a\u00020\u00142\b\u0010U\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u0004¢\u0006\u0004\bX\u0010/J\u000f\u0010Y\u001a\u00020\u0014H\u0014¢\u0006\u0004\bY\u0010ZJ\u0011\u0010]\u001a\u00060[j\u0002`\\¢\u0006\u0004\b]\u0010^J#\u0010`\u001a\u00060[j\u0002`\\*\u00020\u000f2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010NH\u0004¢\u0006\u0004\b`\u0010aJ6\u0010h\u001a\u00020g2'\u0010f\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00140bj\u0002`e¢\u0006\u0004\bh\u0010iJF\u0010l\u001a\u00020g2\u0006\u0010j\u001a\u00020\u00042\u0006\u0010k\u001a\u00020\u00042'\u0010f\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00140bj\u0002`e¢\u0006\u0004\bl\u0010mJ\u001f\u0010o\u001a\u00020g2\u0006\u0010k\u001a\u00020\u00042\u0006\u0010n\u001a\u00020+H\u0000¢\u0006\u0004\bo\u0010pJ\u0010\u0010q\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bq\u00101J\u0017\u0010r\u001a\u00020\u00142\u0006\u0010n\u001a\u00020+H\u0000¢\u0006\u0004\br\u0010-J\u001f\u0010s\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010[j\u0004\u0018\u0001`\\H\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020NH\u0014¢\u0006\u0004\bu\u0010vJ\u0017\u0010w\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bw\u0010xJ\u0015\u0010z\u001a\u00020\u00142\u0006\u0010y\u001a\u00020\u0003¢\u0006\u0004\bz\u0010{J\u0017\u0010|\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b|\u0010#J\u0017\u0010}\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b}\u0010#J\u0019\u0010~\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b~\u0010\u007fJ\u0015\u0010\u0080\u0001\u001a\u00060[j\u0002`\\H\u0016¢\u0006\u0005\b\u0080\u0001\u0010^J\u001b\u0010\u0081\u0001\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0005\b\u0081\u0001\u0010\u007fJ\u001d\u0010\u0082\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0005\b\u0082\u0001\u00108J\u0019\u0010\u0084\u0001\u001a\u00030\u0083\u00012\u0006\u0010E\u001a\u00020\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001a\u0010\u0087\u0001\u001a\u00020\u00142\u0007\u0010\u0086\u0001\u001a\u00020\u000fH\u0010¢\u0006\u0005\b\u0087\u0001\u0010xJ\u001b\u0010\u0088\u0001\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0005\b\u0088\u0001\u0010xJ\u001a\u0010\u0089\u0001\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00020\u000fH\u0014¢\u0006\u0005\b\u0089\u0001\u0010#J\u001c\u0010\u008a\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008c\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u008c\u0001\u0010\u008b\u0001J\u0011\u0010\u008d\u0001\u001a\u00020NH\u0016¢\u0006\u0005\b\u008d\u0001\u0010vJ\u0011\u0010\u008e\u0001\u001a\u00020NH\u0007¢\u0006\u0005\b\u008e\u0001\u0010vJ\u0011\u0010\u008f\u0001\u001a\u00020NH\u0010¢\u0006\u0005\b\u008f\u0001\u0010vJ\u0014\u0010\u0090\u0001\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0014\u0010\u0092\u0001\u001a\u0004\u0018\u00010\nH\u0084@¢\u0006\u0005\b\u0092\u0001\u00101R\u001e\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010:R\u0019\u0010\u0098\u0001\u001a\u0007\u0012\u0002\b\u00030\u0095\u00018F¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R0\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u0083\u00012\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0083\u00018@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010U\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b¡\u0001\u0010\u0091\u0001R\u0016\u0010¢\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¢\u0001\u0010/R\u0013\u0010¤\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b£\u0001\u0010/R\u0013\u0010¥\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010/R\u001c\u0010ª\u0001\u001a\u00030¦\u00018F¢\u0006\u000f\u0012\u0005\b©\u0001\u0010Z\u001a\u0006\b§\u0001\u0010¨\u0001R\u0016\u0010¬\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010/R\u001b\u0010°\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010\u00ad\u00018F¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001R\u0016\u0010²\u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b±\u0001\u0010/R\u0016\u0010´\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010/R#\u0010¹\u0001\u001a\u0007\u0012\u0002\b\u00030µ\u00018DX\u0084\u0004¢\u0006\u000f\u0012\u0005\b¸\u0001\u0010Z\u001a\u0006\b¶\u0001\u0010·\u0001R\u0015\u0010»\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0º\u00018\u0002X\u0082\u0004R\u0016\u0010¼\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010º\u00018\u0002X\u0082\u0004¨\u0006Â\u0001"}, m150671d2 = {"Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/ChildJob;", "Lkotlinx/coroutines/ParentJob;", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "<init>", "(Z)V", "Lkotlinx/coroutines/JobSupport$Finishing;", "state", "", "proposedUpdate", "D0", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "G0", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "", "d0", "(Ljava/lang/Throwable;Ljava/util/List;)V", "Lkotlinx/coroutines/Incomplete;", "update", "t1", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Z", "x0", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)V", "Lkotlinx/coroutines/NodeList;", "list", "cause", "c1", "(Lkotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V", "t0", "(Ljava/lang/Throwable;)Z", "d1", "", "o1", "(Ljava/lang/Object;)I", "Lkotlinx/coroutines/Empty;", "j1", "(Lkotlinx/coroutines/Empty;)V", "Lkotlinx/coroutines/JobNode;", "k1", "(Lkotlinx/coroutines/JobNode;)V", "V0", "()Z", "W0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "ignoredParam", "l1", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", "q0", "(Ljava/lang/Object;)Ljava/lang/Object;", "C0", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "X0", "K0", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/NodeList;", "u1", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z", "v1", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "w1", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/ChildHandleNode;", "child", "x1", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)Z", "lastChild", "A0", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "b1", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/ChildHandleNode;", "", "p1", "(Ljava/lang/Object;)Ljava/lang/String;", "g0", "f1", "result", "e1", "parent", "S0", "(Lkotlinx/coroutines/Job;)V", "start", "i1", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "i0", "()Ljava/util/concurrent/CancellationException;", PglCryptUtils.KEY_MESSAGE, "q1", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/DisposableHandle;", "r", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "onCancelling", "invokeImmediately", "b0", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "node", "T0", "(ZLkotlinx/coroutines/JobNode;)Lkotlinx/coroutines/DisposableHandle;", "r0", "m1", "c", "(Ljava/util/concurrent/CancellationException;)V", "u0", "()Ljava/lang/String;", "o0", "(Ljava/lang/Throwable;)V", "parentJob", CampaignEx.JSON_KEY_AD_K, "(Lkotlinx/coroutines/ParentJob;)V", "v0", "m0", "n0", "(Ljava/lang/Object;)Z", "k0", "Y0", "Z0", "Lkotlinx/coroutines/ChildHandle;", "Y", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "exception", "R0", "g1", "Q0", "h1", "(Ljava/lang/Object;)V", "e0", "toString", "s1", "a1", "E0", "()Ljava/lang/Object;", "f0", "F0", "exceptionOrNull", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", C14170v8.h.f104159W, "value", "M0", "()Lkotlinx/coroutines/ChildHandle;", "n1", "(Lkotlinx/coroutines/ChildHandle;)V", "parentHandle", "L0", "()Lkotlinx/coroutines/Job;", "N0", "isActive", C13832nb.f102296q, "isCompleted", "isCancelled", "Lkotlinx/coroutines/selects/SelectClause0;", "W", "()Lkotlinx/coroutines/selects/SelectClause0;", "getOnJoin$annotations", "onJoin", "J0", "onCancelComplete", "Lkotlin/sequences/Sequence;", "a", "()Lkotlin/sequences/Sequence;", "children", "U0", "isScopedCoroutine", "H0", "handlesException", "Lkotlinx/coroutines/selects/SelectClause1;", "I0", "()Lkotlinx/coroutines/selects/SelectClause1;", "getOnAwaitInternal$annotations", "onAwaitInternal", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "SelectOnJoinCompletionHandler", "Finishing", "ChildCompletion", "AwaitContinuation", "SelectOnAwaitCompletionHandler", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class JobSupport implements Job, ChildJob, ParentJob {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180772b = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180773c = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lkotlinx/coroutines/JobSupport$AwaitContinuation;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CancellableContinuationImpl;", "Lkotlin/coroutines/Continuation;", "delegate", "Lkotlinx/coroutines/JobSupport;", "job", "<init>", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/JobSupport;)V", "Lkotlinx/coroutines/Job;", "parent", "", "t", "(Lkotlinx/coroutines/Job;)Ljava/lang/Throwable;", "", "J", "()Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "Lkotlinx/coroutines/JobSupport;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    private static final class AwaitContinuation<T> extends CancellableContinuationImpl<T> {

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private final JobSupport job;

        public AwaitContinuation(Continuation continuation, JobSupport jobSupport) {
            super(continuation, 1);
            this.job = jobSupport;
        }

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        /* JADX INFO: renamed from: J */
        protected String mo158330J() {
            return "AwaitContinuation";
        }

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        /* JADX INFO: renamed from: t */
        public Throwable mo158344t(Job parent) {
            Throwable thM158625e;
            Object objM158600N0 = this.job.m158600N0();
            if (!(objM158600N0 instanceof Finishing) || (thM158625e = ((Finishing) objM158600N0).m158625e()) == null) {
                return objM158600N0 instanceof CompletedExceptionally ? ((CompletedExceptionally) objM158600N0).cause : parent.mo148633i0();
            }
            return thM158625e;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Lkotlinx/coroutines/JobSupport$ChildCompletion;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/JobSupport;", "parent", "Lkotlinx/coroutines/JobSupport$Finishing;", "state", "Lkotlinx/coroutines/ChildHandleNode;", "child", "", "proposedUpdate", "<init>", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "", "cause", "", "v", "(Ljava/lang/Throwable;)V", "g", "Lkotlinx/coroutines/JobSupport;", "h", "Lkotlinx/coroutines/JobSupport$Finishing;", "i", "Lkotlinx/coroutines/ChildHandleNode;", "j", "Ljava/lang/Object;", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private static final class ChildCompletion extends JobNode {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final JobSupport parent;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final Finishing state;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final ChildHandleNode child;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final Object proposedUpdate;

        public ChildCompletion(JobSupport jobSupport, Finishing finishing, ChildHandleNode childHandleNode, Object obj) {
            this.parent = jobSupport;
            this.state = finishing;
            this.child = childHandleNode;
            this.proposedUpdate = obj;
        }

        @Override // kotlinx.coroutines.JobNode
        /* JADX INFO: renamed from: u */
        public boolean mo158268u() {
            return false;
        }

        @Override // kotlinx.coroutines.JobNode
        /* JADX INFO: renamed from: v */
        public void mo158269v(Throwable cause) {
            this.parent.m158559A0(this.state, this.child, this.proposedUpdate);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR(\u0010\"\u001a\u0004\u0018\u00010\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\u0016R\u0011\u0010+\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b*\u0010$R\u0011\u0010-\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010$R\u0014\u0010.\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010$R\u000b\u00100\u001a\u00020/8\u0002X\u0082\u0004R\u0013\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b018\u0002X\u0082\u0004R\u0013\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001018\u0002X\u0082\u0004¨\u00064"}, m150671d2 = {"Lkotlinx/coroutines/JobSupport$Finishing;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/Incomplete;", "Lkotlinx/coroutines/NodeList;", "list", "", "isCompleting", "", "rootCause", "<init>", "(Lkotlinx/coroutines/NodeList;ZLjava/lang/Throwable;)V", "Ljava/util/ArrayList;", "c", "()Ljava/util/ArrayList;", "proposedException", "", "l", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "Lkotlinx/coroutines/NodeList;", "a", "()Lkotlinx/coroutines/NodeList;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Object;", C13832nb.f102296q, "(Ljava/lang/Object;)V", "exceptionsHolder", "j", "()Z", "m", "(Z)V", "e", "()Ljava/lang/Throwable;", "o", CampaignEx.JSON_KEY_AD_K, "isSealed", "i", "isCancelling", "isActive", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "Lkotlinx/atomicfu/AtomicRef;", "_rootCause", "_exceptionsHolder", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    private static final class Finishing implements Incomplete {

        /* JADX INFO: renamed from: c */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f180779c = AtomicIntegerFieldUpdater.newUpdater(Finishing.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: d */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f180780d = AtomicReferenceFieldUpdater.newUpdater(Finishing.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f180781f = AtomicReferenceFieldUpdater.newUpdater(Finishing.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final NodeList list;

        public Finishing(NodeList nodeList, boolean z2, Throwable th) {
            this.list = nodeList;
            this._isCompleting$volatile = z2 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        /* JADX INFO: renamed from: c */
        private final ArrayList m158618c() {
            return new ArrayList(4);
        }

        /* JADX INFO: renamed from: d */
        private final Object m158619d() {
            return f180781f.get(this);
        }

        /* JADX INFO: renamed from: n */
        private final void m158623n(Object obj) {
            f180781f.set(this, obj);
        }

        @Override // kotlinx.coroutines.Incomplete
        /* JADX INFO: renamed from: a, reason: from getter */
        public NodeList getList() {
            return this.list;
        }

        /* JADX INFO: renamed from: b */
        public final void m158624b(Throwable exception) {
            Throwable thM158625e = m158625e();
            if (thM158625e == null) {
                m158631o(exception);
                return;
            }
            if (exception == thM158625e) {
                return;
            }
            Object objM158619d = m158619d();
            if (objM158619d == null) {
                m158623n(exception);
                return;
            }
            if (objM158619d instanceof Throwable) {
                if (exception == objM158619d) {
                    return;
                }
                ArrayList arrayListM158618c = m158618c();
                arrayListM158618c.add(objM158619d);
                arrayListM158618c.add(exception);
                m158623n(arrayListM158618c);
                return;
            }
            if (objM158619d instanceof ArrayList) {
                ((ArrayList) objM158619d).add(exception);
                return;
            }
            throw new IllegalStateException(("State is " + objM158619d).toString());
        }

        /* JADX INFO: renamed from: e */
        public final Throwable m158625e() {
            return (Throwable) f180780d.get(this);
        }

        /* JADX INFO: renamed from: i */
        public final boolean m158626i() {
            return m158625e() != null;
        }

        @Override // kotlinx.coroutines.Incomplete
        /* JADX INFO: renamed from: isActive */
        public boolean getIsActive() {
            return m158625e() == null;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m158627j() {
            return f180779c.get(this) != 0;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m158628k() {
            return m158619d() == JobSupportKt.f180799e;
        }

        /* JADX INFO: renamed from: l */
        public final List m158629l(Throwable proposedException) {
            ArrayList arrayListM158618c;
            Object objM158619d = m158619d();
            if (objM158619d == null) {
                arrayListM158618c = m158618c();
            } else if (objM158619d instanceof Throwable) {
                ArrayList arrayListM158618c2 = m158618c();
                arrayListM158618c2.add(objM158619d);
                arrayListM158618c = arrayListM158618c2;
            } else {
                if (!(objM158619d instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objM158619d).toString());
                }
                arrayListM158618c = (ArrayList) objM158619d;
            }
            Throwable thM158625e = m158625e();
            if (thM158625e != null) {
                arrayListM158618c.add(0, thM158625e);
            }
            if (proposedException != null && !Intrinsics.m151739e(proposedException, thM158625e)) {
                arrayListM158618c.add(proposedException);
            }
            m158623n(JobSupportKt.f180799e);
            return arrayListM158618c;
        }

        /* JADX INFO: renamed from: m */
        public final void m158630m(boolean z2) {
            f180779c.set(this, z2 ? 1 : 0);
        }

        /* JADX INFO: renamed from: o */
        public final void m158631o(Throwable th) {
            f180780d.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + m158626i() + ", completing=" + m158627j() + ", rootCause=" + m158625e() + ", exceptions=" + m158619d() + ", list=" + getList() + ']';
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lkotlinx/coroutines/JobSupport$SelectOnAwaitCompletionHandler;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "<init>", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/selects/SelectInstance;)V", "", "cause", "", "v", "(Ljava/lang/Throwable;)V", "g", "Lkotlinx/coroutines/selects/SelectInstance;", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private final class SelectOnAwaitCompletionHandler extends JobNode {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final SelectInstance select;

        public SelectOnAwaitCompletionHandler(SelectInstance selectInstance) {
            this.select = selectInstance;
        }

        @Override // kotlinx.coroutines.JobNode
        /* JADX INFO: renamed from: u */
        public boolean mo158268u() {
            return false;
        }

        @Override // kotlinx.coroutines.JobNode
        /* JADX INFO: renamed from: v */
        public void mo158269v(Throwable cause) {
            Object objM158600N0 = JobSupport.this.m158600N0();
            if (!(objM158600N0 instanceof CompletedExceptionally)) {
                objM158600N0 = JobSupportKt.m158642h(objM158600N0);
            }
            this.select.mo159669f(JobSupport.this, objM158600N0);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lkotlinx/coroutines/JobSupport$SelectOnJoinCompletionHandler;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "<init>", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/selects/SelectInstance;)V", "", "cause", "", "v", "(Ljava/lang/Throwable;)V", "g", "Lkotlinx/coroutines/selects/SelectInstance;", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private final class SelectOnJoinCompletionHandler extends JobNode {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final SelectInstance select;

        public SelectOnJoinCompletionHandler(SelectInstance selectInstance) {
            this.select = selectInstance;
        }

        @Override // kotlinx.coroutines.JobNode
        /* JADX INFO: renamed from: u */
        public boolean mo158268u() {
            return false;
        }

        @Override // kotlinx.coroutines.JobNode
        /* JADX INFO: renamed from: v */
        public void mo158269v(Throwable cause) {
            this.select.mo159669f(JobSupport.this, Unit.f175455a);
        }
    }

    public JobSupport(boolean z2) {
        this._state$volatile = z2 ? JobSupportKt.f180801g : JobSupportKt.f180800f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public final void m158559A0(Finishing state, ChildHandleNode lastChild, Object proposedUpdate) {
        ChildHandleNode childHandleNodeM158574b1 = m158574b1(lastChild);
        if (childHandleNodeM158574b1 == null || !m158595x1(state, childHandleNodeM158574b1, proposedUpdate)) {
            state.getList().m159452f(2);
            ChildHandleNode childHandleNodeM158574b2 = m158574b1(lastChild);
            if (childHandleNodeM158574b2 == null || !m158595x1(state, childHandleNodeM158574b2, proposedUpdate)) {
                mo158280e0(m158561D0(state, proposedUpdate));
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    private final Throwable m158560C0(Object cause) {
        if (cause == null ? true : cause instanceof Throwable) {
            Throwable th = (Throwable) cause;
            return th == null ? new JobCancellationException(mo158249u0(), null, this) : th;
        }
        Intrinsics.m151742h(cause, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((ParentJob) cause).mo158609k0();
    }

    /* JADX INFO: renamed from: D0 */
    private final Object m158561D0(Finishing state, Object proposedUpdate) throws Throwable {
        boolean zM158626i;
        Throwable thM158563G0;
        CompletedExceptionally completedExceptionally = proposedUpdate instanceof CompletedExceptionally ? (CompletedExceptionally) proposedUpdate : null;
        Throwable th = completedExceptionally != null ? completedExceptionally.cause : null;
        synchronized (state) {
            zM158626i = state.m158626i();
            List listM158629l = state.m158629l(th);
            thM158563G0 = m158563G0(state, listM158629l);
            if (thM158563G0 != null) {
                m158577d0(thM158563G0, listM158629l);
            }
        }
        if (thM158563G0 != null && thM158563G0 != th) {
            proposedUpdate = new CompletedExceptionally(thM158563G0, false, 2, null);
        }
        if (thM158563G0 != null && (m158589t0(thM158563G0) || mo158601Q0(thM158563G0))) {
            Intrinsics.m151742h(proposedUpdate, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((CompletedExceptionally) proposedUpdate).m158371c();
        }
        if (!zM158626i) {
            mo158607g1(thM158563G0);
        }
        mo158248h1(proposedUpdate);
        AbstractC1864a.m23946a(f180772b, this, state, JobSupportKt.m158641g(proposedUpdate));
        m158594x0(state, proposedUpdate);
        return proposedUpdate;
    }

    /* JADX INFO: renamed from: F0 */
    private final Throwable m158562F0(Object obj) {
        CompletedExceptionally completedExceptionally = obj instanceof CompletedExceptionally ? (CompletedExceptionally) obj : null;
        if (completedExceptionally != null) {
            return completedExceptionally.cause;
        }
        return null;
    }

    /* JADX INFO: renamed from: G0 */
    private final Throwable m158563G0(Finishing state, List exceptions) {
        Object next;
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.m158626i()) {
                return new JobCancellationException(mo158249u0(), null, this);
            }
            return null;
        }
        List list = exceptions;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) exceptions.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            for (Object obj2 : list) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* JADX INFO: renamed from: K0 */
    private final NodeList m158564K0(Incomplete state) {
        NodeList list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof Empty) {
            return new NodeList();
        }
        if (state instanceof JobNode) {
            m158583k1((JobNode) state);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + state).toString());
    }

    /* JADX INFO: renamed from: V0 */
    private final boolean m158571V0() {
        Object objM158600N0;
        do {
            objM158600N0 = m158600N0();
            if (!(objM158600N0 instanceof Incomplete)) {
                return false;
            }
        } while (m158585o1(objM158600N0) < 0);
        return true;
    }

    /* JADX INFO: renamed from: W0 */
    private final Object m158572W0(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        CancellableContinuationKt.m158347a(cancellableContinuationImpl, JobKt__JobKt.m158554o(this, false, new ResumeOnCompletion(cancellableContinuationImpl), 1, null));
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
    }

    /* JADX INFO: renamed from: X0 */
    private final Object m158573X0(Object cause) throws Throwable {
        Throwable thM158560C0 = null;
        while (true) {
            Object objM158600N0 = m158600N0();
            if (objM158600N0 instanceof Finishing) {
                synchronized (objM158600N0) {
                    if (((Finishing) objM158600N0).m158628k()) {
                        return JobSupportKt.f180798d;
                    }
                    boolean zM158626i = ((Finishing) objM158600N0).m158626i();
                    if (cause != null || !zM158626i) {
                        if (thM158560C0 == null) {
                            thM158560C0 = m158560C0(cause);
                        }
                        ((Finishing) objM158600N0).m158624b(thM158560C0);
                    }
                    Throwable thM158625e = zM158626i ? null : ((Finishing) objM158600N0).m158625e();
                    if (thM158625e != null) {
                        m158576c1(((Finishing) objM158600N0).getList(), thM158625e);
                    }
                    return JobSupportKt.f180795a;
                }
            }
            if (!(objM158600N0 instanceof Incomplete)) {
                return JobSupportKt.f180798d;
            }
            if (thM158560C0 == null) {
                thM158560C0 = m158560C0(cause);
            }
            Incomplete incomplete = (Incomplete) objM158600N0;
            if (!incomplete.getIsActive()) {
                Object objM158592v1 = m158592v1(objM158600N0, new CompletedExceptionally(thM158560C0, false, 2, null));
                if (objM158592v1 == JobSupportKt.f180795a) {
                    throw new IllegalStateException(("Cannot happen in " + objM158600N0).toString());
                }
                if (objM158592v1 != JobSupportKt.f180797c) {
                    return objM158592v1;
                }
            } else if (m158591u1(incomplete, thM158560C0)) {
                return JobSupportKt.f180795a;
            }
        }
    }

    /* JADX INFO: renamed from: b1 */
    private final ChildHandleNode m158574b1(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.mo159441p()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.m159455l();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.m159454k();
            if (!lockFreeLinkedListNode.mo159441p()) {
                if (lockFreeLinkedListNode instanceof ChildHandleNode) {
                    return (ChildHandleNode) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof NodeList) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c1 */
    private final void m158576c1(NodeList list, Throwable cause) throws Throwable {
        mo158607g1(cause);
        list.m159452f(4);
        Object objM159453j = list.m159453j();
        Intrinsics.m151742h(objM159453j, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM159454k = (LockFreeLinkedListNode) objM159453j; !Intrinsics.m151739e(lockFreeLinkedListNodeM159454k, list); lockFreeLinkedListNodeM159454k = lockFreeLinkedListNodeM159454k.m159454k()) {
            if ((lockFreeLinkedListNodeM159454k instanceof JobNode) && ((JobNode) lockFreeLinkedListNodeM159454k).mo158268u()) {
                try {
                    ((JobNode) lockFreeLinkedListNodeM159454k).mo158269v(cause);
                } catch (Throwable th) {
                    if (completionHandlerException != null) {
                        kotlin.ExceptionsKt.m150662a(completionHandlerException, th);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + lockFreeLinkedListNodeM159454k + " for " + this, th);
                        Unit unit = Unit.f175455a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            mo158246R0(completionHandlerException);
        }
        m158589t0(cause);
    }

    /* JADX INFO: renamed from: d0 */
    private final void m158577d0(Throwable rootCause, List exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        Iterator it = exceptions.iterator();
        while (it.hasNext()) {
            Throwable th = (Throwable) it.next();
            if (th != rootCause && th != rootCause && !(th instanceof CancellationException) && setNewSetFromMap.add(th)) {
                kotlin.ExceptionsKt.m150662a(rootCause, th);
            }
        }
    }

    /* JADX INFO: renamed from: d1 */
    private final void m158578d1(NodeList nodeList, Throwable th) throws Throwable {
        nodeList.m159452f(1);
        Object objM159453j = nodeList.m159453j();
        Intrinsics.m151742h(objM159453j, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM159454k = (LockFreeLinkedListNode) objM159453j; !Intrinsics.m151739e(lockFreeLinkedListNodeM159454k, nodeList); lockFreeLinkedListNodeM159454k = lockFreeLinkedListNodeM159454k.m159454k()) {
            if (lockFreeLinkedListNodeM159454k instanceof JobNode) {
                try {
                    ((JobNode) lockFreeLinkedListNodeM159454k).mo158269v(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        kotlin.ExceptionsKt.m150662a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + lockFreeLinkedListNodeM159454k + " for " + this, th2);
                        Unit unit = Unit.f175455a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            mo158246R0(completionHandlerException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public final Object m158579e1(Object ignoredParam, Object result) throws Throwable {
        if (result instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally) result).cause;
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public final void m158580f1(SelectInstance select, Object ignoredParam) {
        Object objM158600N0;
        do {
            objM158600N0 = m158600N0();
            if (!(objM158600N0 instanceof Incomplete)) {
                if (!(objM158600N0 instanceof CompletedExceptionally)) {
                    objM158600N0 = JobSupportKt.m158642h(objM158600N0);
                }
                select.mo159667d(objM158600N0);
                return;
            }
        } while (m158585o1(objM158600N0) < 0);
        select.mo159668e(JobKt__JobKt.m158554o(this, false, new SelectOnAwaitCompletionHandler(select), 1, null));
    }

    /* JADX INFO: renamed from: g0 */
    private final Object m158581g0(Continuation continuation) {
        AwaitContinuation awaitContinuation = new AwaitContinuation(IntrinsicsKt.m151429c(continuation), this);
        awaitContinuation.m158328C();
        CancellableContinuationKt.m158347a(awaitContinuation, JobKt__JobKt.m158554o(this, false, new ResumeAwaitOnCompletion(awaitContinuation), 1, null));
        Object objM158345v = awaitContinuation.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }

    /* JADX INFO: renamed from: j1 */
    private final void m158582j1(Empty state) {
        NodeList nodeList = new NodeList();
        Object inactiveNodeList = nodeList;
        if (!state.getIsActive()) {
            inactiveNodeList = new InactiveNodeList(nodeList);
        }
        AbstractC1864a.m23946a(f180772b, this, state, inactiveNodeList);
    }

    /* JADX INFO: renamed from: k1 */
    private final void m158583k1(JobNode state) {
        state.m159451e(new NodeList());
        AbstractC1864a.m23946a(f180772b, this, state, state.m159454k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public final void m158584l1(SelectInstance select, Object ignoredParam) {
        if (m158571V0()) {
            select.mo159668e(JobKt__JobKt.m158554o(this, false, new SelectOnJoinCompletionHandler(select), 1, null));
        } else {
            select.mo159667d(Unit.f175455a);
        }
    }

    /* JADX INFO: renamed from: o1 */
    private final int m158585o1(Object state) {
        if (state instanceof Empty) {
            if (((Empty) state).getIsActive()) {
                return 0;
            }
            if (!AbstractC1864a.m23946a(f180772b, this, state, JobSupportKt.f180801g)) {
                return -1;
            }
            mo158608i1();
            return 1;
        }
        if (!(state instanceof InactiveNodeList)) {
            return 0;
        }
        if (!AbstractC1864a.m23946a(f180772b, this, state, ((InactiveNodeList) state).getList())) {
            return -1;
        }
        mo158608i1();
        return 1;
    }

    /* JADX INFO: renamed from: p1 */
    private final String m158586p1(Object state) {
        if (!(state instanceof Finishing)) {
            if (state instanceof Incomplete) {
                return ((Incomplete) state).getIsActive() ? "Active" : "New";
            }
            return state instanceof CompletedExceptionally ? "Cancelled" : "Completed";
        }
        Finishing finishing = (Finishing) state;
        if (finishing.m158626i()) {
            return "Cancelling";
        }
        return finishing.m158627j() ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: q0 */
    private final Object m158587q0(Object cause) {
        Object objM158592v1;
        do {
            Object objM158600N0 = m158600N0();
            if (!(objM158600N0 instanceof Incomplete) || ((objM158600N0 instanceof Finishing) && ((Finishing) objM158600N0).m158627j())) {
                return JobSupportKt.f180795a;
            }
            objM158592v1 = m158592v1(objM158600N0, new CompletedExceptionally(m158560C0(cause), false, 2, null));
        } while (objM158592v1 == JobSupportKt.f180797c);
        return objM158592v1;
    }

    /* JADX INFO: renamed from: r1 */
    public static /* synthetic */ CancellationException m158588r1(JobSupport jobSupport, Throwable th, String str, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i3 & 1) != 0) {
            str = null;
        }
        return jobSupport.m158615q1(th, str);
    }

    /* JADX INFO: renamed from: t0 */
    private final boolean m158589t0(Throwable cause) {
        if (mo158279U0()) {
            return true;
        }
        boolean z2 = cause instanceof CancellationException;
        ChildHandle childHandleM158599M0 = m158599M0();
        if (childHandleM158599M0 == null || childHandleM158599M0 == NonDisposableHandle.f180805b) {
            return z2;
        }
        return childHandleM158599M0.mo158352b(cause) || z2;
    }

    /* JADX INFO: renamed from: t1 */
    private final boolean m158590t1(Incomplete state, Object update) throws Throwable {
        if (!AbstractC1864a.m23946a(f180772b, this, state, JobSupportKt.m158641g(update))) {
            return false;
        }
        mo158607g1(null);
        mo158248h1(update);
        m158594x0(state, update);
        return true;
    }

    /* JADX INFO: renamed from: u1 */
    private final boolean m158591u1(Incomplete state, Throwable rootCause) throws Throwable {
        NodeList nodeListM158564K0 = m158564K0(state);
        if (nodeListM158564K0 == null) {
            return false;
        }
        if (!AbstractC1864a.m23946a(f180772b, this, state, new Finishing(nodeListM158564K0, false, rootCause))) {
            return false;
        }
        m158576c1(nodeListM158564K0, rootCause);
        return true;
    }

    /* JADX INFO: renamed from: v1 */
    private final Object m158592v1(Object state, Object proposedUpdate) {
        if (!(state instanceof Incomplete)) {
            return JobSupportKt.f180795a;
        }
        if ((!(state instanceof Empty) && !(state instanceof JobNode)) || (state instanceof ChildHandleNode) || (proposedUpdate instanceof CompletedExceptionally)) {
            return m158593w1((Incomplete) state, proposedUpdate);
        }
        return m158590t1((Incomplete) state, proposedUpdate) ? proposedUpdate : JobSupportKt.f180797c;
    }

    /* JADX INFO: renamed from: w1 */
    private final Object m158593w1(Incomplete state, Object proposedUpdate) throws Throwable {
        NodeList nodeListM158564K0 = m158564K0(state);
        if (nodeListM158564K0 == null) {
            return JobSupportKt.f180797c;
        }
        Finishing finishing = state instanceof Finishing ? (Finishing) state : null;
        if (finishing == null) {
            finishing = new Finishing(nodeListM158564K0, false, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (finishing) {
            if (finishing.m158627j()) {
                return JobSupportKt.f180795a;
            }
            finishing.m158630m(true);
            if (finishing != state && !AbstractC1864a.m23946a(f180772b, this, state, finishing)) {
                return JobSupportKt.f180797c;
            }
            boolean zM158626i = finishing.m158626i();
            CompletedExceptionally completedExceptionally = proposedUpdate instanceof CompletedExceptionally ? (CompletedExceptionally) proposedUpdate : null;
            if (completedExceptionally != null) {
                finishing.m158624b(completedExceptionally.cause);
            }
            Throwable thM158625e = zM158626i ? null : finishing.m158625e();
            objectRef.f175969b = thM158625e;
            Unit unit = Unit.f175455a;
            if (thM158625e != null) {
                m158576c1(nodeListM158564K0, thM158625e);
            }
            ChildHandleNode childHandleNodeM158574b1 = m158574b1(nodeListM158564K0);
            if (childHandleNodeM158574b1 != null && m158595x1(finishing, childHandleNodeM158574b1, proposedUpdate)) {
                return JobSupportKt.f180796b;
            }
            nodeListM158564K0.m159452f(2);
            ChildHandleNode childHandleNodeM158574b2 = m158574b1(nodeListM158564K0);
            return (childHandleNodeM158574b2 == null || !m158595x1(finishing, childHandleNodeM158574b2, proposedUpdate)) ? m158561D0(finishing, proposedUpdate) : JobSupportKt.f180796b;
        }
    }

    /* JADX INFO: renamed from: x0 */
    private final void m158594x0(Incomplete state, Object update) throws Throwable {
        ChildHandle childHandleM158599M0 = m158599M0();
        if (childHandleM158599M0 != null) {
            childHandleM158599M0.dispose();
            m158613n1(NonDisposableHandle.f180805b);
        }
        CompletedExceptionally completedExceptionally = update instanceof CompletedExceptionally ? (CompletedExceptionally) update : null;
        Throwable th = completedExceptionally != null ? completedExceptionally.cause : null;
        if (!(state instanceof JobNode)) {
            NodeList list = state.getList();
            if (list != null) {
                m158578d1(list, th);
                return;
            }
            return;
        }
        try {
            ((JobNode) state).mo158269v(th);
        } catch (Throwable th2) {
            mo158246R0(new CompletionHandlerException("Exception in completion handler " + state + " for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: x1 */
    private final boolean m158595x1(Finishing state, ChildHandleNode child, Object proposedUpdate) {
        while (JobKt.m158536o(child.childJob, false, new ChildCompletion(this, state, child, proposedUpdate)) == NonDisposableHandle.f180805b) {
            child = m158574b1(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: E0 */
    public final Object m158596E0() throws Throwable {
        Object objM158600N0 = m158600N0();
        if (objM158600N0 instanceof Incomplete) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objM158600N0 instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally) objM158600N0).cause;
        }
        return JobSupportKt.m158642h(objM158600N0);
    }

    /* JADX INFO: renamed from: H0 */
    public boolean getHandlesException() {
        return true;
    }

    /* JADX INFO: renamed from: I0 */
    protected final SelectClause1 m158597I0() {
        JobSupport$onAwaitInternal$1 jobSupport$onAwaitInternal$1 = JobSupport$onAwaitInternal$1.f180792b;
        Intrinsics.m151742h(jobSupport$onAwaitInternal$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.m151802f(jobSupport$onAwaitInternal$1, 3);
        JobSupport$onAwaitInternal$2 jobSupport$onAwaitInternal$2 = JobSupport$onAwaitInternal$2.f180793b;
        Intrinsics.m151742h(jobSupport$onAwaitInternal$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new SelectClause1Impl(this, function3, (Function3) TypeIntrinsics.m151802f(jobSupport$onAwaitInternal$2, 3), null, 8, null);
    }

    /* JADX INFO: renamed from: J0 */
    public boolean mo158356J0() {
        return false;
    }

    /* JADX INFO: renamed from: L0 */
    public Job m158598L0() {
        ChildHandle childHandleM158599M0 = m158599M0();
        if (childHandleM158599M0 != null) {
            return childHandleM158599M0.getParent();
        }
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    public final ChildHandle m158599M0() {
        return (ChildHandle) f180773c.get(this);
    }

    /* JADX INFO: renamed from: N0 */
    public final Object m158600N0() {
        return f180772b.get(this);
    }

    /* JADX INFO: renamed from: Q0 */
    protected boolean mo158601Q0(Throwable exception) {
        return false;
    }

    /* JADX INFO: renamed from: R0 */
    public void mo158246R0(Throwable exception) throws Throwable {
        throw exception;
    }

    /* JADX INFO: renamed from: S0 */
    protected final void m158602S0(Job parent) {
        if (parent == null) {
            m158613n1(NonDisposableHandle.f180805b);
            return;
        }
        parent.start();
        ChildHandle childHandleMo148628Y = parent.mo148628Y(this);
        m158613n1(childHandleMo148628Y);
        if (mo148634n()) {
            childHandleMo148628Y.dispose();
            m158613n1(NonDisposableHandle.f180805b);
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final DisposableHandle m158603T0(boolean invokeImmediately, JobNode node) {
        boolean z2;
        boolean zM159449c;
        node.m158558w(this);
        while (true) {
            Object objM158600N0 = m158600N0();
            z2 = true;
            if (!(objM158600N0 instanceof Empty)) {
                if (!(objM158600N0 instanceof Incomplete)) {
                    z2 = false;
                    break;
                }
                Incomplete incomplete = (Incomplete) objM158600N0;
                NodeList list = incomplete.getList();
                if (list == null) {
                    Intrinsics.m151742h(objM158600N0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m158583k1((JobNode) objM158600N0);
                } else {
                    if (node.mo158268u()) {
                        Finishing finishing = incomplete instanceof Finishing ? (Finishing) incomplete : null;
                        Throwable thM158625e = finishing != null ? finishing.m158625e() : null;
                        if (thM158625e != null) {
                            if (invokeImmediately) {
                                node.mo158269v(thM158625e);
                            }
                            return NonDisposableHandle.f180805b;
                        }
                        zM159449c = list.m159449c(node, 5);
                    } else {
                        zM159449c = list.m159449c(node, 1);
                    }
                    if (zM159449c) {
                        break;
                    }
                }
            } else {
                Empty empty = (Empty) objM158600N0;
                if (!empty.getIsActive()) {
                    m158582j1(empty);
                } else if (AbstractC1864a.m23946a(f180772b, this, objM158600N0, node)) {
                    break;
                }
            }
        }
        if (z2) {
            return node;
        }
        if (invokeImmediately) {
            Object objM158600N1 = m158600N0();
            CompletedExceptionally completedExceptionally = objM158600N1 instanceof CompletedExceptionally ? (CompletedExceptionally) objM158600N1 : null;
            node.mo158269v(completedExceptionally != null ? completedExceptionally.cause : null);
        }
        return NonDisposableHandle.f180805b;
    }

    /* JADX INFO: renamed from: U0 */
    protected boolean mo158279U0() {
        return false;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: W */
    public final SelectClause0 mo148627W() {
        JobSupport$onJoin$1 jobSupport$onJoin$1 = JobSupport$onJoin$1.f180794b;
        Intrinsics.m151742h(jobSupport$onJoin$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new SelectClause0Impl(this, (Function3) TypeIntrinsics.m151802f(jobSupport$onJoin$1, 3), null, 4, null);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: Y */
    public final ChildHandle mo148628Y(ChildJob child) {
        ChildHandleNode childHandleNode = new ChildHandleNode(child);
        childHandleNode.m158558w(this);
        while (true) {
            Object objM158600N0 = m158600N0();
            if (objM158600N0 instanceof Empty) {
                Empty empty = (Empty) objM158600N0;
                if (!empty.getIsActive()) {
                    m158582j1(empty);
                } else if (AbstractC1864a.m23946a(f180772b, this, objM158600N0, childHandleNode)) {
                    break;
                }
            } else {
                Throwable thM158625e = null;
                if (!(objM158600N0 instanceof Incomplete)) {
                    Object objM158600N1 = m158600N0();
                    CompletedExceptionally completedExceptionally = objM158600N1 instanceof CompletedExceptionally ? (CompletedExceptionally) objM158600N1 : null;
                    childHandleNode.mo158269v(completedExceptionally != null ? completedExceptionally.cause : null);
                    return NonDisposableHandle.f180805b;
                }
                NodeList list = ((Incomplete) objM158600N0).getList();
                if (list != null) {
                    if (!list.m159449c(childHandleNode, 7)) {
                        boolean zM159449c = list.m159449c(childHandleNode, 3);
                        Object objM158600N2 = m158600N0();
                        if (objM158600N2 instanceof Finishing) {
                            thM158625e = ((Finishing) objM158600N2).m158625e();
                        } else {
                            CompletedExceptionally completedExceptionally2 = objM158600N2 instanceof CompletedExceptionally ? (CompletedExceptionally) objM158600N2 : null;
                            if (completedExceptionally2 != null) {
                                thM158625e = completedExceptionally2.cause;
                            }
                        }
                        childHandleNode.mo158269v(thM158625e);
                        if (zM159449c) {
                            break;
                        }
                        return NonDisposableHandle.f180805b;
                    }
                    break;
                }
                Intrinsics.m151742h(objM158600N0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                m158583k1((JobNode) objM158600N0);
            }
        }
        return childHandleNode;
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m158604Y0(Object proposedUpdate) {
        Object objM158592v1;
        do {
            objM158592v1 = m158592v1(m158600N0(), proposedUpdate);
            if (objM158592v1 == JobSupportKt.f180795a) {
                return false;
            }
            if (objM158592v1 == JobSupportKt.f180796b) {
                return true;
            }
        } while (objM158592v1 == JobSupportKt.f180797c);
        mo158280e0(objM158592v1);
        return true;
    }

    /* JADX INFO: renamed from: Z0 */
    public final Object m158605Z0(Object proposedUpdate) {
        Object objM158592v1;
        do {
            objM158592v1 = m158592v1(m158600N0(), proposedUpdate);
            if (objM158592v1 == JobSupportKt.f180795a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, m158562F0(proposedUpdate));
            }
        } while (objM158592v1 == JobSupportKt.f180797c);
        return objM158592v1;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: a */
    public final Sequence mo148629a() {
        return SequencesKt.m157778b(new JobSupport$children$1(this, null));
    }

    /* JADX INFO: renamed from: a1 */
    public String mo158247a1() {
        return DebugStringsKt.m158420a(this);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: b0 */
    public final DisposableHandle mo148630b0(boolean onCancelling, boolean invokeImmediately, Function1 handler) {
        return m158603T0(invokeImmediately, onCancelling ? new InvokeOnCancelling(handler) : new InvokeOnCompletion(handler));
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: c */
    public void mo148631c(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new JobCancellationException(mo158249u0(), null, this);
        }
        mo158614o0(cause);
    }

    /* JADX INFO: renamed from: e0 */
    protected void mo158280e0(Object state) {
    }

    /* JADX INFO: renamed from: f0 */
    protected final Object m158606f0(Continuation continuation) throws Throwable {
        Object objM158600N0;
        do {
            objM158600N0 = m158600N0();
            if (!(objM158600N0 instanceof Incomplete)) {
                if (objM158600N0 instanceof CompletedExceptionally) {
                    throw ((CompletedExceptionally) objM158600N0).cause;
                }
                return JobSupportKt.m158642h(objM158600N0);
            }
        } while (m158585o1(objM158600N0) < 0);
        return m158581g0(continuation);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return Job.DefaultImpls.m158514b(this, obj, function2);
    }

    /* JADX INFO: renamed from: g1 */
    protected void mo158607g1(Throwable cause) {
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return Job.DefaultImpls.m158515c(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key getKey() {
        return Job.INSTANCE;
    }

    /* JADX INFO: renamed from: h1 */
    protected void mo158248h1(Object state) {
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: i0 */
    public final CancellationException mo148633i0() {
        Object objM158600N0 = m158600N0();
        if (!(objM158600N0 instanceof Finishing)) {
            if (objM158600N0 instanceof Incomplete) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objM158600N0 instanceof CompletedExceptionally) {
                return m158588r1(this, ((CompletedExceptionally) objM158600N0).cause, null, 1, null);
            }
            return new JobCancellationException(DebugStringsKt.m158420a(this) + " has completed normally", null, this);
        }
        Throwable thM158625e = ((Finishing) objM158600N0).m158625e();
        if (thM158625e != null) {
            CancellationException cancellationExceptionM158615q1 = m158615q1(thM158625e, DebugStringsKt.m158420a(this) + " is cancelling");
            if (cancellationExceptionM158615q1 != null) {
                return cancellationExceptionM158615q1;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    /* JADX INFO: renamed from: i1 */
    protected void mo158608i1() {
    }

    @Override // kotlinx.coroutines.Job
    public boolean isActive() {
        Object objM158600N0 = m158600N0();
        return (objM158600N0 instanceof Incomplete) && ((Incomplete) objM158600N0).getIsActive();
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCancelled() {
        Object objM158600N0 = m158600N0();
        return (objM158600N0 instanceof CompletedExceptionally) || ((objM158600N0 instanceof Finishing) && ((Finishing) objM158600N0).m158626i());
    }

    @Override // kotlinx.coroutines.ChildJob
    /* JADX INFO: renamed from: k */
    public final void mo158353k(ParentJob parentJob) throws Throwable {
        m158612n0(parentJob);
    }

    @Override // kotlinx.coroutines.ParentJob
    /* JADX INFO: renamed from: k0 */
    public CancellationException mo158609k0() {
        Throwable thM158625e;
        Object objM158600N0 = m158600N0();
        if (objM158600N0 instanceof Finishing) {
            thM158625e = ((Finishing) objM158600N0).m158625e();
        } else if (objM158600N0 instanceof CompletedExceptionally) {
            thM158625e = ((CompletedExceptionally) objM158600N0).cause;
        } else {
            if (objM158600N0 instanceof Incomplete) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM158600N0).toString());
            }
            thM158625e = null;
        }
        CancellationException cancellationException = thM158625e instanceof CancellationException ? (CancellationException) thM158625e : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + m158586p1(objM158600N0), thM158625e, this);
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m158610m0(Throwable cause) {
        return m158612n0(cause);
    }

    /* JADX INFO: renamed from: m1 */
    public final void m158611m1(JobNode node) {
        Object objM158600N0;
        do {
            objM158600N0 = m158600N0();
            if (!(objM158600N0 instanceof JobNode)) {
                if (!(objM158600N0 instanceof Incomplete) || ((Incomplete) objM158600N0).getList() == null) {
                    return;
                }
                node.m159456q();
                return;
            }
            if (objM158600N0 != node) {
                return;
            }
        } while (!AbstractC1864a.m23946a(f180772b, this, objM158600N0, JobSupportKt.f180801g));
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return Job.DefaultImpls.m158517e(this, key);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: n */
    public final boolean mo148634n() {
        return !(m158600N0() instanceof Incomplete);
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m158612n0(Object cause) throws Throwable {
        Object objM158573X0 = JobSupportKt.f180795a;
        if (mo158356J0() && (objM158573X0 = m158587q0(cause)) == JobSupportKt.f180796b) {
            return true;
        }
        if (objM158573X0 == JobSupportKt.f180795a) {
            objM158573X0 = m158573X0(cause);
        }
        if (objM158573X0 == JobSupportKt.f180795a || objM158573X0 == JobSupportKt.f180796b) {
            return true;
        }
        if (objM158573X0 == JobSupportKt.f180798d) {
            return false;
        }
        mo158280e0(objM158573X0);
        return true;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m158613n1(ChildHandle childHandle) {
        f180773c.set(this, childHandle);
    }

    /* JADX INFO: renamed from: o0 */
    public void mo158614o0(Throwable cause) throws Throwable {
        m158612n0(cause);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return Job.DefaultImpls.m158518f(this, coroutineContext);
    }

    /* JADX INFO: renamed from: q1 */
    protected final CancellationException m158615q1(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = mo158249u0();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: r */
    public final DisposableHandle mo148635r(Function1 handler) {
        return m158603T0(true, new InvokeOnCompletion(handler));
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: r0 */
    public final Object mo148636r0(Continuation continuation) {
        if (m158571V0()) {
            Object objM158572W0 = m158572W0(continuation);
            return objM158572W0 == IntrinsicsKt.m151432f() ? objM158572W0 : Unit.f175455a;
        }
        JobKt.m158533l(continuation.getContext());
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: s1 */
    public final String m158616s1() {
        return mo158247a1() + '{' + m158586p1(m158600N0()) + '}';
    }

    @Override // kotlinx.coroutines.Job
    public final boolean start() {
        int iM158585o1;
        do {
            iM158585o1 = m158585o1(m158600N0());
            if (iM158585o1 == 0) {
                return false;
            }
        } while (iM158585o1 != 1);
        return true;
    }

    public String toString() {
        return m158616s1() + '@' + DebugStringsKt.m158421b(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: u0 */
    public String mo158249u0() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: v0 */
    public boolean mo158617v0(Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return m158612n0(cause) && getHandlesException();
    }
}
