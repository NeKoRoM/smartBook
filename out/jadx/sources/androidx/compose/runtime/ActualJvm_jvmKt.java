package androidx.compose.runtime;

import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a*\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012*\u001e\b\u0000\u0010\u0015\u001a\u0004\b\u0000\u0010\u0013\"\b\u0012\u0004\u0012\u00028\u00000\u00142\b\u0012\u0004\u0012\u00028\u00000\u0014*\f\b\u0000\u0010\u0017\"\u00020\u00162\u00020\u0016¨\u0006\u0018"}, m150671d2 = {"", C13467f5.f100128o, "", "c", "(Ljava/lang/Object;)I", "Landroidx/compose/runtime/Composer;", "composer", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "composable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function2;)V", "", "a", "()J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "V", "Ljava/util/concurrent/atomic/AtomicReference;", "AtomicReference", "Lorg/jetbrains/annotations/TestOnly;", "TestOnly", "runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ActualJvm_jvmKt {
    /* JADX INFO: renamed from: a */
    public static final long m14851a() {
        return Thread.currentThread().getId();
    }

    /* JADX INFO: renamed from: b */
    public static final String m14852b() {
        return Thread.currentThread().getName();
    }

    /* JADX INFO: renamed from: c */
    public static final int m14853c(Object obj) {
        return System.identityHashCode(obj);
    }

    /* JADX INFO: renamed from: d */
    public static final void m14854d(Composer composer, Function2 function2) {
        Intrinsics.m151742h(function2, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        ((Function2) TypeIntrinsics.m151802f(function2, 2)).invoke(composer, 1);
    }
}
