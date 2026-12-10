package io.ktor.utils.p391io;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.LookAheadSessionKt", m151441f = "LookAheadSession.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER, 59}, m151443m = "consumeEachRemaining")
final class LookAheadSessionKt$consumeEachRemaining$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170064l;

    /* JADX INFO: renamed from: m */
    Object f170065m;

    /* JADX INFO: renamed from: n */
    int f170066n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f170067o;

    /* JADX INFO: renamed from: p */
    int f170068p;

    LookAheadSessionKt$consumeEachRemaining$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170067o = obj;
        this.f170068p |= Integer.MIN_VALUE;
        return LookAheadSessionKt.m148690a(null, null, this);
    }
}
