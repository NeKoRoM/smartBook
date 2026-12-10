package com.yandex.metrica.impl.p356ob;

import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.A0 */
/* JADX INFO: loaded from: classes8.dex */
public class C19844A0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f144785a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final b f144786b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.A0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final long f144787a;

        /* JADX INFO: renamed from: b */
        public final long f144788b;

        public a(long j3, long j4) {
            this.f144787a = j3;
            this.f144788b = j4;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.A0$b */
    /* JADX INFO: loaded from: classes3.dex */
    static class b {
        b() {
        }
    }

    public C19844A0(@NonNull Context context) {
        this(context, new b());
    }

    @VisibleForTesting
    C19844A0(@NonNull Context context, @NonNull b bVar) {
        this.f144785a = context;
        this.f144786b = bVar;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public a m130015a() {
        long j3;
        long totalBytes = 0;
        if (!C20345U2.m131417a(26)) {
            if (C20345U2.m131417a(18)) {
                try {
                    this.f144786b.getClass();
                    StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                    long blockSizeLong = statFs.getBlockSizeLong();
                    return new a((statFs.getBlockCountLong() * blockSizeLong) / 1024, (statFs.getAvailableBlocksLong() * blockSizeLong) / 1024);
                } catch (Throwable unused) {
                    return new a(0L, 0L);
                }
            }
            try {
                this.f144786b.getClass();
                StatFs statFs2 = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                long blockSize = statFs2.getBlockSize();
                return new a((((long) statFs2.getBlockCount()) * blockSize) / 1024, (((long) statFs2.getAvailableBlocks()) * blockSize) / 1024);
            } catch (Throwable unused2) {
                return new a(0L, 0L);
            }
        }
        StorageStatsManager storageStatsManagerM131800a = AbstractC20518ap.m131800a(this.f144785a.getSystemService("storagestats"));
        StorageManager storageManager = (StorageManager) this.f144785a.getSystemService(C14170v8.a.f103995j);
        if (storageManager == null || storageStatsManagerM131800a == null) {
            j3 = 0;
        } else {
            Iterator it = storageManager.getStorageVolumes().iterator();
            long freeBytes = 0;
            while (it.hasNext()) {
                try {
                    String uuid = AbstractC20574cp.m131898a(it.next()).getUuid();
                    UUID uuidFromString = uuid == null ? StorageManager.UUID_DEFAULT : UUID.fromString(uuid);
                    totalBytes += storageStatsManagerM131800a.getTotalBytes(uuidFromString);
                    freeBytes += storageStatsManagerM131800a.getFreeBytes(uuidFromString);
                } catch (Throwable unused3) {
                }
            }
            long j4 = totalBytes;
            totalBytes = freeBytes;
            j3 = j4;
        }
        return new a(j3 / 1024, totalBytes / 1024);
    }
}
