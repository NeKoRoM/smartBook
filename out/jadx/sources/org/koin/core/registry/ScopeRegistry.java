package org.koin.core.registry;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.Koin;
import org.koin.core.error.ScopeAlreadyCreatedException;
import org.koin.core.module.Module;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0014\u001a\u00020\u000e2\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u001fj\b\u0012\u0004\u0012\u00020\u0011` 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R$\u0010%\u001a\u0012\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\u000e0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010$R \u0010+\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b&\u0010(¨\u0006-"}, m150671d2 = {"Lorg/koin/core/registry/ScopeRegistry;", "", "Lorg/koin/core/Koin;", "_koin", "<init>", "(Lorg/koin/core/Koin;)V", "Lorg/koin/core/module/Module;", "module", "", "f", "(Lorg/koin/core/module/Module;)V", "", "Lorg/koin/core/scope/ScopeID;", "scopeId", "Lorg/koin/core/scope/Scope;", "e", "(Ljava/lang/String;)Lorg/koin/core/scope/Scope;", "Lorg/koin/core/qualifier/Qualifier;", "qualifier", "source", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lorg/koin/core/qualifier/Qualifier;Ljava/lang/Object;)Lorg/koin/core/scope/Scope;", "scope", "c", "(Lorg/koin/core/scope/Scope;)V", "", "modules", "g", "(Ljava/util/Set;)V", "a", "Lorg/koin/core/Koin;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "_scopeDefinitions", "", "Ljava/util/Map;", "_scopes", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lorg/koin/core/scope/Scope;", "()Lorg/koin/core/scope/Scope;", "getRootScope$annotations", "()V", "rootScope", "Companion", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ScopeRegistry {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final StringQualifier f187441f = QualifierKt.m165157a("_root_");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Koin _koin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HashSet _scopeDefinitions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map _scopes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Scope rootScope;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lorg/koin/core/registry/ScopeRegistry$Companion;", "", "<init>", "()V", "Lorg/koin/core/qualifier/StringQualifier;", "rootScopeQualifier", "Lorg/koin/core/qualifier/StringQualifier;", "a", "()Lorg/koin/core/qualifier/StringQualifier;", "getRootScopeQualifier$annotations", "", "ROOT_SCOPE_ID", "Ljava/lang/String;", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final StringQualifier m165179a() {
            return ScopeRegistry.f187441f;
        }
    }

    public ScopeRegistry(Koin _koin) {
        Intrinsics.m151744j(_koin, "_koin");
        this._koin = _koin;
        HashSet hashSet = new HashSet();
        this._scopeDefinitions = hashSet;
        Map mapM165221g = KoinPlatformTools.f187486a.m165221g();
        this._scopes = mapM165221g;
        Scope scope = new Scope(f187441f, "_root_", true, _koin);
        this.rootScope = scope;
        hashSet.add(scope.getScopeQualifier());
        mapM165221g.put(scope.getId(), scope);
    }

    /* JADX INFO: renamed from: f */
    private final void m165173f(Module module) {
        this._scopeDefinitions.addAll(module.getScopes());
    }

    /* JADX INFO: renamed from: b */
    public final Scope m165174b(String scopeId, Qualifier qualifier, Object source) throws ScopeAlreadyCreatedException {
        Intrinsics.m151744j(scopeId, "scopeId");
        Intrinsics.m151744j(qualifier, "qualifier");
        this._koin.getLogger().m165039a("| (+) Scope - id:'" + scopeId + "' q:'" + qualifier + '\'');
        if (!this._scopeDefinitions.contains(qualifier)) {
            this._koin.getLogger().m165039a("| Scope '" + qualifier + "' not defined. Creating it ...");
            this._scopeDefinitions.add(qualifier);
        }
        if (this._scopes.containsKey(scopeId)) {
            throw new ScopeAlreadyCreatedException("Scope with id '" + scopeId + "' is already created");
        }
        Scope scope = new Scope(qualifier, scopeId, false, this._koin, 4, null);
        if (source != null) {
            this._koin.getLogger().m165039a("|- Scope source set id:'" + scopeId + "' -> " + source);
            scope.m165198r(source);
        }
        scope.m165196n(this.rootScope);
        this._scopes.put(scopeId, scope);
        return scope;
    }

    /* JADX INFO: renamed from: c */
    public final void m165175c(Scope scope) {
        Intrinsics.m151744j(scope, "scope");
        this._koin.getInstanceRegistry().m165163d(scope);
        this._scopes.remove(scope.getId());
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Scope getRootScope() {
        return this.rootScope;
    }

    /* JADX INFO: renamed from: e */
    public final Scope m165177e(String scopeId) {
        Intrinsics.m151744j(scopeId, "scopeId");
        return (Scope) this._scopes.get(scopeId);
    }

    /* JADX INFO: renamed from: g */
    public final void m165178g(Set modules) {
        Intrinsics.m151744j(modules, "modules");
        Iterator it = modules.iterator();
        while (it.hasNext()) {
            m165173f((Module) it.next());
        }
    }
}
