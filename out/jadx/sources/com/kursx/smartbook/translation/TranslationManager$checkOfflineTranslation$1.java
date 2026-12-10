package com.kursx.smartbook.translation;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.TranslationManager", m151441f = "TranslationManager.kt", m151442l = {PglCryptUtils.BASE64_FAILED}, m151443m = "checkOfflineTranslation")
final class TranslationManager$checkOfflineTranslation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f119974l;

    /* JADX INFO: renamed from: m */
    Object f119975m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f119976n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TranslationManager f119977o;

    /* JADX INFO: renamed from: p */
    int f119978p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslationManager$checkOfflineTranslation$1(TranslationManager translationManager, Continuation continuation) {
        super(continuation);
        this.f119977o = translationManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f119976n = obj;
        this.f119978p |= Integer.MIN_VALUE;
        return this.f119977o.m110111F(null, null, null, this);
    }
}
