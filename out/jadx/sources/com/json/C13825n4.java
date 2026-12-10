package com.json;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.n4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/n4;", "Lcom/ironsource/w1;", "Lcom/ironsource/u1;", NotificationCompat.CATEGORY_EVENT, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "", "", "a", "Lcom/ironsource/c5;", "Lcom/ironsource/c5;", "auctionData", "<init>", "(Lcom/ironsource/c5;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13825n4 implements InterfaceC14200w1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final AuctionResponseData auctionData;

    /* JADX INFO: renamed from: com.ironsource.n4$a */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f102232a;

        static {
            int[] iArr = new int[EnumC14126u1.values().length];
            try {
                iArr[EnumC14126u1.LOAD_AD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC14126u1.LOAD_AD_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC14126u1.LOAD_AD_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC14126u1.LOAD_AD_FAILED_WITH_REASON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC14126u1.AUCTION_SUCCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC14126u1.AUCTION_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC14126u1.AUCTION_FAILED_NO_CANDIDATES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC14126u1.LOAD_AD_NO_FILL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC14126u1.AD_OPENED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC14126u1.AD_CLOSED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC14126u1.SHOW_AD.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC14126u1.SHOW_AD_FAILED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC14126u1.AD_CLICKED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC14126u1.AD_REWARDED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC14126u1.RELOAD_AD_FAILED_WITH_REASON.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC14126u1.RELOAD_AD_SUCCESS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC14126u1.AD_LEFT_APPLICATION.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            f102232a = iArr;
        }
    }

    public C13825n4(@NotNull AuctionResponseData auctionData) {
        Intrinsics.m151744j(auctionData, "auctionData");
        this.auctionData = auctionData;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m97065b(EnumC14126u1 event) {
        switch (a.f102232a[event.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                return true;
            default:
                return false;
        }
    }

    @Override // com.json.InterfaceC14200w1
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(@NotNull EnumC14126u1 event) {
        Intrinsics.m151744j(event, "event");
        HashMap map = new HashMap();
        JSONObject jSONObjectM93855h = this.auctionData.m93855h();
        if (jSONObjectM93855h.length() > 0) {
            map.put("genericParams", jSONObjectM93855h);
        }
        if (m97065b(event)) {
            map.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.auctionData.m93856i()));
            if (!TextUtils.isEmpty(this.auctionData.m93853f())) {
                map.put(IronSourceConstants.AUCTION_FALLBACK, this.auctionData.m93853f());
            }
        }
        if (!TextUtils.isEmpty(this.auctionData.m93854g())) {
            map.put("auctionId", this.auctionData.m93854g());
        }
        return map;
    }
}
