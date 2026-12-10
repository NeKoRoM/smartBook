package ru.yoomoney.sdk.auth.api.p437di;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentFactory;
import com.unity3d.services.UnityAdsConstants;
import java.util.Map;
import java.util.Set;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.p437di.account.AccountEntryActivityComponent;
import ru.yoomoney.sdk.auth.api.p437di.auth.AuthEntryActivityComponent;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B[\u0012\u001c\u0010\u0002\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00040\b\u0012 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\fH\u0002J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002J*\u0010\u0017\u001a\u00020\r2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0002R$\u0010\u0002\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00040\bX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/di/ActivityFragmentFactory;", "Landroidx/fragment/app/FragmentFactory;", "fragments", "", "Ljava/lang/Class;", "Ljavax/inject/Provider;", "Landroidx/fragment/app/Fragment;", "ignoreWarningFor", "", "log", "Lkotlin/Function3;", "", "", "", "(Ljava/util/Map;Ljava/util/Set;Lkotlin/jvm/functions/Function3;)V", "instantiate", "classLoader", "Ljava/lang/ClassLoader;", "className", "logClasNotFound", "e", "logFragmentNotProvided", "logProviderNotFound", "logWarning", "fragmentProvider", "fragment", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ActivityFragmentFactory extends FragmentFactory {

    @NotNull
    private final Map<Class<?>, Provider<Fragment>> fragments;

    @NotNull
    private final Set<Class<? extends Fragment>> ignoreWarningFor;

    @NotNull
    private final Function3<String, String, Throwable, Unit> log;

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityFragmentFactory(@NotNull Map<Class<?>, ? extends Provider<Fragment>> fragments, @NotNull Set<? extends Class<? extends Fragment>> ignoreWarningFor, @NotNull Function3<? super String, ? super String, ? super Throwable, Unit> log) {
        Intrinsics.m151744j(fragments, "fragments");
        Intrinsics.m151744j(ignoreWarningFor, "ignoreWarningFor");
        Intrinsics.m151744j(log, "log");
        this.fragments = fragments;
        this.ignoreWarningFor = ignoreWarningFor;
        this.log = log;
    }

    private final void logClasNotFound(String className, Throwable e3) {
        Function3<String, String, Throwable, Unit> function3 = this.log;
        String name = ActivityFragmentFactory.class.getName();
        Intrinsics.m151743i(name, "javaClass.name");
        function3.invoke(name, "Class for fragment " + className + " not found in classloader", e3);
    }

    private final void logFragmentNotProvided(String className) {
        Function3<String, String, Throwable, Unit> function3 = this.log;
        String name = ActivityFragmentFactory.class.getName();
        Intrinsics.m151743i(name, "javaClass.name");
        function3.invoke(name, "Provider for fragment " + className + " return null, something unexpected happens", null);
    }

    private final void logProviderNotFound(String className) {
        Function3<String, String, Throwable, Unit> function3 = this.log;
        String name = ActivityFragmentFactory.class.getName();
        Intrinsics.m151743i(name, "javaClass.name");
        function3.invoke(name, StringsKt.m157939f("\n        Provider for fragment " + className + " not found, you may forget one of those things:\n            - create module or method with: @[Provides IntoMap ClassKey(" + className + "::class)]\n            - add your module to " + Reflection.m151767b(AuthEntryActivityComponent.class).mo151720u() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + Reflection.m151767b(AccountEntryActivityComponent.class).mo151720u() + "\n            - add your fragment class to " + Reflection.m151767b(ActivityFragmentFactory.class).mo151720u() + ".ignoreWarningFor\n        "), null);
    }

    private final void logWarning(Provider<Fragment> fragmentProvider, String className, Fragment fragment) {
        if (fragmentProvider == null) {
            logProviderNotFound(className);
        } else if (fragment == null) {
            logFragmentNotProvided(className);
        }
    }

    @Override // androidx.fragment.app.FragmentFactory
    @NotNull
    public Fragment instantiate(@NotNull ClassLoader classLoader, @NotNull String className) {
        Object objM150685b;
        Object objM150685b2;
        Fragment fragmentInstantiate;
        Intrinsics.m151744j(classLoader, "classLoader");
        Intrinsics.m151744j(className, "className");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Class.forName(className, true, classLoader));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150691i(objM150685b)) {
            try {
                Class cls = (Class) objM150685b;
                if (cls == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                objM150685b2 = Result.m150685b(cls);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM150685b = ResultKt.m150694a(th2);
                objM150685b2 = Result.m150685b(objM150685b);
            }
        } else {
            objM150685b2 = Result.m150685b(objM150685b);
        }
        Throwable thM150688e = Result.m150688e(objM150685b2);
        if (thM150688e != null) {
            logClasNotFound(className, thM150688e);
        }
        if (Result.m150688e(objM150685b2) == null) {
            Class cls2 = (Class) objM150685b2;
            Provider<Fragment> provider = this.fragments.get(cls2);
            fragmentInstantiate = provider != null ? (Fragment) provider.get() : null;
            if (!CollectionsKt.m151126j0(this.ignoreWarningFor, cls2)) {
                logWarning(provider, className, fragmentInstantiate);
            }
            if (fragmentInstantiate == null) {
                fragmentInstantiate = super.instantiate(classLoader, className);
                Intrinsics.m151743i(fragmentInstantiate, "super.instantiate(classLoader, className)");
            }
        } else {
            fragmentInstantiate = super.instantiate(classLoader, className);
        }
        Intrinsics.m151743i(fragmentInstantiate, "runCatching { Class.forN…lassName) }\n            )");
        return fragmentInstantiate;
    }
}
