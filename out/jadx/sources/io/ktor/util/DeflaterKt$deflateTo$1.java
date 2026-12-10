package io.ktor.util;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.DeflaterKt", m151441f = "Deflater.kt", m151442l = {IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN, 77, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT, 88, 91}, m151443m = "deflateTo")
final class DeflaterKt$deflateTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169139l;

    /* JADX INFO: renamed from: m */
    Object f169140m;

    /* JADX INFO: renamed from: n */
    Object f169141n;

    /* JADX INFO: renamed from: o */
    Object f169142o;

    /* JADX INFO: renamed from: p */
    Object f169143p;

    /* JADX INFO: renamed from: q */
    Object f169144q;

    /* JADX INFO: renamed from: r */
    Object f169145r;

    /* JADX INFO: renamed from: s */
    boolean f169146s;

    /* JADX INFO: renamed from: t */
    /* synthetic */ Object f169147t;

    /* JADX INFO: renamed from: u */
    int f169148u;

    DeflaterKt$deflateTo$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169147t = obj;
        this.f169148u |= Integer.MIN_VALUE;
        return DeflaterKt.m148097e(null, null, false, null, this);
    }
}
