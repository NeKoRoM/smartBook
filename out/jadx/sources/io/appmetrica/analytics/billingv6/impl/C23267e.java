package io.appmetrica.analytics.billingv6.impl;

import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C23267e implements BillingInfoManager {

    /* JADX INFO: renamed from: a */
    public final BillingInfoStorage f162675a;

    /* JADX INFO: renamed from: b */
    public boolean f162676b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f162677c;

    public C23267e(@NotNull BillingInfoStorage billingInfoStorage) {
        this.f162675a = billingInfoStorage;
        this.f162676b = billingInfoStorage.isFirstInappCheckOccurred();
        List<BillingInfo> billingInfo = billingInfoStorage.getBillingInfo();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : billingInfo) {
            linkedHashMap.put(((BillingInfo) obj).productId, obj);
        }
        this.f162677c = linkedHashMap;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager
    @WorkerThread
    @Nullable
    public final BillingInfo get(@NotNull String str) {
        return (BillingInfo) this.f162677c.get(str);
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager
    @WorkerThread
    public final boolean isFirstInappCheckOccurred() {
        return this.f162676b;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager
    @WorkerThread
    public final void markFirstInappCheckOccurred() {
        if (this.f162676b) {
            return;
        }
        this.f162676b = true;
        this.f162675a.saveInfo(CollectionsKt.m151137o1(this.f162677c.values()), this.f162676b);
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager
    @WorkerThread
    public final void update(@NotNull Map<String, ? extends BillingInfo> map) {
        for (BillingInfo billingInfo : map.values()) {
            this.f162677c.put(billingInfo.productId, billingInfo);
        }
        this.f162675a.saveInfo(CollectionsKt.m151137o1(this.f162677c.values()), this.f162676b);
    }
}
