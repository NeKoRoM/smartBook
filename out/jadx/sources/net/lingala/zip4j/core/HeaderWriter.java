package net.lingala.zip4j.core;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.AESExtraDataRecord;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.LocalFileHeader;
import net.lingala.zip4j.model.Zip64EndCentralDirLocator;
import net.lingala.zip4j.model.Zip64EndCentralDirRecord;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.p413io.SplitOutputStream;
import net.lingala.zip4j.util.Raw;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes4.dex */
public class HeaderWriter {

    /* JADX INFO: renamed from: a */
    private final int f183521a = 50;

    /* JADX INFO: renamed from: a */
    private byte[] m161175a(ArrayList arrayList) throws ZipException {
        if (arrayList == null) {
            throw new ZipException("input byte array list is null, cannot conver to byte array");
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        byte[] bArr = new byte[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            bArr[i3] = Byte.parseByte((String) arrayList.get(i3));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    private void m161176b(byte[] bArr, ArrayList arrayList) throws ZipException {
        if (arrayList == null || bArr == null) {
            throw new ZipException("one of the input parameters is null, cannot copy byte array to array list");
        }
        for (byte b3 : bArr) {
            arrayList.add(Byte.toString(b3));
        }
    }

    /* JADX INFO: renamed from: c */
    private int m161177c(ArrayList arrayList, int i3) throws ZipException {
        if (arrayList == null) {
            throw new ZipException("file headers are null, cannot calculate number of entries on this disk");
        }
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            if (((FileHeader) arrayList.get(i5)).m161344g() == i3 - 1) {
                i4++;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: f */
    private void m161178f(SplitOutputStream splitOutputStream, LocalFileHeader localFileHeader, long j3, long j4, byte[] bArr, boolean z2) throws ZipException {
        if (splitOutputStream == null) {
            throw new ZipException("invalid output stream, cannot update compressed size for local file header");
        }
        try {
            if (!localFileHeader.m161397s()) {
                splitOutputStream.seek(j3 + j4);
                splitOutputStream.write(bArr);
            } else {
                if (bArr.length != 8) {
                    throw new ZipException("attempting to write a non 8-byte compressed size block for a zip64 file");
                }
                splitOutputStream.seek(j3 + j4 + 12 + ((long) localFileHeader.m161387i()) + 12);
                splitOutputStream.write(bArr);
            }
        } catch (IOException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: h */
    private int m161179h(ZipModel zipModel, OutputStream outputStream) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot write central directory");
        }
        if (zipModel.m161441a() == null || zipModel.m161441a().m161284a() == null || zipModel.m161441a().m161284a().size() <= 0) {
            return 0;
        }
        int iM161181k = 0;
        for (int i3 = 0; i3 < zipModel.m161441a().m161284a().size(); i3++) {
            iM161181k += m161181k(zipModel, (FileHeader) zipModel.m161441a().m161284a().get(i3), outputStream);
        }
        return iM161181k;
    }

    /* JADX INFO: renamed from: i */
    private void m161180i(ZipModel zipModel, OutputStream outputStream, int i3, long j3) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("zip model or output stream is null, cannot write end of central directory record");
        }
        try {
            ArrayList arrayList = new ArrayList();
            byte[] bArr = new byte[2];
            byte[] bArr2 = new byte[4];
            byte[] bArr3 = new byte[8];
            Raw.m161551j(bArr2, 0, (int) zipModel.m161442b().m161293e());
            m161176b(bArr2, arrayList);
            Raw.m161553l(bArr, 0, (short) zipModel.m161442b().m161290b());
            m161176b(bArr, arrayList);
            Raw.m161553l(bArr, 0, (short) zipModel.m161442b().m161291c());
            m161176b(bArr, arrayList);
            if (zipModel.m161441a() == null || zipModel.m161441a().m161284a() == null) {
                throw new ZipException("invalid central directory/file headers, cannot write end of central directory record");
            }
            int size = zipModel.m161441a().m161284a().size();
            Raw.m161553l(bArr, 0, (short) (zipModel.m161449l() ? m161177c(zipModel.m161441a().m161284a(), zipModel.m161442b().m161290b()) : size));
            m161176b(bArr, arrayList);
            Raw.m161553l(bArr, 0, (short) size);
            m161176b(bArr, arrayList);
            Raw.m161551j(bArr2, 0, i3);
            m161176b(bArr2, arrayList);
            if (j3 > 4294967295L) {
                Raw.m161552k(bArr3, 0, 4294967295L);
                System.arraycopy(bArr3, 0, bArr2, 0, 4);
                m161176b(bArr2, arrayList);
            } else {
                Raw.m161552k(bArr3, 0, j3);
                System.arraycopy(bArr3, 0, bArr2, 0, 4);
                m161176b(bArr2, arrayList);
            }
            int length = zipModel.m161442b().m161289a() != null ? zipModel.m161442b().m161289a().length() : 0;
            Raw.m161553l(bArr, 0, (short) length);
            m161176b(bArr, arrayList);
            if (length > 0) {
                m161176b(zipModel.m161442b().m161289a().getBytes(), arrayList);
            }
            outputStream.write(m161175a(arrayList));
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: k */
    private int m161181k(ZipModel zipModel, FileHeader fileHeader, OutputStream outputStream) throws ZipException {
        boolean z2;
        boolean z3;
        int i3;
        int iM161569l;
        if (fileHeader == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot write local file header");
        }
        try {
            ArrayList arrayList = new ArrayList();
            byte[] bArr = new byte[2];
            byte[] bArr2 = new byte[4];
            byte[] bArr3 = new byte[8];
            byte[] bArr4 = {0, 0};
            byte[] bArr5 = {0, 0, 0, 0};
            Raw.m161551j(bArr2, 0, fileHeader.m161355r());
            m161176b(bArr2, arrayList);
            Raw.m161553l(bArr, 0, (short) fileHeader.m161357t());
            m161176b(bArr, arrayList);
            Raw.m161553l(bArr, 0, (short) fileHeader.m161358u());
            m161176b(bArr, arrayList);
            m161176b(fileHeader.m161351n(), arrayList);
            Raw.m161553l(bArr, 0, (short) fileHeader.m161341d());
            m161176b(bArr, arrayList);
            Raw.m161551j(bArr2, 0, fileHeader.m161352o());
            m161176b(bArr2, arrayList);
            Raw.m161551j(bArr2, 0, (int) fileHeader.m161342e());
            m161176b(bArr2, arrayList);
            if (fileHeader.m161340c() >= 4294967295L || fileHeader.m161356s() + 50 >= 4294967295L) {
                Raw.m161552k(bArr3, 0, 4294967295L);
                System.arraycopy(bArr3, 0, bArr2, 0, 4);
                m161176b(bArr2, arrayList);
                m161176b(bArr2, arrayList);
                z2 = true;
            } else {
                Raw.m161552k(bArr3, 0, fileHeader.m161340c());
                System.arraycopy(bArr3, 0, bArr2, 0, 4);
                m161176b(bArr2, arrayList);
                Raw.m161552k(bArr3, 0, fileHeader.m161356s());
                System.arraycopy(bArr3, 0, bArr2, 0, 4);
                m161176b(bArr2, arrayList);
                z2 = false;
            }
            Raw.m161553l(bArr, 0, (short) fileHeader.m161350m());
            m161176b(bArr, arrayList);
            byte[] bArr6 = new byte[4];
            if (fileHeader.m161353p() > 4294967295L) {
                Raw.m161552k(bArr3, 0, 4294967295L);
                System.arraycopy(bArr3, 0, bArr6, 0, 4);
                z3 = true;
            } else {
                Raw.m161552k(bArr3, 0, fileHeader.m161353p());
                System.arraycopy(bArr3, 0, bArr6, 0, 4);
                z3 = false;
            }
            if (z2 || z3) {
                i3 = z2 ? 20 : 4;
                if (z3) {
                    i3 += 8;
                }
            } else {
                i3 = 0;
            }
            if (fileHeader.m161339b() != null) {
                i3 += 11;
            }
            Raw.m161553l(bArr, 0, (short) i3);
            m161176b(bArr, arrayList);
            m161176b(bArr4, arrayList);
            Raw.m161553l(bArr, 0, (short) fileHeader.m161344g());
            m161176b(bArr, arrayList);
            m161176b(bArr4, arrayList);
            if (fileHeader.m161346i() != null) {
                m161176b(fileHeader.m161346i(), arrayList);
            } else {
                m161176b(bArr5, arrayList);
            }
            m161176b(bArr6, arrayList);
            if (Zip4jUtil.m161581x(zipModel.m161443c())) {
                byte[] bytes = fileHeader.m161349l().getBytes(zipModel.m161443c());
                m161176b(bytes, arrayList);
                iM161569l = bytes.length;
            } else {
                m161176b(Zip4jUtil.m161563f(fileHeader.m161349l()), arrayList);
                iM161569l = Zip4jUtil.m161569l(fileHeader.m161349l());
            }
            int i4 = 46 + iM161569l;
            if (z2 || z3) {
                zipModel.m161459v(true);
                Raw.m161553l(bArr, 0, (short) 1);
                m161176b(bArr, arrayList);
                int i5 = z2 ? 16 : 0;
                if (z3) {
                    i5 += 8;
                }
                Raw.m161553l(bArr, 0, (short) i5);
                m161176b(bArr, arrayList);
                int i6 = 4 + i4;
                if (z2) {
                    Raw.m161552k(bArr3, 0, fileHeader.m161356s());
                    m161176b(bArr3, arrayList);
                    Raw.m161552k(bArr3, 0, fileHeader.m161340c());
                    m161176b(bArr3, arrayList);
                    i4 += 20;
                } else {
                    i4 = i6;
                }
                if (z3) {
                    Raw.m161552k(bArr3, 0, fileHeader.m161353p());
                    m161176b(bArr3, arrayList);
                    i4 += 8;
                }
            }
            if (fileHeader.m161339b() != null) {
                AESExtraDataRecord aESExtraDataRecordM161339b = fileHeader.m161339b();
                Raw.m161553l(bArr, 0, (short) aESExtraDataRecordM161339b.m161275d());
                m161176b(bArr, arrayList);
                Raw.m161553l(bArr, 0, (short) aESExtraDataRecordM161339b.m161274c());
                m161176b(bArr, arrayList);
                Raw.m161553l(bArr, 0, (short) aESExtraDataRecordM161339b.m161277f());
                m161176b(bArr, arrayList);
                m161176b(aESExtraDataRecordM161339b.m161276e().getBytes(), arrayList);
                m161176b(new byte[]{(byte) aESExtraDataRecordM161339b.m161272a()}, arrayList);
                Raw.m161553l(bArr, 0, (short) aESExtraDataRecordM161339b.m161273b());
                m161176b(bArr, arrayList);
                i4 += 11;
            }
            outputStream.write(m161175a(arrayList));
            return i4;
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m161182m(ZipModel zipModel, OutputStream outputStream) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("zip model or output stream is null, cannot write zip64 end of central directory locator");
        }
        try {
            ArrayList arrayList = new ArrayList();
            byte[] bArr = new byte[4];
            byte[] bArr2 = new byte[8];
            Raw.m161551j(bArr, 0, 117853008);
            m161176b(bArr, arrayList);
            Raw.m161551j(bArr, 0, zipModel.m161446f().m161411a());
            m161176b(bArr, arrayList);
            Raw.m161552k(bArr2, 0, zipModel.m161446f().m161412b());
            m161176b(bArr2, arrayList);
            Raw.m161551j(bArr, 0, zipModel.m161446f().m161413c());
            m161176b(bArr, arrayList);
            outputStream.write(m161175a(arrayList));
        } catch (ZipException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m161183n(ZipModel zipModel, OutputStream outputStream, int i3, long j3) throws ZipException {
        int i4;
        if (zipModel == null || outputStream == null) {
            throw new ZipException("zip model or output stream is null, cannot write zip64 end of central directory record");
        }
        try {
            ArrayList arrayList = new ArrayList();
            byte[] bArr = new byte[2];
            byte[] bArr2 = {0, 0};
            byte[] bArr3 = new byte[4];
            byte[] bArr4 = new byte[8];
            Raw.m161551j(bArr3, 0, 101075792);
            m161176b(bArr3, arrayList);
            Raw.m161552k(bArr4, 0, 44L);
            m161176b(bArr4, arrayList);
            if (zipModel.m161441a() == null || zipModel.m161441a().m161284a() == null || zipModel.m161441a().m161284a().size() <= 0) {
                m161176b(bArr2, arrayList);
                m161176b(bArr2, arrayList);
            } else {
                Raw.m161553l(bArr, 0, (short) ((FileHeader) zipModel.m161441a().m161284a().get(0)).m161357t());
                m161176b(bArr, arrayList);
                Raw.m161553l(bArr, 0, (short) ((FileHeader) zipModel.m161441a().m161284a().get(0)).m161358u());
                m161176b(bArr, arrayList);
            }
            Raw.m161551j(bArr3, 0, zipModel.m161442b().m161290b());
            m161176b(bArr3, arrayList);
            Raw.m161551j(bArr3, 0, zipModel.m161442b().m161291c());
            m161176b(bArr3, arrayList);
            if (zipModel.m161441a() == null || zipModel.m161441a().m161284a() == null) {
                throw new ZipException("invalid central directory/file headers, cannot write end of central directory record");
            }
            int size = zipModel.m161441a().m161284a().size();
            if (zipModel.m161449l()) {
                m161177c(zipModel.m161441a().m161284a(), zipModel.m161442b().m161290b());
                i4 = 0;
            } else {
                i4 = size;
            }
            Raw.m161552k(bArr4, 0, i4);
            m161176b(bArr4, arrayList);
            Raw.m161552k(bArr4, 0, size);
            m161176b(bArr4, arrayList);
            Raw.m161552k(bArr4, 0, i3);
            m161176b(bArr4, arrayList);
            Raw.m161552k(bArr4, 0, j3);
            m161176b(bArr4, arrayList);
            outputStream.write(m161175a(arrayList));
        } catch (ZipException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m161184d(ZipModel zipModel, OutputStream outputStream) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot finalize zip file");
        }
        try {
            long jM161292d = zipModel.m161442b().m161292d();
            int iM161179h = m161179h(zipModel, outputStream);
            if (zipModel.m161450m()) {
                if (zipModel.m161447h() == null) {
                    zipModel.m161458u(new Zip64EndCentralDirRecord());
                }
                if (zipModel.m161446f() == null) {
                    zipModel.m161457t(new Zip64EndCentralDirLocator());
                }
                zipModel.m161446f().m161415e(((long) iM161179h) + jM161292d);
                if (outputStream instanceof SplitOutputStream) {
                    zipModel.m161446f().m161414d(((SplitOutputStream) outputStream).m161267a());
                    zipModel.m161446f().m161417g(((SplitOutputStream) outputStream).m161267a() + 1);
                } else {
                    zipModel.m161446f().m161414d(0);
                    zipModel.m161446f().m161417g(1);
                }
                m161183n(zipModel, outputStream, iM161179h, jM161292d);
                m161182m(zipModel, outputStream);
            }
            m161180i(zipModel, outputStream, iM161179h, jM161292d);
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m161185e(ZipModel zipModel, OutputStream outputStream) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot finalize zip file without validations");
        }
        long jM161292d = zipModel.m161442b().m161292d();
        int iM161179h = m161179h(zipModel, outputStream);
        if (zipModel.m161450m()) {
            if (zipModel.m161447h() == null) {
                zipModel.m161458u(new Zip64EndCentralDirRecord());
            }
            if (zipModel.m161446f() == null) {
                zipModel.m161457t(new Zip64EndCentralDirLocator());
            }
            zipModel.m161446f().m161415e(((long) iM161179h) + jM161292d);
            m161183n(zipModel, outputStream, iM161179h, jM161292d);
            m161182m(zipModel, outputStream);
        }
        m161180i(zipModel, outputStream, iM161179h, jM161292d);
    }

    /* JADX INFO: renamed from: g */
    public void m161186g(LocalFileHeader localFileHeader, long j3, int i3, ZipModel zipModel, byte[] bArr, int i4, SplitOutputStream splitOutputStream) throws ZipException {
        SplitOutputStream splitOutputStream2;
        boolean z2;
        String str;
        if (localFileHeader == null || j3 < 0 || zipModel == null) {
            throw new ZipException("invalid input parameters, cannot update local file header");
        }
        try {
            if (i4 != splitOutputStream.m161267a()) {
                File file = new File(zipModel.m161448i());
                String parent = file.getParent();
                String strM161580w = Zip4jUtil.m161580w(file.getName());
                String str2 = parent + System.getProperty("file.separator");
                if (i4 < 9) {
                    str = str2 + strM161580w + ".z0" + (i4 + 1);
                } else {
                    str = str2 + strM161580w + ".z" + (i4 + 1);
                }
                splitOutputStream2 = new SplitOutputStream(new File(str));
                z2 = true;
            } else {
                splitOutputStream2 = splitOutputStream;
                z2 = false;
            }
            long jM161268b = splitOutputStream2.m161268b();
            if (i3 == 14) {
                splitOutputStream2.seek(j3 + ((long) i3));
                splitOutputStream2.write(bArr);
            } else if (i3 == 18) {
                m161178f(splitOutputStream2, localFileHeader, j3, i3, bArr, zipModel.m161450m());
            }
            if (z2) {
                splitOutputStream2.close();
            } else {
                splitOutputStream.seek(jM161268b);
            }
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: j */
    public int m161187j(LocalFileHeader localFileHeader, OutputStream outputStream) throws ZipException, IOException {
        if (localFileHeader == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot write extended local header");
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        Raw.m161551j(bArr, 0, 134695760);
        m161176b(bArr, arrayList);
        Raw.m161551j(bArr, 0, (int) localFileHeader.m161382d());
        m161176b(bArr, arrayList);
        long jM161380b = localFileHeader.m161380b();
        if (jM161380b >= 2147483647L) {
            jM161380b = 2147483647L;
        }
        Raw.m161551j(bArr, 0, (int) jM161380b);
        m161176b(bArr, arrayList);
        long jM161393o = localFileHeader.m161393o();
        Raw.m161551j(bArr, 0, (int) (jM161393o < 2147483647L ? jM161393o : 2147483647L));
        m161176b(bArr, arrayList);
        byte[] bArrM161175a = m161175a(arrayList);
        outputStream.write(bArrM161175a);
        return bArrM161175a.length;
    }

    /* JADX INFO: renamed from: l */
    public int m161188l(ZipModel zipModel, LocalFileHeader localFileHeader, OutputStream outputStream) throws ZipException {
        boolean z2;
        if (localFileHeader == null) {
            throw new ZipException("input parameters are null, cannot write local file header");
        }
        try {
            ArrayList arrayList = new ArrayList();
            byte[] bArr = new byte[2];
            byte[] bArr2 = new byte[4];
            byte[] bArr3 = new byte[8];
            byte[] bArr4 = {0, 0, 0, 0, 0, 0, 0, 0};
            Raw.m161551j(bArr2, 0, localFileHeader.m161392n());
            m161176b(bArr2, arrayList);
            Raw.m161553l(bArr, 0, (short) localFileHeader.m161394p());
            m161176b(bArr, arrayList);
            m161176b(localFileHeader.m161388j(), arrayList);
            Raw.m161553l(bArr, 0, (short) localFileHeader.m161381c());
            m161176b(bArr, arrayList);
            Raw.m161551j(bArr2, 0, localFileHeader.m161389k());
            m161176b(bArr2, arrayList);
            Raw.m161551j(bArr2, 0, (int) localFileHeader.m161382d());
            m161176b(bArr2, arrayList);
            if (localFileHeader.m161393o() + 50 >= 4294967295L) {
                Raw.m161552k(bArr3, 0, 4294967295L);
                System.arraycopy(bArr3, 0, bArr2, 0, 4);
                m161176b(bArr2, arrayList);
                m161176b(bArr2, arrayList);
                zipModel.m161459v(true);
                localFileHeader.m161377N(true);
                z2 = true;
            } else {
                Raw.m161552k(bArr3, 0, localFileHeader.m161380b());
                System.arraycopy(bArr3, 0, bArr2, 0, 4);
                m161176b(bArr2, arrayList);
                Raw.m161552k(bArr3, 0, localFileHeader.m161393o());
                System.arraycopy(bArr3, 0, bArr2, 0, 4);
                m161176b(bArr2, arrayList);
                localFileHeader.m161377N(false);
                z2 = false;
            }
            Raw.m161553l(bArr, 0, (short) localFileHeader.m161387i());
            m161176b(bArr, arrayList);
            int i3 = z2 ? 20 : 0;
            if (localFileHeader.m161379a() != null) {
                i3 += 11;
            }
            Raw.m161553l(bArr, 0, (short) i3);
            m161176b(bArr, arrayList);
            if (Zip4jUtil.m161581x(zipModel.m161443c())) {
                byte[] bytes = localFileHeader.m161386h().getBytes(zipModel.m161443c());
                m161176b(bytes, arrayList);
                int length = bytes.length;
            } else {
                m161176b(Zip4jUtil.m161563f(localFileHeader.m161386h()), arrayList);
                Zip4jUtil.m161569l(localFileHeader.m161386h());
            }
            if (z2) {
                Raw.m161553l(bArr, 0, (short) 1);
                m161176b(bArr, arrayList);
                Raw.m161553l(bArr, 0, (short) 16);
                m161176b(bArr, arrayList);
                Raw.m161552k(bArr3, 0, localFileHeader.m161393o());
                m161176b(bArr3, arrayList);
                m161176b(bArr4, arrayList);
            }
            if (localFileHeader.m161379a() != null) {
                AESExtraDataRecord aESExtraDataRecordM161379a = localFileHeader.m161379a();
                Raw.m161553l(bArr, 0, (short) aESExtraDataRecordM161379a.m161275d());
                m161176b(bArr, arrayList);
                Raw.m161553l(bArr, 0, (short) aESExtraDataRecordM161379a.m161274c());
                m161176b(bArr, arrayList);
                Raw.m161553l(bArr, 0, (short) aESExtraDataRecordM161379a.m161277f());
                m161176b(bArr, arrayList);
                m161176b(aESExtraDataRecordM161379a.m161276e().getBytes(), arrayList);
                m161176b(new byte[]{(byte) aESExtraDataRecordM161379a.m161272a()}, arrayList);
                Raw.m161553l(bArr, 0, (short) aESExtraDataRecordM161379a.m161273b());
                m161176b(bArr, arrayList);
            }
            byte[] bArrM161175a = m161175a(arrayList);
            outputStream.write(bArrM161175a);
            return bArrM161175a.length;
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }
}
