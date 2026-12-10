package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.iq */
/* JADX INFO: loaded from: classes5.dex */
public final class C13229iq {

    /* JADX INFO: renamed from: ﻛ */
    private long f98645;

    /* JADX INFO: renamed from: ｋ */
    private b f98646;

    /* JADX INFO: renamed from: ﾒ */
    private String f98647;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.iq$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static class b {

        /* JADX INFO: renamed from: ｋ */
        private String f98648;

        /* JADX INFO: renamed from: ﾒ */
        private int f98649;

        public b(int i3, String str) {
            this.f98649 = i3;
            this.f98648 = str;
        }

        /* JADX INFO: renamed from: ﻐ */
        public final int m92920() {
            return this.f98649;
        }

        /* JADX INFO: renamed from: ﻛ */
        public final String m92921() {
            return this.f98648;
        }
    }

    public C13229iq(String str, int i3, String str2, long j3) {
        this.f98647 = str;
        this.f98645 = j3;
        this.f98646 = new b(i3, str2);
    }

    /* JADX INFO: renamed from: ﻐ */
    public final long m92916() {
        return this.f98645;
    }

    /* JADX INFO: renamed from: ｋ */
    public final String m92917() {
        return this.f98647;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final JSONObject m92918() throws JSONException {
        return !TextUtils.isEmpty(this.f98647) ? new JSONObject(this.f98647) : new JSONObject();
    }

    /* JADX INFO: renamed from: ﾒ */
    public final b m92919() {
        return this.f98646;
    }
}
