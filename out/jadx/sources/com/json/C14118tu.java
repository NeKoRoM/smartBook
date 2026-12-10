package com.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.AbstractC13653k7;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.tu */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004J\u001d\u0010\u0007\u001a\u0004\u0018\u00018\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\n\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004J \u0010\n\u001a\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004J\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/tu;", "Lcom/ironsource/k7;", "Smash", "", "", C13748d.f101434g, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "(Ljava/util/List;)Lcom/ironsource/k7;", "", "a", "smash", "Lcom/ironsource/uu;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/q0;", "Lcom/ironsource/q0;", "managerData", "<init>", "(Lcom/ironsource/q0;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14118tu<Smash extends AbstractC13653k7<?>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13932q0 managerData;

    /* JADX INFO: renamed from: com.ironsource.tu$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "a", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t2, T t3) {
            return ComparisonsKt.m151394d(Integer.valueOf(((AbstractC13653k7) t2).m95656i().m94613k()), Integer.valueOf(((AbstractC13653k7) t3).m95656i().m94613k()));
        }
    }

    public C14118tu(@NotNull C13932q0 managerData) {
        Intrinsics.m151744j(managerData, "managerData");
        this.managerData = managerData;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m98476a(@NotNull AbstractC13653k7<?> smash, @NotNull List<? extends Smash> waterfall) {
        Object next;
        Intrinsics.m151744j(smash, "smash");
        Intrinsics.m151744j(waterfall, "waterfall");
        Iterator<T> it = m98478b(waterfall).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (!((AbstractC13653k7) next).m95668x()) {
                return Intrinsics.m151739e(next, smash);
            }
        }
        next = null;
        return Intrinsics.m151739e(next, smash);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m98477a(@NotNull List<? extends Smash> waterfall) {
        int i3;
        Intrinsics.m151744j(waterfall, "waterfall");
        if ((waterfall instanceof Collection) && waterfall.isEmpty()) {
            i3 = 0;
        } else {
            Iterator<T> it = waterfall.iterator();
            i3 = 0;
            while (it.hasNext()) {
                if (((AbstractC13653k7) it.next()).m95669y() && (i3 = i3 + 1) < 0) {
                    CollectionsKt.m151051w();
                }
            }
        }
        return i3 >= this.managerData.getMaxSmashesToLoad();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<Smash> m98478b(@NotNull List<? extends Smash> waterfall) {
        Intrinsics.m151744j(waterfall, "waterfall");
        return CollectionsKt.m151116d1(waterfall, new a());
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final Smash m98479c(@NotNull List<? extends Smash> waterfall) {
        Object next;
        Intrinsics.m151744j(waterfall, "waterfall");
        Iterator<T> it = m98478b(waterfall).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((AbstractC13653k7) next).mo94796B()) {
                return (Smash) next;
            }
        }
        next = null;
        return (Smash) next;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final C14155uu<Smash> m98480d(@NotNull List<? extends Smash> waterfall) {
        Intrinsics.m151744j(waterfall, "waterfall");
        IronLog.INTERNAL.verbose(this.managerData.getAdUnit().name() + " waterfall size: " + waterfall.size());
        AbstractC14192vu<Smash> abstractC14192vuM98742a = AbstractC14192vu.INSTANCE.m98742a(this.managerData.getAdvancedLoading() ? EnumC13999ru.BIDDER_SENSITIVE : EnumC13999ru.DEFAULT, this.managerData.getMaxSmashesToLoad(), this.managerData.getShowPriorityEnabled(), waterfall);
        Iterator<? extends Smash> it = waterfall.iterator();
        while (it.hasNext()) {
            abstractC14192vuM98742a.m98741d(it.next());
            if (abstractC14192vuM98742a.mo97381e()) {
                return new C14155uu<>(abstractC14192vuM98742a);
            }
        }
        return new C14155uu<>(abstractC14192vuM98742a);
    }
}
