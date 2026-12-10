package com.kursx.smartbook.shared.extensions;

import kotlin.Metadata;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class KotlinExtensionsKt$combine$6 extends AdaptedFunctionReference implements Function4<Object, Object, Object, Continuation<? super Triple<Object, Object, Object>>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b */
    public static final KotlinExtensionsKt$combine$6 f118160b = new KotlinExtensionsKt$combine$6();

    KotlinExtensionsKt$combine$6() {
        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object mo2346z(Object obj, Object obj2, Object obj3, Continuation continuation) {
        return KotlinExtensionsKt.m108752g(obj, obj2, obj3, continuation);
    }
}
