package org.koin.core;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"<anonymous>", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "invoke", "()Ljava/lang/Object;", "org/koin/core/scope/Scope$injectOrNull$1"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 176)
@SourceDebugExtension
public final class Koin$injectOrNull$$inlined$injectOrNull$1 extends Lambda implements Function0<Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Scope f187276g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Qualifier f187277h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function0 f187278i;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Scope scope = this.f187276g;
        Qualifier qualifier = this.f187277h;
        Function0 function0 = this.f187278i;
        Intrinsics.m151750p(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        return scope.m165192i(Reflection.m151767b(Object.class), qualifier, function0);
    }
}
