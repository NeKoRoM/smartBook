package io.ktor.client.request.forms;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.request.forms.FormDataContentKt", m151441f = "FormDataContent.kt", m151442l = {159, 174, 181, 181}, m151443m = "copyTo")
final class FormDataContentKt$copyTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167493l;

    /* JADX INFO: renamed from: m */
    Object f167494m;

    /* JADX INFO: renamed from: n */
    Object f167495n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f167496o;

    /* JADX INFO: renamed from: p */
    int f167497p;

    FormDataContentKt$copyTo$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167496o = obj;
        this.f167497p |= Integer.MIN_VALUE;
        return FormDataContentKt.m146783c(null, null, this);
    }
}
