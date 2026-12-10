package io.ktor.util;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.DeflaterKt", m151441f = "Deflater.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "deflateWhile")
final class DeflaterKt$deflateWhile$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169151l;

    /* JADX INFO: renamed from: m */
    Object f169152m;

    /* JADX INFO: renamed from: n */
    Object f169153n;

    /* JADX INFO: renamed from: o */
    Object f169154o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169155p;

    /* JADX INFO: renamed from: q */
    int f169156q;

    DeflaterKt$deflateWhile$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169155p = obj;
        this.f169156q |= Integer.MIN_VALUE;
        return DeflaterKt.m148099g(null, null, null, null, this);
    }
}
