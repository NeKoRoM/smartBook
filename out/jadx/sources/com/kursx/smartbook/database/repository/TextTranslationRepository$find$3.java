package com.kursx.smartbook.database.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.TextTranslationRepository", m151441f = "TextTranslationRepository.kt", m151442l = {43}, m151443m = "find")
final class TextTranslationRepository$find$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107620l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107621m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextTranslationRepository f107622n;

    /* JADX INFO: renamed from: o */
    int f107623o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextTranslationRepository$find$3(TextTranslationRepository textTranslationRepository, Continuation continuation) {
        super(continuation);
        this.f107622n = textTranslationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107621m = obj;
        this.f107623o |= Integer.MIN_VALUE;
        return this.f107622n.m101331d(null, null, this);
    }
}
