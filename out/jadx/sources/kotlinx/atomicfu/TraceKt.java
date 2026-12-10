package kotlinx.atomicfu;

import com.json.C14170v8;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"", C14170v8.h.f104159W, "a", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlinx/atomicfu/TraceFormat;", "Lkotlinx/atomicfu/TraceFormat;", "getTraceFormatDefault", "()Lkotlinx/atomicfu/TraceFormat;", "traceFormatDefault", "atomicfu"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class TraceKt {

    /* JADX INFO: renamed from: a */
    private static final TraceFormat f180663a;

    static {
        f180663a = m158243a("kotlinx.atomicfu.trace.thread") != null ? new TraceFormatThread() : new TraceFormat();
    }

    /* JADX INFO: renamed from: a */
    private static final String m158243a(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
