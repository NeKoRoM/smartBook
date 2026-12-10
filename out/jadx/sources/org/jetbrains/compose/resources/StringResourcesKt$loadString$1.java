package org.jetbrains.compose.resources;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.StringResourcesKt", m151441f = "StringResources.kt", m151442l = {63}, m151443m = "loadString")
final class StringResourcesKt$loadString$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f186169l;

    /* JADX INFO: renamed from: m */
    int f186170m;

    StringResourcesKt$loadString$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f186169l = obj;
        this.f186170m |= Integer.MIN_VALUE;
        return StringResourcesKt.m163712e(null, null, null, this);
    }
}
