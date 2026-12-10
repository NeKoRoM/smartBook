package org.koin.core.registry;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.C13748d;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.core.Koin;
import org.koin.core.definition.BeanDefinitionKt;
import org.koin.core.instance.InstanceContext;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.ScopedInstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.module.ModuleKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\b2\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010 \u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b \u0010!J3\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020$H\u0000¢\u0006\u0004\b'\u0010(J=\u0010,\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010)2\b\u0010%\u001a\u0004\u0018\u00010$2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\"2\u0006\u0010&\u001a\u00020$2\u0006\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b0\u00101J\r\u00103\u001a\u000202¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b6\u00107R(\u0010:\u001a\u0016\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00109R8\u0010>\u001a&\u0012\u0004\u0012\u000202\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100;j\u0012\u0012\u0004\u0012\u000202\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010`<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010=R%\u0010\u0011\u001a\u0016\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0?8F¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006B"}, m150671d2 = {"Lorg/koin/core/registry/InstanceRegistry;", "", "Lorg/koin/core/Koin;", "_koin", "<init>", "(Lorg/koin/core/Koin;)V", "Lorg/koin/core/module/Module;", "module", "", "a", "(Lorg/koin/core/module/Module;)V", "", "allowOverride", "f", "(Lorg/koin/core/module/Module;Z)V", "", "Lorg/koin/core/instance/SingleInstanceFactory;", C13748d.f101437j, "c", "(Ljava/util/Collection;)V", "", "modules", "g", "(Ljava/util/Set;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "", "Lorg/koin/core/definition/IndexKey;", "mapping", "Lorg/koin/core/instance/InstanceFactory;", "factory", "logWarning", "j", "(ZLjava/lang/String;Lorg/koin/core/instance/InstanceFactory;Z)V", "Lkotlin/reflect/KClass;", "clazz", "Lorg/koin/core/qualifier/Qualifier;", "qualifier", "scopeQualifier", "h", "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lorg/koin/core/qualifier/Qualifier;)Lorg/koin/core/instance/InstanceFactory;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/koin/core/instance/InstanceContext;", "instanceContext", "i", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "Lorg/koin/core/scope/Scope;", "scope", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lorg/koin/core/scope/Scope;)V", "", "l", "()I", "Lorg/koin/core/Koin;", "get_koin", "()Lorg/koin/core/Koin;", "", "Ljava/util/Map;", "_instances", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "eagerInstances", "", "e", "()Ljava/util/Map;", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InstanceRegistry {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Koin _koin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map _instances;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final HashMap eagerInstances;

    public InstanceRegistry(Koin _koin) {
        Intrinsics.m151744j(_koin, "_koin");
        this._koin = _koin;
        this._instances = KoinPlatformTools.f187486a.m165221g();
        this.eagerInstances = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    private final void m165158a(Module module) {
        for (SingleInstanceFactory singleInstanceFactory : module.getEagerInstances()) {
            this.eagerInstances.put(Integer.valueOf(singleInstanceFactory.hashCode()), singleInstanceFactory);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m165159c(Collection instances) {
        InstanceContext instanceContext = new InstanceContext(this._koin.getLogger(), this._koin.getScopeRegistry().getRootScope(), null, 4, null);
        Iterator it = instances.iterator();
        while (it.hasNext()) {
            ((SingleInstanceFactory) it.next()).mo165021b(instanceContext);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m165160f(Module module, boolean allowOverride) {
        for (Map.Entry entry : module.getMappings().entrySet()) {
            m165161k(this, allowOverride, (String) entry.getKey(), (InstanceFactory) entry.getValue(), false, 8, null);
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m165161k(InstanceRegistry instanceRegistry, boolean z2, String str, InstanceFactory instanceFactory, boolean z3, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z3 = true;
        }
        instanceRegistry.m165168j(z2, str, instanceFactory, z3);
    }

    /* JADX INFO: renamed from: b */
    public final void m165162b() {
        Collection collectionValues = this.eagerInstances.values();
        Intrinsics.m151743i(collectionValues, "<get-values>(...)");
        SingleInstanceFactory[] singleInstanceFactoryArr = (SingleInstanceFactory[]) collectionValues.toArray(new SingleInstanceFactory[0]);
        ArrayList arrayListH = CollectionsKt.m151036h(Arrays.copyOf(singleInstanceFactoryArr, singleInstanceFactoryArr.length));
        this.eagerInstances.clear();
        m165159c(arrayListH);
    }

    /* JADX INFO: renamed from: d */
    public final void m165163d(Scope scope) {
        Intrinsics.m151744j(scope, "scope");
        Collection collectionValues = this._instances.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof ScopedInstanceFactory) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ScopedInstanceFactory) it.next()).m165032e(scope);
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Map get_instances() {
        return this._instances;
    }

    /* JADX INFO: renamed from: g */
    public final void m165165g(Set modules, boolean allowOverride) {
        Intrinsics.m151744j(modules, "modules");
        Iterator it = modules.iterator();
        while (it.hasNext()) {
            Module module = (Module) it.next();
            m165160f(module, allowOverride);
            m165158a(module);
        }
    }

    /* JADX INFO: renamed from: h */
    public final InstanceFactory m165166h(KClass clazz, Qualifier qualifier, Qualifier scopeQualifier) {
        Intrinsics.m151744j(clazz, "clazz");
        Intrinsics.m151744j(scopeQualifier, "scopeQualifier");
        return (InstanceFactory) this._instances.get(BeanDefinitionKt.m165016a(clazz, qualifier, scopeQualifier));
    }

    /* JADX INFO: renamed from: i */
    public final Object m165167i(Qualifier qualifier, KClass clazz, Qualifier scopeQualifier, InstanceContext instanceContext) {
        Intrinsics.m151744j(clazz, "clazz");
        Intrinsics.m151744j(scopeQualifier, "scopeQualifier");
        Intrinsics.m151744j(instanceContext, "instanceContext");
        InstanceFactory instanceFactoryM165166h = m165166h(clazz, qualifier, scopeQualifier);
        Object objMo165021b = instanceFactoryM165166h != null ? instanceFactoryM165166h.mo165021b(instanceContext) : null;
        if (objMo165021b == null) {
            return null;
        }
        return objMo165021b;
    }

    /* JADX INFO: renamed from: j */
    public final void m165168j(boolean allowOverride, String mapping, InstanceFactory factory, boolean logWarning) {
        Intrinsics.m151744j(mapping, "mapping");
        Intrinsics.m151744j(factory, "factory");
        if (this._instances.containsKey(mapping)) {
            if (!allowOverride) {
                ModuleKt.m165057c(factory, mapping);
            } else if (logWarning) {
                this._koin.getLogger().m165046i("(+) override index '" + mapping + "' -> '" + factory.getBeanDefinition() + '\'');
            }
        }
        this._koin.getLogger().m165039a("(+) index '" + mapping + "' -> '" + factory.getBeanDefinition() + '\'');
        this._instances.put(mapping, factory);
    }

    /* JADX INFO: renamed from: l */
    public final int m165169l() {
        return this._instances.size();
    }
}
