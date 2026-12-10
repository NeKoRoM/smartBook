package kotlinx.coroutines;

import kotlin.Metadata;
import kotlinx.coroutines.internal.LimitedDispatcherKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lkotlinx/coroutines/MainCoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", "name", "y0", "(ILjava/lang/String;)Lkotlinx/coroutines/CoroutineDispatcher;", "F0", "D0", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "immediate", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class MainCoroutineDispatcher extends CoroutineDispatcher {
    /* JADX INFO: renamed from: D0 */
    public abstract MainCoroutineDispatcher mo158643D0();

    /* JADX INFO: renamed from: F0 */
    protected final String m158644F0() {
        MainCoroutineDispatcher mainCoroutineDispatcherMo158643D0;
        MainCoroutineDispatcher mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
        if (this == mainCoroutineDispatcherM158455c) {
            return "Dispatchers.Main";
        }
        try {
            mainCoroutineDispatcherMo158643D0 = mainCoroutineDispatcherM158455c.mo158643D0();
        } catch (UnsupportedOperationException unused) {
            mainCoroutineDispatcherMo158643D0 = null;
        }
        if (this == mainCoroutineDispatcherMo158643D0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String strM158644F0 = m158644F0();
        if (strM158644F0 != null) {
            return strM158644F0;
        }
        return DebugStringsKt.m158420a(this) + '@' + DebugStringsKt.m158421b(this);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: y0 */
    public CoroutineDispatcher mo158394y0(int parallelism, String name) {
        LimitedDispatcherKt.m159439a(parallelism);
        return LimitedDispatcherKt.m159440b(this, name);
    }
}
