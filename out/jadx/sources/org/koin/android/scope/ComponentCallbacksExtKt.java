package org.koin.android.scope;

import android.content.ComponentCallbacks;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.android.ext.android.ComponentCallbackExtKt;
import org.koin.core.component.KoinScopeComponentKt;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroid/content/ComponentCallbacks;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "source", "Lorg/koin/core/scope/Scope;", "a", "(Landroid/content/ComponentCallbacks;Ljava/lang/Object;)Lorg/koin/core/scope/Scope;", "c", "(Landroid/content/ComponentCallbacks;)Lorg/koin/core/scope/Scope;", "koin-android_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ComponentCallbacksExtKt {
    /* JADX INFO: renamed from: a */
    public static final Scope m164813a(ComponentCallbacks componentCallbacks, Object obj) {
        Intrinsics.m151744j(componentCallbacks, "<this>");
        return ComponentCallbackExtKt.m164803a(componentCallbacks).m164979b(KoinScopeComponentKt.m165000c(componentCallbacks), KoinScopeComponentKt.m165001d(componentCallbacks), obj);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Scope m164814b(ComponentCallbacks componentCallbacks, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            obj = null;
        }
        return m164813a(componentCallbacks, obj);
    }

    /* JADX INFO: renamed from: c */
    public static final Scope m164815c(ComponentCallbacks componentCallbacks) {
        Intrinsics.m151744j(componentCallbacks, "<this>");
        return ComponentCallbackExtKt.m164803a(componentCallbacks).m164984i(KoinScopeComponentKt.m165000c(componentCallbacks));
    }
}
