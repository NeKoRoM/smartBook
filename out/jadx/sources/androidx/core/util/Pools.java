package androidx.core.util;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, m150671d2 = {"Landroidx/core/util/Pools;", "", "Pool", "SimplePool", "SynchronizedPool", "core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Pools {

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Landroidx/core/util/Pools$Pool;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "a", "()Ljava/lang/Object;", C13467f5.f100128o, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Z", "core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface Pool<T> {
        /* JADX INFO: renamed from: a */
        Object mo27660a();

        /* JADX INFO: renamed from: b */
        boolean mo27661b(Object instance);
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Landroidx/core/util/Pools$SimplePool;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/core/util/Pools$Pool;", "", "maxPoolSize", "<init>", "(I)V", C13467f5.f100128o, "", "c", "(Ljava/lang/Object;)Z", "a", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "[Ljava/lang/Object;", "pool", "I", "poolSize", "core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static class SimplePool<T> implements Pool<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Object[] pool;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int poolSize;

        public SimplePool(int i3) {
            if (i3 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.pool = new Object[i3];
        }

        /* JADX INFO: renamed from: c */
        private final boolean m27662c(Object instance) {
            int i3 = this.poolSize;
            for (int i4 = 0; i4 < i3; i4++) {
                if (this.pool[i4] == instance) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.core.util.Pools.Pool
        /* JADX INFO: renamed from: a */
        public Object mo27660a() {
            int i3 = this.poolSize;
            if (i3 <= 0) {
                return null;
            }
            int i4 = i3 - 1;
            Object obj = this.pool[i4];
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
            this.pool[i4] = null;
            this.poolSize--;
            return obj;
        }

        @Override // androidx.core.util.Pools.Pool
        /* JADX INFO: renamed from: b */
        public boolean mo27661b(Object instance) {
            Intrinsics.m151744j(instance, "instance");
            if (m27662c(instance)) {
                throw new IllegalStateException("Already in the pool!");
            }
            int i3 = this.poolSize;
            Object[] objArr = this.pool;
            if (i3 >= objArr.length) {
                return false;
            }
            objArr[i3] = instance;
            this.poolSize = i3 + 1;
            return true;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Landroidx/core/util/Pools$SynchronizedPool;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/core/util/Pools$SimplePool;", "", "maxPoolSize", "<init>", "(I)V", "a", "()Ljava/lang/Object;", C13467f5.f100128o, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Z", "c", "Ljava/lang/Object;", "lock", "core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static class SynchronizedPool<T> extends SimplePool<T> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Object lock;

        public SynchronizedPool(int i3) {
            super(i3);
            this.lock = new Object();
        }

        @Override // androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
        /* JADX INFO: renamed from: a */
        public Object mo27660a() {
            Object objMo27660a;
            synchronized (this.lock) {
                objMo27660a = super.mo27660a();
            }
            return objMo27660a;
        }

        @Override // androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
        /* JADX INFO: renamed from: b */
        public boolean mo27661b(Object instance) {
            boolean zMo27661b;
            Intrinsics.m151744j(instance, "instance");
            synchronized (this.lock) {
                zMo27661b = super.mo27661b(instance);
            }
            return zMo27661b;
        }
    }
}
