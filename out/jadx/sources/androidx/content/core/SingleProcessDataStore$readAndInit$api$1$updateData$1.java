package androidx.content.core;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1", m151441f = "SingleProcessDataStore.kt", m151442l = {PglCryptUtils.COMPRESS_FAILED, 337, 339}, m151443m = "updateData")
final class SingleProcessDataStore$readAndInit$api$1$updateData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f36458l;

    /* JADX INFO: renamed from: m */
    Object f36459m;

    /* JADX INFO: renamed from: n */
    Object f36460n;

    /* JADX INFO: renamed from: o */
    Object f36461o;

    /* JADX INFO: renamed from: p */
    Object f36462p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f36463q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ SingleProcessDataStore$readAndInit$api$1 f36464r;

    /* JADX INFO: renamed from: s */
    int f36465s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$readAndInit$api$1$updateData$1(SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$1, Continuation continuation) {
        super(continuation);
        this.f36464r = singleProcessDataStore$readAndInit$api$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f36463q = obj;
        this.f36465s |= Integer.MIN_VALUE;
        return this.f36464r.mo28967a(null, this);
    }
}
