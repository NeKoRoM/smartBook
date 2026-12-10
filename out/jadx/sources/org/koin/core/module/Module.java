package org.koin.core.module;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.BeanDefinitionKt;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes10.dex */
@KoinDslMarker
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\b2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010$\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#RZ\u0010-\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0%j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b`&2\u001e\u0010'\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0%j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b`&8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b\u001a\u0010*\"\u0004\b+\u0010,RL\u00104\u001a.\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060.j\u0016\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006`/8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b3\u0010\u001f\u001a\u0004\b(\u00102R0\u00107\u001a\u0012\u0012\u0004\u0012\u0002050%j\b\u0012\u0004\u0012\u000205`&8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010)\u0012\u0004\b6\u0010\u001f\u001a\u0004\b0\u0010*R&\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0000088\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00109\u0012\u0004\b;\u0010\u001f\u001a\u0004\b \u0010:¨\u0006="}, m150671d2 = {"Lorg/koin/core/module/Module;", "", "", "_createdAtStart", "<init>", "(Z)V", "Lorg/koin/core/instance/InstanceFactory;", "instanceFactory", "", "f", "(Lorg/koin/core/instance/InstanceFactory;)V", "Lorg/koin/core/instance/SingleInstanceFactory;", "g", "(Lorg/koin/core/instance/SingleInstanceFactory;)V", "", "Lorg/koin/core/definition/IndexKey;", "mapping", "factory", "h", "(Ljava/lang/String;Lorg/koin/core/instance/InstanceFactory;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "e", "()Z", "get_createdAtStart$annotations", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "<set-?>", "c", "Ljava/util/HashSet;", "()Ljava/util/HashSet;", "setEagerInstances$koin_core", "(Ljava/util/HashSet;)V", "eagerInstances", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "getMappings$annotations", "mappings", "Lorg/koin/core/qualifier/Qualifier;", "getScopes$annotations", "scopes", "", "Ljava/util/List;", "()Ljava/util/List;", "getIncludedModules$annotations", "includedModules", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Module {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean _createdAtStart;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String id = KoinPlatformTools.f187486a.m165218d();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private HashSet eagerInstances = new HashSet();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final HashMap mappings = new HashMap();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final HashSet scopes = new HashSet();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List includedModules = new ArrayList();

    public Module(boolean z2) {
        this._createdAtStart = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final HashSet getEagerInstances() {
        return this.eagerInstances;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getIncludedModules() {
        return this.includedModules;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final HashMap getMappings() {
        return this.mappings;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final HashSet getScopes() {
        return this.scopes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean get_createdAtStart() {
        return this._createdAtStart;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && Module.class == other.getClass() && Intrinsics.m151739e(this.id, ((Module) other).id);
    }

    /* JADX INFO: renamed from: f */
    public final void m165052f(InstanceFactory instanceFactory) {
        Intrinsics.m151744j(instanceFactory, "instanceFactory");
        BeanDefinition beanDefinition = instanceFactory.getBeanDefinition();
        m165054h(BeanDefinitionKt.m165016a(beanDefinition.getPrimaryType(), beanDefinition.getQualifier(), beanDefinition.getScopeQualifier()), instanceFactory);
    }

    /* JADX INFO: renamed from: g */
    public final void m165053g(SingleInstanceFactory instanceFactory) {
        Intrinsics.m151744j(instanceFactory, "instanceFactory");
        this.eagerInstances.add(instanceFactory);
    }

    /* JADX INFO: renamed from: h */
    public final void m165054h(String mapping, InstanceFactory factory) {
        Intrinsics.m151744j(mapping, "mapping");
        Intrinsics.m151744j(factory, "factory");
        this.mappings.put(mapping, factory);
    }

    public int hashCode() {
        return this.id.hashCode();
    }
}
