package com.kursx.smartbook.dictionary.adapters;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.adapters.InternalDictionaryAdapter", m151441f = "InternalDictionaryAdapter.kt", m151442l = {45, IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "invalidate")
final class InternalDictionaryAdapter$invalidate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108765l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f108766m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ InternalDictionaryAdapter f108767n;

    /* JADX INFO: renamed from: o */
    int f108768o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InternalDictionaryAdapter$invalidate$1(InternalDictionaryAdapter internalDictionaryAdapter, Continuation continuation) {
        super(continuation);
        this.f108767n = internalDictionaryAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108766m = obj;
        this.f108768o |= Integer.MIN_VALUE;
        return this.f108767n.m102291t(this);
    }
}
