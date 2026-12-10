package androidx.compose.foundation.lazy.layout;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier", m151441f = "AwaitFirstLayoutModifier.kt", m151442l = {C24020c9.f164483J}, m151443m = "waitForFirstLayout")
final class AwaitFirstLayoutModifier$waitForFirstLayout$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f8529l;

    /* JADX INFO: renamed from: m */
    Object f8530m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f8531n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AwaitFirstLayoutModifier f8532o;

    /* JADX INFO: renamed from: p */
    int f8533p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AwaitFirstLayoutModifier$waitForFirstLayout$1(AwaitFirstLayoutModifier awaitFirstLayoutModifier, Continuation continuation) {
        super(continuation);
        this.f8532o = awaitFirstLayoutModifier;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8531n = obj;
        this.f8533p |= Integer.MIN_VALUE;
        return this.f8532o.m6113a(this);
    }
}
