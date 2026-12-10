package androidx.p504lifecycle;

import androidx.p504lifecycle.viewmodel.internal.CloseableCoroutineScope;
import androidx.p504lifecycle.viewmodel.internal.CloseableCoroutineScopeKt;
import androidx.p504lifecycle.viewmodel.internal.SynchronizedObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0007\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0006¨\u0006\b"}, m150671d2 = {"Landroidx/lifecycle/viewmodel/internal/SynchronizedObject;", "a", "Landroidx/lifecycle/viewmodel/internal/SynchronizedObject;", "VIEW_MODEL_SCOPE_LOCK", "Landroidx/lifecycle/ViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "(Landroidx/lifecycle/ViewModel;)Lkotlinx/coroutines/CoroutineScope;", "viewModelScope", "lifecycle-viewmodel_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ViewModelKt {

    /* JADX INFO: renamed from: a */
    private static final SynchronizedObject f38369a = new SynchronizedObject();

    /* JADX INFO: renamed from: a */
    public static final CoroutineScope m31475a(ViewModel viewModel) {
        CloseableCoroutineScope closeableCoroutineScopeM31563a;
        Intrinsics.m151744j(viewModel, "<this>");
        synchronized (f38369a) {
            closeableCoroutineScopeM31563a = (CloseableCoroutineScope) viewModel.m31474e("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (closeableCoroutineScopeM31563a == null) {
                closeableCoroutineScopeM31563a = CloseableCoroutineScopeKt.m31563a();
                viewModel.m31472c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", closeableCoroutineScopeM31563a);
            }
        }
        return closeableCoroutineScopeM31563a;
    }
}
