package com.json;

import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.n0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016J\u0010\u0010\u0006\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\u0006\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/n0;", "Lcom/ironsource/l0;", "Lcom/ironsource/l0$a;", "", InterfaceC14040f.b.AD_ID, "Lcom/ironsource/k0;", "a", "", "adInfo", "", "Lorg/json/JSONObject;", "json", "Lcom/ironsource/j1;", "adStatus", "Ljava/util/concurrent/locks/ReadWriteLock;", "Ljava/util/concurrent/locks/ReadWriteLock;", "readWriteLock", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "adInternalInfoMap", "<init>", "(Ljava/util/concurrent/locks/ReadWriteLock;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13821n0 implements InterfaceC13683l0, InterfaceC13683l0.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteLock readWriteLock;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, C13646k0> adInternalInfoMap;

    /* JADX WARN: Multi-variable type inference failed */
    public C13821n0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C13821n0(@NotNull ReadWriteLock readWriteLock) {
        Intrinsics.m151744j(readWriteLock, "readWriteLock");
        this.readWriteLock = readWriteLock;
        this.adInternalInfoMap = new LinkedHashMap();
    }

    public /* synthetic */ C13821n0(ReadWriteLock readWriteLock, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new ReentrantReadWriteLock() : readWriteLock);
    }

    @Override // com.json.InterfaceC13683l0
    @Nullable
    /* JADX INFO: renamed from: a */
    public C13646k0 mo95784a(@NotNull String adId) {
        Intrinsics.m151744j(adId, "adId");
        this.readWriteLock.readLock().lock();
        try {
            return this.adInternalInfoMap.get(adId);
        } finally {
            this.readWriteLock.readLock().unlock();
        }
    }

    @Override // com.json.InterfaceC13683l0
    @NotNull
    /* JADX INFO: renamed from: a */
    public List<C13646k0> mo95785a() {
        this.readWriteLock.readLock().lock();
        List<C13646k0> listO1 = CollectionsKt.m151137o1(this.adInternalInfoMap.values());
        this.readWriteLock.readLock().unlock();
        return listO1;
    }

    @Override // com.json.InterfaceC13683l0.a
    /* JADX INFO: renamed from: a */
    public void mo95786a(@NotNull EnumC13610j1 adStatus, @NotNull String adId) {
        Intrinsics.m151744j(adStatus, "adStatus");
        Intrinsics.m151744j(adId, "adId");
        this.readWriteLock.writeLock().lock();
        try {
            C13646k0 c13646k0 = this.adInternalInfoMap.get(adId);
            if (c13646k0 != null) {
                c13646k0.m95581a(adStatus);
                c13646k0.m95580a(System.currentTimeMillis() / 1000.0d);
            }
        } finally {
            this.readWriteLock.writeLock().unlock();
        }
    }

    @Override // com.json.InterfaceC13683l0.a
    /* JADX INFO: renamed from: a */
    public void mo95787a(@NotNull C13646k0 adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        this.readWriteLock.writeLock().lock();
        try {
            if (this.adInternalInfoMap.get(adInfo.m95585c()) == null) {
                this.adInternalInfoMap.put(adInfo.m95585c(), adInfo);
            }
        } finally {
            this.readWriteLock.writeLock().unlock();
        }
    }

    @Override // com.json.InterfaceC13683l0.a
    /* JADX INFO: renamed from: a */
    public void mo95788a(@NotNull JSONObject json, @NotNull EnumC13610j1 adStatus, @NotNull String adId) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(adStatus, "adStatus");
        Intrinsics.m151744j(adId, "adId");
        this.readWriteLock.writeLock().lock();
        try {
            C13646k0 c13646k0 = this.adInternalInfoMap.get(adId);
            if (c13646k0 != null) {
                String bundleId = json.optString("bundleId");
                Intrinsics.m151743i(bundleId, "bundleId");
                if (bundleId.length() > 0) {
                    c13646k0.m95583a(bundleId);
                }
                String dynamicDemandSourceId = json.optString("dynamicDemandSource");
                Intrinsics.m151743i(dynamicDemandSourceId, "dynamicDemandSourceId");
                if (dynamicDemandSourceId.length() > 0) {
                    c13646k0.m95582a(EnumC14213we.INSTANCE.m98769a(dynamicDemandSourceId));
                }
                c13646k0.m95581a(adStatus);
            }
        } finally {
            this.readWriteLock.writeLock().unlock();
        }
    }
}
