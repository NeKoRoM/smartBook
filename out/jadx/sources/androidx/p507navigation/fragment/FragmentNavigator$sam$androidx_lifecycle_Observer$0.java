package androidx.p507navigation.fragment;

import androidx.p504lifecycle.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
final class FragmentNavigator$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Function1 f46037a;

    FragmentNavigator$sam$androidx_lifecycle_Observer$0(Function1 function) {
        Intrinsics.m151744j(function, "function");
        this.f46037a = function;
    }

    @Override // androidx.p504lifecycle.Observer
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo30816a(Object obj) {
        this.f46037a.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.f46037a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
