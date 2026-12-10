package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.KeyStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CopyableThrowable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/network/tls/NoPrivateKeyException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "Lkotlinx/coroutines/CopyableThrowable;", "", "alias", "Ljava/security/KeyStore;", "store", "<init>", "(Ljava/lang/String;Ljava/security/KeyStore;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/network/tls/NoPrivateKeyException;", "Ljava/lang/String;", "c", "Ljava/security/KeyStore;", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NoPrivateKeyException extends IllegalStateException implements CopyableThrowable<NoPrivateKeyException> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String alias;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final KeyStore store;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoPrivateKeyException(String alias, KeyStore store) {
        super("Failed to find private key for alias " + alias + ". Please check your key store: " + store);
        Intrinsics.m151744j(alias, "alias");
        Intrinsics.m151744j(store, "store");
        this.alias = alias;
        this.store = store;
    }

    @Override // kotlinx.coroutines.CopyableThrowable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NoPrivateKeyException mo147801a() {
        NoPrivateKeyException noPrivateKeyException = new NoPrivateKeyException(this.alias, this.store);
        noPrivateKeyException.initCause(this);
        return noPrivateKeyException;
    }
}
