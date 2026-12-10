package net.lingala.zip4j.p413io;

import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.zip.CRC32;
import net.lingala.zip4j.core.HeaderWriter;
import net.lingala.zip4j.crypto.AESEncrpyter;
import net.lingala.zip4j.crypto.IEncrypter;
import net.lingala.zip4j.crypto.StandardEncrypter;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.AESExtraDataRecord;
import net.lingala.zip4j.model.CentralDirectory;
import net.lingala.zip4j.model.EndCentralDirRecord;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.LocalFileHeader;
import net.lingala.zip4j.model.Zip64EndCentralDirLocator;
import net.lingala.zip4j.model.Zip64EndCentralDirRecord;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.util.Raw;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes5.dex */
public class CipherOutputStream extends BaseOutputStream {

    /* JADX INFO: renamed from: b */
    protected OutputStream f183584b;

    /* JADX INFO: renamed from: c */
    private File f183585c;

    /* JADX INFO: renamed from: d */
    protected FileHeader f183586d;

    /* JADX INFO: renamed from: f */
    protected LocalFileHeader f183587f;

    /* JADX INFO: renamed from: g */
    private IEncrypter f183588g;

    /* JADX INFO: renamed from: h */
    protected ZipParameters f183589h;

    /* JADX INFO: renamed from: i */
    protected ZipModel f183590i;

    /* JADX INFO: renamed from: j */
    private long f183591j;

    /* JADX INFO: renamed from: k */
    protected CRC32 f183592k;

    /* JADX INFO: renamed from: l */
    private long f183593l;

    /* JADX INFO: renamed from: m */
    private byte[] f183594m;

    /* JADX INFO: renamed from: n */
    private int f183595n;

    public CipherOutputStream(OutputStream outputStream, ZipModel zipModel) {
        this.f183584b = outputStream;
        m161259k(zipModel);
        this.f183592k = new CRC32();
        this.f183591j = 0L;
        this.f183593l = 0L;
        this.f183594m = new byte[16];
        this.f183595n = 0;
    }

