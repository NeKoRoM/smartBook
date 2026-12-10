package org.koin.core.definition;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.core.qualifier.Qualifier;
import org.koin.ext.KClassExtKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u00052\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007*>\u0010\r\u001a\u0004\b\u0000\u0010\b\"\u0019\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\b\f2\u0019\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\b\f*\n\u0010\u000e\"\u00020\u00052\u00020\u0005¨\u0006\u000f"}, m150671d2 = {"Lkotlin/reflect/KClass;", "clazz", "Lorg/koin/core/qualifier/Qualifier;", "typeQualifier", "scopeQualifier", "", "a", "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lorg/koin/core/qualifier/Qualifier;)Ljava/lang/String;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/ParametersHolder;", "Lkotlin/ExtensionFunctionType;", "Definition", "IndexKey", "koin-core"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class BeanDefinitionKt {
    /* JADX INFO: renamed from: a */
    public static final String m165016a(KClass clazz, Qualifier qualifier, Qualifier scopeQualifier) {
        String value;
        Intrinsics.m151744j(clazz, "clazz");
        Intrinsics.m151744j(scopeQualifier, "scopeQualifier");
        if (qualifier == null || (value = qualifier.getValue()) == null) {
            value = "";
        }
        return KClassExtKt.m165208a(clazz) + ':' + value + ':' + scopeQualifier;
    }
}
