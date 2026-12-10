package io.ktor.http.content;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.jvm.javaio.PollersKt;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0005\u001a\u00020\u00022\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\n\u001a\u00020\u00022\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006\"\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m150671d2 = {"Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "block", "c", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/reflect/Method;", "a", "Lkotlin/Lazy;", "()Ljava/lang/reflect/Method;", "isParkingAllowedFunction", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BlockingBridgeKt {

    /* JADX INFO: renamed from: a */
    private static final Lazy f168287a = LazyKt.m150666b(new Function0<Method>() { // from class: io.ktor.http.content.BlockingBridgeKt$isParkingAllowedFunction$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Method invoke() {
            try {
                int i3 = PollersKt.f170283b;
                return PollersKt.class.getMethod("isParkingAllowed", null);
            } catch (Throwable unused) {
                return null;
            }
        }
    });

    /* JADX INFO: renamed from: a */
    private static final Method m147475a() {
        return (Method) f168287a.getValue();
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m147476b() {
        boolean zM151739e;
        Method methodM147475a = m147475a();
        if (methodM147475a == null) {
            return false;
        }
        try {
            zM151739e = Intrinsics.m151739e(methodM147475a.invoke(null, null), Boolean.TRUE);
        } catch (Throwable unused) {
            zM151739e = false;
        }
        return zM151739e;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m147477c(Function1 function1, Continuation continuation) {
        if (m147476b()) {
            Object objInvoke = function1.invoke(continuation);
            return objInvoke == IntrinsicsKt.m151432f() ? objInvoke : Unit.f175455a;
        }
        Object objM147478d = m147478d(function1, continuation);
        return objM147478d == IntrinsicsKt.m151432f() ? objM147478d : Unit.f175455a;
    }

    /* JADX INFO: renamed from: d */
    private static final Object m147478d(Function1 function1, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158454b(), new BlockingBridgeKt$withBlockingAndRedispatch$2(function1, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
