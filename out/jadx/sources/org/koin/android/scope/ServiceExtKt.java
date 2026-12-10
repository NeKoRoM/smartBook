package org.koin.android.scope;

import android.app.Service;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.android.ext.android.ComponentCallbackExtKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinScopeComponentKt;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroid/app/Service;", "Lorg/koin/core/scope/Scope;", "a", "(Landroid/app/Service;)Lorg/koin/core/scope/Scope;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Service;)V", "koin-android_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ServiceExtKt {
    /* JADX INFO: renamed from: a */
    public static final Scope m164818a(Service service) {
        Intrinsics.m151744j(service, "<this>");
        if (!(service instanceof AndroidScopeComponent)) {
            throw new IllegalStateException("Service should implement AndroidScopeComponent");
        }
        Koin koinM164803a = ComponentCallbackExtKt.m164803a(service);
        Scope scopeM164984i = koinM164803a.m164984i(KoinScopeComponentKt.m165000c(service));
        return scopeM164984i == null ? koinM164803a.m164979b(KoinScopeComponentKt.m165000c(service), KoinScopeComponentKt.m165001d(service), service) : scopeM164984i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m164819b(Service service) {
        Intrinsics.m151744j(service, "<this>");
        if (!(service instanceof AndroidScopeComponent)) {
            throw new IllegalStateException("Service should implement AndroidScopeComponent");
        }
        ((AndroidScopeComponent) service).getScope().m165187c();
    }
}
