package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.as */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0014\u0010\u0007\u001a\u00060\u0002j\u0002`\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR*\u0010\u0013\u001a\u0016\u0012\b\u0012\u00060\u0004j\u0002`\u0011\u0012\b\u0012\u00060\u0002j\u0002`\b0\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012R*\u0010\u0016\u001a\u0016\u0012\b\u0012\u00060\u0004j\u0002`\u0011\u0012\b\u0012\u00060\tj\u0002`\u00140\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0019"}, m150671d2 = {"Lcom/ironsource/as;", "Lcom/ironsource/og;", "", "count", "", "identifier", "", "a", "Lcom/ironsource/services/capping/showcount/ShowCount;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/Long;", "threshold", "Lcom/ironsource/a8;", "Lcom/ironsource/a8;", C14170v8.a.f103995j, "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/ironsource/services/capping/Identifier;", "Ljava/util/concurrent/ConcurrentHashMap;", "showCountCache", "Lcom/ironsource/services/capping/showcount/TimeThreshold;", "c", "timeThresholdCache", "<init>", "(Lcom/ironsource/a8;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13299as implements InterfaceC13874og {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC12913a8 storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private ConcurrentHashMap<String, Integer> showCountCache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private ConcurrentHashMap<String, Long> timeThresholdCache;

    public C13299as(@NotNull InterfaceC12913a8 storage) {
        Intrinsics.m151744j(storage, "storage");
        this.storage = storage;
        this.showCountCache = new ConcurrentHashMap<>();
        this.timeThresholdCache = new ConcurrentHashMap<>();
    }

    @Override // com.json.InterfaceC13874og
    /* JADX INFO: renamed from: a */
    public int mo93593a(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        Integer num = this.showCountCache.get(identifier);
        if (num != null) {
            return num.intValue();
        }
        Integer numMo90699c = this.storage.mo90699c(identifier);
        if (numMo90699c == null) {
            this.showCountCache.put(identifier, 0);
            return 0;
        }
        int iIntValue = numMo90699c.intValue();
        this.showCountCache.put(identifier, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // com.json.InterfaceC13874og
    /* JADX INFO: renamed from: a */
    public void mo93594a(int count, @NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        this.showCountCache.put(identifier, Integer.valueOf(count));
        this.storage.mo90695a(identifier, count);
    }

    @Override // com.json.InterfaceC13874og
    /* JADX INFO: renamed from: a */
    public void mo93595a(long threshold, @NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        this.timeThresholdCache.put(identifier, Long.valueOf(threshold));
        this.storage.mo90696a(identifier, threshold);
    }

    @Override // com.json.InterfaceC13874og
    @Nullable
    /* JADX INFO: renamed from: b */
    public Long mo93596b(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        Long l2 = this.timeThresholdCache.get(identifier);
        if (l2 != null) {
            return l2;
        }
        Long lMo90694a = this.storage.mo90694a(identifier);
        if (lMo90694a == null) {
            return null;
        }
        long jLongValue = lMo90694a.longValue();
        this.timeThresholdCache.put(identifier, Long.valueOf(jLongValue));
        return Long.valueOf(jLongValue);
    }
}
