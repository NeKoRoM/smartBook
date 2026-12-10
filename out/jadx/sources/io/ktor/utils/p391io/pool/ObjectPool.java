package io.ktor.utils.p391io.pool;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00060\u0003j\u0002`\u0004J\u000f\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lio/ktor/utils/io/pool/ObjectPool;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "E1", "()Ljava/lang/Object;", C13467f5.f100128o, "", "J0", "(Ljava/lang/Object;)V", "dispose", "()V", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface ObjectPool<T> extends Closeable {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static void m149190a(ObjectPool objectPool) {
            objectPool.dispose();
        }
    }

    /* JADX INFO: renamed from: E1 */
    Object mo147450E1();

    /* JADX INFO: renamed from: J0 */
    void mo148996J0(Object instance);

    void dispose();
}
