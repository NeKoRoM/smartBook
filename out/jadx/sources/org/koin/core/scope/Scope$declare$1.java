package org.koin.core.scope;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.BeanDefinitionKt;
import org.koin.core.definition.Kind;
import org.koin.core.instance.ScopedInstanceFactory;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.InstanceRegistry;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\n¢\u0006\u0002\b\u0003"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "invoke"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 176)
@SourceDebugExtension
public final class Scope$declare$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Scope f187456g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Object f187457h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Qualifier f187458i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ List f187459j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ boolean f187460k;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168759invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168759invoke() {
        InstanceRegistry instanceRegistry = this.f187456g.get_koin().getInstanceRegistry();
        final Object obj = this.f187457h;
        Qualifier qualifier = this.f187458i;
        List list = this.f187459j;
        boolean z2 = this.f187460k;
        Qualifier scopeQualifier = this.f187456g.getScopeQualifier();
        String id = this.f187456g.getId();
        Kind kind = Kind.Scoped;
        Intrinsics.m151749o();
        Function2<Scope, ParametersHolder, Object> function2 = new Function2<Scope, ParametersHolder, Object>() { // from class: org.koin.core.scope.Scope$declare$1$invoke$$inlined$declareScopedInstance$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Scope _createDefinition, ParametersHolder it) {
                Intrinsics.m151744j(_createDefinition, "$this$_createDefinition");
                Intrinsics.m151744j(it, "it");
                return obj;
            }
        };
        Intrinsics.m151750p(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        BeanDefinition beanDefinition = new BeanDefinition(scopeQualifier, Reflection.m151767b(Object.class), qualifier, function2, kind, list);
        String strM165016a = BeanDefinitionKt.m165016a(beanDefinition.getPrimaryType(), beanDefinition.getQualifier(), beanDefinition.getScopeQualifier());
        Object obj2 = instanceRegistry.get_instances().get(strM165016a);
        ScopedInstanceFactory scopedInstanceFactory = obj2 instanceof ScopedInstanceFactory ? (ScopedInstanceFactory) obj2 : null;
        if (scopedInstanceFactory != null) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Any");
            scopedInstanceFactory.m165034g(id, obj);
            return;
        }
        ScopedInstanceFactory scopedInstanceFactory2 = new ScopedInstanceFactory(beanDefinition);
        InstanceRegistry.m165161k(instanceRegistry, z2, strM165016a, scopedInstanceFactory2, false, 8, null);
        Iterator it = beanDefinition.getSecondaryTypes().iterator();
        while (it.hasNext()) {
            InstanceRegistry.m165161k(instanceRegistry, z2, BeanDefinitionKt.m165016a((KClass) it.next(), beanDefinition.getQualifier(), beanDefinition.getScopeQualifier()), scopedInstanceFactory2, false, 8, null);
        }
    }
}
