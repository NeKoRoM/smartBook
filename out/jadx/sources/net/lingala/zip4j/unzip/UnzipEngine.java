package net.lingala.zip4j.unzip;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.zip.CRC32;
import net.lingala.zip4j.core.HeaderReader;
import net.lingala.zip4j.crypto.AESDecrypter;
import net.lingala.zip4j.crypto.IDecrypter;
import net.lingala.zip4j.crypto.StandardDecrypter;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.AESExtraDataRecord;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.LocalFileHeader;
import net.lingala.zip4j.model.UnzipParameters;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.p413io.InflaterInputStream;
import net.lingala.zip4j.p413io.PartInputStream;
import net.lingala.zip4j.p413io.ZipInputStream;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.util.Raw;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes6.dex */
public class UnzipEngine {

    /* JADX INFO: renamed from: a */
    private ZipModel f183765a;

    /* JADX INFO: renamed from: b */
    private FileHeader f183766b;

    /* JADX INFO: renamed from: c */
    private int f183767c = 0;

    /* JADX INFO: renamed from: d */
    private LocalFileHeader f183768d;

    /* JADX INFO: renamed from: e */
    private IDecrypter f183769e;

    /* JADX INFO: renamed from: f */
    private CRC32 f183770f;

    public UnzipEngine(ZipModel zipModel, FileHeader fileHeader) throws ZipException {
        if (zipModel == null || fileHeader == null) {
            throw new ZipException("Invalid parameters passed to StoreUnzip. One or more of the parameters were null");
        }
        this.f183765a = zipModel;
        this.f183766b = fileHeader;
        this.f183770f = new CRC32();
    }

    /* JADX INFO: renamed from: a */
    private int m161503a(AESExtraDataRecord aESExtraDataRecord) throws ZipException {
        if (aESExtraDataRecord == null) {
            throw new ZipException("unable to determine salt length: AESExtraDataRecord is null");
        }
        int iM161272a = aESExtraDataRecord.m161272a();
        if (iM161272a == 1) {
            return 8;
        }
        if (iM161272a == 2) {
            return 12;
        }
        if (iM161272a == 3) {
            return 16;
        }
        throw new ZipException("unable to determine salt length: invalid aes key strength");
    }

