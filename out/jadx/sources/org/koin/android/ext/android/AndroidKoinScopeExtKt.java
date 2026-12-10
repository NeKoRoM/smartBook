package org.koin.android.ext.android;

import android.content.ComponentCallbacks;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.android.scope.AndroidScopeComponent;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.context.GlobalContext;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroid/content/ComponentCallbacks;", "Lorg/koin/core/scope/Scope;", "a", "(Landroid/content/ComponentCallbacks;)Lorg/koin/core/scope/Scope;", "koin-android_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class AndroidKoinScopeExtKt {
    /* JADX INFO: renamed from: a */
    public static final Scope m164802a(ComponentCallbacks componentCallbacks) {
        Intrinsics.m151744j(componentCallbacks, "<this>");
        if (componentCallbacks instanceof AndroidScopeComponent) {
            return ((AndroidScopeComponent) componentCallbacks).getScope();
        }
        if (componentCallbacks instanceof KoinScopeComponent) {
            return ((KoinScopeComponent) componentCallbacks).getScope();
        }
        return componentCallbacks instanceof KoinComponent ? ((KoinComponent) componentCallbacks).mo101244m().getScopeRegistry().getRootScope() : GlobalContext.f187287a.get().getScopeRegistry().getRootScope();
    }
}
