package com.json;

import com.json.mediationsdk.C13748d;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.nu, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0006\u0010\b\u001a\u00020\u0006J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0019\u0010\u0007\u001a\u00020\u00002\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\t\u0010\f\u001a\u00020\u0006HÖ\u0001J\t\u0010\r\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m150671d2 = {"Lcom/ironsource/nu;", "", "Lcom/ironsource/f5;", "item", "", "itemInstanceType", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "Lcom/ironsource/x;", C13748d.f101437j, "toString", "hashCode", "other", "", "equals", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "c", "()I", "size", "<init>", "(Ljava/util/List;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class WaterfallInstances {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<AbstractC14235x> instances;

    /* JADX WARN: Multi-variable type inference failed */
    public WaterfallInstances(@NotNull List<? extends AbstractC14235x> instances) {
        Intrinsics.m151744j(instances, "instances");
        this.instances = instances;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ WaterfallInstances m97169a(WaterfallInstances waterfallInstances, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = waterfallInstances.instances;
        }
        return waterfallInstances.m97171a(list);
    }

    /* JADX INFO: renamed from: a */
    private final String m97170a(C13467f5 item, int itemInstanceType) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format("%s%s", Arrays.copyOf(new Object[]{Integer.valueOf(itemInstanceType), item.m94605c()}, 2));
        Intrinsics.m151743i(str, "format(format, *args)");
        return str;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final WaterfallInstances m97171a(@NotNull List<? extends AbstractC14235x> instances) {
        Intrinsics.m151744j(instances, "instances");
        return new WaterfallInstances(instances);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<AbstractC14235x> m97172a() {
        return this.instances;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<AbstractC14235x> m97173b() {
        return this.instances;
    }

    /* JADX INFO: renamed from: c */
    public final int m97174c() {
        return this.instances.size();
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m97175d() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC14235x abstractC14235x : this.instances) {
            arrayList.add(m97170a(abstractC14235x.getAuctionResponseItem(), abstractC14235x.getInstanceType()));
        }
        return CollectionsKt.m151091E0(arrayList, StringUtils.COMMA, null, null, 0, null, null, 62, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WaterfallInstances) && Intrinsics.m151739e(this.instances, ((WaterfallInstances) other).instances);
    }

    public int hashCode() {
        return this.instances.hashCode();
    }

    @NotNull
    public String toString() {
        return "WaterfallInstances(instances=" + this.instances + ')';
    }
}
