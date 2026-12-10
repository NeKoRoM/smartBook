package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aA\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0000*\u00028\u0001\"\u0004\b\u0001\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00028\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0015\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlin/coroutines/CoroutineContext;", "context", "Landroidx/compose/runtime/State;", "c", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "R", "Lkotlinx/coroutines/flow/Flow;", "initial", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "Lkotlin/Function0;", "block", "e", "(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/Flow;", "Landroidx/collection/MutableScatterSet;", "", "", "set", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/collection/MutableScatterSet;Ljava/util/Set;)Z", "runtime_release"}, m150672k = 5, m150673mv = {1, 8, 0}, m150675xi = 48, m150676xs = "androidx/compose/runtime/SnapshotStateKt")
@SourceDebugExtension
final /* synthetic */ class SnapshotStateKt__SnapshotFlowKt {
    /* JADX INFO: renamed from: b */
    public static final State m15842b(Flow flow, Object obj, CoroutineContext coroutineContext, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.f175698b;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-606625098, i3, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:65)");
        }
        boolean zMo14911N = composer.mo14911N(coroutineContext2) | composer.mo14911N(flow);
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1(coroutineContext2, flow, null);
            composer.mo14902E(objMo14909L);
        }
        State stateM15829l = SnapshotStateKt.m15829l(obj, flow, coroutineContext2, (Function2) objMo14909L, composer, ((i3 >> 3) & 14) | ((i3 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3 & 896));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM15829l;
    }

    /* JADX INFO: renamed from: c */
    public static final State m15843c(StateFlow stateFlow, CoroutineContext coroutineContext, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f175698b;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1439883919, i3, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:49)");
        }
        State stateM15818a = SnapshotStateKt.m15818a(stateFlow, stateFlow.getValue(), coroutineContext2, composer, (i3 & 14) | ((i3 << 3) & 896), 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM15818a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m15844d(MutableScatterSet mutableScatterSet, Set set) {
        Object[] objArr = mutableScatterSet.elements;
        long[] jArr = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128 && set.contains(objArr[(i3 << 3) + i5])) {
                        return true;
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return false;
                }
            }
            if (i3 == length) {
                return false;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Flow m15845e(Function0 function0) {
        return FlowKt.m159074F(new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(function0, null));
    }
}
