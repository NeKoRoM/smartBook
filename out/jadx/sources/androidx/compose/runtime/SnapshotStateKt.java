package androidx.compose.runtime;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"androidx/compose/runtime/SnapshotStateKt__DerivedStateKt", "androidx/compose/runtime/SnapshotStateKt__ProduceStateKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotMutationPolicyKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotStateKt"}, m150672k = 4, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SnapshotStateKt {
    /* JADX INFO: renamed from: a */
    public static final State m15818a(Flow flow, Object obj, CoroutineContext coroutineContext, Composer composer, int i3, int i4) {
        return SnapshotStateKt__SnapshotFlowKt.m15842b(flow, obj, coroutineContext, composer, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public static final State m15819b(StateFlow stateFlow, CoroutineContext coroutineContext, Composer composer, int i3, int i4) {
        return SnapshotStateKt__SnapshotFlowKt.m15843c(stateFlow, coroutineContext, composer, i3, i4);
    }

    /* JADX INFO: renamed from: c */
    public static final MutableVector m15820c() {
        return SnapshotStateKt__DerivedStateKt.m15836b();
    }

    /* JADX INFO: renamed from: d */
    public static final State m15821d(SnapshotMutationPolicy snapshotMutationPolicy, Function0 function0) {
        return SnapshotStateKt__DerivedStateKt.m15837c(snapshotMutationPolicy, function0);
    }

    /* JADX INFO: renamed from: e */
    public static final State m15822e(Function0 function0) {
        return SnapshotStateKt__DerivedStateKt.m15838d(function0);
    }

    /* JADX INFO: renamed from: f */
    public static final SnapshotStateList m15823f() {
        return SnapshotStateKt__SnapshotStateKt.m15852a();
    }

    /* JADX INFO: renamed from: g */
    public static final SnapshotStateList m15824g(Object... objArr) {
        return SnapshotStateKt__SnapshotStateKt.m15853b(objArr);
    }

    /* JADX INFO: renamed from: h */
    public static final SnapshotStateMap m15825h() {
        return SnapshotStateKt__SnapshotStateKt.m15854c();
    }

    /* JADX INFO: renamed from: i */
    public static final MutableState m15826i(Object obj, SnapshotMutationPolicy snapshotMutationPolicy) {
        return SnapshotStateKt__SnapshotStateKt.m15855d(obj, snapshotMutationPolicy);
    }

    /* JADX INFO: renamed from: k */
    public static final SnapshotMutationPolicy m15828k() {
        return SnapshotStateKt__SnapshotMutationPolicyKt.m15849a();
    }

    /* JADX INFO: renamed from: l */
    public static final State m15829l(Object obj, Object obj2, Object obj3, Function2 function2, Composer composer, int i3) {
        return SnapshotStateKt__ProduceStateKt.m15839a(obj, obj2, obj3, function2, composer, i3);
    }

    /* JADX INFO: renamed from: m */
    public static final State m15830m(Object obj, Function2 function2, Composer composer, int i3) {
        return SnapshotStateKt__ProduceStateKt.m15840b(obj, function2, composer, i3);
    }

    /* JADX INFO: renamed from: n */
    public static final SnapshotMutationPolicy m15831n() {
        return SnapshotStateKt__SnapshotMutationPolicyKt.m15850b();
    }

    /* JADX INFO: renamed from: o */
    public static final State m15832o(Object obj, Composer composer, int i3) {
        return SnapshotStateKt__SnapshotStateKt.m15857f(obj, composer, i3);
    }

    /* JADX INFO: renamed from: p */
    public static final Flow m15833p(Function0 function0) {
        return SnapshotStateKt__SnapshotFlowKt.m15845e(function0);
    }

    /* JADX INFO: renamed from: q */
    public static final SnapshotMutationPolicy m15834q() {
        return SnapshotStateKt__SnapshotMutationPolicyKt.m15851c();
    }
}
