package com.kursx.smartbook.database.repository;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.TextTranslationRepository", m151441f = "TextTranslationRepository.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "find")
final class TextTranslationRepository$find$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107616l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107617m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextTranslationRepository f107618n;

    /* JADX INFO: renamed from: o */
    int f107619o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextTranslationRepository$find$1(TextTranslationRepository textTranslationRepository, Continuation continuation) {
        super(continuation);
        this.f107618n = textTranslationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107617m = obj;
        this.f107619o |= Integer.MIN_VALUE;
        return this.f107618n.m101330c(null, null, null, this);
    }
}
