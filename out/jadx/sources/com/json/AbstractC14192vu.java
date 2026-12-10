package com.json;

import com.json.AbstractC13653k7;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.vu */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\b&\u0018\u0000 \u001f*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003:\u0001\tB%\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0006\u001a\u00020\bH\u0002J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000b\u001a\u00020\bJ\b\u0010\f\u001a\u00020\u0005H\u0016J\u0015\u0010\u000b\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u000f\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\t\u0010\u0018¨\u0006 "}, m150671d2 = {"Lcom/ironsource/vu;", "Lcom/ironsource/k7;", "Smash", "", "smash", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/ironsource/k7;)Z", "", "a", "(Lcom/ironsource/k7;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "", "(Lcom/ironsource/k7;)V", "c", "I", "maxSmashesToLoad", "Z", C13748d.f101452y, "", "Ljava/util/List;", C13748d.f101434g, "", "()Ljava/util/List;", "smashesToLoad", "loadedSmashes", "f", "loadingInProgressSmashes", "<init>", "(IZLjava/util/List;)V", "g", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public abstract class AbstractC14192vu<Smash extends AbstractC13653k7<?>> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int maxSmashesToLoad;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean showPriorityEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final List<Smash> waterfall;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final List<Smash> smashesToLoad;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final List<Smash> loadedSmashes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final List<Smash> loadingInProgressSmashes;

    /* JADX INFO: renamed from: com.ironsource.vu$a, reason: from kotlin metadata */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f\"\f\b\u0001\u0010\u0003*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/vu$a;", "", "Lcom/ironsource/k7;", "Smash", "Lcom/ironsource/ru;", "loadingStrategy", "", "maxSmashesToLoad", "", C13748d.f101452y, "", C13748d.f101434g, "Lcom/ironsource/vu;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.ironsource.vu$a$a, reason: collision with other inner class name */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class C28358a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f104388a;

            static {
                int[] iArr = new int[EnumC13999ru.values().length];
                try {
                    iArr[EnumC13999ru.DEFAULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC13999ru.BIDDER_SENSITIVE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f104388a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final <Smash extends AbstractC13653k7<?>> AbstractC14192vu<Smash> m98742a(@NotNull EnumC13999ru loadingStrategy, int maxSmashesToLoad, boolean showPriorityEnabled, @NotNull List<? extends Smash> waterfall) {
            Intrinsics.m151744j(loadingStrategy, "loadingStrategy");
            Intrinsics.m151744j(waterfall, "waterfall");
            int i3 = C28358a.f104388a[loadingStrategy.ordinal()];
            if (i3 == 1) {
                return new C14208w9(maxSmashesToLoad, showPriorityEnabled, waterfall);
            }
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return new C13902p7(maxSmashesToLoad, showPriorityEnabled, waterfall, false, 8, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC14192vu(int i3, boolean z2, @NotNull List<? extends Smash> waterfall) {
        Intrinsics.m151744j(waterfall, "waterfall");
        this.maxSmashesToLoad = i3;
        this.showPriorityEnabled = z2;
        this.waterfall = waterfall;
        this.smashesToLoad = new ArrayList();
        this.loadedSmashes = new ArrayList();
        this.loadingInProgressSmashes = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    private final int m98735a(Smash smash) {
        return smash.m95656i().m94613k();
    }

    /* JADX INFO: renamed from: b */
    private final int m98736b() {
        Integer num;
        List<Smash> list = this.waterfall;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AbstractC13653k7) obj).m95669y()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(m98735a((AbstractC13653k7) it.next()));
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(m98735a((AbstractC13653k7) it.next()));
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m98737b(Smash smash) {
        return m98736b() < m98735a(smash);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<Smash> m98738a() {
        return this.loadingInProgressSmashes;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<Smash> m98739c() {
        return this.smashesToLoad;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo97380c(@NotNull Smash smash);

    /* JADX INFO: renamed from: d */
    public final int m98740d() {
        return this.smashesToLoad.size() + this.loadedSmashes.size() + this.loadingInProgressSmashes.size();
    }

    /* JADX INFO: renamed from: d */
    public final void m98741d(@NotNull Smash smash) {
        IronLog ironLog;
        String str;
        IronLog ironLog2;
        StringBuilder sb;
        String str2;
        List<Smash> list;
        Intrinsics.m151744j(smash, "smash");
        if (!smash.m95668x()) {
            if (smash.m95669y()) {
                IronLog.INTERNAL.verbose(smash.m95654g().name() + " - Smash " + smash.m95658k() + " is already loaded");
                list = this.loadedSmashes;
            } else {
                if (smash.m95670z()) {
                    ironLog2 = IronLog.INTERNAL;
                    sb = new StringBuilder();
                    sb.append(smash.m95654g().name());
                    sb.append(" - Smash ");
                    sb.append(smash.m95658k());
                    str2 = " still loading";
                } else if (smash.m95642A().get()) {
                    ironLog2 = IronLog.INTERNAL;
                    sb = new StringBuilder();
                    sb.append(smash.m95654g().name());
                    sb.append(" - Smash ");
                    sb.append(smash.m95658k());
                    str2 = " marked as loading candidate";
                } else {
                    if (!this.showPriorityEnabled || !m98737b(smash)) {
                        mo97380c(smash);
                        return;
                    }
                    ironLog = IronLog.INTERNAL;
                    str = smash.m95654g().name() + " - Smash " + smash.m95658k() + " is not better than already loaded smashes";
                }
                sb.append(str2);
                ironLog2.verbose(sb.toString());
                list = this.loadingInProgressSmashes;
            }
            list.add(smash);
            return;
        }
        ironLog = IronLog.INTERNAL;
        str = smash.m95654g().name() + " - smash " + smash.m95658k() + " is failed to load";
        ironLog.verbose(str);
    }

    /* JADX INFO: renamed from: e */
    public boolean mo97381e() {
        return m98740d() >= this.maxSmashesToLoad;
    }
}
