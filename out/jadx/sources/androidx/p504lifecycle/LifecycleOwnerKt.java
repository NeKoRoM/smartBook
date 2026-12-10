package androidx.p504lifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/LifecycleCoroutineScope;", "a", "(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleCoroutineScope;", "lifecycleScope", "lifecycle-common"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LifecycleOwnerKt {
    /* JADX INFO: renamed from: a */
    public static final LifecycleCoroutineScope m31350a(LifecycleOwner lifecycleOwner) {
        Intrinsics.m151744j(lifecycleOwner, "<this>");
        return LifecycleKt.m31347a(lifecycleOwner.getLifecycle());
    }
}
