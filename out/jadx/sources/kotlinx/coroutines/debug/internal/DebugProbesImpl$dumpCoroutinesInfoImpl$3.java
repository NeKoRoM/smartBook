package kotlinx.coroutines.debug.internal;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DebugProbesImpl$dumpCoroutinesInfoImpl$3 implements Function1<DebugProbesImpl.CoroutineOwner<?>, Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function2 f181250b;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object invoke(DebugProbesImpl.CoroutineOwner coroutineOwner) {
        CoroutineContext coroutineContextM159030c;
        if (DebugProbesImpl.f181236a.m159042f(coroutineOwner) || (coroutineContextM159030c = coroutineOwner.info.m159030c()) == null) {
            return null;
        }
        return this.f181250b.invoke(coroutineOwner, coroutineContextM159030c);
    }
}
