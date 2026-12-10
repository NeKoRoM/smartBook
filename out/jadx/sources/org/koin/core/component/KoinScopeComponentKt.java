package org.koin.core.component;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.qualifier.TypeQualifier;
import org.koin.core.scope.Scope;
import org.koin.ext.KClassExtKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0001*\u00020\b*\u00028\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\r\u001a\u0004\u0018\u00010\n\"\b\b\u0000\u0010\u0001*\u00020\b*\u00028\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "c", "(Ljava/lang/Object;)Ljava/lang/String;", "Lorg/koin/core/qualifier/TypeQualifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Lorg/koin/core/qualifier/TypeQualifier;", "Lorg/koin/core/component/KoinScopeComponent;", "source", "Lorg/koin/core/scope/Scope;", "a", "(Lorg/koin/core/component/KoinScopeComponent;Ljava/lang/Object;)Lorg/koin/core/scope/Scope;", "e", "(Lorg/koin/core/component/KoinScopeComponent;)Lorg/koin/core/scope/Scope;", "koin-core"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class KoinScopeComponentKt {
    /* JADX INFO: renamed from: a */
    public static final Scope m164998a(KoinScopeComponent koinScopeComponent, Object obj) {
        Intrinsics.m151744j(koinScopeComponent, "<this>");
        return koinScopeComponent.mo101244m().m164979b(m165000c(koinScopeComponent), m165001d(koinScopeComponent), obj);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Scope m164999b(KoinScopeComponent koinScopeComponent, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            obj = null;
        }
        return m164998a(koinScopeComponent, obj);
    }

    /* JADX INFO: renamed from: c */
    public static final String m165000c(Object obj) {
        Intrinsics.m151744j(obj, "<this>");
        return KClassExtKt.m165208a(Reflection.m151767b(obj.getClass())) + '@' + obj.hashCode();
    }

    /* JADX INFO: renamed from: d */
    public static final TypeQualifier m165001d(Object obj) {
        Intrinsics.m151744j(obj, "<this>");
        return new TypeQualifier(Reflection.m151767b(obj.getClass()));
    }

    /* JADX INFO: renamed from: e */
    public static final Scope m165002e(KoinScopeComponent koinScopeComponent) {
        Intrinsics.m151744j(koinScopeComponent, "<this>");
        return koinScopeComponent.mo101244m().m164984i(m165000c(koinScopeComponent));
    }
}
