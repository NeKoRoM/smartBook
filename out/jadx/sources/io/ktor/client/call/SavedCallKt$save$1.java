package io.ktor.client.call;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.call.SavedCallKt", m151441f = "SavedCall.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY}, m151443m = "save")
final class SavedCallKt$save$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166410l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f166411m;

    /* JADX INFO: renamed from: n */
    int f166412n;

    SavedCallKt$save$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166411m = obj;
        this.f166412n |= Integer.MIN_VALUE;
        return SavedCallKt.m146116a(null, this);
    }
}
