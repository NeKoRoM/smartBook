package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.Map;
import okio.Utf8;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9029WT extends AbstractRunnableC8294KY {
    public static byte[] A01;
    public static String[] A02 = {"Cp4y0jGzgjmlhNOtolFVOVefspLcmrKL", "5GK8sLOcHtszB", "AOLPTOXU9sJ8f7mkW5imzLW9uvMXwnIa", "cYEf6saXY9z3veQOBiLayO", "AetyrNGNYAsiijDpUFLgJdlj31dZpeYf", "GwgqZOf2k60xdBESFLM8urtE7U9bH", "vGNTznilo2MQ1OpS5sYGGd", "eyCkGrJdBkkJqznMzmMtN6FzCpyOGqXF"};
    public final /* synthetic */ C75317j A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A02[4].charAt(20) == '2') {
                throw new RuntimeException();
            }
            A02[5] = "yU9Q3i2imseGifaShK33hUjg5wmSv";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 100);
            i6++;
        }
    }

    public static void A02() {
        A01 = new byte[]{4, Ascii.DLE, Ascii.f52490SO, -49, 7, 2, 4, 6, 3, Ascii.DLE, Ascii.DLE, Ascii.f52482FF, -49, 2, 5, Ascii.DC4, -49, -19, -16, -28, -30, -19, 0, -28, -16, -10, -17, -11, -26, -13, -12, -2, 1, -11, -13, -2, -15, -11, 1, 7, 0, 6, -9, 4, 5, -13, -21, -25, -7, -5, -8, -21, -22, -27, -7, -21, -7, -7, -17, -11, -12, -27, -17, -22, 67, 59, 55, 73, 75, 72, 59, 58, 53, 73, 59, 73, 73, Utf8.REPLACEMENT_BYTE, 69, 68, 53, 74, Utf8.REPLACEMENT_BYTE, 67, 59};
    }

    static {
        A02();
    }

    public C9029WT(C75317j c75317j) {
        this.A00 = c75317j;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        SharedPreferences sharedPreferences = null;
        try {
            sharedPreferences = this.A00.getApplicationContext().getSharedPreferences(ProcessUtils.getProcessSpecificName(A00(0, 31, 61), this.A00), 0);
            Map<String, ?> all = sharedPreferences.getAll();
            if (all.size() > 1) {
                C8219JI.A06(this.A00, C8762S8.A00(this.A00), all);
            }
            sharedPreferences.edit().clear().apply();
            sharedPreferences.edit().putString(A00(45, 19, 34), this.A00.A08().A02()).putString(A00(64, 21, IronSourceConstants.FIRST_INSTANCE_RESULT), C8376Lu.A02(this.A00.A08().A01())).apply();
        } catch (JSONException e3) {
            this.A00.A07().AA0(A00(31, 14, 46), IronSourceConstants.BN_AUCTION_SUCCESS, new C75638F(e3));
            sharedPreferences.edit().clear().apply();
        }
        synchronized (C8219JI.class) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (Map.Entry entry : C8219JI.A02.entrySet()) {
                editorEdit.putInt((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
            }
            editorEdit.apply();
            C8219JI.A03.set(2);
        }
    }
}
