package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.rn */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\nR*\u0010\u0011\u001a\u0016\u0012\b\u0012\u00060\u0002j\u0002`\r\u0012\b\u0012\u00060\u0004j\u0002`\u000e0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/rn;", "Lcom/ironsource/ne;", "", "identifier", "", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "time", "", "Lcom/ironsource/a8;", "Lcom/ironsource/a8;", C14170v8.a.f103995j, "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/ironsource/services/capping/Identifier;", "Lcom/ironsource/services/capping/pacing/ShowTime;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/ConcurrentHashMap;", "lastShowTimeCache", "<init>", "(Lcom/ironsource/a8;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13992rn implements InterfaceC13835ne {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC12913a8 storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private ConcurrentHashMap<String, Long> lastShowTimeCache;

    public C13992rn(@NotNull InterfaceC12913a8 storage) {
        Intrinsics.m151744j(storage, "storage");
        this.storage = storage;
        this.lastShowTimeCache = new ConcurrentHashMap<>();
    }

    @Override // com.json.InterfaceC13835ne
    @Nullable
    /* JADX INFO: renamed from: a */
    public Long mo97099a(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        Long l2 = this.lastShowTimeCache.get(identifier);
        if (l2 != null) {
            return l2;
        }
        Long lMo90697b = this.storage.mo90697b(identifier);
        if (lMo90697b == null) {
            return null;
        }
        long jLongValue = lMo90697b.longValue();
        this.lastShowTimeCache.put(identifier, Long.valueOf(jLongValue));
        return Long.valueOf(jLongValue);
    }

    @Override // com.json.InterfaceC13835ne
    /* JADX INFO: renamed from: a */
    public void mo97100a(long time, @NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        this.lastShowTimeCache.put(identifier, Long.valueOf(time));
        this.storage.mo90698b(identifier, time);
    }
}
