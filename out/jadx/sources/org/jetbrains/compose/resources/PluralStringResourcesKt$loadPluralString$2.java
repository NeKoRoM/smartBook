package org.jetbrains.compose.resources;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.PluralStringResourcesKt", m151441f = "PluralStringResources.kt", m151442l = {153}, m151443m = "loadPluralString")
final class PluralStringResourcesKt$loadPluralString$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f186111l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f186112m;

    /* JADX INFO: renamed from: n */
    int f186113n;

    PluralStringResourcesKt$loadPluralString$2(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f186112m = obj;
        this.f186113n |= Integer.MIN_VALUE;
        return PluralStringResourcesKt.m163657c(null, 0, null, null, null, this);
    }
}
