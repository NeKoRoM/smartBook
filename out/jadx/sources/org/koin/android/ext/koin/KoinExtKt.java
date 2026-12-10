package org.koin.android.ext.koin;

import android.app.Application;
import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.logger.Level;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.DefinitionBindingKt;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lorg/koin/core/KoinApplication;", "Landroid/content/Context;", "androidContext", "a", "(Lorg/koin/core/KoinApplication;Landroid/content/Context;)Lorg/koin/core/KoinApplication;", "koin-android_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KoinExtKt {
    /* JADX INFO: renamed from: a */
    public static final KoinApplication m164804a(KoinApplication koinApplication, final Context androidContext) {
        Intrinsics.m151744j(koinApplication, "<this>");
        Intrinsics.m151744j(androidContext, "androidContext");
        if (koinApplication.getKoin().getLogger().m165043f(Level.INFO)) {
            koinApplication.getKoin().getLogger().m165042e("[init] declare Android Context");
        }
        if (androidContext instanceof Application) {
            Koin.m164977l(koinApplication.getKoin(), CollectionsKt.m151033e(ModuleDSLKt.m165203b(false, new Function1<Module, Unit>() { // from class: org.koin.android.ext.koin.KoinExtKt$androidContext$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m164805b(Module module) {
                    Intrinsics.m151744j(module, "$this$module");
                    final Context context = androidContext;
                    Function2<Scope, ParametersHolder, Application> function2 = new Function2<Scope, ParametersHolder, Application>() { // from class: org.koin.android.ext.koin.KoinExtKt$androidContext$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Application invoke(Scope single, ParametersHolder it) {
                            Intrinsics.m151744j(single, "$this$single");
                            Intrinsics.m151744j(it, "it");
                            return (Application) context;
                        }
                    };
                    SingleInstanceFactory singleInstanceFactory = new SingleInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.m165179a(), Reflection.m151767b(Application.class), null, function2, Kind.Singleton, CollectionsKt.m151042n()));
                    module.m165052f(singleInstanceFactory);
                    if (module.get_createdAtStart()) {
                        module.m165053g(singleInstanceFactory);
                    }
                    DefinitionBindingKt.m165201a(new KoinDefinition(module, singleInstanceFactory), Reflection.m151767b(Context.class));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m164805b((Module) obj);
                    return Unit.f175455a;
                }
            }, 1, null)), false, false, 6, null);
        } else {
            Koin.m164977l(koinApplication.getKoin(), CollectionsKt.m151033e(ModuleDSLKt.m165203b(false, new Function1<Module, Unit>() { // from class: org.koin.android.ext.koin.KoinExtKt$androidContext$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m164807b(Module module) {
                    Intrinsics.m151744j(module, "$this$module");
                    final Context context = androidContext;
                    Function2<Scope, ParametersHolder, Context> function2 = new Function2<Scope, ParametersHolder, Context>() { // from class: org.koin.android.ext.koin.KoinExtKt$androidContext$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Context invoke(Scope single, ParametersHolder it) {
                            Intrinsics.m151744j(single, "$this$single");
                            Intrinsics.m151744j(it, "it");
                            return context;
                        }
                    };
                    SingleInstanceFactory singleInstanceFactory = new SingleInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.m165179a(), Reflection.m151767b(Context.class), null, function2, Kind.Singleton, CollectionsKt.m151042n()));
                    module.m165052f(singleInstanceFactory);
                    if (module.get_createdAtStart()) {
                        module.m165053g(singleInstanceFactory);
                    }
                    new KoinDefinition(module, singleInstanceFactory);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m164807b((Module) obj);
                    return Unit.f175455a;
                }
            }, 1, null)), false, false, 6, null);
        }
        return koinApplication;
    }
}