    /* JADX INFO: renamed from: c */
    private boolean m161504c() {
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFileM161505d = m161505d();
                if (randomAccessFileM161505d == null) {
                    randomAccessFileM161505d = new RandomAccessFile(new File(this.f183765a.m161448i()), "r");
                }
                LocalFileHeader localFileHeaderM161174n = new HeaderReader(randomAccessFileM161505d).m161174n(this.f183766b);
                this.f183768d = localFileHeaderM161174n;
                if (localFileHeaderM161174n == null) {
                    throw new ZipException("error reading local file header. Is this a valid zip file?");
                }
                if (localFileHeaderM161174n.m161381c() != this.f183766b.m161341d()) {
                    try {
                        randomAccessFileM161505d.close();
                        return false;
                    } catch (IOException | Exception unused) {
                        return false;
                    }
                }
                try {
                    randomAccessFileM161505d.close();
                    return true;
                } catch (IOException | Exception unused2) {
                    return true;
                }
            } catch (FileNotFoundException e3) {
                throw new ZipException(e3);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    randomAccessFile.close();
                } catch (IOException | Exception unused3) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private RandomAccessFile m161505d() throws ZipException {
        String strM161448i;
        if (!this.f183765a.m161449l()) {
            return null;
        }
        int iM161344g = this.f183766b.m161344g();
        int i3 = iM161344g + 1;
        this.f183767c = i3;
        String strM161448i2 = this.f183765a.m161448i();
        if (iM161344g == this.f183765a.m161442b().m161290b()) {
            strM161448i = this.f183765a.m161448i();
        } else if (iM161344g >= 9) {
            strM161448i = strM161448i2.substring(0, strM161448i2.lastIndexOf(".")) + ".z" + i3;
        } else {
            strM161448i = strM161448i2.substring(0, strM161448i2.lastIndexOf(".")) + ".z0" + i3;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(strM161448i, "r");
            if (this.f183767c == 1) {
                byte[] bArr = new byte[4];
                randomAccessFile.read(bArr);
                if (Raw.m161544c(bArr, 0) != 134695760) {
                    throw new ZipException("invalid first part split file signature");
                }
            }
            return randomAccessFile;
        } catch (FileNotFoundException e3) {
            throw new ZipException(e3);
        } catch (IOException e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m161506e(InputStream inputStream, OutputStream outputStream) throws ZipException {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e3) {
                if (Zip4jUtil.m161581x(e3.getMessage()) && e3.getMessage().indexOf(" - Wrong Password?") >= 0) {
                    throw new ZipException(e3.getMessage());
                }
            }
        }
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private RandomAccessFile m161507f(String str) throws ZipException {
        ZipModel zipModel = this.f183765a;
        if (zipModel == null || !Zip4jUtil.m161581x(zipModel.m161448i())) {
            throw new ZipException("input parameter is null in getFilePointer");
        }
        try {
            return this.f183765a.m161449l() ? m161505d() : new RandomAccessFile(new File(this.f183765a.m161448i()), str);
        } catch (FileNotFoundException e3) {
            throw new ZipException(e3);
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: g */
    private byte[] m161508g(RandomAccessFile randomAccessFile) throws ZipException {
        try {
            byte[] bArr = new byte[2];
            randomAccessFile.read(bArr);
            return bArr;
        } catch (IOException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: h */
    private byte[] m161509h(RandomAccessFile randomAccessFile) throws ZipException {
        if (this.f183768d.m161379a() == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[m161503a(this.f183768d.m161379a())];
            randomAccessFile.seek(this.f183768d.m161390l());
            randomAccessFile.read(bArr);
            return bArr;
        } catch (IOException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: m */
    private String m161510m(String str, String str2) {
        if (!Zip4jUtil.m161581x(str2)) {
            str2 = this.f183766b.m161349l();
        }
        return str + System.getProperty("file.separator") + str2;
    }

    /* JADX INFO: renamed from: n */
    private FileOutputStream m161511n(String str, String str2) throws ZipException {
        if (!Zip4jUtil.m161581x(str)) {
            throw new ZipException("invalid output path");
        }
        try {
            File file = new File(m161510m(str, str2));
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
            return new FileOutputStream(file);
        } catch (FileNotFoundException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: o */
    private byte[] m161512o(RandomAccessFile randomAccessFile) throws ZipException {
        try {
            byte[] bArr = new byte[12];
            randomAccessFile.seek(this.f183768d.m161390l());
            randomAccessFile.read(bArr, 0, 12);
            return bArr;
        } catch (IOException e3) {
            throw new ZipException(e3);
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m161513q(RandomAccessFile randomAccessFile) throws ZipException {
        if (this.f183768d == null) {
            throw new ZipException("local file header is null, cannot initialize input stream");
        }
        try {
            m161514r(randomAccessFile);
        } catch (ZipException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m161514r(RandomAccessFile randomAccessFile) throws ZipException {
        LocalFileHeader localFileHeader = this.f183768d;
        if (localFileHeader == null) {
            throw new ZipException("local file header is null, cannot init decrypter");
        }
        if (localFileHeader.m161395q()) {
            if (this.f183768d.m161383e() == 0) {
                this.f183769e = new StandardDecrypter(this.f183766b, m161512o(randomAccessFile));
            } else {
                if (this.f183768d.m161383e() != 99) {
                    throw new ZipException("unsupported encryption method");
                }
                this.f183769e = new AESDecrypter(this.f183768d, m161509h(randomAccessFile), m161508g(randomAccessFile));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m161515b() {
        FileHeader fileHeader = this.f183766b;
        if (fileHeader != null) {
            if (fileHeader.m161345h() != 99) {
                if ((this.f183770f.getValue() & 4294967295L) != this.f183766b.m161342e()) {
                    String str = "invalid CRC for file: " + this.f183766b.m161349l();
                    if (this.f183768d.m161395q() && this.f183768d.m161383e() == 0) {
                        str = str + " - Wrong Password?";
                    }
                    throw new ZipException(str);
                }
                return;
            }
            IDecrypter iDecrypter = this.f183769e;
            if (iDecrypter == null || !(iDecrypter instanceof AESDecrypter)) {
                return;
            }
            byte[] bArrM161206c = ((AESDecrypter) iDecrypter).m161206c();
            byte[] bArrM161209f = ((AESDecrypter) this.f183769e).m161209f();
            byte[] bArr = new byte[10];
            if (bArrM161209f == null) {
                throw new ZipException("CRC (MAC) check failed for " + this.f183766b.m161349l());
            }
            System.arraycopy(bArrM161206c, 0, bArr, 0, 10);
            if (Arrays.equals(bArr, bArrM161209f)) {
                return;
            }
            throw new ZipException("invalid CRC (MAC) for file: " + this.f183766b.m161349l());
        }
    }

    /* JADX INFO: renamed from: i */
    public IDecrypter m161516i() {
        return this.f183769e;
    }

    /* JADX INFO: renamed from: j */
    public FileHeader m161517j() {
        return this.f183766b;
    }

    /* JADX INFO: renamed from: k */
    public ZipInputStream m161518k() throws ZipException {
        long jM161208e;
        if (this.f183766b == null) {
            throw new ZipException("file header is null, cannot get inputstream");
        }
        try {
            RandomAccessFile randomAccessFileM161507f = m161507f("r");
            if (!m161504c()) {
                throw new ZipException("local header and file header do not match");
            }
            m161513q(randomAccessFileM161507f);
            long jM161380b = this.f183768d.m161380b();
            long jM161390l = this.f183768d.m161390l();
            if (this.f183768d.m161395q()) {
                if (this.f183768d.m161383e() == 99) {
                    IDecrypter iDecrypter = this.f183769e;
                    if (!(iDecrypter instanceof AESDecrypter)) {
                        throw new ZipException("invalid decryptor when trying to calculate compressed size for AES encrypted file: " + this.f183766b.m161349l());
                    }
                    jM161380b -= (long) ((((AESDecrypter) iDecrypter).m161208e() + ((AESDecrypter) this.f183769e).m161207d()) + 10);
                    jM161208e = ((AESDecrypter) this.f183769e).m161208e() + ((AESDecrypter) this.f183769e).m161207d();
                } else if (this.f183768d.m161383e() == 0) {
                    jM161208e = 12;
                    jM161380b -= 12;
                }
                jM161390l += jM161208e;
            }
            long j3 = jM161380b;
            int iM161341d = this.f183766b.m161341d();
            if (this.f183766b.m161345h() == 99) {
                if (this.f183766b.m161339b() == null) {
                    throw new ZipException("AESExtraDataRecord does not exist for AES encrypted file: " + this.f183766b.m161349l());
                }
                iM161341d = this.f183766b.m161339b().m161273b();
            }
            randomAccessFileM161507f.seek(jM161390l);
            if (iM161341d == 0) {
                return new ZipInputStream(new PartInputStream(randomAccessFileM161507f, jM161390l, j3, this));
            }
            if (iM161341d == 8) {
                return new ZipInputStream(new InflaterInputStream(randomAccessFileM161507f, jM161390l, j3, this));
            }
            throw new ZipException("compression type not supported");
        } catch (ZipException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: l */
    public LocalFileHeader m161519l() {
        return this.f183768d;
    }

    /* JADX INFO: renamed from: p */
    public ZipModel m161520p() {
        return this.f183765a;
    }

    /* JADX INFO: renamed from: s */
    public RandomAccessFile m161521s() {
        String strM161448i;
        String strM161448i2 = this.f183765a.m161448i();
        if (this.f183767c == this.f183765a.m161442b().m161290b()) {
            strM161448i = this.f183765a.m161448i();
        } else if (this.f183767c >= 9) {
            strM161448i = strM161448i2.substring(0, strM161448i2.lastIndexOf(".")) + ".z" + (this.f183767c + 1);
        } else {
            strM161448i = strM161448i2.substring(0, strM161448i2.lastIndexOf(".")) + ".z0" + (this.f183767c + 1);
        }
        this.f183767c++;
        try {
            if (Zip4jUtil.m161560c(strM161448i)) {
                return new RandomAccessFile(strM161448i, "r");
            }
            throw new IOException("zip split file does not exist: " + strM161448i);
        } catch (ZipException e3) {
            throw new IOException(e3.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [net.lingala.zip4j.unzip.UnzipEngine] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX INFO: renamed from: t */
    public void m161522t(ProgressMonitor progressMonitor, String str, String str2, UnzipParameters unzipParameters) {
        ?? r9;
        if (this.f183765a == null || this.f183766b == null || !Zip4jUtil.m161581x(str)) {
            throw new ZipException("Invalid parameters passed during unzipping file. One or more of the parameters were null");
        }
        ZipInputStream zipInputStream = null;
        try {
            try {
                byte[] bArr = new byte[4096];
                ZipInputStream zipInputStreamM161518k = m161518k();
                try {
                    FileOutputStream fileOutputStreamM161511n = m161511n(str, str2);
                    do {
                        int i3 = zipInputStreamM161518k.read(bArr);
                        if (i3 == -1) {
                            m161506e(zipInputStreamM161518k, fileOutputStreamM161511n);
                            UnzipUtil.m161525a(this.f183766b, new File(m161510m(str, str2)), unzipParameters);
                            m161506e(zipInputStreamM161518k, fileOutputStreamM161511n);
                            return;
                        }
                        fileOutputStreamM161511n.write(bArr, 0, i3);
                        progressMonitor.m161494k(i3);
                    } while (!progressMonitor.m161487d());
                    progressMonitor.m161491h(3);
                    progressMonitor.m161492i(0);
                    m161506e(zipInputStreamM161518k, fileOutputStreamM161511n);
                } catch (IOException e3) {
                    e = e3;
                    throw new ZipException(e);
                } catch (Exception e4) {
                    e = e4;
                    throw new ZipException(e);
                } catch (Throwable th) {
                    th = th;
                    r9 = 0;
                    zipInputStream = zipInputStreamM161518k;
                    m161506e(zipInputStream, r9);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r9 = str;
            }
        } catch (IOException e5) {
            e = e5;
        } catch (Exception e6) {
            e = e6;
        } catch (Throwable th3) {
            th = th3;
            r9 = 0;
        }
    }

    /* JADX INFO: renamed from: u */
    public void m161523u(int i3) {
        this.f183770f.update(i3);
    }

    /* JADX INFO: renamed from: v */
    public void m161524v(byte[] bArr, int i3, int i4) {
        if (bArr != null) {
            this.f183770f.update(bArr, i3, i4);
        }
    }
}
