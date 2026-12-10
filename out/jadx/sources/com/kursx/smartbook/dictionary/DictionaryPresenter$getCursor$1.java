package com.kursx.smartbook.dictionary;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.DictionaryPresenter", m151441f = "DictionaryPresenter.kt", m151442l = {C24020c9.f164484K}, m151443m = "getCursor-IoAF18A")
final class DictionaryPresenter$getCursor$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f108556l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DictionaryPresenter f108557m;

    /* JADX INFO: renamed from: n */
    int f108558n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DictionaryPresenter$getCursor$1(DictionaryPresenter dictionaryPresenter, Continuation continuation) {
        super(continuation);
        this.f108557m = dictionaryPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108556l = obj;
        this.f108558n |= Integer.MIN_VALUE;
        Object objMo102152g = this.f108557m.mo102152g(this);
        return objMo102152g == IntrinsicsKt.m151432f() ? objMo102152g : Result.m150684a(objMo102152g);
    }
}
