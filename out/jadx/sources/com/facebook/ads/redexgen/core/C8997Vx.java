package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vx */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8997Vx implements InterfaceC8745Rr {
    public static byte[] A03;
    public static String[] A04 = {"vUQacvUb1jgaOB1nXCILUaEr4ItZ5QEs", "N", "ozPzI", "iemFS7qx3ItQSdDQeBrvuJ9y9CMkfIqY", "EwROMxnfRd6F7268i4EpvPtVg3hQf", "a", "qVu8", "3RxrE6NsEsLt8TXu"};
    public final /* synthetic */ long A00;
    public final /* synthetic */ C8267K6 A01;
    public final /* synthetic */ C8270K9 A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 120);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{82, 87, 4, 82, 0, 80, 80, 4, 60, 62, 57, 61, 105, Utf8.REPLACEMENT_BYTE, 111, 62, 44, 53, 41, 40, 35, Ascii.f52488RS, 5, 3, Ascii.SYN, Ascii.DC2, Ascii.f52489SI, 9, 8, 92, 70, 78, 120, 111, 107, 120, 111, 61, 120, 111, 111, 114, 111, 61, 114, 126, 126, 104, 111, 111, 120, 121, 124, 74, 93, 89, 74, 93, Ascii.f52489SI, 93, 74, 95, 67, 70, 74, 75, Ascii.f52489SI, 92, 90, 76, 76, 74, 92, 92, 73, 90, 67, 67, 86, Utf8.REPLACEMENT_BYTE, 62, 19, Utf8.REPLACEMENT_BYTE, 61, 32, 60, 53, 36, 53, Ascii.DLE, 17, 58, Ascii.f52480CR, Ascii.f52480CR, Ascii.DLE, Ascii.f52480CR};
    }

    static {
        A01();
    }

    public C8997Vx(C8270K9 c8270k9, C8267K6 c8267k6, long j3) {
        this.A02 = c8270k9;
        this.A01 = c8267k6;
        this.A00 = j3;
    }

    private final void A02(C8757S3 c8757s3) {
        AbstractC8266K5.A06(this.A01);
        try {
            InterfaceC8743Rp response = c8757s3.A00();
            if (response != null) {
                String strA6X = response.A6X();
                C8273KC serverResponse = this.A02.A05.A06(this.A02.A04, strA6X, this.A00);
                if (serverResponse.A01() == EnumC8272KB.A03) {
                    C8993Vt c8993Vt = (C8993Vt) serverResponse;
                    String strA04 = c8993Vt.A04();
                    AdErrorType adErrorTypeAdErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(c8993Vt.A03(), AdErrorType.ERROR_MESSAGE);
                    if (strA04 != null) {
                        strA6X = strA04;
                    }
                    this.A02.A04.A0E().A3H(C8376Lu.A01(this.A02.A00), adErrorTypeAdErrorTypeFromCode.getErrorCode(), strA6X, adErrorTypeAdErrorTypeFromCode.isPublicError());
                    this.A02.A0D(C8242Jg.A01(adErrorTypeAdErrorTypeFromCode, strA6X));
                    return;
                }
            }
            AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
            String message = c8757s3.getMessage();
            InterfaceC70980S interfaceC70980SA0E = this.A02.A04.A0E();
            long jA01 = C8376Lu.A01(this.A02.A00);
            int errorCode = adErrorType.getErrorCode();
            boolean zIsPublicError = adErrorType.isPublicError();
            if (A04[2].length() == 29) {
                throw new RuntimeException();
            }
            A04[4] = "NZ18w";
            interfaceC70980SA0E.A3H(jA01, errorCode, message, zIsPublicError);
            this.A02.A0D(C8242Jg.A01(adErrorType, message));
        } catch (JSONException e3) {
            AdErrorType adErrorType2 = AdErrorType.NETWORK_ERROR;
            String errorMessage = c8757s3.getMessage();
            this.A02.A04.A0E().A3H(C8376Lu.A01(this.A02.A00), adErrorType2.getErrorCode(), A00(16, 15, 30) + e3.getMessage(), adErrorType2.isPublicError());
            this.A02.A0D(C8242Jg.A01(adErrorType2, errorMessage));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8745Rr
    public final void ABa(InterfaceC8743Rp interfaceC8743Rp) {
        AbstractC8255Ju.A05(A00(79, 10, 40), A00(52, 27, 87), A00(0, 8, 30));
        if (interfaceC8743Rp != null) {
            String strA6X = interfaceC8743Rp.A6X();
            int iA02 = C8187Im.A02(this.A02.A04);
            String[] strArr = A04;
            String str = strArr[5];
            String response = strArr[1];
            if (str.length() != response.length()) {
                throw new RuntimeException();
            }
            A04[2] = "kblvpkFa8oUK1ItVGqcsW93nH";
            if (iA02 > 0) {
                C8303Kh.A00(this.A02.A04).A0C(strA6X);
            }
            AbstractC8266K5.A06(this.A01);
            this.A02.A0N(strA6X, this.A00, this.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8745Rr
    public final void ABt(Exception exc) {
        AbstractC8255Ju.A05(A00(89, 7, 7), A00(31, 21, 101), A00(8, 8, IronSourceConstants.FIRST_INSTANCE_RESULT));
        if (C8757S3.class.equals(exc.getClass())) {
            A02((C8757S3) exc);
            return;
        }
        AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
        String errorMessage = exc.getMessage();
        this.A02.A04.A0E().A3H(C8376Lu.A01(this.A02.A00), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
        this.A02.A0D(C8242Jg.A01(adErrorType, errorMessage));
    }
}
