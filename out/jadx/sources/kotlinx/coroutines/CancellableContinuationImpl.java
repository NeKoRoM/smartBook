package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractC1864a;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.json.C14128u3;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u0001\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0001\u0010\u000fJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J\u0088\u0001\u00102\u001a\u0004\u0018\u00010\u001d\"\u0004\b\u0001\u0010'2\u0006\u0010!\u001a\u00020(2\u0006\u0010)\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2M\u00100\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0016\u0018\u00010*2\b\u00101\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b2\u00103Jx\u00105\u001a\u0004\u0018\u000104\"\u0004\b\u0001\u0010'2\u0006\u0010)\u001a\u00028\u00012\b\u00101\u001a\u0004\u0018\u00010\u001d2M\u00100\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0016\u0018\u00010*H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0002072\b\u0010)\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0016H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0016H\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u00020\rH\u0001¢\u0006\u0004\b=\u0010\u000fJ\u0017\u0010@\u001a\n\u0018\u00010>j\u0004\u0018\u0001`?H\u0016¢\u0006\u0004\b@\u0010AJ\u0011\u0010B\u001a\u0004\u0018\u00010\u001dH\u0010¢\u0006\u0004\bB\u0010CJ!\u0010E\u001a\u00020\u00162\b\u0010D\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bG\u0010\u0013J\u0017\u0010H\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020J2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bK\u0010LJp\u0010M\u001a\u00020\u0016\"\u0004\b\u0001\u0010'2K\u00100\u001aG\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00160*2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010-\u001a\u00028\u0001¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00102\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0011\u0010S\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0004\bS\u0010CJ\u000f\u0010T\u001a\u00020\u0016H\u0000¢\u0006\u0004\bT\u0010;J\u001d\u0010W\u001a\u00020\u00162\f\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000UH\u0016¢\u0006\u0004\bW\u0010 J<\u0010Y\u001a\u00020\u00162\u0006\u0010-\u001a\u00028\u00002#\u00100\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0016\u0018\u00010XH\u0016¢\u0006\u0004\bY\u0010ZJp\u0010[\u001a\u00020\u0016\"\b\b\u0001\u0010'*\u00028\u00002\u0006\u0010-\u001a\u00028\u00012M\u00100\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0016\u0018\u00010*H\u0016¢\u0006\u0004\b[\u0010\\J#\u0010^\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010]\u001a\u00020\tH\u0016¢\u0006\u0004\b^\u0010_J8\u0010a\u001a\u00020\u00162'\u0010\u001e\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00160Xj\u0002``H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020JH\u0000¢\u0006\u0004\bc\u0010dJv\u0010e\u001a\u00020\u0016\"\u0004\b\u0001\u0010'2\u0006\u0010)\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2O\b\u0002\u00100\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0016\u0018\u00010*H\u0000¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u0016H\u0000¢\u0006\u0004\bg\u0010;J|\u0010h\u001a\u0004\u0018\u00010\u001d\"\b\b\u0001\u0010'*\u00028\u00002\u0006\u0010-\u001a\u00028\u00012\b\u00101\u001a\u0004\u0018\u00010\u001d2M\u00100\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0016\u0018\u00010*H\u0016¢\u0006\u0004\bh\u0010iJ\u0019\u0010k\u001a\u0004\u0018\u00010\u001d2\u0006\u0010j\u001a\u00020\u0010H\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020\u00162\u0006\u0010m\u001a\u00020\u001dH\u0016¢\u0006\u0004\bn\u0010 J\u001b\u0010p\u001a\u00020\u0016*\u00020o2\u0006\u0010-\u001a\u00028\u0000H\u0016¢\u0006\u0004\bp\u0010qJ\u001b\u0010r\u001a\u00020\u0016*\u00020o2\u0006\u0010j\u001a\u00020\u0010H\u0016¢\u0006\u0004\br\u0010sJ\u001f\u0010t\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0010¢\u0006\u0004\bt\u0010uJ\u001b\u0010v\u001a\u0004\u0018\u00010\u00102\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0010¢\u0006\u0004\bv\u0010wJ\u000f\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020xH\u0014¢\u0006\u0004\b{\u0010zR \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001d\u0010/\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bB\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010\u001cR\u0016\u0010\u0086\u0001\u001a\u00020x8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010zR\u0017\u0010!\u001a\u0004\u0018\u00010\u001d8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010CR\u0016\u0010\u0088\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u000fR\u0016\u0010\u008a\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010\u000fR\u0016\u0010\u008b\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010\u000fR\u001f\u0010\u008e\u0001\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\r\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004R\u0015\u0010\u0092\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0091\u00018\u0002X\u0082\u0004R\u0015\u0010\u0093\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0091\u00018\u0002X\u0082\u0004¨\u0006\u0094\u0001"}, m150671d2 = {"Lkotlinx/coroutines/CancellableContinuationImpl;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/DispatchedTask;", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/Waiter;", "Lkotlin/coroutines/Continuation;", "delegate", "", "resumeMode", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Z", "", "cause", "o", "(Ljava/lang/Throwable;)Z", "Lkotlinx/coroutines/internal/Segment;", C14128u3.f103866i, "", "l", "(Lkotlinx/coroutines/internal/Segment;Ljava/lang/Throwable;)V", "W", "Lkotlinx/coroutines/DisposableHandle;", "D", "()Lkotlinx/coroutines/DisposableHandle;", "", "handler", "E", "(Ljava/lang/Object;)V", "state", "H", "(Ljava/lang/Object;Ljava/lang/Object;)V", C14170v8.a.f104004s, "s", "(I)V", "R", "Lkotlinx/coroutines/NotCompleted;", "proposedUpdate", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/CoroutineContext;", "context", "onCancellation", "idempotent", "S", "(Lkotlinx/coroutines/NotCompleted;Ljava/lang/Object;ILkotlin/jvm/functions/Function3;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Symbol;", "U", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/internal/Symbol;", "", "i", "(Ljava/lang/Object;)Ljava/lang/Void;", "r", "()V", "C", "N", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "g", "()Ljava/lang/Object;", "takenState", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "m", "K", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/CancelHandler;", "j", "(Lkotlinx/coroutines/CancelHandler;Ljava/lang/Throwable;)V", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Ljava/lang/Object;)V", "Lkotlinx/coroutines/Job;", "parent", "t", "(Lkotlinx/coroutines/Job;)Ljava/lang/Throwable;", "v", "L", "Lkotlin/Result;", "result", "resumeWith", "Lkotlin/Function1;", "x", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "I", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/internal/Segment;I)V", "Lkotlinx/coroutines/CompletionHandler;", "O", "(Lkotlin/jvm/functions/Function1;)V", "F", "(Lkotlinx/coroutines/CancelHandler;)V", "Q", "(Ljava/lang/Object;ILkotlin/jvm/functions/Function3;)V", CampaignEx.JSON_KEY_AD_Q, "a0", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "exception", "V", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "M", "Lkotlinx/coroutines/CoroutineDispatcher;", "X", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", TtmlNode.TAG_P, "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Throwable;)V", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", "J", "f", "Lkotlin/coroutines/Continuation;", "c", "()Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "u", "parentHandle", "y", "stateDebugRepresentation", "w", "isActive", C13832nb.f102296q, "isCompleted", "isCancelled", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@PublishedApi
@SourceDebugExtension
public class CancellableContinuationImpl<T> extends DispatchedTask<T> implements CancellableContinuation<T>, CoroutineStackFrame, Waiter {

    /* JADX INFO: renamed from: h */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f180689h = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180690i = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: j */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180691j = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Continuation delegate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final CoroutineContext context;

    public CancellableContinuationImpl(Continuation continuation, int i3) {
        super(i3);
        this.delegate = continuation;
        this.context = continuation.getF175397b();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = Active.f180666b;
    }

    /* JADX INFO: renamed from: D */
    private final DisposableHandle m158309D() {
        Job job = (Job) getF175397b().get(Job.INSTANCE);
        if (job == null) {
            return null;
        }
        DisposableHandle disposableHandleM158554o = JobKt__JobKt.m158554o(job, false, new ChildContinuation(this), 1, null);
        AbstractC1864a.m23946a(f180691j, this, null, disposableHandleM158554o);
        return disposableHandleM158554o;
    }

    /* JADX INFO: renamed from: E */
    private final void m158310E(Object handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180690i;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof Active) {
                if (AbstractC1864a.m23946a(f180690i, this, obj, handler)) {
                    return;
                }
            } else if ((obj instanceof CancelHandler) || (obj instanceof Segment)) {
                m158312H(handler, obj);
            } else {
                if (obj instanceof CompletedExceptionally) {
                    CompletedExceptionally completedExceptionally = (CompletedExceptionally) obj;
                    if (!completedExceptionally.m158371c()) {
                        m158312H(handler, obj);
                    }
                    if (obj instanceof CancelledContinuation) {
                        if (!(obj instanceof CompletedExceptionally)) {
                            completedExceptionally = null;
                        }
                        Throwable th = completedExceptionally != null ? completedExceptionally.cause : null;
                        if (handler instanceof CancelHandler) {
                            m158341j((CancelHandler) handler, th);
                            return;
                        } else {
                            Intrinsics.m151742h(handler, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m158321l((Segment) handler, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        m158312H(handler, obj);
                    }
                    if (handler instanceof Segment) {
                        return;
                    }
                    Intrinsics.m151742h(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    CancelHandler cancelHandler = (CancelHandler) handler;
                    if (completedContinuation.m158367c()) {
                        m158341j(cancelHandler, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (AbstractC1864a.m23946a(f180690i, this, obj, CompletedContinuation.m158365b(completedContinuation, null, cancelHandler, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (handler instanceof Segment) {
                        return;
                    }
                    Intrinsics.m151742h(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (AbstractC1864a.m23946a(f180690i, this, obj, new CompletedContinuation(obj, (CancelHandler) handler, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private final boolean m158311G() {
        if (DispatchedTaskKt.m158450c(this.resumeMode)) {
            Continuation continuation = this.delegate;
            Intrinsics.m151742h(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((DispatchedContinuation) continuation).m159401o()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    private final void m158312H(Object handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Unit m158313P(Function1 function1, Throwable th, Object obj, CoroutineContext coroutineContext) {
        function1.invoke(th);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ void m158314R(CancellableContinuationImpl cancellableContinuationImpl, Object obj, int i3, Function3 function3, int i4, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i4 & 4) != 0) {
            function3 = null;
        }
        cancellableContinuationImpl.m158334Q(obj, i3, function3);
    }

    /* JADX INFO: renamed from: S */
    private final Object m158315S(NotCompleted state, Object proposedUpdate, int resumeMode, Function3 onCancellation, Object idempotent) {
        if (proposedUpdate instanceof CompletedExceptionally) {
            return proposedUpdate;
        }
        if (!DispatchedTaskKt.m158449b(resumeMode) && idempotent == null) {
            return proposedUpdate;
        }
        if (onCancellation == null && !(state instanceof CancelHandler) && idempotent == null) {
            return proposedUpdate;
        }
        return new CompletedContinuation(proposedUpdate, state instanceof CancelHandler ? (CancelHandler) state : null, onCancellation, idempotent, null, 16, null);
    }

    /* JADX INFO: renamed from: T */
    private final boolean m158316T() {
        int i3;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f180689h;
        do {
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f180689h.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
        return true;
    }

    /* JADX INFO: renamed from: U */
    private final Symbol m158317U(Object proposedUpdate, Object idempotent, Function3 onCancellation) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180690i;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof NotCompleted)) {
                if ((obj instanceof CompletedContinuation) && idempotent != null && ((CompletedContinuation) obj).idempotentResume == idempotent) {
                    return CancellableContinuationImplKt.f180694a;
                }
                return null;
            }
        } while (!AbstractC1864a.m23946a(f180690i, this, obj, m158315S((NotCompleted) obj, proposedUpdate, this.resumeMode, onCancellation, idempotent)));
        m158323r();
        return CancellableContinuationImplKt.f180694a;
    }

    /* JADX INFO: renamed from: W */
    private final boolean m158318W() {
        int i3;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f180689h;
        do {
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f180689h.compareAndSet(this, i3, DriveFile.MODE_WRITE_ONLY + (536870911 & i3)));
        return true;
    }

    /* JADX INFO: renamed from: i */
    private final Void m158320i(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    /* JADX INFO: renamed from: l */
    private final void m158321l(Segment segment, Throwable cause) {
        int i3 = f180689h.get(this) & 536870911;
        if (i3 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            segment.mo158917s(i3, cause, getF175397b());
        } catch (Throwable th) {
            CoroutineExceptionHandlerKt.m158401a(getF175397b(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    /* JADX INFO: renamed from: o */
    private final boolean m158322o(Throwable cause) {
        if (!m158311G()) {
            return false;
        }
        Continuation continuation = this.delegate;
        Intrinsics.m151742h(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((DispatchedContinuation) continuation).m159402q(cause);
    }

    /* JADX INFO: renamed from: r */
    private final void m158323r() {
        if (m158311G()) {
            return;
        }
        m158343q();
    }

    /* JADX INFO: renamed from: s */
    private final void m158324s(int mode) {
        if (m158316T()) {
            return;
        }
        DispatchedTaskKt.m158448a(this, mode);
    }

    /* JADX INFO: renamed from: u */
    private final DisposableHandle m158325u() {
        return (DisposableHandle) f180691j.get(this);
    }

    /* JADX INFO: renamed from: y */
    private final String m158326y() {
        Object objM158346w = m158346w();
        if (objM158346w instanceof NotCompleted) {
            return "Active";
        }
        return objM158346w instanceof CancelledContinuation ? "Cancelled" : "Completed";
    }

    /* JADX INFO: renamed from: C */
    public void m158328C() {
        DisposableHandle disposableHandleM158309D = m158309D();
        if (disposableHandleM158309D != null && mo158303n()) {
            disposableHandleM158309D.dispose();
            f180691j.set(this, NonDisposableHandle.f180805b);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m158329F(CancelHandler handler) {
        m158310E(handler);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* JADX INFO: renamed from: I */
    public void mo158296I(Object value, Function3 onCancellation) {
        m158334Q(value, this.resumeMode, onCancellation);
    }

    /* JADX INFO: renamed from: J */
    protected String mo158330J() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: K */
    public final void m158331K(Throwable cause) {
        if (m158322o(cause)) {
            return;
        }
        mo158302m(cause);
        m158323r();
    }

    /* JADX INFO: renamed from: L */
    public final void m158332L() {
        Throwable thM159404s;
        Continuation continuation = this.delegate;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        if (dispatchedContinuation == null || (thM159404s = dispatchedContinuation.m159404s(this)) == null) {
            return;
        }
        m158343q();
        mo158302m(thM159404s);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* JADX INFO: renamed from: M */
    public void mo158297M(Object token) {
        m158324s(this.resumeMode);
    }

    /* JADX INFO: renamed from: N */
    public final boolean m158333N() {
        Object obj = f180690i.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            m158343q();
            return false;
        }
        f180689h.set(this, 536870911);
        f180690i.set(this, Active.f180666b);
        return true;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* JADX INFO: renamed from: O */
    public void mo158298O(Function1 handler) {
        CancellableContinuationKt.m158349c(this, new CancelHandler.UserSupplied(handler));
    }

    /* JADX INFO: renamed from: Q */
    public final void m158334Q(Object proposedUpdate, int resumeMode, Function3 onCancellation) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180690i;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof NotCompleted)) {
                if (obj instanceof CancelledContinuation) {
                    CancelledContinuation cancelledContinuation = (CancelledContinuation) obj;
                    if (cancelledContinuation.m158351e()) {
                        if (onCancellation != null) {
                            m158342k(onCancellation, cancelledContinuation.cause, proposedUpdate);
                            return;
                        }
                        return;
                    }
                }
                m158320i(proposedUpdate);
                throw new KotlinNothingValueException();
            }
        } while (!AbstractC1864a.m23946a(f180690i, this, obj, m158315S((NotCompleted) obj, proposedUpdate, resumeMode, onCancellation, null)));
        m158323r();
        m158324s(resumeMode);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* JADX INFO: renamed from: V */
    public Object mo158299V(Throwable exception) {
        return m158317U(new CompletedExceptionally(exception, false, 2, null), null, null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* JADX INFO: renamed from: X */
    public void mo158300X(CoroutineDispatcher coroutineDispatcher, Object obj) {
        Continuation continuation = this.delegate;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        m158314R(this, obj, (dispatchedContinuation != null ? dispatchedContinuation.dispatcher : null) == coroutineDispatcher ? 4 : this.resumeMode, null, 4, null);
    }

    @Override // kotlinx.coroutines.DispatchedTask
    /* JADX INFO: renamed from: a */
    public void mo158335a(Object takenState, Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180690i;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof NotCompleted) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof CompletedExceptionally) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (completedContinuation.m158367c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                if (AbstractC1864a.m23946a(f180690i, this, obj, CompletedContinuation.m158365b(completedContinuation, null, null, null, null, cause, 15, null))) {
                    completedContinuation.m158368d(this, cause);
                    return;
                }
            } else if (AbstractC1864a.m23946a(f180690i, this, obj, new CompletedContinuation(obj, null, null, null, cause, 14, null))) {
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* JADX INFO: renamed from: a0 */
    public Object mo158301a0(Object value, Object idempotent, Function3 onCancellation) {
        return m158317U(value, idempotent, onCancellation);
    }

    @Override // kotlinx.coroutines.Waiter
    /* JADX INFO: renamed from: b */
    public void mo158336b(Segment segment, int index) {
        int i3;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f180689h;
        do {
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + index));
        m158310E(segment);
    }

    @Override // kotlinx.coroutines.DispatchedTask
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Continuation getDelegate() {
        return this.delegate;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    /* JADX INFO: renamed from: d */
    public Throwable mo158338d(Object state) {
        Throwable thMo158338d = super.mo158338d(state);
        if (thMo158338d != null) {
            return thMo158338d;
        }
        return null;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    /* JADX INFO: renamed from: e */
    public Object mo158339e(Object state) {
        return state instanceof CompletedContinuation ? ((CompletedContinuation) state).result : state;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    /* JADX INFO: renamed from: g */
    public Object mo158340g() {
        return m158346w();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.delegate;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public CoroutineContext getF175397b() {
        return this.context;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public boolean isActive() {
        return m158346w() instanceof NotCompleted;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public boolean isCancelled() {
        return m158346w() instanceof CancelledContinuation;
    }

    /* JADX INFO: renamed from: j */
    public final void m158341j(CancelHandler handler, Throwable cause) {
        try {
            handler.mo158273c(cause);
        } catch (Throwable th) {
            CoroutineExceptionHandlerKt.m158401a(getF175397b(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m158342k(Function3 onCancellation, Throwable cause, Object value) {
        try {
            onCancellation.invoke(cause, value, getF175397b());
        } catch (Throwable th) {
            CoroutineExceptionHandlerKt.m158401a(getF175397b(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th));
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* JADX INFO: renamed from: m */
    public boolean mo158302m(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180690i;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof NotCompleted)) {
                return false;
            }
        } while (!AbstractC1864a.m23946a(f180690i, this, obj, new CancelledContinuation(this, cause, (obj instanceof CancelHandler) || (obj instanceof Segment))));
        NotCompleted notCompleted = (NotCompleted) obj;
        if (notCompleted instanceof CancelHandler) {
            m158341j((CancelHandler) obj, cause);
        } else if (notCompleted instanceof Segment) {
            m158321l((Segment) obj, cause);
        }
        m158323r();
        m158324s(this.resumeMode);
        return true;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* JADX INFO: renamed from: n */
    public boolean mo158303n() {
        return !(m158346w() instanceof NotCompleted);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* JADX INFO: renamed from: p */
    public void mo158304p(CoroutineDispatcher coroutineDispatcher, Throwable th) {
        Continuation continuation = this.delegate;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        m158314R(this, new CompletedExceptionally(th, false, 2, null), (dispatchedContinuation != null ? dispatchedContinuation.dispatcher : null) == coroutineDispatcher ? 4 : this.resumeMode, null, 4, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m158343q() {
        DisposableHandle disposableHandleM158325u = m158325u();
        if (disposableHandleM158325u == null) {
            return;
        }
        disposableHandleM158325u.dispose();
        f180691j.set(this, NonDisposableHandle.f180805b);
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object result) {
        m158314R(this, CompletionStateKt.m158374c(result, this), this.resumeMode, null, 4, null);
    }

    /* JADX INFO: renamed from: t */
    public Throwable mo158344t(Job parent) {
        return parent.mo148633i0();
    }

    public String toString() {
        return mo158330J() + '(' + DebugStringsKt.m158422c(this.delegate) + "){" + m158326y() + "}@" + DebugStringsKt.m158421b(this);
    }

    /* JADX INFO: renamed from: v */
    public final Object m158345v() {
        Job job;
        boolean zM158311G = m158311G();
        if (m158318W()) {
            if (m158325u() == null) {
                m158309D();
            }
            if (zM158311G) {
                m158332L();
            }
            return IntrinsicsKt.m151432f();
        }
        if (zM158311G) {
            m158332L();
        }
        Object objM158346w = m158346w();
        if (objM158346w instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally) objM158346w).cause;
        }
        if (!DispatchedTaskKt.m158449b(this.resumeMode) || (job = (Job) getF175397b().get(Job.INSTANCE)) == null || job.isActive()) {
            return mo158339e(objM158346w);
        }
        CancellationException cancellationExceptionMo148633i0 = job.mo148633i0();
        mo158335a(objM158346w, cancellationExceptionMo148633i0);
        throw cancellationExceptionMo148633i0;
    }

    /* JADX INFO: renamed from: w */
    public final Object m158346w() {
        return f180690i.get(this);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* JADX INFO: renamed from: x */
    public void mo158305x(Object value, final Function1 onCancellation) {
        m158334Q(value, this.resumeMode, onCancellation != null ? new Function3() { // from class: kotlinx.coroutines.a
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CancellableContinuationImpl.m158313P(onCancellation, (Throwable) obj, obj2, (CoroutineContext) obj3);
            }
        } : null);
    }
}
