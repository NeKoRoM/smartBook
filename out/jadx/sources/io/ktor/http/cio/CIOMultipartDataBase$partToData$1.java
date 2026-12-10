package io.ktor.http.cio;

import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.CIOMultipartDataBase", m151441f = "CIOMultipartDataBase.kt", m151442l = {68, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD, 85, 88, InterfaceC13347c3.d.b.INSTANCE_DESTROYED}, m151443m = "partToData")
final class CIOMultipartDataBase$partToData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168077l;

    /* JADX INFO: renamed from: m */
    Object f168078m;

    /* JADX INFO: renamed from: n */
    Object f168079n;

    /* JADX INFO: renamed from: o */
    Object f168080o;

    /* JADX INFO: renamed from: p */
    Object f168081p;

    /* JADX INFO: renamed from: q */
    Object f168082q;

    /* JADX INFO: renamed from: r */
    Object f168083r;

    /* JADX INFO: renamed from: s */
    /* synthetic */ Object f168084s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ CIOMultipartDataBase f168085t;

    /* JADX INFO: renamed from: u */
    int f168086u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CIOMultipartDataBase$partToData$1(CIOMultipartDataBase cIOMultipartDataBase, Continuation continuation) {
        super(continuation);
        this.f168085t = cIOMultipartDataBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168084s = obj;
        this.f168086u |= Integer.MIN_VALUE;
        return this.f168085t.m147310f(null, this);
    }
}
