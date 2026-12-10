package com.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.d0 */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u000f2\u00020\u0001:\u0003\n\u0004\u000fB\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0018\u0010\u0004\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0014J\u0006\u0010\r\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0003J\u0006\u0010\n\u001a\u00020\bJ\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/d0;", "", "", "Lcom/ironsource/x;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C13467f5.f100128o, "Lcom/ironsource/d0$b;", "loadSelection", "", "", "a", "Lcom/ironsource/nu;", "waterfallInstances", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/d0$c;", "c", "Lcom/ironsource/s1;", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/nu;", "<init>", "(Lcom/ironsource/s1;Lcom/ironsource/nu;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public abstract class AbstractC13381d0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final WaterfallInstances waterfallInstances;

    /* JADX INFO: renamed from: com.ironsource.d0$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/d0$a;", "", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/nu;", "waterfallInstances", "Lcom/ironsource/d0;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.ironsource.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class C28347a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f99801a;

            static {
                int[] iArr = new int[EnumC13999ru.values().length];
                try {
                    iArr[EnumC13999ru.BIDDER_SENSITIVE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC13999ru.DEFAULT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f99801a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC13381d0 m94157a(@NotNull AbstractC14007s1 adUnitData, @NotNull WaterfallInstances waterfallInstances) {
            Intrinsics.m151744j(adUnitData, "adUnitData");
            Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
            int i3 = C28347a.f99801a[(adUnitData.getAdvancedLoading() ? EnumC13999ru.BIDDER_SENSITIVE : EnumC13999ru.DEFAULT).ordinal()];
            if (i3 == 1) {
                return new C13865o7(adUnitData, waterfallInstances);
            }
            if (i3 == 2) {
                return adUnitData.getCom.ironsource.mediationsdk.d.y java.lang.String() ? new C13409ds(adUnitData, waterfallInstances) : new C14134u9(adUnitData, waterfallInstances);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.d0$b */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000f\u0010\u000bR\"\u0010\u0015\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\t\u0010\u0014¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/d0$b;", "", "", "e", "f", "", "g", "", "Lcom/ironsource/x;", "a", "Ljava/util/List;", "()Ljava/util/List;", "instancesToLoad", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "loadedInstances", "c", "loadingInProgressInstances", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "()Z", "(Z)V", "isBidderReached", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final List<AbstractC14235x> instancesToLoad = new ArrayList();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final List<AbstractC14235x> loadedInstances = new ArrayList();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final List<AbstractC14235x> loadingInProgressInstances = new ArrayList();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean isBidderReached;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<AbstractC14235x> m94158a() {
            return this.instancesToLoad;
        }

        /* JADX INFO: renamed from: a */
        public final void m94159a(boolean z2) {
            this.isBidderReached = z2;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final List<AbstractC14235x> m94160b() {
            return this.loadedInstances;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final List<AbstractC14235x> m94161c() {
            return this.loadingInProgressInstances;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsBidderReached() {
            return this.isBidderReached;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m94163e() {
            return m94165g() == 0;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m94164f() {
            return this.instancesToLoad.isEmpty() && this.loadingInProgressInstances.isEmpty();
        }

        /* JADX INFO: renamed from: g */
        public final int m94165g() {
            return this.instancesToLoad.size() + this.loadedInstances.size() + this.loadingInProgressInstances.size();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.d0$c, reason: from toString */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003J%\u0010\u0003\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/d0$c;", "", "Lcom/ironsource/x;", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "instanceToShow", "orderedInstances", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/x;", "c", "()Lcom/ironsource/x;", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "<init>", "(Lcom/ironsource/x;Ljava/util/List;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class ShowSelection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        private final AbstractC14235x instanceToShow;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final List<AbstractC14235x> orderedInstances;

        /* JADX WARN: Multi-variable type inference failed */
        public ShowSelection(@Nullable AbstractC14235x abstractC14235x, @NotNull List<? extends AbstractC14235x> orderedInstances) {
            Intrinsics.m151744j(orderedInstances, "orderedInstances");
            this.instanceToShow = abstractC14235x;
            this.orderedInstances = orderedInstances;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ ShowSelection m94166a(ShowSelection showSelection, AbstractC14235x abstractC14235x, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                abstractC14235x = showSelection.instanceToShow;
            }
            if ((i3 & 2) != 0) {
                list = showSelection.orderedInstances;
            }
            return showSelection.m94167a(abstractC14235x, list);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final ShowSelection m94167a(@Nullable AbstractC14235x instanceToShow, @NotNull List<? extends AbstractC14235x> orderedInstances) {
            Intrinsics.m151744j(orderedInstances, "orderedInstances");
            return new ShowSelection(instanceToShow, orderedInstances);
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AbstractC14235x getInstanceToShow() {
            return this.instanceToShow;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final List<AbstractC14235x> m94169b() {
            return this.orderedInstances;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final AbstractC14235x m94170c() {
            return this.instanceToShow;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final List<AbstractC14235x> m94171d() {
            return this.orderedInstances;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowSelection)) {
                return false;
            }
            ShowSelection showSelection = (ShowSelection) other;
            return Intrinsics.m151739e(this.instanceToShow, showSelection.instanceToShow) && Intrinsics.m151739e(this.orderedInstances, showSelection.orderedInstances);
        }

        public int hashCode() {
            AbstractC14235x abstractC14235x = this.instanceToShow;
            return ((abstractC14235x == null ? 0 : abstractC14235x.hashCode()) * 31) + this.orderedInstances.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowSelection(instanceToShow=" + this.instanceToShow + ", orderedInstances=" + this.orderedInstances + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.d0$d */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "a", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t2, T t3) {
            return ComparisonsKt.m151394d(Integer.valueOf(((AbstractC14235x) t2).getAuctionResponseItem().m94613k()), Integer.valueOf(((AbstractC14235x) t3).getAuctionResponseItem().m94613k()));
        }
    }

    public AbstractC13381d0(@NotNull AbstractC14007s1 adUnitData, @NotNull WaterfallInstances waterfallInstances) {
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
        this.adUnitData = adUnitData;
        this.waterfallInstances = waterfallInstances;
    }

    /* JADX INFO: renamed from: b */
    private final List<AbstractC14235x> m94148b() {
        return CollectionsKt.m151116d1(this.waterfallInstances.m97173b(), new d());
    }

    /* JADX INFO: renamed from: b */
    private final boolean m94149b(AbstractC14235x instance, b loadSelection) {
        IronLog ironLog;
        StringBuilder sb;
        String str;
        List<AbstractC14235x> listM94161c;
        if (!instance.getIsInstanceFailed()) {
            if (!instance.getIsInstanceLoaded()) {
                if (instance.getIsInstanceLoading()) {
                    IronLog.INTERNAL.verbose(instance.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String().name() + " - Instance " + instance.getInstanceSignature() + " still loading");
                    listM94161c = loadSelection.m94161c();
                } else if (mo94154a(instance, this.waterfallInstances)) {
                    ironLog = IronLog.INTERNAL;
                    sb = new StringBuilder();
                    sb.append(instance.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String().name());
                    sb.append(" - Instance ");
                    sb.append(instance.getInstanceSignature());
                    str = " is not better than already loaded instances";
                } else {
                    mo94150a(instance, loadSelection);
                }
                return mo94152a(loadSelection);
            }
            IronLog.INTERNAL.verbose(instance.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String().name() + " - Instance " + instance.getInstanceSignature() + " is already loaded");
            listM94161c = loadSelection.m94160b();
            listM94161c.add(instance);
            return mo94152a(loadSelection);
        }
        ironLog = IronLog.INTERNAL;
        sb = new StringBuilder();
        sb.append(instance.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String().name());
        sb.append(" - Instance ");
        sb.append(instance.getInstanceSignature());
        str = " is failed to load";
        sb.append(str);
        ironLog.verbose(sb.toString());
        return mo94152a(loadSelection);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo94150a(@NotNull AbstractC14235x instance, @NotNull b loadSelection);

    /* JADX INFO: renamed from: a */
    public final boolean m94151a() {
        int i3;
        List<AbstractC14235x> listM97173b = this.waterfallInstances.m97173b();
        if ((listM97173b instanceof Collection) && listM97173b.isEmpty()) {
            i3 = 0;
        } else {
            Iterator<T> it = listM97173b.iterator();
            i3 = 0;
            while (it.hasNext()) {
                if (((AbstractC14235x) it.next()).getIsInstanceLoaded() && (i3 = i3 + 1) < 0) {
                    CollectionsKt.m151051w();
                }
            }
        }
        return i3 >= this.adUnitData.getMaxInstancesToLoad();
    }

    /* JADX INFO: renamed from: a */
    public boolean mo94152a(@NotNull b loadSelection) {
        Intrinsics.m151744j(loadSelection, "loadSelection");
        return loadSelection.m94165g() >= this.adUnitData.getMaxInstancesToLoad();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m94153a(@NotNull AbstractC14235x instance) {
        Object next;
        Intrinsics.m151744j(instance, "instance");
        Iterator<T> it = m94148b().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (!((AbstractC14235x) next).getIsInstanceFailed()) {
                return Intrinsics.m151739e(next, instance);
            }
        }
        next = null;
        return Intrinsics.m151739e(next, instance);
    }

    /* JADX INFO: renamed from: a */
    protected boolean mo94154a(@NotNull AbstractC14235x instance, @NotNull WaterfallInstances waterfallInstances) {
        Intrinsics.m151744j(instance, "instance");
        Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final ShowSelection m94155c() {
        Object next;
        List<AbstractC14235x> listM94148b = m94148b();
        Iterator<T> it = listM94148b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((AbstractC14235x) next).getIsInstanceLoaded()) {
                return new ShowSelection((AbstractC14235x) next, listM94148b);
            }
        }
        next = null;
        return new ShowSelection((AbstractC14235x) next, listM94148b);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final b m94156d() {
        IronLog.INTERNAL.verbose(this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String().name() + " waterfall size: " + this.waterfallInstances.m97173b().size());
        b bVar = new b();
        Iterator<AbstractC14235x> it = this.waterfallInstances.m97173b().iterator();
        while (it.hasNext() && !m94149b(it.next(), bVar)) {
        }
        return bVar;
    }
}
