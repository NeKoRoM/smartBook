package com.facebook.ads.redexgen.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Message;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.common.FbValidationUtils;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.28 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C720128 {
    public static byte[] A00;
    public static String[] A01 = {"NpBoDzCQyjOF8OFx9MsnsgXANanqzzj6", "RSaml0mwJ5MGBXbUX4Y7eJ496TcnwqpH", "O6M6", "HC1y", "xJAb", "6P21Vz3Cvscq5f42i51asuNZrA3r2siu", "D2rYJRkohSsxhH", "5Vn2BbDuwzZpkNg8pcGLkugAGTBH17kk"};
    public static final String A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{61, 32, 32, 32, 48, 48, 48, 48, 48, 48, 48, 48, 48, 33, 33, 33, 33, 33, 33, 33, 33, 49, 49, 49, 44, 78, 101, 98, 104, 101, 98, 107, 44, 120, 99, 44, Ascii.DEL, 105, 126, 122, 101, 111, 105, 44, Ascii.DEL, 121, 111, 111, 105, Ascii.DEL, Ascii.DEL, 44, 49, 44, 44, 85, 66, 89, 83, 91, 82, 72, 82, 79, 67, 69, 86, 68, 72, 92, 82, 78, 73, 78, 72, 69, 73, 95, 72, 76, 83, 89, 95, 69, 95, 66, 78, 72, 91, 73, Ascii.DC2, Ascii.NAK, 19, Ascii.f52488RS, Ascii.DC2, 4, 19, Ascii.ETB, 8, 2, 4, Ascii.f52488RS, Ascii.DC2, 5, 10, Ascii.f52488RS, Ascii.ETB, 4, 19, Ascii.DC2, 8, Ascii.f52490SO, Ascii.f52489SI, 77, 65, 67, 0, 72, 79, 77, 75, 76, 65, 65, 69, 0, 79, 74, 93, 0, 71, 64, 90, 75, 92, 64, 79, 66, 0, 71, 94, 77, 0, 111, 91, 74, 71, 75, 64, 77, 75, 96, 75, 90, 89, 65, 92, 69, 124, 75, 67, 65, 90, 75, 125, 75, 92, 88, 71, 77, 75, Ascii.f52492US, 19, 17, 82, Ascii.SUB, Ascii.f52484GS, Ascii.f52492US, Ascii.f52481EM, Ascii.f52488RS, 19, 19, Ascii.ETB, 82, Ascii.ETB, Ascii.f52484GS, 8, Ascii.f52484GS, Ascii.DC2, Ascii.f52484GS};
    }

    static {
        A01();
        A02 = C720128.class.getSimpleName();
    }

    public static void A02(C9236Zr c9236Zr, Message message) {
        Bundle bundle = message.getData().getBundle(A00(55, 17, 118));
        if (bundle != null) {
            AbstractC75888f.A05(c9236Zr, bundle.getString(A00(90, 23, 32)), bundle.getString(A00(72, 18, 123)));
        }
    }

    public static boolean A03(Context context, String str) {
        PackageManager packageManager;
        if (!A00(171, 19, 29).equals(str) || (packageManager = context.getPackageManager()) == null) {
            return false;
        }
        try {
            boolean validationPassed = FbValidationUtils.isFbSigningCertificateValid(FbValidationUtils.getSigningCertificate(packageManager.getPackageInfo(str, 64)));
            return validationPassed;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
    public static boolean A04(C9236Zr c9236Zr, boolean z2, ServiceConnection serviceConnection) {
        boolean forceBypassValidation;
        boolean forceBypassValidation2;
        boolean z3 = false;
        if (c9236Zr.A04().A9O()) {
            if (!z2) {
                boolean zA1T = C8187Im.A1T(c9236Zr);
                if (A01[1].charAt(26) == '5') {
                    throw new RuntimeException();
                }
                A01[7] = "wVoKdL5DefY3vFtz3wgH19EGFsYG1twM";
                if (!zA1T) {
                    forceBypassValidation = false;
                }
            }
            forceBypassValidation = true;
        } else {
            forceBypassValidation = false;
        }
        if (forceBypassValidation) {
            forceBypassValidation2 = true;
        } else {
            boolean forceBypassValidation3 = A03(c9236Zr, AbstractC8190Ip.A04(z2));
            if (forceBypassValidation3) {
                forceBypassValidation2 = true;
            } else {
                forceBypassValidation2 = false;
            }
        }
        if (!forceBypassValidation2) {
            return false;
        }
        Intent intent = new Intent();
        if (z2) {
            z3 = true;
        } else {
            boolean forceBypassValidation4 = c9236Zr.A04().A9O();
            if (forceBypassValidation4) {
                boolean forceBypassValidation5 = C8187Im.A1T(c9236Zr);
                if (forceBypassValidation5) {
                    z3 = true;
                }
            }
        }
        boolean zBindService = c9236Zr.bindService(intent.setComponent(new ComponentName(AbstractC8190Ip.A04(z3), A00(113, 58, 79))), serviceConnection, 1);
        boolean forceBypassValidation6 = c9236Zr.A04().A9O();
        if (forceBypassValidation6) {
            String str = A00(13, 42, InterfaceC13347c3.d.b.f99516g) + zBindService + A00(0, 13, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
        }
        return zBindService;
    }
}
