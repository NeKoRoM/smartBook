package io.ktor.network.selector;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.selector.ActorSelectorManager", m151441f = "ActorSelectorManager.kt", m151442l = {InterfaceC13347c3.c.b.INSTANCE_LOAD_SUCCESS}, m151443m = "select")
final class ActorSelectorManager$select$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168400l;

    /* JADX INFO: renamed from: m */
    Object f168401m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f168402n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ActorSelectorManager f168403o;

    /* JADX INFO: renamed from: p */
    int f168404p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActorSelectorManager$select$1(ActorSelectorManager actorSelectorManager, Continuation continuation) {
        super(continuation);
        this.f168403o = actorSelectorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168402n = obj;
        this.f168404p |= Integer.MIN_VALUE;
        return this.f168403o.m147523Y(null, this);
    }
}
