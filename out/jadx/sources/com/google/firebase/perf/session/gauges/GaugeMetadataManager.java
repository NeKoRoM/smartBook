package com.google.firebase.perf.session.gauges;

import android.app.ActivityManager;
import android.content.Context;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.util.StorageUnit;
import com.google.firebase.perf.util.Utils;

/* JADX INFO: loaded from: classes2.dex */
class GaugeMetadataManager {

    /* JADX INFO: renamed from: e */
    private static final AndroidLogger f91599e = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    private final Runtime f91600a;

    /* JADX INFO: renamed from: b */
    private final ActivityManager f91601b;

    /* JADX INFO: renamed from: c */
    private final ActivityManager.MemoryInfo f91602c;

    /* JADX INFO: renamed from: d */
    private final Context f91603d;

    GaugeMetadataManager(Context context) {
        this(Runtime.getRuntime(), context);
    }

    GaugeMetadataManager(Runtime runtime, Context context) {
        this.f91600a = runtime;
        this.f91603d = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f91601b = activityManager;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.f91602c = memoryInfo;
        activityManager.getMemoryInfo(memoryInfo);
    }

    /* JADX INFO: renamed from: a */
    public int m85992a() {
        return Utils.m86097c(StorageUnit.BYTES.m86082b(this.f91602c.totalMem));
    }

    /* JADX INFO: renamed from: b */
    public int m85993b() {
        return Utils.m86097c(StorageUnit.BYTES.m86082b(this.f91600a.maxMemory()));
    }

    /* JADX INFO: renamed from: c */
    public int m85994c() {
        return Utils.m86097c(StorageUnit.MEGABYTES.m86082b(this.f91601b.getMemoryClass()));
    }
}
