package org.koin.androidx.scope;

import android.content.ComponentCallbacks;
import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelLazy;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.view.ComponentActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.android.ext.android.ComponentCallbackExtKt;
import org.koin.android.scope.AndroidScopeComponent;
import org.koin.core.Koin;
import org.koin.core.component.KoinScopeComponentKt;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeCallback;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0002*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u001b\u0010\f\u001a\u00020\u0002*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m150671d2 = {"Landroidx/activity/ComponentActivity;", "Lkotlin/Lazy;", "Lorg/koin/core/scope/Scope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/activity/ComponentActivity;)Lkotlin/Lazy;", "a", "f", "(Landroidx/activity/ComponentActivity;)Lorg/koin/core/scope/Scope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/content/ComponentCallbacks;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "e", "(Landroid/content/ComponentCallbacks;Landroidx/lifecycle/LifecycleOwner;)Lorg/koin/core/scope/Scope;", "scope", "", "g", "(Landroidx/lifecycle/LifecycleOwner;Lorg/koin/core/scope/Scope;)V", "c", "koin-android_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComponentActivityExtKt {
    /* JADX INFO: renamed from: a */
    public static final Lazy m164871a(final ComponentActivity componentActivity) {
        Intrinsics.m151744j(componentActivity, "<this>");
        return LazyKt.m150666b(new Function0<Scope>() { // from class: org.koin.androidx.scope.ComponentActivityExtKt$activityRetainedScope$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Scope invoke() {
                return ComponentActivityExtKt.m164873c(componentActivity);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static final Lazy m164872b(final ComponentActivity componentActivity) {
        Intrinsics.m151744j(componentActivity, "<this>");
        return LazyKt.m150666b(new Function0<Scope>() { // from class: org.koin.androidx.scope.ComponentActivityExtKt$activityScope$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Scope invoke() {
                return ComponentActivityExtKt.m164874d(componentActivity);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static final Scope m164873c(final ComponentActivity componentActivity) {
        Intrinsics.m151744j(componentActivity, "<this>");
        if (!(componentActivity instanceof AndroidScopeComponent)) {
            throw new IllegalStateException("Activity should implement AndroidScopeComponent");
        }
        final Function0 function0 = null;
        ScopeHandlerViewModel scopeHandlerViewModel = (ScopeHandlerViewModel) new ViewModelLazy(Reflection.m151767b(ScopeHandlerViewModel.class), new Function0<ViewModelStore>() { // from class: org.koin.androidx.scope.ComponentActivityExtKt$createActivityRetainedScope$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: org.koin.androidx.scope.ComponentActivityExtKt$createActivityRetainedScope$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = componentActivity.getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new Function0<CreationExtras>() { // from class: org.koin.androidx.scope.ComponentActivityExtKt$createActivityRetainedScope$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }).getValue();
        if (scopeHandlerViewModel.getScope() == null) {
            scopeHandlerViewModel.m164891g(Koin.m164975c(ComponentCallbackExtKt.m164803a(componentActivity), KoinScopeComponentKt.m165000c(componentActivity), KoinScopeComponentKt.m165001d(componentActivity), null, 4, null));
        }
        Scope scope = scopeHandlerViewModel.getScope();
        Intrinsics.m151741g(scope);
        return scope;
    }

    /* JADX INFO: renamed from: d */
    public static final Scope m164874d(ComponentActivity componentActivity) {
        Intrinsics.m151744j(componentActivity, "<this>");
        if (!(componentActivity instanceof AndroidScopeComponent)) {
            throw new IllegalStateException("Activity should implement AndroidScopeComponent");
        }
        Scope scopeM164984i = ComponentCallbackExtKt.m164803a(componentActivity).m164984i(KoinScopeComponentKt.m165000c(componentActivity));
        return scopeM164984i == null ? m164875e(componentActivity, componentActivity) : scopeM164984i;
    }

    /* JADX INFO: renamed from: e */
    public static final Scope m164875e(ComponentCallbacks componentCallbacks, final LifecycleOwner owner) {
        Intrinsics.m151744j(componentCallbacks, "<this>");
        Intrinsics.m151744j(owner, "owner");
        Scope scopeM164979b = ComponentCallbackExtKt.m164803a(componentCallbacks).m164979b(KoinScopeComponentKt.m165000c(componentCallbacks), KoinScopeComponentKt.m165001d(componentCallbacks), componentCallbacks);
        scopeM164979b.m165197o(new ScopeCallback() { // from class: org.koin.androidx.scope.ComponentActivityExtKt$createScopeForCurrentLifecycle$1
            @Override // org.koin.core.scope.ScopeCallback
            /* JADX INFO: renamed from: a */
            public void mo164880a(Scope scope) {
                Intrinsics.m151744j(scope, "scope");
                LifecycleOwner lifecycleOwner = owner;
                Intrinsics.m151742h(lifecycleOwner, "null cannot be cast to non-null type org.koin.android.scope.AndroidScopeComponent");
                ((AndroidScopeComponent) lifecycleOwner).mo164811N();
            }
        });
        m164877g(owner, scopeM164979b);
        return scopeM164979b;
    }

    /* JADX INFO: renamed from: f */
    public static final Scope m164876f(ComponentActivity componentActivity) {
        Intrinsics.m151744j(componentActivity, "<this>");
        return ComponentCallbackExtKt.m164803a(componentActivity).m164984i(KoinScopeComponentKt.m165000c(componentActivity));
    }

    /* JADX INFO: renamed from: g */
    public static final void m164877g(LifecycleOwner lifecycleOwner, final Scope scope) {
        Intrinsics.m151744j(lifecycleOwner, "<this>");
        Intrinsics.m151744j(scope, "scope");
        lifecycleOwner.getLifecycle().mo31327a(new DefaultLifecycleObserver() { // from class: org.koin.androidx.scope.ComponentActivityExtKt$registerScopeForLifecycle$1
            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: K */
            public /* synthetic */ void mo17045K(LifecycleOwner lifecycleOwner2) {
                AbstractC2380a.m31504f(this, lifecycleOwner2);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: g */
            public /* synthetic */ void mo17047g(LifecycleOwner lifecycleOwner2) {
                AbstractC2380a.m31502d(this, lifecycleOwner2);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: i */
            public /* synthetic */ void mo17048i(LifecycleOwner lifecycleOwner2) {
                AbstractC2380a.m31501c(this, lifecycleOwner2);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: p */
            public void mo17052p(LifecycleOwner owner) {
                Intrinsics.m151744j(owner, "owner");
                AbstractC2380a.m31500b(this, owner);
                scope.m165187c();
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: q */
            public /* synthetic */ void mo17053q(LifecycleOwner lifecycleOwner2) {
                AbstractC2380a.m31503e(this, lifecycleOwner2);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: r */
            public /* synthetic */ void mo17054r(LifecycleOwner lifecycleOwner2) {
                AbstractC2380a.m31499a(this, lifecycleOwner2);
            }
        });
    }
}
