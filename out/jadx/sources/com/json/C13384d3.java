package com.json;

import com.json.adapters.ironsource.IronSourceLoadParameters;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.d3 */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0005BA\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\n\u0010\u000f\u001a\u00060\u000bj\u0002`\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0016R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0018\u0010\u000f\u001a\u00060\u000bj\u0002`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012¨\u0006\u001a"}, m150671d2 = {"Lcom/ironsource/d3;", "Lcom/ironsource/e3;", "Ljava/util/ArrayList;", "Lcom/ironsource/g3;", "Lkotlin/collections/ArrayList;", "a", "", "Ljava/lang/String;", "version", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "instanceId", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/unity3d/ironsourceads/internal/AdFormat;", "c", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "oneFlow", "e", IronSourceLoadParameters.Constants.DEMAND_ONLY, "f", "multipleAdObjects", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;ZZZ)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13384d3 implements InterfaceC13421e3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String version;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String instanceId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final IronSource.AD_UNIT adFormat;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean oneFlow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean demandOnly;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean multipleAdObjects;

    /* JADX INFO: renamed from: com.ironsource.d3$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/d3$a;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "DEMAND_ONLY", "c", "ONE_FLOW", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "MULTIPLE_AD_OBJECTS", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f99820a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final int DEMAND_ONLY = 1;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final int ONE_FLOW = 1;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final int MULTIPLE_AD_OBJECTS = 1;

        private a() {
        }
    }

    public C13384d3(@NotNull String version, @NotNull String instanceId, @NotNull IronSource.AD_UNIT adFormat, boolean z2, boolean z3, boolean z4) {
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(instanceId, "instanceId");
        Intrinsics.m151744j(adFormat, "adFormat");
        this.version = version;
        this.instanceId = instanceId;
        this.adFormat = adFormat;
        this.oneFlow = z2;
        this.demandOnly = z3;
        this.multipleAdObjects = z4;
    }

    public /* synthetic */ C13384d3(String str, String str2, IronSource.AD_UNIT ad_unit, boolean z2, boolean z3, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, ad_unit, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? true : z3, (i3 & 32) != 0 ? true : z4);
    }

    @Override // com.json.InterfaceC13421e3
    @NotNull
    /* JADX INFO: renamed from: a */
    public ArrayList<InterfaceC13502g3> mo94175a() {
        ArrayList<InterfaceC13502g3> arrayList = new ArrayList<>();
        arrayList.add(new C13465f3.SdkVersion(this.version));
        arrayList.add(new C13465f3.SubProviderId(this.instanceId));
        arrayList.add(new C13465f3.AdFormatEntity(this.adFormat));
        if (this.oneFlow) {
            arrayList.add(new C13465f3.OneFlow(1));
        }
        if (this.demandOnly) {
            arrayList.add(new C13465f3.DemandOnly(1));
        }
        if (this.multipleAdObjects) {
            arrayList.add(new C13465f3.MultipleAdObjects(1));
        }
        return arrayList;
    }
}
