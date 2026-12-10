package com.bytedance.sdk.openadsdk.core.YoT.p166Sg;

import android.text.TextUtils;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class YFl extends C6649tN implements Comparable<YFl> {
    public long YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.Sg.YFl$YFl, reason: collision with other inner class name */
    public static class C28301YFl {

        /* JADX INFO: renamed from: Sg */
        private final long f66355Sg;
        private final String YFl;

        /* JADX INFO: renamed from: tN */
        private C6649tN.tN f66356tN = C6649tN.tN.TRACKING_URL;
        private boolean AlY = false;

        public C28301YFl(String str, long j3) {
            this.YFl = str;
            this.f66355Sg = j3;
        }

        public YFl YFl() {
            return new YFl(this.f66355Sg, this.YFl, this.f66356tN, Boolean.valueOf(this.AlY));
        }
    }

    protected YFl(long j3, String str, C6649tN.tN tNVar, Boolean bool) {
        super(str, tNVar, bool);
        this.YFl = j3;
    }

    public static int YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        String[] strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (strArrSplit.length == 3) {
            try {
                return (int) ((Integer.parseInt(strArrSplit[0]) * 3600000) + (Integer.parseInt(strArrSplit[1]) * MBridgeCommon.DEFAULT_LOAD_TIMEOUT) + (Float.parseFloat(strArrSplit[2]) * 1000.0f));
            } catch (Throwable unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public int compareTo(YFl yFl) {
        if (yFl == null) {
            return 1;
        }
        long j3 = this.YFl;
        long j4 = yFl.YFl;
        if (j3 > j4) {
            return 1;
        }
        return j3 < j4 ? -1 : 0;
    }

    public JSONObject YFl() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", m59006tN());
        jSONObject.put("trackingMilliseconds", this.YFl);
        return jSONObject;
    }

    public boolean YFl(long j3) {
        return this.YFl <= j3 && !m59007wN();
    }
}
