package com.kursx.smartbook.server.oxford;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.oxford.OxfordTranslator", m151441f = "OxfordTranslator.kt", m151442l = {58, RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m151443m = "translate")
final class OxfordTranslator$translate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114896l;

    /* JADX INFO: renamed from: m */
    Object f114897m;

    /* JADX INFO: renamed from: n */
    Object f114898n;

    /* JADX INFO: renamed from: o */
    Object f114899o;

    /* JADX INFO: renamed from: p */
    Object f114900p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f114901q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ OxfordTranslator f114902r;

    /* JADX INFO: renamed from: s */
    int f114903s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OxfordTranslator$translate$1(OxfordTranslator oxfordTranslator, Continuation continuation) {
        super(continuation);
        this.f114902r = oxfordTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114901q = obj;
        this.f114903s |= Integer.MIN_VALUE;
        return this.f114902r.mo106015b(null, null, null, null, this);
    }
}
