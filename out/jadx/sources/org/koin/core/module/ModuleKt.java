package org.koin.core.module;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.instance.InstanceFactory;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lorg/koin/core/instance/InstanceFactory;", "factory", "", "Lorg/koin/core/definition/IndexKey;", "mapping", "", "c", "(Lorg/koin/core/instance/InstanceFactory;Ljava/lang/String;)V", "", "Lorg/koin/core/module/Module;", "modules", "", "a", "(Ljava/util/List;)Ljava/util/Set;", "koin-core"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ModuleKt {
    /* JADX INFO: renamed from: a */
    public static final Set m165055a(List modules) {
        Intrinsics.m151744j(modules, "modules");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m165056b(modules, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    private static final void m165056b(List list, Set set) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Module module = (Module) it.next();
            set.add(module);
            m165056b(module.getIncludedModules(), set);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m165057c(InstanceFactory factory, String mapping) {
        Intrinsics.m151744j(factory, "factory");
        Intrinsics.m151744j(mapping, "mapping");
        throw new DefinitionOverrideException("Already existing definition for " + factory.getBeanDefinition() + " at " + mapping);
    }
}