    /* JADX INFO: renamed from: b */
    private void m161252b() throws ZipException {
        String strM161579v;
        int i3;
        FileHeader fileHeader = new FileHeader();
        this.f183586d = fileHeader;
        fileHeader.m161333V(33639248);
        this.f183586d.m161335X(20);
        this.f183586d.m161336Y(20);
        if (this.f183589h.m161471n() && this.f183589h.m161465e() == 99) {
            this.f183586d.m161313B(99);
            this.f183586d.m161363z(m161255g(this.f183589h));
        } else {
            this.f183586d.m161313B(this.f183589h.m161463c());
        }
        if (this.f183589h.m161471n()) {
            this.f183586d.m161319H(true);
            this.f183586d.m161320I(this.f183589h.m161465e());
        }
        if (this.f183589h.m161474q()) {
            this.f183586d.m161330S((int) Zip4jUtil.m161583z(System.currentTimeMillis()));
            if (!Zip4jUtil.m161581x(this.f183589h.m161466f())) {
                throw new ZipException("fileNameInZip is null or empty");
            }
            strM161579v = this.f183589h.m161466f();
        } else {
            this.f183586d.m161330S((int) Zip4jUtil.m161583z(Zip4jUtil.m161577t(this.f183585c, this.f183589h.m161470m())));
            this.f183586d.m161334W(this.f183585c.length());
            strM161579v = Zip4jUtil.m161579v(this.f183585c.getAbsolutePath(), this.f183589h.m161468i(), this.f183589h.m161464d());
        }
        if (!Zip4jUtil.m161581x(strM161579v)) {
            throw new ZipException("fileName is null or empty. unable to create file header");
        }
        this.f183586d.m161325N(strM161579v);
        if (Zip4jUtil.m161581x(this.f183590i.m161443c())) {
            this.f183586d.m161326O(Zip4jUtil.m161570m(strM161579v, this.f183590i.m161443c()));
        } else {
            this.f183586d.m161326O(Zip4jUtil.m161569l(strM161579v));
        }
        OutputStream outputStream = this.f183584b;
        if (outputStream instanceof SplitOutputStream) {
            this.f183586d.m161318G(((SplitOutputStream) outputStream).m161267a());
        } else {
            this.f183586d.m161318G(0);
        }
        this.f183586d.m161321J(new byte[]{(byte) (!this.f183589h.m161474q() ? m161257i(this.f183585c) : 0), 0, 0, 0});
        if (this.f183589h.m161474q()) {
            this.f183586d.m161317F(strM161579v.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) || strM161579v.endsWith("\\"));
        } else {
            this.f183586d.m161317F(this.f183585c.isDirectory());
        }
        if (this.f183586d.m161360w()) {
            this.f183586d.m161312A(0L);
            this.f183586d.m161334W(0L);
        } else if (!this.f183589h.m161474q()) {
            long jM161573p = Zip4jUtil.m161573p(this.f183585c);
            if (this.f183589h.m161463c() != 0) {
                this.f183586d.m161312A(0L);
            } else if (this.f183589h.m161465e() == 0) {
                this.f183586d.m161312A(12 + jM161573p);
            } else if (this.f183589h.m161465e() == 99) {
                int iM161461a = this.f183589h.m161461a();
                if (iM161461a == 1) {
                    i3 = 8;
                } else {
                    if (iM161461a != 3) {
                        throw new ZipException("invalid aes key strength, cannot determine key sizes");
                    }
                    i3 = 16;
                }
                this.f183586d.m161312A(((long) i3) + jM161573p + 12);
            } else {
                this.f183586d.m161312A(0L);
            }
            this.f183586d.m161334W(jM161573p);
        }
        if (this.f183589h.m161471n() && this.f183589h.m161465e() == 0) {
            this.f183586d.m161314C(this.f183589h.m161469l());
        }
        byte[] bArr = new byte[2];
        bArr[0] = Raw.m161542a(m161256h(this.f183586d.m161361x(), this.f183589h.m161463c()));
        if ((Zip4jUtil.m161581x(this.f183590i.m161443c()) && this.f183590i.m161443c().equalsIgnoreCase("UTF8")) || Zip4jUtil.m161565h(this.f183586d.m161349l()).equals("UTF8")) {
            bArr[1] = 8;
        } else {
            bArr[1] = 0;
        }
        this.f183586d.m161328Q(bArr);
    }

    /* JADX INFO: renamed from: c */
    private void m161253c() throws ZipException {
        if (this.f183586d == null) {
            throw new ZipException("file header is null, cannot create local file header");
        }
        LocalFileHeader localFileHeader = new LocalFileHeader();
        this.f183587f = localFileHeader;
        localFileHeader.m161374K(67324752);
        this.f183587f.m161376M(this.f183586d.m161358u());
        this.f183587f.m161400v(this.f183586d.m161341d());
        this.f183587f.m161371H(this.f183586d.m161352o());
        this.f183587f.m161375L(this.f183586d.m161356s());
        this.f183587f.m161368E(this.f183586d.m161350m());
        this.f183587f.m161367D(this.f183586d.m161349l());
        this.f183587f.m161404z(this.f183586d.m161361x());
        this.f183587f.m161364A(this.f183586d.m161345h());
        this.f183587f.m161398t(this.f183586d.m161339b());
        this.f183587f.m161401w(this.f183586d.m161342e());
        this.f183587f.m161399u(this.f183586d.m161340c());
        this.f183587f.m161370G((byte[]) this.f183586d.m161351n().clone());
    }

    /* JADX INFO: renamed from: d */
    private void m161254d(byte[] bArr, int i3, int i4) throws IOException {
        IEncrypter iEncrypter = this.f183588g;
        if (iEncrypter != null) {
            try {
                iEncrypter.mo161214a(bArr, i3, i4);
            } catch (ZipException e3) {
                throw new IOException(e3.getMessage());
            }
        }
        this.f183584b.write(bArr, i3, i4);
        long j3 = i4;
        this.f183591j += j3;
        this.f183593l += j3;
    }

    /* JADX INFO: renamed from: g */
    private AESExtraDataRecord m161255g(ZipParameters zipParameters) throws ZipException {
        if (zipParameters == null) {
            throw new ZipException("zip parameters are null, cannot generate AES Extra Data record");
        }
        AESExtraDataRecord aESExtraDataRecord = new AESExtraDataRecord();
        aESExtraDataRecord.m161281j(39169L);
        aESExtraDataRecord.m161280i(7);
        aESExtraDataRecord.m161282k("AE");
        aESExtraDataRecord.m161283l(2);
        if (zipParameters.m161461a() == 1) {
            aESExtraDataRecord.m161278g(1);
        } else {
            if (zipParameters.m161461a() != 3) {
                throw new ZipException("invalid AES key strength, cannot generate AES Extra data record");
            }
            aESExtraDataRecord.m161278g(3);
        }
        aESExtraDataRecord.m161279h(zipParameters.m161463c());
        return aESExtraDataRecord;
    }

    /* JADX INFO: renamed from: h */
    private int[] m161256h(boolean z2, int i3) {
        int[] iArr = new int[8];
        if (z2) {
            iArr[0] = 1;
        } else {
            iArr[0] = 0;
        }
        if (i3 != 8) {
            iArr[1] = 0;
            iArr[2] = 0;
        }
        if (this.f183584b instanceof SplitOutputStream) {
            iArr[3] = 0;
        } else {
            iArr[3] = 1;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: i */
    private int m161257i(File file) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null, cannot get file attributes");
        }
        if (!file.exists()) {
            return 0;
        }
        if (file.isDirectory()) {
            return file.isHidden() ? 18 : 16;
        }
        if (!file.canWrite() && file.isHidden()) {
            return 3;
        }
        if (file.canWrite()) {
            return file.isHidden() ? 2 : 0;
        }
        return 1;
    }

    /* JADX INFO: renamed from: j */
    private void m161258j() throws ZipException {
        if (!this.f183589h.m161471n()) {
            this.f183588g = null;
            return;
        }
        int iM161465e = this.f183589h.m161465e();
        if (iM161465e == 0) {
            this.f183588g = new StandardEncrypter(this.f183589h.m161467h(), this.f183589h.m161469l());
        } else {
            if (iM161465e != 99) {
                throw new ZipException("invalid encprytion method");
            }
            this.f183588g = new AESEncrpyter(this.f183589h.m161467h(), this.f183589h.m161461a());
        }
    }

    /* JADX INFO: renamed from: k */
    private void m161259k(ZipModel zipModel) {
        if (zipModel == null) {
            this.f183590i = new ZipModel();
        } else {
            this.f183590i = zipModel;
        }
        if (this.f183590i.m161442b() == null) {
            this.f183590i.m161452o(new EndCentralDirRecord());
        }
        if (this.f183590i.m161441a() == null) {
            this.f183590i.m161451n(new CentralDirectory());
        }
        if (this.f183590i.m161441a().m161284a() == null) {
            this.f183590i.m161441a().m161285b(new ArrayList());
        }
        if (this.f183590i.m161444d() == null) {
            this.f183590i.m161454q(new ArrayList());
        }
        OutputStream outputStream = this.f183584b;
        if ((outputStream instanceof SplitOutputStream) && ((SplitOutputStream) outputStream).m161270d()) {
            this.f183590i.m161455r(true);
            this.f183590i.m161456s(((SplitOutputStream) this.f183584b).m161269c());
        }
        this.f183590i.m161442b().m161302n(101010256L);
    }

    /* JADX INFO: renamed from: a */
    public void mo161260a() throws ZipException, IOException {
        int i3 = this.f183595n;
        if (i3 != 0) {
            m161254d(this.f183594m, 0, i3);
            this.f183595n = 0;
        }
        if (this.f183589h.m161471n() && this.f183589h.m161465e() == 99) {
            IEncrypter iEncrypter = this.f183588g;
            if (!(iEncrypter instanceof AESEncrpyter)) {
                throw new ZipException("invalid encrypter for AES encrypted file");
            }
            this.f183584b.write(((AESEncrpyter) iEncrypter).m161216e());
            this.f183593l += 10;
            this.f183591j += 10;
        }
        this.f183586d.m161312A(this.f183593l);
        this.f183587f.m161399u(this.f183593l);
        long value = this.f183592k.getValue();
        if (this.f183586d.m161361x()) {
            if (this.f183586d.m161345h() == 99) {
                value = 0;
            } else if (this.f183586d.m161345h() == 0 && ((int) value) != this.f183589h.m161469l()) {
                throw new ZipException("source file CRC and calculated CRC do not match for file: " + this.f183586d.m161349l());
            }
        }
        if (this.f183589h.m161471n() && this.f183589h.m161465e() == 99) {
            this.f183586d.m161314C(0L);
            this.f183587f.m161401w(0L);
        } else {
            this.f183586d.m161314C(value);
            this.f183587f.m161401w(value);
        }
        this.f183590i.m161444d().add(this.f183587f);
        this.f183590i.m161441a().m161284a().add(this.f183586d);
        HeaderWriter headerWriter = new HeaderWriter();
        OutputStream outputStream = this.f183584b;
        if (outputStream instanceof SplitOutputStream) {
            byte[] bArr = new byte[4];
            if (this.f183587f.m161397s()) {
                byte[] bArr2 = new byte[8];
                Raw.m161552k(bArr2, 0, this.f183587f.m161380b());
                headerWriter.m161186g(this.f183587f, this.f183586d.m161353p(), 18, this.f183590i, bArr2, this.f183586d.m161344g(), (SplitOutputStream) this.f183584b);
            } else {
                Raw.m161551j(bArr, 0, (int) this.f183587f.m161380b());
                headerWriter.m161186g(this.f183587f, this.f183586d.m161353p(), 18, this.f183590i, bArr, this.f183586d.m161344g(), (SplitOutputStream) this.f183584b);
            }
            if (this.f183587f.m161382d() != 0) {
                Raw.m161551j(bArr, 0, (int) this.f183587f.m161382d());
                headerWriter.m161186g(this.f183587f, this.f183586d.m161353p(), 14, this.f183590i, bArr, this.f183586d.m161344g(), (SplitOutputStream) this.f183584b);
            }
        } else {
            this.f183591j += (long) headerWriter.m161187j(this.f183587f, outputStream);
        }
        this.f183592k.reset();
        this.f183593l = 0L;
        this.f183588g = null;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = this.f183584b;
        if (outputStream != null) {
            outputStream.close();
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo161261e() throws ZipException {
        int iM161267a;
        if (this.f183584b instanceof SplitOutputStream) {
            this.f183590i.m161442b().m161301m(((SplitOutputStream) this.f183584b).m161268b());
            iM161267a = ((SplitOutputStream) this.f183584b).m161267a();
        } else {
            this.f183590i.m161442b().m161301m(this.f183591j);
            iM161267a = 0;
        }
        if (this.f183590i.m161450m()) {
            if (this.f183590i.m161447h() == null) {
                this.f183590i.m161458u(new Zip64EndCentralDirRecord());
            }
            if (this.f183590i.m161446f() == null) {
                this.f183590i.m161457t(new Zip64EndCentralDirLocator());
            }
            this.f183590i.m161446f().m161414d(iM161267a);
            this.f183590i.m161446f().m161417g(iM161267a + 1);
        }
        this.f183590i.m161442b().m161299k(iM161267a);
        this.f183590i.m161442b().m161300l(iM161267a);
        new HeaderWriter().m161184d(this.f183590i, this.f183584b);
    }

    /* JADX INFO: renamed from: l */
    public void mo161262l(File file, ZipParameters zipParameters) throws ZipException {
        if (!zipParameters.m161474q() && file == null) {
            throw new ZipException("input file is null");
        }
        if (!zipParameters.m161474q() && !Zip4jUtil.m161559b(file)) {
            throw new ZipException("input file does not exist");
        }
        try {
            this.f183585c = file;
            this.f183589h = (ZipParameters) zipParameters.clone();
            if (zipParameters.m161474q()) {
                if (!Zip4jUtil.m161581x(this.f183589h.m161466f())) {
                    throw new ZipException("file name is empty for external stream");
                }
                if (this.f183589h.m161466f().endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) || this.f183589h.m161466f().endsWith("\\")) {
                    this.f183589h.m161479v(false);
                    this.f183589h.m161480w(-1);
                    this.f183589h.m161477t(0);
                }
            } else if (this.f183585c.isDirectory()) {
                this.f183589h.m161479v(false);
                this.f183589h.m161480w(-1);
                this.f183589h.m161477t(0);
            }
            m161252b();
            m161253c();
            if (this.f183590i.m161449l() && (this.f183590i.m161441a() == null || this.f183590i.m161441a().m161284a() == null || this.f183590i.m161441a().m161284a().size() == 0)) {
                byte[] bArr = new byte[4];
                Raw.m161551j(bArr, 0, 134695760);
                this.f183584b.write(bArr);
                this.f183591j += 4;
            }
            OutputStream outputStream = this.f183584b;
            if (!(outputStream instanceof SplitOutputStream)) {
                long j3 = this.f183591j;
                if (j3 == 4) {
                    this.f183586d.m161331T(4L);
                } else {
                    this.f183586d.m161331T(j3);
                }
            } else if (this.f183591j == 4) {
                this.f183586d.m161331T(4L);
            } else {
                this.f183586d.m161331T(((SplitOutputStream) outputStream).m161268b());
            }
            this.f183591j += (long) new HeaderWriter().m161188l(this.f183590i, this.f183587f, this.f183584b);
            if (this.f183589h.m161471n()) {
                m161258j();
                if (this.f183588g != null) {
                    if (zipParameters.m161465e() == 0) {
                        byte[] bArrM161237c = ((StandardEncrypter) this.f183588g).m161237c();
                        this.f183584b.write(bArrM161237c);
                        this.f183591j += (long) bArrM161237c.length;
                        this.f183593l += (long) bArrM161237c.length;
                    } else if (zipParameters.m161465e() == 99) {
                        byte[] bArrM161217f = ((AESEncrpyter) this.f183588g).m161217f();
                        byte[] bArrM161215d = ((AESEncrpyter) this.f183588g).m161215d();
                        this.f183584b.write(bArrM161217f);
                        this.f183584b.write(bArrM161215d);
                        this.f183591j += (long) (bArrM161217f.length + bArrM161215d.length);
                        this.f183593l += (long) (bArrM161217f.length + bArrM161215d.length);
                    }
                }
            }
            this.f183592k.reset();
        } catch (CloneNotSupportedException e3) {
            throw new ZipException(e3);
        } catch (ZipException e4) {
            throw e4;
        } catch (Exception e5) {
            throw new ZipException(e5);
        }
    }

    @Override // net.lingala.zip4j.p413io.BaseOutputStream, java.io.OutputStream
    public void write(int i3) throws IOException {
        write(new byte[]{(byte) i3}, 0, 1);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        bArr.getClass();
        if (bArr.length == 0) {
            return;
        }
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        int i5;
        if (i4 == 0) {
            return;
        }
        if (this.f183589h.m161471n() && this.f183589h.m161465e() == 99) {
            int i6 = this.f183595n;
            if (i6 != 0) {
                if (i4 < 16 - i6) {
                    System.arraycopy(bArr, i3, this.f183594m, i6, i4);
                    this.f183595n += i4;
                    return;
                }
                System.arraycopy(bArr, i3, this.f183594m, i6, 16 - i6);
                byte[] bArr2 = this.f183594m;
                m161254d(bArr2, 0, bArr2.length);
                i3 = 16 - this.f183595n;
                i4 -= i3;
                this.f183595n = 0;
            }
            if (i4 != 0 && (i5 = i4 % 16) != 0) {
                System.arraycopy(bArr, (i4 + i3) - i5, this.f183594m, 0, i5);
                this.f183595n = i5;
                i4 -= i5;
            }
        }
        if (i4 != 0) {
            m161254d(bArr, i3, i4);
        }
    }
}
