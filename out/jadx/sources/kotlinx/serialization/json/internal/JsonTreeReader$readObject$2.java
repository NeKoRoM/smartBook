package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.serialization.json.internal.JsonTreeReader", m151441f = "JsonTreeReader.kt", m151442l = {24}, m151443m = "readObject")
final class JsonTreeReader$readObject$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f182987l;

    /* JADX INFO: renamed from: m */
    Object f182988m;

    /* JADX INFO: renamed from: n */
    Object f182989n;

    /* JADX INFO: renamed from: o */
    Object f182990o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f182991p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ JsonTreeReader f182992q;

    /* JADX INFO: renamed from: r */
    int f182993r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JsonTreeReader$readObject$2(JsonTreeReader jsonTreeReader, Continuation continuation) {
        super(continuation);
        this.f182992q = jsonTreeReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182991p = obj;
        this.f182993r |= Integer.MIN_VALUE;
        return this.f182992q.m160693h(null, this);
    }
}
