package com.facebook.ads.redexgen.core;

import android.os.AsyncTask;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Km */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AsyncTaskC8308Km extends AsyncTask<AbstractC8756S2, Void, InterfaceC8743Rp> implements InterfaceC8753Rz {
    public static byte[] A04;
    public static String[] A05 = {"QrFR9YxtZmjHUVEKV6oKE4DdGtsrpc8H", "TwcoDq13NGDzrd27uf1NctQWIs88CxA5", "DEQUIzHs8EHMaJWbR5cSGVZv3Gss2W35", "Ai8rFQMQjE1asV4GIWZxLQq3VKhMcnMa", "Q3dsJQvnRhhndIZBGw2JIf13CD9aK", "FSoxIZL2zci1XZCD3aOfhtBMx8TI21HW", "XwCxwzkF49MOW0uOTgxgRHHne1dL58CR", "45IZuxFnerodSJSRUIhMDhHmCeiAV"};
    public InterfaceC8745Rr A00;
    public C8288KS A01;
    public Exception A02;
    public Executor A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final InterfaceC8743Rp A00(AbstractC8756S2... abstractC8756S2Arr) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return null;
        }
        String[] strArr = A05;
        if (strArr[5].charAt(28) != strArr[2].charAt(28)) {
            throw new RuntimeException();
        }
        A05[6] = "rZqzIjYv4aJ5FL2pEqspRVXwv6AN0NL2";
        try {
            if (abstractC8756S2Arr != null) {
                try {
                    if (abstractC8756S2Arr.length > 0) {
                        InterfaceC8743Rp interfaceC8743RpA0J = this.A01.A0J(abstractC8756S2Arr[0]);
                        if (this.A01.A0K().A04() && interfaceC8743RpA0J != null) {
                            String.format(Locale.US, A01(108, 21, 5), Integer.valueOf(interfaceC8743RpA0J.A8R()), interfaceC8743RpA0J.getUrl(), interfaceC8743RpA0J.A6X());
                        }
                        if (interfaceC8743RpA0J != null) {
                            return interfaceC8743RpA0J;
                        }
                        throw new IllegalStateException(A01(87, 21, 59));
                    }
                } catch (Exception e3) {
                    this.A02 = e3;
                    if (this.A01.A0K().A04()) {
                        String.format(Locale.US, A01(64, 23, 95), e3.getMessage());
                    }
                    cancel(true);
                    return null;
                }
            }
            throw new IllegalArgumentException(A01(0, 64, 49));
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
            return null;
        }
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            int i7 = bArrCopyOfRange[i6] - i5;
            if (A05[0].charAt(24) != 'G') {
                throw new RuntimeException();
            }
            A05[0] = "mnFvayeDWU8YlLMMxELrFm0bGTjKFJH1";
            bArrCopyOfRange[i6] = (byte) (i7 - 20);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-119, -76, -115, -71, -71, -75, -105, -86, -74, -70, -86, -72, -71, -103, -90, -72, -80, 101, -71, -90, -80, -86, -72, 101, -86, -67, -90, -88, -71, -79, -66, 101, -76, -77, -86, 101, -90, -73, -84, -70, -78, -86, -77, -71, 101, -76, -85, 101, -71, -66, -75, -86, 101, -115, -71, -71, -75, -105, -86, -74, -70, -86, -72, -71, -69, -57, -57, -61, -109, -27, -40, -28, -24, -40, -26, -25, -109, -39, -44, -36, -33, -40, -41, -83, -109, -104, -26, -105, -61, -61, -65, 111, -63, -76, -62, -65, -66, -67, -62, -76, 111, -72, -62, 111, -67, -60, -69, -69, 107, 126, -116, -119, -120, -121, -116, 126, 83, 57, 62, 125, 57, 65, 62, -116, 66, 83, 35, 62, -116};
    }

    static {
        A02();
    }

    public AsyncTaskC8308Km(C8288KS c8288ks, InterfaceC8745Rr interfaceC8745Rr, Executor executor) {
        this.A01 = c8288ks;
        this.A00 = interfaceC8745Rr;
        this.A03 = executor;
    }

    private final void A03(InterfaceC8743Rp result) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.ABa(result);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }

    public final void A04(AbstractC8756S2 abstractC8756S2) {
        super.executeOnExecutor(this.A03, abstractC8756S2);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ InterfaceC8743Rp doInBackground(AbstractC8756S2[] abstractC8756S2Arr) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return null;
        }
        try {
            return A00(abstractC8756S2Arr);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.A00.ABt(this.A02);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(InterfaceC8743Rp interfaceC8743Rp) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            A03(interfaceC8743Rp);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
