package org.koin.core.module.dsl;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.error.ClosedScopeException;
import org.koin.core.error.NoBeanDefFoundException;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0006\b\u0001\u0010\u0001\u0018\u0001\"\u0006\b\u0002\u0010\u0002\u0018\u0001\"\u0006\b\u0003\u0010\u0003\u0018\u0001\"\u0006\b\u0004\u0010\u0004\u0018\u0001\"\u0006\b\u0005\u0010\u0005\u0018\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\n¢\u0006\u0004\b\t\u0010\n"}, m150671d2 = {"R", "T1", "T2", "T3", "T4", "T5", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/ParametersHolder;", "it", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/koin/core/scope/Scope;Lorg/koin/core/parameter/ParametersHolder;)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
public final class ScopedFactoryOfKt$factoryOf$6 extends Lambda implements Function2<Scope, ParametersHolder, Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function5 f187377g;

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Scope factory, ParametersHolder it) throws ClosedScopeException, NoBeanDefFoundException {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Function5 function5 = this.f187377g;
        Intrinsics.m151750p(4, "T1");
        Object objM165188e = factory.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T2");
        Object objM165188e2 = factory.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T3");
        Object objM165188e3 = factory.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T4");
        Object objM165188e4 = factory.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T5");
        return function5.mo15299w(objM165188e, objM165188e2, objM165188e3, objM165188e4, factory.m165188e(Reflection.m151767b(Object.class), null, null));
    }
}
