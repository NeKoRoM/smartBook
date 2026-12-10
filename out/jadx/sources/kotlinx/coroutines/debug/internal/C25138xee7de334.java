package kotlinx.coroutines.debug.internal;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpDebuggerInfo$$inlined$dumpCoroutinesInfoImpl$1 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class C25138xee7de334 implements Function1<DebugProbesImpl.CoroutineOwner<?>, DebuggerInfo> {
    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object invoke(DebugProbesImpl.CoroutineOwner coroutineOwner) {
        CoroutineContext coroutineContextM159030c;
        if (DebugProbesImpl.f181236a.m159042f(coroutineOwner) || (coroutineContextM159030c = coroutineOwner.info.m159030c()) == null) {
            return null;
        }
        return new DebuggerInfo(coroutineOwner.info, coroutineContextM159030c);
    }
}
