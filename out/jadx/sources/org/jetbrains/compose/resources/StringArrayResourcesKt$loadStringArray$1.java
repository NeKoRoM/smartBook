package org.jetbrains.compose.resources;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.StringArrayResourcesKt", m151441f = "StringArrayResources.kt", m151442l = {IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "loadStringArray")
final class StringArrayResourcesKt$loadStringArray$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f186158l;

    /* JADX INFO: renamed from: m */
    int f186159m;

    StringArrayResourcesKt$loadStringArray$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f186158l = obj;
        this.f186159m |= Integer.MIN_VALUE;
        return StringArrayResourcesKt.m163703b(null, null, null, this);
    }
}
