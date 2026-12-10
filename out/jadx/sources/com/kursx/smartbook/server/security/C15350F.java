package com.kursx.smartbook.server.security;

import android.content.pm.Signature;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.kursx.smartbook.server.security.F */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR2\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00040\rj\b\u0012\u0004\u0012\u00020\u0004`\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/server/security/F;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "c", "Landroid/content/pm/Signature;", "sign", "Ljava/math/BigInteger;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/pm/Signature;)Ljava/math/BigInteger;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "a", "()Ljava/util/ArrayList;", "setArr", "(Ljava/util/ArrayList;)V", "arr", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class C15350F {

    /* JADX INFO: renamed from: a */
    public static final C15350F f114998a = new C15350F();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static ArrayList arr = new ArrayList();

    private C15350F() {
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m106514a() {
        return arr;
    }

    /* JADX INFO: renamed from: b */
    public final BigInteger m106515b(Signature sign) throws CertificateException {
        Intrinsics.m151744j(sign, "sign");
        byte[] byteArray = sign.toByteArray();
        Intrinsics.m151743i(byteArray, "toByteArray(...)");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
        CertificateFactory certificateFactory = CertificateFactory.getInstance(m106517d());
        Intrinsics.m151743i(certificateFactory, "getInstance(...)");
        Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
        Intrinsics.m151742h(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
        BigInteger bigIntegerAdd = ((X509Certificate) certificateGenerateCertificate).getSerialNumber().add(new BigInteger(m106516c()));
        Intrinsics.m151743i(bigIntegerAdd, "add(...)");
        return bigIntegerAdd;
    }

    /* JADX INFO: renamed from: c */
    public final String m106516c() {
        return "1";
    }

    /* JADX INFO: renamed from: d */
    public final String m106517d() {
        return "X509";
    }
}
