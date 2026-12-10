package com.facebook.ads.redexgen.core;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9034WY implements InterfaceC8207J6 {
    public static byte[] A0D;
    public static String[] A0E = {"KlcQ4aPMCjTEuj6tlqvSPg02tmhmGUou", "NbdeitWOc1zrv1JDjauqKHmjPPhSGwGe", "R4vSD9xrU3uFkHfeeGcLq0xvgbIcHayT", "rvVAUvGslDbkwSzXQ4gHiQTP5zrG", "ljLEgEfbMYnmdR7mWy3vUvMk8HSCwfcz", "YjYM3cC5SO9DuryblpH9N9a8sNamrwLD", "dglxEHbBnsXp5lOZvNi9PFSn5QE5iyod", "nrMzKM4Ejqm74mRasA"};
    public static final String A0F;
    public int A00;
    public long A01;
    public final long A02;
    public final long A03;
    public final ConnectivityManager A04;
    public final C9236Zr A06;
    public final InterfaceC8206J5 A07;
    public final InterfaceC8744Rq A08;
    public volatile boolean A0C;
    public final Runnable A0A = new C9036Wa(this);
    public final Runnable A09 = new C9035WZ(this);
    public final ThreadPoolExecutor A0B = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    public final Handler A05 = new Handler(Looper.getMainLooper());

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0E[2].charAt(25) == '3') {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[3] = "STFGVVXWKW9SjLATYObI8PiLTu9r";
            strArr[7] = "1bj9PcPMGQWJpkILDx";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 77);
            i6++;
        }
    }

    public static void A07() {
        A0D = new byte[]{106, 121, 99, 84, 88, 117, 111, 108, 125, 104, Ascii.DEL, 116, 117, 114, 123, 60, 121, 106, 121, 114, 104, 60, 52, 64, 125, 102, 96, 117, 113, 108, 106, 107, 37, 114, 109, 108, 105, 96, 37, 97, 108, 118, 117, 100, 113, 102, 109, 108, 107, 98, 37, 96, 115, 96, 107, 113, 118, 43, 73, Ascii.DEL, 104, 108, Ascii.DEL, 104, 58, 106, 104, 117, 121, Ascii.DEL, 105, 105, Ascii.DEL, 126, 58, 106, 123, 104, 110, 115, 123, 118, 58, 120, 123, 110, 121, 114, 54, 58, 121, 117, 116, 110, 115, 116, 111, 115, 116, 125, 58, 110, 117, 58, 116, Ascii.DEL, 98, 110, 58, 117, 116, Ascii.DEL, 52, 89, 111, 120, 124, 111, 120, 42, 120, 111, 121, 122, 101, 100, 121, 111, 42, 99, 121, 42, 111, 103, 122, 126, 115, 36, 0, 54, 33, 37, 54, 33, 115, 33, 54, 39, 38, 33, 61, 54, 55, 115, 50, 115, 61, 60, 61, 126, 32, 38, 48, 48, 54, 32, 32, 53, 38, Utf8.REPLACEMENT_BYTE, 115, 32, 39, 50, 39, 38, 32, 115, 48, 60, 55, 54, 115, 60, 53, 115, 70, 112, 103, 99, 112, 103, 53, 98, 116, 102, 53, 96, 123, 116, 119, 121, 112, 53, 97, 122, 53, 101, 103, 122, 118, 112, 102, 102, 53, 116, 121, 121, 53, 112, 99, 112, 123, 97, 102, 57, 53, 97, 103, 108, 124, 123, 114, 53, 116, 114, 116, 124, 123, 59, 57, 1, 3, Ascii.SUB, Ascii.SUB, 3, 4, Ascii.f52480CR, 74, Ascii.f52490SO, 3, Ascii.f52481EM, Ascii.SUB, Ascii.f52493VT, Ascii.f52488RS, 9, 2, 74, Ascii.f52490SO, Ascii.f52492US, Ascii.f52489SI, 74, Ascii.f52488RS, 5, 74, 6, Ascii.f52493VT, 9, 1, 74, 5, Ascii.f52482FF, 74, 9, 5, 4, 4, Ascii.f52489SI, 9, Ascii.f52488RS, 3, Ascii.f52483FS, 3, Ascii.f52488RS, 19, 68, 74, 95, 95, 78, 70, 91, 95, 93, 81, 80, 80, 91, 93, 74, 87, 72, 87, 74, 71, 32, 37, 48, 37, 3, Ascii.DLE, 3, 8, Ascii.DC2, Ascii.NAK, 59, 42, 50, 39, 36, 42, 47};
    }

    static {
        A07();
        A0F = InterfaceC8207J6.class.getSimpleName();
    }

    public C9034WY(C9236Zr c9236Zr, InterfaceC8206J5 interfaceC8206J5) {
        this.A07 = interfaceC8206J5;
        this.A06 = c9236Zr;
        this.A04 = (ConnectivityManager) c9236Zr.getSystemService(A03(293, 12, BuildConfig.API_LEVEL));
        this.A08 = C8762S8.A01(c9236Zr);
        this.A03 = AbstractC8189Io.A0K(c9236Zr);
        this.A02 = AbstractC8189Io.A0J(c9236Zr);
    }

    public static /* synthetic */ int A00(C9034WY c9034wy) {
        int i3 = c9034wy.A00 + 1;
        c9034wy.A00 = i3;
        return i3;
    }

    private void A05() {
        this.A06.A04().A9O();
        this.A00 = 0;
        this.A01 = 0L;
        if (this.A0B.getQueue().size() == 0) {
            this.A07.AB8();
        }
    }

    private void A06() {
        if (this.A00 >= AbstractC8189Io.A09(this.A06)) {
            A05();
            A5X();
            return;
        }
        int i3 = this.A00;
        if (A0E[4].charAt(15) == 'm') {
            String[] strArr = A0E;
            strArr[0] = "48XWu56AgSaDG2v80CTGd4cBK4h9Z0cs";
            strArr[1] = "AYX5vj0PphgSAPbgEesjNh2Dg1h2Tuc1";
            if (i3 == 1) {
                this.A01 = AbstractC8189Io.A0I(this.A06);
            } else {
                long j3 = this.A01 * 2;
                String[] strArr2 = A0E;
                if (strArr2[5].charAt(19) == strArr2[6].charAt(19)) {
                    String[] strArr3 = A0E;
                    strArr3[0] = "1ToF3hMm2VA6KDOeCYlfpYX9EZhWZaCs";
                    strArr3[1] = "Z30ky6DQTC9ucfzgiQKOMI68k5hVrHHu";
                    this.A01 = j3;
                }
            }
            A5Y();
            return;
        }
        throw new RuntimeException();
    }

    private void A08(long j3) {
        this.A05.postDelayed(this.A09, j3);
    }

    private void A09(JSONObject jSONObject) throws JSONException {
        Map<String, String> shortEvnData = this.A06.A03().A59();
        for (Map.Entry<String, String> entry : shortEvnData.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
    }

    public final void A0B() throws Exception {
        try {
            NetworkInfo activeNetwork = this.A04.getActiveNetworkInfo();
            if (activeNetwork == null || !activeNetwork.isConnectedOrConnecting()) {
                if (this.A06.A04().A9O()) {
                    Log.e(A0F, A03(PsExtractor.VIDEO_STREAM_MASK, 46, 39));
                }
                A08(this.A02);
                return;
            }
            this.A06.A04().A9O();
            JSONObject jSONObjectA4w = this.A07.A4w();
            if (jSONObjectA4w == null) {
                this.A06.A04().A9O();
                A05();
                return;
            }
            boolean zA9O = this.A06.A04().A9O();
            String strA03 = A03(309, 6, 43);
            if (zA9O && jSONObjectA4w.has(strA03)) {
                JSONArray jSONArray = jSONObjectA4w.getJSONArray(strA03);
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    String str = A03(4, 19, 81) + i3 + A03(0, 3, 14) + jSONArray.get(i3);
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A03(286, 7, 102), String.valueOf(this.A00));
            A09(jSONObject);
            jSONObjectA4w.put(A03(305, 4, 9), jSONObject);
            C8758S4 c8758s4 = new C8758S4();
            c8758s4.put(A03(315, 7, 6), jSONObjectA4w.toString());
            InterfaceC8743Rp interfaceC8743RpAES = this.A08.AES(this.A06.A04().A7R(), c8758s4.A08());
            String strA6X = interfaceC8743RpAES != null ? interfaceC8743RpAES.A6X() : null;
            if (!TextUtils.isEmpty(strA6X) && interfaceC8743RpAES != null) {
                if (interfaceC8743RpAES.A8R() != 200) {
                    if (this.A06.A04().A9O()) {
                        String responseBody = A0F;
                        Log.e(responseBody, A03(TsExtractor.TS_STREAM_TYPE_DTS, 48, 30) + interfaceC8743RpAES.A8R() + A03(3, 1, 55));
                    }
                    if (interfaceC8743RpAES.A8R() == 413 && C8187Im.A2M(this.A06)) {
                        this.A07.ADH();
                        A05();
                        return;
                    } else {
                        if (jSONObjectA4w.has(strA03)) {
                            this.A07.ABj(jSONObjectA4w.getJSONArray(strA03));
                        }
                        A06();
                        return;
                    }
                }
                if (!this.A07.ABk(new JSONArray(strA6X))) {
                    if (this.A06.A04().A9O()) {
                        Log.w(A0F, A03(186, 54, 88));
                    }
                    A06();
                    return;
                } else {
                    if (this.A07.A9Z()) {
                        if (this.A06.A04().A9O()) {
                            Log.i(A0F, A03(58, 55, 87));
                        }
                        A06();
                        return;
                    }
                    A05();
                    return;
                }
            }
            if (this.A06.A04().A9O()) {
                Log.e(A0F, A03(113, 25, 71));
            }
            if (C8187Im.A2C(this.A06) && jSONObjectA4w.has(strA03)) {
                this.A07.ABj(jSONObjectA4w.getJSONArray(strA03));
            }
            A06();
        } catch (Exception e3) {
            C9236Zr c9236Zr = this.A06;
            String[] strArr = A0E;
            if (strArr[0].charAt(26) != strArr[1].charAt(26)) {
                Exception e4 = new RuntimeException();
                throw e4;
            }
            String[] strArr2 = A0E;
            strArr2[5] = "juVm3rSGrTKw83uGBob9EWWg86xlgGIp";
            strArr2[6] = "uyuZsDIDSXItwx867Sl9CxjwWd0LLO11";
            if (c9236Zr.A04().A9O()) {
                Log.e(A0F, A03(23, 35, 72), e3);
            }
            A06();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8207J6
    public final void A5X() {
        if (this.A0C) {
            return;
        }
        this.A0C = true;
        this.A05.removeCallbacks(this.A09);
        A08(this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8207J6
    public final void A5Y() {
        this.A0C = true;
        this.A05.removeCallbacks(this.A09);
        A08(this.A03);
    }
}
