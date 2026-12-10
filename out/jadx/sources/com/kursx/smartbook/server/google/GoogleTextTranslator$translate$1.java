package com.kursx.smartbook.server.google;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.google.GoogleTextTranslator", m151441f = "GoogleTextTranslator.kt", m151442l = {25, DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "translate")
final class GoogleTextTranslator$translate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114793l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f114794m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ GoogleTextTranslator f114795n;

    /* JADX INFO: renamed from: o */
    int f114796o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GoogleTextTranslator$translate$1(GoogleTextTranslator googleTextTranslator, Continuation continuation) {
        super(continuation);
        this.f114795n = googleTextTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114794m = obj;
        this.f114796o |= Integer.MIN_VALUE;
        return this.f114795n.m106314a(null, null, this);
    }
}
