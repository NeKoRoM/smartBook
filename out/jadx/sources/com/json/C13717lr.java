package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.sdk.controller.FeaturesManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.lr */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u0007\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R\"\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, m150671d2 = {"Lcom/ironsource/lr;", "Lcom/ironsource/ng;", "Lcom/ironsource/ng$a;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mr;", "historyRecord", "a", "Lcom/ironsource/vr;", C14170v8.a.f104004s, "Lorg/json/JSONObject;", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "", "", "", "Lcom/ironsource/jr;", "configuration", "", "", "Lcom/ironsource/v;", "Ljava/util/Map;", "adFormatsHistory", "Lcom/ironsource/hm;", "Lcom/ironsource/hm;", "networkGlobalDataWriter", "Ljava/util/concurrent/locks/ReadWriteLock;", "c", "Ljava/util/concurrent/locks/ReadWriteLock;", "lock", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13717lr implements InterfaceC13837ng, InterfaceC13837ng.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private Map<String, C14161v> adFormatsHistory = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13558hm networkGlobalDataWriter = new C13558hm();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: com.ironsource.lr$a */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f101152a;

        static {
            int[] iArr = new int[EnumC13673kr.values().length];
            try {
                iArr[EnumC13673kr.CurrentlyLoadedAdsAndFullHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13673kr.CurrentlyLoadedAds.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13673kr.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f101152a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m95962b() {
        C13636jr configuration = FeaturesManager.getInstance().getSessionHistoryConfig();
        C13558hm c13558hm = this.networkGlobalDataWriter;
        Intrinsics.m151743i(configuration, "configuration");
        c13558hm.m95243a(mo95965a(configuration));
        this.networkGlobalDataWriter.m95242a(mo95964a());
    }

    @Override // com.json.InterfaceC13837ng
    /* JADX INFO: renamed from: a */
    public int mo95963a(@NotNull IronSource.AD_UNIT adFormat) {
        Intrinsics.m151744j(adFormat, "adFormat");
        this.lock.readLock().lock();
        try {
            C14161v c14161v = this.adFormatsHistory.get(adFormat.toString());
            return c14161v != null ? c14161v.get_currentlyLoadedAds() : 0;
        } finally {
            this.lock.readLock().unlock();
        }
    }

    @Override // com.json.InterfaceC13837ng
    @NotNull
    /* JADX INFO: renamed from: a */
    public List<String> mo95964a() {
        this.lock.readLock().lock();
        try {
            Map<String, C14161v> map = this.adFormatsHistory;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, C14161v> entry : map.entrySet()) {
                if (entry.getValue().m98600b()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return CollectionsKt.m151137o1(linkedHashMap.keySet());
        } finally {
            this.lock.readLock().unlock();
        }
    }

    @Override // com.json.InterfaceC13837ng
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<String, JSONObject> mo95965a(@NotNull C13636jr configuration) {
        Map<String, JSONObject> mapR;
        Intrinsics.m151744j(configuration, "configuration");
        this.lock.readLock().lock();
        try {
            int i3 = a.f101152a[configuration.getHistoryMode().ordinal()];
            if (i3 == 1) {
                mapR = MapsKt.m151213r(TuplesKt.m150704a(C12918ad.f95460h1, mo95966a(EnumC14189vr.FullHistory)), TuplesKt.m150704a(C12918ad.f95463i1, mo95966a(EnumC14189vr.CurrentlyLoadedAds)));
            } else if (i3 == 2) {
                mapR = MapsKt.m151213r(TuplesKt.m150704a(C12918ad.f95463i1, mo95966a(EnumC14189vr.CurrentlyLoadedAds)));
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                mapR = MapsKt.m151206k();
            }
            this.lock.readLock().unlock();
            return mapR;
        } catch (Throwable th) {
            this.lock.readLock().unlock();
            throw th;
        }
    }

    @Override // com.json.InterfaceC13837ng
    @NotNull
    /* JADX INFO: renamed from: a */
    public JSONObject mo95966a(@NotNull EnumC14189vr mode) {
        Intrinsics.m151744j(mode, "mode");
        this.lock.readLock().lock();
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, C14161v> entry : this.adFormatsHistory.entrySet()) {
                String key = entry.getKey();
                JSONObject jSONObjectMo90658a = entry.getValue().mo90658a(mode);
                if (jSONObjectMo90658a.length() > 0) {
                    jSONObject.put(key, jSONObjectMo90658a);
                }
            }
            this.lock.readLock().unlock();
            return jSONObject;
        } catch (Throwable th) {
            this.lock.readLock().unlock();
            throw th;
        }
    }

    @Override // com.json.InterfaceC13837ng.a
    /* JADX INFO: renamed from: a */
    public void mo95967a(@NotNull AbstractC13811mr historyRecord) {
        Intrinsics.m151744j(historyRecord, "historyRecord");
        this.lock.writeLock().lock();
        try {
            C13646k0 adInternalInfo = historyRecord.getAdInternalInfo();
            String strValueOf = String.valueOf(adInternalInfo != null ? adInternalInfo.m95584b() : null);
            Map<String, C14161v> map = this.adFormatsHistory;
            C14161v c14161v = map.get(strValueOf);
            if (c14161v == null) {
                c14161v = new C14161v();
                map.put(strValueOf, c14161v);
            }
            c14161v.mo90659a(historyRecord.m97023a(new C14078sr()));
            this.lock.writeLock().unlock();
            m95962b();
        } catch (Throwable th) {
            this.lock.writeLock().unlock();
            throw th;
        }
    }
}
