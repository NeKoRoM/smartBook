package com.json;

import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.pm */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0005B\u001d\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/pm;", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "a", "Lcom/ironsource/b5;", "Lcom/ironsource/b5;", "auctionResponse", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isOneFlow", "<init>", "(Lcom/ironsource/b5;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13917pm {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final C13313b5 auctionResponse;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isOneFlow;

    /* JADX INFO: renamed from: com.ironsource.pm$a */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/pm$a;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "ADM_KEY", "c", "ONE_FLOW_KEY", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "MULTIPLE_AD_OBJECTS_KEY", "e", "ADS_INTERNAL_INFO_KEY", "f", "ADS_INTERNAL_INFO_SUCCESS_KEY", "g", "ADS_INTERNAL_INFO_ERROR_KEY", "h", "ADS_INTERNAL_INFO_DATA_KEY", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f102537a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String ADM_KEY = "adm";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final String ONE_FLOW_KEY = "isOneFlow";

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final String MULTIPLE_AD_OBJECTS_KEY = "isMultipleAdObjects";

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final String ADS_INTERNAL_INFO_KEY = "adsInternalInfo";

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final String ADS_INTERNAL_INFO_SUCCESS_KEY = "success";

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final String ADS_INTERNAL_INFO_ERROR_KEY = "error";

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        public static final String ADS_INTERNAL_INFO_DATA_KEY = "data";

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13917pm() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public C13917pm(@Nullable C13313b5 c13313b5, boolean z2) {
        this.auctionResponse = c13313b5;
        this.isOneFlow = z2;
    }

    public /* synthetic */ C13917pm(C13313b5 c13313b5, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : c13313b5, (i3 & 2) != 0 ? false : z2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final HashMap<String, String> m97484a() {
        AuctionServerData serverData;
        HashMap<String, String> map = new HashMap<>();
        map.put("isOneFlow", String.valueOf(this.isOneFlow));
        map.put("isMultipleAdObjects", C13781a.f101796g);
        List<C13646k0> listMo95785a = C13439el.INSTANCE.m94448d().mo94416B().mo95785a();
        String string = (listMo95785a != null ? new JSONObject().put("success", true).put("data", listMo95785a) : new JSONObject().put("success", false).put("error", "Failed to get ad internal info")).toString();
        Intrinsics.m151743i(string, "if (jsonAdInternalInfo !…    .toString()\n        }");
        map.put(a.ADS_INTERNAL_INFO_KEY, string);
        C13313b5 c13313b5 = this.auctionResponse;
        if (c13313b5 != null && (serverData = c13313b5.getServerData()) != null) {
            map.put("adm", serverData.m94779a());
            map.putAll(serverData.m94780b());
        }
        return map;
    }
}
