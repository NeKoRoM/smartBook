package com.pgl.ssdk;

import com.pgl.ssdk.ces.out.DungeonFlag;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.pgl.ssdk.j */
/* JADX INFO: loaded from: classes11.dex */
public class C18328j {
    @DungeonFlag
    /* JADX INFO: renamed from: a */
    private static C18323e m119281a(ByteBuffer byteBuffer) throws NoSuchAlgorithmException, C18311a, CertificateException {
        ByteBuffer byteBufferM119278a = C18325g.m119278a(byteBuffer);
        byteBufferM119278a.get(new byte[byteBufferM119278a.remaining()]);
        byteBufferM119278a.flip();
        byteBufferM119278a.position(0);
        C18325g.m119278a(byteBufferM119278a);
        byte[] bArrM119280b = C18325g.m119280b(C18325g.m119278a(byteBufferM119278a));
        try {
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(bArrM119280b));
            if (certificateGenerateCertificate instanceof X509Certificate) {
                return new C18323e(String.valueOf(((X509Certificate) certificateGenerateCertificate).getSubjectDN()), bArrM119280b);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<C18323e> m119282a(InterfaceC18332n interfaceC18332n, AbstractC18315c.a aVar) throws IOException, C18324f {
        try {
            try {
                ByteBuffer byteBufferM119278a = C18325g.m119278a(C18325g.m119277a(interfaceC18332n, aVar, 1896449818).f130516a);
                if (!byteBufferM119278a.hasRemaining()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (byteBufferM119278a.hasRemaining()) {
                    try {
                        arrayList.add(m119281a(C18325g.m119278a(byteBufferM119278a)));
                    } catch (NoSuchAlgorithmException | CertificateException unused) {
                    }
                }
                return arrayList;
            } catch (C18311a | BufferUnderflowException unused2) {
                return null;
            }
        } catch (C18327i e3) {
            throw new C18324f(e3.getMessage());
        }
    }
}
