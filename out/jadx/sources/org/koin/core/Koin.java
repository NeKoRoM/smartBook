package org.koin.core;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.core.extension.ExtensionManager;
import org.koin.core.logger.EmptyLogger;
import org.koin.core.logger.Logger;
import org.koin.core.module.ModuleKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.InstanceRegistry;
import org.koin.core.registry.PropertyRegistry;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.p423mp.KoinPlatformTimeTools;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJC\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010¢\u0006\u0004\b\u0014\u0010\u0013J-\u0010\u001a\u001a\u00020\u00192\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00192\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010$\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0003R \u0010,\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010(\u0012\u0004\b+\u0010\u0003\u001a\u0004\b)\u0010*R \u00102\u001a\u00020-8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010.\u0012\u0004\b1\u0010\u0003\u001a\u0004\b/\u00100R \u00109\u001a\u0002038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00105\u0012\u0004\b8\u0010\u0003\u001a\u0004\b6\u00107R \u0010?\u001a\u00020:8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010;\u0012\u0004\b>\u0010\u0003\u001a\u0004\b<\u0010=R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u00048\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010A\u0012\u0004\bD\u0010\u0003\u001a\u0004\bB\u0010C¨\u0006E"}, m150671d2 = {"Lorg/koin/core/Koin;", "", "<init>", "()V", "Lorg/koin/core/logger/Logger;", "logger", "", "m", "(Lorg/koin/core/logger/Logger;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "clazz", "Lorg/koin/core/qualifier/Qualifier;", "qualifier", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersHolder;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "g", "", "Lorg/koin/core/scope/ScopeID;", "scopeId", "source", "Lorg/koin/core/scope/Scope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lorg/koin/core/qualifier/Qualifier;Ljava/lang/Object;)Lorg/koin/core/scope/Scope;", "i", "(Ljava/lang/String;)Lorg/koin/core/scope/Scope;", "", "Lorg/koin/core/module/Module;", "modules", "", "allowOverride", "createEagerInstances", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/List;ZZ)V", "a", "Lorg/koin/core/registry/ScopeRegistry;", "Lorg/koin/core/registry/ScopeRegistry;", "j", "()Lorg/koin/core/registry/ScopeRegistry;", "getScopeRegistry$annotations", "scopeRegistry", "Lorg/koin/core/registry/InstanceRegistry;", "Lorg/koin/core/registry/InstanceRegistry;", "e", "()Lorg/koin/core/registry/InstanceRegistry;", "getInstanceRegistry$annotations", "instanceRegistry", "Lorg/koin/core/registry/PropertyRegistry;", "c", "Lorg/koin/core/registry/PropertyRegistry;", "getPropertyRegistry", "()Lorg/koin/core/registry/PropertyRegistry;", "getPropertyRegistry$annotations", "propertyRegistry", "Lorg/koin/core/extension/ExtensionManager;", "Lorg/koin/core/extension/ExtensionManager;", "getExtensionManager", "()Lorg/koin/core/extension/ExtensionManager;", "getExtensionManager$annotations", "extensionManager", "<set-?>", "Lorg/koin/core/logger/Logger;", "f", "()Lorg/koin/core/logger/Logger;", "getLogger$annotations", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Koin {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ScopeRegistry scopeRegistry = new ScopeRegistry(this);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InstanceRegistry instanceRegistry = new InstanceRegistry(this);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PropertyRegistry propertyRegistry = new PropertyRegistry(this);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ExtensionManager extensionManager = new ExtensionManager(this);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Logger logger = new EmptyLogger();

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Scope m164975c(Koin koin, String str, Qualifier qualifier, Object obj, int i3, Object obj2) {
        if ((i3 & 4) != 0) {
            obj = null;
        }
        return koin.m164979b(str, qualifier, obj);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m164976h(Koin koin, KClass kClass, Qualifier qualifier, Function0 function0, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            qualifier = null;
        }
        if ((i3 & 4) != 0) {
            function0 = null;
        }
        return koin.m164983g(kClass, qualifier, function0);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m164977l(Koin koin, List list, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        koin.m164986k(list, z2, z3);
    }

    /* JADX INFO: renamed from: a */
    public final void m164978a() {
        this.logger.m165039a("Create eager instances ...");
        KoinPlatformTimeTools koinPlatformTimeTools = KoinPlatformTimeTools.f187485a;
        long jM165214a = koinPlatformTimeTools.m165214a();
        this.instanceRegistry.m165162b();
        double dDoubleValue = ((Number) new Pair(Unit.f175455a, Double.valueOf((koinPlatformTimeTools.m165214a() - jM165214a) / 1000000.0d)).m150682f()).doubleValue();
        this.logger.m165039a("Created eager instances in " + dDoubleValue + " ms");
    }

    /* JADX INFO: renamed from: b */
    public final Scope m164979b(String scopeId, Qualifier qualifier, Object source) {
        Intrinsics.m151744j(scopeId, "scopeId");
        Intrinsics.m151744j(qualifier, "qualifier");
        return this.scopeRegistry.m165174b(scopeId, qualifier, source);
    }

    /* JADX INFO: renamed from: d */
    public final Object m164980d(KClass clazz, Qualifier qualifier, Function0 parameters) {
        Intrinsics.m151744j(clazz, "clazz");
        return this.scopeRegistry.getRootScope().m165188e(clazz, qualifier, parameters);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final InstanceRegistry getInstanceRegistry() {
        return this.instanceRegistry;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Logger getLogger() {
        return this.logger;
    }

    /* JADX INFO: renamed from: g */
    public final Object m164983g(KClass clazz, Qualifier qualifier, Function0 parameters) {
        Intrinsics.m151744j(clazz, "clazz");
        return this.scopeRegistry.getRootScope().m165192i(clazz, qualifier, parameters);
    }

    /* JADX INFO: renamed from: i */
    public final Scope m164984i(String scopeId) {
        Intrinsics.m151744j(scopeId, "scopeId");
        return this.scopeRegistry.m165177e(scopeId);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final ScopeRegistry getScopeRegistry() {
        return this.scopeRegistry;
    }

    /* JADX INFO: renamed from: k */
    public final void m164986k(List modules, boolean allowOverride, boolean createEagerInstances) {
        Intrinsics.m151744j(modules, "modules");
        Set setM165055a = ModuleKt.m165055a(modules);
        this.instanceRegistry.m165165g(setM165055a, allowOverride);
        this.scopeRegistry.m165178g(setM165055a);
        if (createEagerInstances) {
            m164978a();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m164987m(Logger logger) {
        Intrinsics.m151744j(logger, "logger");
        this.logger = logger;
    }
}
