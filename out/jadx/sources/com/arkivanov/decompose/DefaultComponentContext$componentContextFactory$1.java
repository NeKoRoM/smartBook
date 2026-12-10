package com.arkivanov.decompose;

import com.arkivanov.essenty.backhandler.BackHandler;
import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.statekeeper.StateKeeper;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class DefaultComponentContext$componentContextFactory$1 implements ComponentContextFactory, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    public static final DefaultComponentContext$componentContextFactory$1 f61127a = new DefaultComponentContext$componentContextFactory$1();

    DefaultComponentContext$componentContextFactory$1() {
    }

    @Override // com.arkivanov.decompose.ComponentContextFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DefaultComponentContext mo54616a(Lifecycle p2, StateKeeper stateKeeper, InstanceKeeper instanceKeeper, BackHandler backHandler) {
        Intrinsics.m151744j(p2, "p0");
        return new DefaultComponentContext(p2, stateKeeper, instanceKeeper, backHandler);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ComponentContextFactory) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(4, DefaultComponentContext.class, "<init>", "<init>(Lcom/arkivanov/essenty/lifecycle/Lifecycle;Lcom/arkivanov/essenty/statekeeper/StateKeeper;Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;Lcom/arkivanov/essenty/backhandler/BackHandler;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
