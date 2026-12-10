package com.google.firebase.ktx;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Qualified;
import java.lang.annotation.Annotation;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/google/firebase/components/ComponentContainer;", "kotlin.jvm.PlatformType", "c", "Lkotlinx/coroutines/CoroutineDispatcher;", "a", "(Lcom/google/firebase/components/ComponentContainer;)Lkotlinx/coroutines/CoroutineDispatcher;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class FirebaseKt$coroutineDispatcher$1<T> implements ComponentFactory {

    /* JADX INFO: renamed from: a */
    public static final FirebaseKt$coroutineDispatcher$1 f91115a = new FirebaseKt$coroutineDispatcher$1();

    @Override // com.google.firebase.components.ComponentFactory
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CoroutineDispatcher create(ComponentContainer componentContainer) {
        Intrinsics.m151750p(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        Object objMo82478h = componentContainer.mo82478h(Qualified.m82562a(Annotation.class, Executor.class));
        Intrinsics.m151743i(objMo82478h, "c.get(Qualified.qualifie…a, Executor::class.java))");
        return ExecutorsKt.m158506b((Executor) objMo82478h);
    }
}
