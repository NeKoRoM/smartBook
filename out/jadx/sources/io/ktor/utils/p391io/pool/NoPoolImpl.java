package io.ktor.utils.p391io.pool;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0005¨\u0006\u000b"}, m150671d2 = {"Lio/ktor/utils/io/pool/NoPoolImpl;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/utils/io/pool/ObjectPool;", "<init>", "()V", C13467f5.f100128o, "", "J0", "(Ljava/lang/Object;)V", "dispose", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class NoPoolImpl<T> implements ObjectPool<T> {
    @Override // io.ktor.utils.p391io.pool.ObjectPool
    /* JADX INFO: renamed from: J0 */
    public void mo148996J0(Object instance) {
        Intrinsics.m151744j(instance, "instance");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ObjectPool.DefaultImpls.m149190a(this);
    }

    @Override // io.ktor.utils.p391io.pool.ObjectPool
    public void dispose() {
    }
}
