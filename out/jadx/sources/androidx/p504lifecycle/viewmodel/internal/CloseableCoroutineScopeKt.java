package androidx.p504lifecycle.viewmodel.internal;

import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;", "a", "()Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;", "lifecycle-viewmodel_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CloseableCoroutineScopeKt {
    /* JADX INFO: renamed from: a */
    public static final CloseableCoroutineScope m31563a() {
        CoroutineContext coroutineContextMo158676G0;
        try {
            coroutineContextMo158676G0 = Dispatchers.m158455c().mo158676G0();
        } catch (IllegalStateException unused) {
            coroutineContextMo158676G0 = EmptyCoroutineContext.f175698b;
        } catch (NotImplementedError unused2) {
            coroutineContextMo158676G0 = EmptyCoroutineContext.f175698b;
        }
        return new CloseableCoroutineScope(coroutineContextMo158676G0.plus(SupervisorKt.m158647b(null, 1, null)));
    }
}
