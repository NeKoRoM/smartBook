package coil.p513util;

import android.content.Context;
import coil.disk.DiskCache;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.FilesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lcoil/util/SingletonDiskCache;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcoil/disk/DiskCache;", "a", "(Landroid/content/Context;)Lcoil/disk/DiskCache;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcoil/disk/DiskCache;", C13467f5.f100128o, "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SingletonDiskCache {

    /* JADX INFO: renamed from: a */
    public static final SingletonDiskCache f50504a = new SingletonDiskCache();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static DiskCache instance;

    private SingletonDiskCache() {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized DiskCache m43382a(Context context) {
        DiskCache diskCacheM42915a;
        diskCacheM42915a = instance;
        if (diskCacheM42915a == null) {
            diskCacheM42915a = new DiskCache.Builder().m42916b(FilesKt.m151513s(Utils.m43354n(context), "image_cache")).m42915a();
            instance = diskCacheM42915a;
        }
        return diskCacheM42915a;
    }
}
