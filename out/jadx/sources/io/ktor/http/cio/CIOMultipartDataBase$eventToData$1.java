package io.ktor.http.cio;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.CIOMultipartDataBase", m151441f = "CIOMultipartDataBase.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "eventToData")
final class CIOMultipartDataBase$eventToData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168073l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168074m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CIOMultipartDataBase f168075n;

    /* JADX INFO: renamed from: o */
    int f168076o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CIOMultipartDataBase$eventToData$1(CIOMultipartDataBase cIOMultipartDataBase, Continuation continuation) {
        super(continuation);
        this.f168075n = cIOMultipartDataBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168074m = obj;
        this.f168076o |= Integer.MIN_VALUE;
        return this.f168075n.m147309e(null, this);
    }
}
