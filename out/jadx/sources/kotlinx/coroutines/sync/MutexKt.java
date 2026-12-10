package kotlinx.coroutines.sync;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aA\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0005*\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086H\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r\"\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0011"}, m150671d2 = {"", "locked", "Lkotlinx/coroutines/sync/Mutex;", "a", "(Z)Lkotlinx/coroutines/sync/Mutex;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "owner", "Lkotlin/Function0;", "action", "e", "(Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Symbol;", "Lkotlinx/coroutines/internal/Symbol;", "NO_OWNER", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ON_LOCK_ALREADY_LOCKED_BY_OWNER", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class MutexKt {

    /* JADX INFO: renamed from: a */
    private static final Symbol f182448a = new Symbol("NO_OWNER");

    /* JADX INFO: renamed from: b */
    private static final Symbol f182449b = new Symbol("ALREADY_LOCKED_BY_OWNER");

    /* JADX INFO: renamed from: a */
    public static final Mutex m159733a(boolean z2) {
        return new MutexImpl(z2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Mutex m159734b(boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return m159733a(z2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m159737e(Mutex mutex, Object obj, Function0 function0, Continuation continuation) {
        MutexKt$withLock$1 mutexKt$withLock$1;
        if (continuation instanceof MutexKt$withLock$1) {
            mutexKt$withLock$1 = (MutexKt$withLock$1) continuation;
            int i3 = mutexKt$withLock$1.f182454p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mutexKt$withLock$1.f182454p = i3 - Integer.MIN_VALUE;
            } else {
                mutexKt$withLock$1 = new MutexKt$withLock$1(continuation);
            }
        } else {
            mutexKt$withLock$1 = new MutexKt$withLock$1(continuation);
        }
        Object obj2 = mutexKt$withLock$1.f182453o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = mutexKt$withLock$1.f182454p;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            mutexKt$withLock$1.f182450l = mutex;
            mutexKt$withLock$1.f182451m = obj;
            mutexKt$withLock$1.f182452n = function0;
            mutexKt$withLock$1.f182454p = 1;
            if (mutex.mo159705d(obj, mutexKt$withLock$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function0 = (Function0) mutexKt$withLock$1.f182452n;
            obj = mutexKt$withLock$1.f182451m;
            mutex = (Mutex) mutexKt$withLock$1.f182450l;
            ResultKt.m150695b(obj2);
        }
        try {
            return function0.invoke();
        } finally {
            InlineMarker.m151731b(1);
            mutex.mo159706e(obj);
            InlineMarker.m151730a(1);
        }
    }
}
