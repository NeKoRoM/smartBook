package com.kursx.smartbook.navigation;

import androidx.p504lifecycle.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class BottomSheetManagerImpl$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Function1 f111299a;

    BottomSheetManagerImpl$sam$androidx_lifecycle_Observer$0(Function1 function) {
        Intrinsics.m151744j(function, "function");
        this.f111299a = function;
    }

    @Override // androidx.p504lifecycle.Observer
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo30816a(Object obj) {
        this.f111299a.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.f111299a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
