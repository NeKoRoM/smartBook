package org.koin.core.definition;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.core.module.KoinDslMarker;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.ext.KClassExtKt;

/* JADX INFO: loaded from: classes10.dex */
@KoinDslMarker
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bl\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012'\u0010\r\u001a#\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\bj\b\u0012\u0004\u0012\u00028\u0000`\u000b¢\u0006\u0002\b\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0012\b\u0002\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010(R8\u0010\r\u001a#\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\bj\b\u0012\u0004\u0012\u00028\u0000`\u000b¢\u0006\u0002\b\f8\u0006¢\u0006\f\n\u0004\b&\u0010)\u001a\u0004\b\"\u0010*R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b \u0010+\u001a\u0004\b,\u0010-R,\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b.\u00100\"\u0004\b1\u00102R(\u00108\u001a\b\u0012\u0004\u0012\u00028\u0000038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00104\u001a\u0004\b\u001e\u00105\"\u0004\b6\u00107¨\u00069"}, m150671d2 = {"Lorg/koin/core/definition/BeanDefinition;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lorg/koin/core/qualifier/Qualifier;", "scopeQualifier", "Lkotlin/reflect/KClass;", "primaryType", "qualifier", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/ParametersHolder;", "Lorg/koin/core/definition/Definition;", "Lkotlin/ExtensionFunctionType;", "definition", "Lorg/koin/core/definition/Kind;", "kind", "", "secondaryTypes", "<init>", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function2;Lorg/koin/core/definition/Kind;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lorg/koin/core/qualifier/Qualifier;", "e", "()Lorg/koin/core/qualifier/Qualifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/reflect/KClass;", "c", "()Lkotlin/reflect/KClass;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setQualifier", "(Lorg/koin/core/qualifier/Qualifier;)V", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "Lorg/koin/core/definition/Kind;", "getKind", "()Lorg/koin/core/definition/Kind;", "f", "Ljava/util/List;", "()Ljava/util/List;", "g", "(Ljava/util/List;)V", "Lorg/koin/core/definition/Callbacks;", "Lorg/koin/core/definition/Callbacks;", "()Lorg/koin/core/definition/Callbacks;", "setCallbacks", "(Lorg/koin/core/definition/Callbacks;)V", "callbacks", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final /* data */ class BeanDefinition<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Qualifier scopeQualifier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KClass primaryType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Qualifier qualifier;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function2 definition;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Kind kind;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private List secondaryTypes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Callbacks callbacks;

    public BeanDefinition(Qualifier scopeQualifier, KClass primaryType, Qualifier qualifier, Function2 definition, Kind kind, List secondaryTypes) {
        Intrinsics.m151744j(scopeQualifier, "scopeQualifier");
        Intrinsics.m151744j(primaryType, "primaryType");
        Intrinsics.m151744j(definition, "definition");
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(secondaryTypes, "secondaryTypes");
        this.scopeQualifier = scopeQualifier;
        this.primaryType = primaryType;
        this.qualifier = qualifier;
        this.definition = definition;
        this.kind = kind;
        this.secondaryTypes = secondaryTypes;
        this.callbacks = new Callbacks(null, 1, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Callbacks getCallbacks() {
        return this.callbacks;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Function2 getDefinition() {
        return this.definition;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final KClass getPrimaryType() {
        return this.primaryType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Qualifier getQualifier() {
        return this.qualifier;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Qualifier getScopeQualifier() {
        return this.scopeQualifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        Intrinsics.m151742h(other, "null cannot be cast to non-null type org.koin.core.definition.BeanDefinition<*>");
        BeanDefinition beanDefinition = (BeanDefinition) other;
        return Intrinsics.m151739e(this.primaryType, beanDefinition.primaryType) && Intrinsics.m151739e(this.qualifier, beanDefinition.qualifier) && Intrinsics.m151739e(this.scopeQualifier, beanDefinition.scopeQualifier);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getSecondaryTypes() {
        return this.secondaryTypes;
    }

    /* JADX INFO: renamed from: g */
    public final void m165014g(List list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.secondaryTypes = list;
    }

    public int hashCode() {
        Qualifier qualifier = this.qualifier;
        return ((((qualifier != null ? qualifier.hashCode() : 0) * 31) + this.primaryType.hashCode()) * 31) + this.scopeQualifier.hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x003b  */
    public String toString() {
        String str;
        String str2;
        String string = this.kind.toString();
        String str3 = '\'' + KClassExtKt.m165208a(this.primaryType) + '\'';
        String str4 = "";
        if (this.qualifier != null) {
            str = ",qualifier:" + this.qualifier;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        if (Intrinsics.m151739e(this.scopeQualifier, ScopeRegistry.INSTANCE.m165179a())) {
            str2 = "";
        } else {
            str2 = ",scope:" + this.scopeQualifier;
        }
        if (!this.secondaryTypes.isEmpty()) {
            str4 = ",binds:" + CollectionsKt.m151091E0(this.secondaryTypes, StringUtils.COMMA, null, null, 0, null, new Function1<KClass<?>, CharSequence>() { // from class: org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(KClass it) {
                    Intrinsics.m151744j(it, "it");
                    return KClassExtKt.m165208a(it);
                }
            }, 30, null);
        }
        return '[' + string + ':' + str3 + str + str2 + str4 + ']';
    }
}
