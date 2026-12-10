package org.koin.core.scope;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.core.Koin;
import org.koin.core.error.ClosedScopeException;
import org.koin.core.error.NoBeanDefFoundException;
import org.koin.core.instance.InstanceContext;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.module.KoinDslMarker;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.ext.KClassExtKt;
import org.koin.p423mp.KoinPlatformTimeTools;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes13.dex */
@KoinDslMarker
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJA\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\u0004\u0018\u0001`\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JN\u0010\u001a\u001a\u0004\b\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\u0004\u0018\u0001`\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000e2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\u0004\u0018\u0001`\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\u00020\u001f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J!\u0010'\u001a\u00020&2\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000$\"\u00020\u0000¢\u0006\u0004\b'\u0010(JE\u0010)\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000e2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b)\u0010\u001eJC\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b*\u0010\u001eJ\u0015\u0010-\u001a\u00020&2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020&¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u00102R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u00102R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u0010:\u001a\u0004\b\t\u0010#R \u0010\u000b\u001a\u00020\n8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010;\u0012\u0004\b>\u00100\u001a\u0004\b<\u0010=R$\u0010B\u001a\u0012\u0012\u0004\u0012\u00020\u00000?j\b\u0012\u0004\u0012\u00020\u0000`@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010AR*\u0010J\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bC\u0010D\u0012\u0004\bI\u00100\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010K\u001a\u0012\u0012\u0004\u0012\u00020+0?j\b\u0012\u0004\u0012\u00020+`@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010AR<\u0010T\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130M0Lj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130M`N8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bO\u0010P\u0012\u0004\bS\u00100\u001a\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010:R\u0011\u0010V\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bC\u0010#R\u0011\u0010Y\u001a\u00020W8F¢\u0006\u0006\u001a\u0004\bO\u0010X\u0082\u0002\u0004\n\u0002\b9¨\u0006Z"}, m150671d2 = {"Lorg/koin/core/scope/Scope;", "", "Lorg/koin/mp/Lockable;", "Lorg/koin/core/qualifier/Qualifier;", "scopeQualifier", "", "Lorg/koin/core/scope/ScopeID;", "id", "", "isRoot", "Lorg/koin/core/Koin;", "_koin", "<init>", "(Lorg/koin/core/qualifier/Qualifier;Ljava/lang/String;ZLorg/koin/core/Koin;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "qualifier", "Lkotlin/reflect/KClass;", "clazz", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersHolder;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameterDef", TtmlNode.TAG_P, "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lorg/koin/core/instance/InstanceContext;", "instanceContext", CampaignEx.JSON_KEY_AD_Q, "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;Lorg/koin/core/instance/InstanceContext;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "parameters", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "s", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;)Ljava/lang/Void;", "m", "()Z", "", "scopes", "", C13832nb.f102296q, "([Lorg/koin/core/scope/Scope;)V", "i", "e", "Lorg/koin/core/scope/ScopeCallback;", "callback", "o", "(Lorg/koin/core/scope/ScopeCallback;)V", "c", "()V", "toString", "()Ljava/lang/String;", "a", "Lorg/koin/core/qualifier/Qualifier;", CampaignEx.JSON_KEY_AD_K, "()Lorg/koin/core/qualifier/Qualifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "g", "Z", "Lorg/koin/core/Koin;", "l", "()Lorg/koin/core/Koin;", "get_koin$annotations", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "linkedScopes", "f", "Ljava/lang/Object;", "get_source", "()Ljava/lang/Object;", "r", "(Ljava/lang/Object;)V", "get_source$annotations", "_source", "_callbacks", "Ljava/lang/ThreadLocal;", "Lkotlin/collections/ArrayDeque;", "Lorg/koin/mp/ThreadLocal;", "h", "Ljava/lang/ThreadLocal;", "get_parameterStackLocal", "()Ljava/lang/ThreadLocal;", "get_parameterStackLocal$annotations", "_parameterStackLocal", "_closed", "closed", "Lorg/koin/core/logger/Logger;", "()Lorg/koin/core/logger/Logger;", "logger", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Scope {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Qualifier scopeQualifier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean isRoot;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Koin _koin;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ArrayList linkedScopes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Object _source;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ArrayList _callbacks;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ThreadLocal _parameterStackLocal;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean _closed;

    public Scope(Qualifier scopeQualifier, String id, boolean z2, Koin _koin) {
        Intrinsics.m151744j(scopeQualifier, "scopeQualifier");
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(_koin, "_koin");
        this.scopeQualifier = scopeQualifier;
        this.id = id;
        this.isRoot = z2;
        this._koin = _koin;
        this.linkedScopes = new ArrayList();
        this._callbacks = new ArrayList();
        this._parameterStackLocal = new ThreadLocal();
    }

    public /* synthetic */ Scope(Qualifier qualifier, String str, boolean z2, Koin koin, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(qualifier, str, (i3 & 4) != 0 ? false : z2, koin);
    }

    /* JADX INFO: renamed from: d */
    private final Object m165182d(KClass clazz, Qualifier qualifier, Function0 parameters) {
        Iterator it = this.linkedScopes.iterator();
        Object objM165192i = null;
        while (it.hasNext() && (objM165192i = ((Scope) it.next()).m165192i(clazz, qualifier, parameters)) == null) {
        }
        return objM165192i;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object m165183j(Scope scope, KClass kClass, Qualifier qualifier, Function0 function0, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            qualifier = null;
        }
        if ((i3 & 4) != 0) {
            function0 = null;
        }
        return scope.m165192i(kClass, qualifier, function0);
    }

    /* JADX INFO: renamed from: p */
    private final Object m165184p(Qualifier qualifier, KClass clazz, Function0 parameterDef) throws ClosedScopeException, NoBeanDefFoundException {
        if (this._closed) {
            throw new ClosedScopeException("Scope '" + this.id + "' is closed");
        }
        ArrayDeque arrayDeque = null;
        final ParametersHolder parametersHolder = parameterDef != null ? (ParametersHolder) parameterDef.invoke() : null;
        if (parametersHolder != null) {
            this._koin.getLogger().m165045h(Level.DEBUG, new Function0<String>() { // from class: org.koin.core.scope.Scope$resolveInstance$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "| >> parameters " + parametersHolder + ' ';
                }
            });
            arrayDeque = (ArrayDeque) this._parameterStackLocal.get();
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                this._parameterStackLocal.set(arrayDeque);
            }
            arrayDeque.addFirst(parametersHolder);
        }
        Object objM165185q = m165185q(qualifier, clazz, new InstanceContext(this._koin.getLogger(), this, parametersHolder), parameterDef);
        if (arrayDeque != null) {
            this._koin.getLogger().m165039a("| << parameters");
            arrayDeque.m150839y();
        }
        return objM165185q;
    }

    /* JADX INFO: renamed from: q */
    private final Object m165185q(Qualifier qualifier, KClass clazz, InstanceContext instanceContext, Function0 parameterDef) throws NoBeanDefFoundException {
        Object obj;
        ParametersHolder parametersHolder;
        Object objM165167i = this._koin.getInstanceRegistry().m165167i(qualifier, clazz, this.scopeQualifier, instanceContext);
        if (objM165167i == null) {
            this._koin.getLogger().m165039a("|- ? t:'" + KClassExtKt.m165208a(clazz) + "' - q:'" + qualifier + "' look in injected parameters");
            ArrayDeque arrayDeque = (ArrayDeque) this._parameterStackLocal.get();
            Object obj2 = null;
            objM165167i = (arrayDeque == null || (parametersHolder = (ParametersHolder) arrayDeque.m150837m()) == null) ? null : parametersHolder.mo164973e(clazz);
            if (objM165167i == null) {
                if (!this.isRoot) {
                    this._koin.getLogger().m165039a("|- ? t:'" + KClassExtKt.m165208a(clazz) + "' - q:'" + qualifier + "' look at scope source");
                    Object obj3 = this._source;
                    if (obj3 != null && clazz.mo151713G(obj3) && qualifier == null && (obj = this._source) != null) {
                        obj2 = obj;
                    }
                }
                objM165167i = obj2;
                if (objM165167i == null) {
                    this._koin.getLogger().m165039a("|- ? t:'" + KClassExtKt.m165208a(clazz) + "' - q:'" + qualifier + "' look in other scopes");
                    objM165167i = m165182d(clazz, qualifier, parameterDef);
                    if (objM165167i == null) {
                        if (parameterDef != null) {
                            this._parameterStackLocal.remove();
                            this._koin.getLogger().m165039a("|- << parameters");
                        }
                        m165186s(qualifier, clazz);
                        throw new KotlinNothingValueException();
                    }
                }
            }
        }
        return objM165167i;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    /* JADX INFO: renamed from: s */
    private final Void m165186s(Qualifier qualifier, KClass clazz) throws NoBeanDefFoundException {
        String str;
        if (qualifier != null) {
            str = " and qualifier '" + qualifier + '\'';
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        throw new NoBeanDefFoundException("No definition found for type '" + KClassExtKt.m165208a(clazz) + '\'' + str + ". Check your Modules configuration and add missing type and/or qualifier!");
    }

    /* JADX INFO: renamed from: c */
    public final void m165187c() {
        KoinPlatformTools.f187486a.m165222h(this, new Function0<Unit>() { // from class: org.koin.core.scope.Scope$close$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168758invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168758invoke() {
                this.f187455g.get_koin().getLogger().m165039a("|- (-) Scope - id:'" + this.f187455g.getId() + '\'');
                ArrayList arrayList = this.f187455g._callbacks;
                Scope scope = this.f187455g;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ScopeCallback) it.next()).mo164880a(scope);
                }
                this.f187455g._callbacks.clear();
                this.f187455g.m165198r(null);
                this.f187455g._closed = true;
                this.f187455g.get_koin().getScopeRegistry().m165175c(this.f187455g);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002f  */
    /* JADX INFO: renamed from: e */
    public final Object m165188e(KClass clazz, Qualifier qualifier, Function0 parameters) throws ClosedScopeException, NoBeanDefFoundException {
        String str;
        Intrinsics.m151744j(clazz, "clazz");
        Logger logger = this._koin.getLogger();
        Level level = Level.DEBUG;
        if (!logger.m165043f(level)) {
            return m165184p(qualifier, clazz, parameters);
        }
        String str2 = "";
        if (qualifier != null) {
            str = " with qualifier '" + qualifier + '\'';
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        if (!this.isRoot) {
            str2 = "- scope:'" + this.id;
        }
        this._koin.getLogger().mo164810b(level, "|- '" + KClassExtKt.m165208a(clazz) + '\'' + str + ' ' + str2 + "...");
        KoinPlatformTimeTools koinPlatformTimeTools = KoinPlatformTimeTools.f187485a;
        long jM165214a = koinPlatformTimeTools.m165214a();
        Object objM165184p = m165184p(qualifier, clazz, parameters);
        double dM165214a = ((double) (koinPlatformTimeTools.m165214a() - jM165214a)) / 1000000.0d;
        this._koin.getLogger().mo164810b(level, "|- '" + KClassExtKt.m165208a(clazz) + "' in " + dM165214a + " ms");
        return objM165184p;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean get_closed() {
        return this._closed;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: h */
    public final Logger m165191h() {
        return this._koin.getLogger();
    }

    /* JADX INFO: renamed from: i */
    public final Object m165192i(KClass clazz, Qualifier qualifier, Function0 parameters) {
        Intrinsics.m151744j(clazz, "clazz");
        try {
            return m165188e(clazz, qualifier, parameters);
        } catch (ClosedScopeException unused) {
            this._koin.getLogger().m165039a("* Scope closed - no instance found for " + KClassExtKt.m165208a(clazz) + " on scope " + this);
            return null;
        } catch (NoBeanDefFoundException unused2) {
            this._koin.getLogger().m165039a("* No instance found for type '" + KClassExtKt.m165208a(clazz) + "' on scope '" + this + '\'');
            return null;
        }
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Qualifier getScopeQualifier() {
        return this.scopeQualifier;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Koin get_koin() {
        return this._koin;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m165195m() {
        return !get_closed();
    }

    /* JADX INFO: renamed from: n */
    public final void m165196n(Scope... scopes) {
        Intrinsics.m151744j(scopes, "scopes");
        if (this.isRoot) {
            throw new IllegalStateException("Can't add scope link to a root scope");
        }
        CollectionsKt.m151062G(this.linkedScopes, scopes);
    }

    /* JADX INFO: renamed from: o */
    public final void m165197o(ScopeCallback callback) {
        Intrinsics.m151744j(callback, "callback");
        this._callbacks.add(callback);
    }

    /* JADX INFO: renamed from: r */
    public final void m165198r(Object obj) {
        this._source = obj;
    }

    public String toString() {
        return "['" + this.id + "']";
    }
}
