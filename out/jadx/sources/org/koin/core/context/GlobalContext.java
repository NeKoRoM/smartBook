package org.koin.core.context;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.error.KoinAppAlreadyStartedException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\u0010\u001a\u00020\u00042\u001b\u0010\u000f\u001a\u0017\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\fj\u0002`\r¢\u0006\u0002\b\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lorg/koin/core/context/GlobalContext;", "Lorg/koin/core/context/KoinContext;", "<init>", "()V", "Lorg/koin/core/KoinApplication;", "koinApplication", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/koin/core/KoinApplication;)V", "Lorg/koin/core/Koin;", "get", "()Lorg/koin/core/Koin;", "Lkotlin/Function1;", "Lorg/koin/dsl/KoinAppDeclaration;", "Lkotlin/ExtensionFunctionType;", "appDeclaration", "a", "(Lkotlin/jvm/functions/Function1;)Lorg/koin/core/KoinApplication;", "Lorg/koin/core/Koin;", "_koin", "c", "Lorg/koin/core/KoinApplication;", "_koinApplication", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class GlobalContext implements KoinContext {

    /* JADX INFO: renamed from: a */
    public static final GlobalContext f187287a = new GlobalContext();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static Koin _koin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static KoinApplication _koinApplication;

    private GlobalContext() {
    }

    /* JADX INFO: renamed from: b */
    private final void m165006b(KoinApplication koinApplication) throws KoinAppAlreadyStartedException {
        if (_koin != null) {
            throw new KoinAppAlreadyStartedException("A Koin Application has already been started");
        }
        _koinApplication = koinApplication;
        _koin = koinApplication.getKoin();
    }

    @Override // org.koin.core.context.KoinContext
    /* JADX INFO: renamed from: a */
    public KoinApplication mo165007a(Function1 appDeclaration) {
        KoinApplication koinApplicationM164995a;
        Intrinsics.m151744j(appDeclaration, "appDeclaration");
        synchronized (this) {
            koinApplicationM164995a = KoinApplication.INSTANCE.m164995a();
            f187287a.m165006b(koinApplicationM164995a);
            appDeclaration.invoke(koinApplicationM164995a);
            koinApplicationM164995a.m164990a();
        }
        return koinApplicationM164995a;
    }

    @Override // org.koin.core.context.KoinContext
    public Koin get() {
        Koin koin = _koin;
        if (koin != null) {
            return koin;
        }
        throw new IllegalStateException("KoinApplication has not been started");
    }
}
