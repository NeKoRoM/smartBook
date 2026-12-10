package com.kursx.smartbook.database.repository;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.TextTranslationRepository", m151441f = "TextTranslationRepository.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "deleteTemporary")
final class TextTranslationRepository$deleteTemporary$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    boolean f107612l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107613m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextTranslationRepository f107614n;

    /* JADX INFO: renamed from: o */
    int f107615o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextTranslationRepository$deleteTemporary$1(TextTranslationRepository textTranslationRepository, Continuation continuation) {
        super(continuation);
        this.f107614n = textTranslationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107613m = obj;
        this.f107615o |= Integer.MIN_VALUE;
        return this.f107614n.m101329b(false, this);
    }
}
