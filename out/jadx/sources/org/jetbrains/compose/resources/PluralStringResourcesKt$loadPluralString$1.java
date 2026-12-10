package org.jetbrains.compose.resources;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.PluralStringResourcesKt", m151441f = "PluralStringResources.kt", m151442l = {IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY}, m151443m = "loadPluralString")
final class PluralStringResourcesKt$loadPluralString$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f186106l;

    /* JADX INFO: renamed from: m */
    Object f186107m;

    /* JADX INFO: renamed from: n */
    int f186108n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f186109o;

    /* JADX INFO: renamed from: p */
    int f186110p;

    PluralStringResourcesKt$loadPluralString$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f186109o = obj;
        this.f186110p |= Integer.MIN_VALUE;
        return PluralStringResourcesKt.m163658d(null, 0, null, null, this);
    }
}
