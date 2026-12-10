package kotlinx.coroutines.channels;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {IronSourceConstants.INIT_COMPLETE}, m151443m = "toMap")
final class ChannelsKt__DeprecatedKt$toMap$2<K, V, M extends Map<? super K, ? super V>> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181128l;

    /* JADX INFO: renamed from: m */
    Object f181129m;

    /* JADX INFO: renamed from: n */
    Object f181130n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f181131o;

    /* JADX INFO: renamed from: p */
    int f181132p;

    ChannelsKt__DeprecatedKt$toMap$2(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181131o = obj;
        this.f181132p |= Integer.MIN_VALUE;
        return ChannelsKt.m158943v(null, null, this);
    }
}
