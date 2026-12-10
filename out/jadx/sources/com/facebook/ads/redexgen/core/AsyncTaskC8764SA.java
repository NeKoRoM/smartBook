package com.facebook.ads.redexgen.core;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.SA */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AsyncTaskC8764SA extends AsyncTask<String, Void, C8765SB> {
    public static byte[] A05;
    public static String[] A06 = {"naFNcZuGe", "C9JAYYW4", "8H9N3VrVfLlJ9IUdYMoO", "YylQBw7bkupjVtNcwFivzoGwGcTau", "utPcy8I9vNMcCezdgtn", "ehhspVm5", "7sb5kaLRz1R8p", "m"};
    public static final String A07;
    public static final Set<String> A08;
    public C75317j A00;
    public InterfaceC8743Rp A01;
    public InterfaceC8763S9 A02;
    public Map<String, String> A03;
    public Map<String, String> A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final C8765SB A00(String... strArr) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return null;
        }
        String[] strArr2 = A06;
        if (strArr2[4].length() == strArr2[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr3 = A06;
        strArr3[3] = "OBWBCzNqNMhSgl0vUrcBODbII9DBW";
        strArr3[2] = "nuEeWi2rsMih0JuNdplL";
        try {
            String str = strArr[0];
            if (!TextUtils.isEmpty(str) && !A08.contains(str)) {
                String strA02 = A02(str);
                if (this.A03 != null && !this.A03.isEmpty()) {
                    for (Map.Entry<String, String> entry : this.A03.entrySet()) {
                        strA02 = A03(strA02, entry.getKey(), entry.getValue());
                    }
                }
                int i3 = 1;
                while (true) {
                    int i4 = i3 + 1;
                    if (i3 > 2) {
                        return null;
                    }
                    if (A06(strA02)) {
                        return new C8765SB(this.A01);
                    }
                    i3 = i4;
                }
            }
            return null;
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
            return null;
        }
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{75, 62, 43, 105, 56, Ascii.f52489SI, Ascii.f52489SI, Ascii.DC2, Ascii.f52489SI, 93, Ascii.DC2, Ascii.f52480CR, Ascii.CAN, 19, Ascii.DC4, 19, Ascii.SUB, 93, 8, Ascii.f52489SI, 17, 71, 93, Ascii.f52489SI, 0, Ascii.f52489SI, 2, 1, 9, 54, 45, 52, 52};
    }

    static {
        A04();
        A07 = AsyncTaskC8764SA.class.getSimpleName();
        A08 = new HashSet();
        A08.add(A01(0, 1, 15));
        A08.add(A01(29, 4, 63));
    }

    public AsyncTaskC8764SA(C75317j c75317j) {
        this(c75317j, null, null);
    }

    public AsyncTaskC8764SA(C75317j c75317j, Map<String, String> extraData) {
        this(c75317j, extraData, null);
    }

    public AsyncTaskC8764SA(C75317j c75317j, Map<String, String> extraData, Map<String, String> postData) {
        this.A00 = c75317j;
        this.A03 = extraData != null ? new HashMap(extraData) : null;
        this.A04 = postData != null ? new HashMap(postData) : null;
    }

    private String A02(String str) {
        try {
            return A03(str, A01(23, 6, 9), AbstractC8351LV.A01(this.A00.A03().A6P()));
        } catch (Exception unused) {
            return str;
        }
    }

    private String A03(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str;
        }
        String strA01 = A01(3, 1, 49);
        if (str.contains(strA01)) {
            strA01 = A01(1, 1, 127);
        }
        StringBuilder sbAppend = new StringBuilder().append(str).append(strA01).append(str2);
        String prepend = A01(2, 1, 113);
        StringBuilder sbAppend2 = sbAppend.append(prepend);
        String prepend2 = URLEncoder.encode(str3);
        return sbAppend2.append(prepend2).toString();
    }

    private final void A05(C8765SB response) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (this.A02 != null) {
                this.A02.AEf(response);
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }

    private boolean A06(String str) {
        InterfaceC8743Rp interfaceC8743RpAER;
        InterfaceC8744Rq interfaceC8744RqA00 = C8762S8.A00(this.A00);
        try {
            if (this.A04 == null || this.A04.size() == 0) {
                interfaceC8743RpAER = interfaceC8744RqA00.AER(str, new C8758S4());
            } else {
                C8758S4 params = new C8758S4();
                params.A05(this.A04);
                interfaceC8743RpAER = interfaceC8744RqA00.AES(str, params.A08());
            }
            this.A01 = interfaceC8743RpAER;
        } catch (Exception e3) {
            Log.e(A07, A01(4, 19, 26) + str, e3);
        }
        return this.A01 != null && this.A01.A8R() == 200;
    }

    public final void A07(InterfaceC8763S9 interfaceC8763S9) {
        this.A02 = interfaceC8763S9;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ C8765SB doInBackground(String[] strArr) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return null;
        }
        try {
            return A00(strArr);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        if (this.A02 != null) {
            this.A02.AEd();
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(C8765SB c8765sb) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            A05(c8765sb);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
