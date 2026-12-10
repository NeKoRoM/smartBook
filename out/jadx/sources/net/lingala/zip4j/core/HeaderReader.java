package net.lingala.zip4j.core;

import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.AESExtraDataRecord;
import net.lingala.zip4j.model.CentralDirectory;
import net.lingala.zip4j.model.DigitalSignature;
import net.lingala.zip4j.model.EndCentralDirRecord;
import net.lingala.zip4j.model.ExtraDataRecord;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.LocalFileHeader;
import net.lingala.zip4j.model.Zip64EndCentralDirLocator;
import net.lingala.zip4j.model.Zip64EndCentralDirRecord;
import net.lingala.zip4j.model.Zip64ExtendedInfo;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.util.Raw;
import net.lingala.zip4j.util.Zip4jUtil;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes2.dex */
public class HeaderReader {

    /* JADX INFO: renamed from: a */
    private RandomAccessFile f183519a;

    /* JADX INFO: renamed from: b */
    private ZipModel f183520b;

    public HeaderReader(RandomAccessFile randomAccessFile) {
        this.f183519a = randomAccessFile;
    }

    /* JADX INFO: renamed from: a */
    private byte[] m161157a(byte[] bArr) throws ZipException {
        if (bArr == null) {
            throw new ZipException("input parameter is null, cannot expand to 8 bytes");
        }
        if (bArr.length == 4) {
            return new byte[]{bArr[0], bArr[1], bArr[2], bArr[3], 0, 0, 0, 0};
        }
        throw new ZipException("invalid byte length, cannot expand to 8 bytes");
    }

    /* JADX INFO: renamed from: b */
    private AESExtraDataRecord m161158b(ArrayList arrayList) throws ZipException {
        if (arrayList == null) {
            return null;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ExtraDataRecord extraDataRecord = (ExtraDataRecord) arrayList.get(i3);
            if (extraDataRecord != null && extraDataRecord.m161307b() == 39169) {
                if (extraDataRecord.m161306a() == null) {
                    throw new ZipException("corrput AES extra data records");
                }
                AESExtraDataRecord aESExtraDataRecord = new AESExtraDataRecord();
                aESExtraDataRecord.m161281j(39169L);
                aESExtraDataRecord.m161280i(extraDataRecord.m161308c());
                byte[] bArrM161306a = extraDataRecord.m161306a();
                aESExtraDataRecord.m161283l(Raw.m161548g(bArrM161306a, 0));
                byte[] bArr = new byte[2];
                System.arraycopy(bArrM161306a, 2, bArr, 0, 2);
                aESExtraDataRecord.m161282k(new String(bArr));
                aESExtraDataRecord.m161278g(bArrM161306a[4] & 255);
                aESExtraDataRecord.m161279h(Raw.m161548g(bArrM161306a, 5));
                return aESExtraDataRecord;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private void m161159d(FileHeader fileHeader) throws ZipException {
        AESExtraDataRecord aESExtraDataRecordM161158b;
        if (fileHeader == null) {
            throw new ZipException("file header is null in reading Zip64 Extended Info");
        }
        if (fileHeader.m161347j() == null || fileHeader.m161347j().size() <= 0 || (aESExtraDataRecordM161158b = m161158b(fileHeader.m161347j())) == null) {
            return;
        }
        fileHeader.m161363z(aESExtraDataRecordM161158b);
        fileHeader.m161320I(99);
    }

    /* JADX INFO: renamed from: e */
    private void m161160e(LocalFileHeader localFileHeader) throws ZipException {
        AESExtraDataRecord aESExtraDataRecordM161158b;
        if (localFileHeader == null) {
            throw new ZipException("file header is null in reading Zip64 Extended Info");
        }
        if (localFileHeader.m161384f() == null || localFileHeader.m161384f().size() <= 0 || (aESExtraDataRecordM161158b = m161158b(localFileHeader.m161384f())) == null) {
            return;
        }
        localFileHeader.m161398t(aESExtraDataRecordM161158b);
        localFileHeader.m161364A(99);
    }

    /* JADX INFO: renamed from: f */
    private void m161161f(FileHeader fileHeader) throws ZipException {
        if (this.f183519a == null) {
            throw new ZipException("invalid file handler when trying to read extra data record");
        }
        if (fileHeader == null) {
            throw new ZipException("file header is null");
        }
        int iM161348k = fileHeader.m161348k();
        if (iM161348k <= 0) {
            return;
        }
        fileHeader.m161322K(m161167l(iM161348k));
    }

    /* JADX INFO: renamed from: g */
    private void m161162g(LocalFileHeader localFileHeader) throws ZipException {
        if (this.f183519a == null) {
            throw new ZipException("invalid file handler when trying to read extra data record");
        }
        if (localFileHeader == null) {
            throw new ZipException("file header is null");
        }
        int iM161385g = localFileHeader.m161385g();
        if (iM161385g <= 0) {
            return;
        }
        localFileHeader.m161365B(m161167l(iM161385g));
    }

    /* JADX INFO: renamed from: h */
    private void m161163h(FileHeader fileHeader) throws ZipException {
        Zip64ExtendedInfo zip64ExtendedInfoM161171q;
        if (fileHeader == null) {
            throw new ZipException("file header is null in reading Zip64 Extended Info");
        }
        if (fileHeader.m161347j() == null || fileHeader.m161347j().size() <= 0 || (zip64ExtendedInfoM161171q = m161171q(fileHeader.m161347j(), fileHeader.m161356s(), fileHeader.m161340c(), fileHeader.m161353p(), fileHeader.m161344g())) == null) {
            return;
        }
        fileHeader.m161337Z(zip64ExtendedInfoM161171q);
        if (zip64ExtendedInfoM161171q.m161436d() != -1) {
            fileHeader.m161334W(zip64ExtendedInfoM161171q.m161436d());
        }
        if (zip64ExtendedInfoM161171q.m161433a() != -1) {
            fileHeader.m161312A(zip64ExtendedInfoM161171q.m161433a());
        }
        if (zip64ExtendedInfoM161171q.m161435c() != -1) {
            fileHeader.m161331T(zip64ExtendedInfoM161171q.m161435c());
        }
        if (zip64ExtendedInfoM161171q.m161434b() != -1) {
            fileHeader.m161318G(zip64ExtendedInfoM161171q.m161434b());
        }
    }

    /* JADX INFO: renamed from: i */
    private void m161164i(LocalFileHeader localFileHeader) throws ZipException {
        Zip64ExtendedInfo zip64ExtendedInfoM161171q;
        if (localFileHeader == null) {
            throw new ZipException("file header is null in reading Zip64 Extended Info");
        }
        if (localFileHeader.m161384f() == null || localFileHeader.m161384f().size() <= 0 || (zip64ExtendedInfoM161171q = m161171q(localFileHeader.m161384f(), localFileHeader.m161393o(), localFileHeader.m161380b(), -1L, -1)) == null) {
            return;
        }
        localFileHeader.m161378O(zip64ExtendedInfoM161171q);
        if (zip64ExtendedInfoM161171q.m161436d() != -1) {
            localFileHeader.m161375L(zip64ExtendedInfoM161171q.m161436d());
        }
        if (zip64ExtendedInfoM161171q.m161433a() != -1) {
            localFileHeader.m161399u(zip64ExtendedInfoM161171q.m161433a());
        }
    }

    /* JADX INFO: renamed from: j */
    private CentralDirectory m161165j() throws ZipException {
        if (this.f183519a == null) {
            throw new ZipException("random access file was null", 3);
        }
        if (this.f183520b.m161442b() == null) {
            throw new ZipException("EndCentralRecord was null, maybe a corrupt zip file");
        }
        try {
            CentralDirectory centralDirectory = new CentralDirectory();
            ArrayList arrayList = new ArrayList();
            EndCentralDirRecord endCentralDirRecordM161442b = this.f183520b.m161442b();
            long jM161292d = endCentralDirRecordM161442b.m161292d();
            int iM161294f = endCentralDirRecordM161442b.m161294f();
            if (this.f183520b.m161450m()) {
                jM161292d = this.f183520b.m161447h().m161419b();
                iM161294f = (int) this.f183520b.m161447h().m161421d();
            }
            this.f183519a.seek(jM161292d);
            byte[] bArr = new byte[4];
            byte[] bArr2 = new byte[2];
            for (int i3 = 0; i3 < iM161294f; i3++) {
                FileHeader fileHeader = new FileHeader();
                m161168m(this.f183519a, bArr);
                int iM161544c = Raw.m161544c(bArr, 0);
                boolean z2 = true;
                if (iM161544c != 33639248) {
                    throw new ZipException("Expected central directory entry not found (#" + (i3 + 1) + ")");
                }
                fileHeader.m161333V(iM161544c);
                m161168m(this.f183519a, bArr2);
                fileHeader.m161335X(Raw.m161548g(bArr2, 0));
                m161168m(this.f183519a, bArr2);
                fileHeader.m161336Y(Raw.m161548g(bArr2, 0));
                m161168m(this.f183519a, bArr2);
                fileHeader.m161327P((Raw.m161548g(bArr2, 0) & C13781a.f101803n) != 0);
                byte b3 = bArr2[0];
                if ((b3 & 1) != 0) {
                    fileHeader.m161319H(true);
                }
                fileHeader.m161328Q((byte[]) bArr2.clone());
                fileHeader.m161316E((b3 >> 3) == 1);
                m161168m(this.f183519a, bArr2);
                fileHeader.m161313B(Raw.m161548g(bArr2, 0));
                m161168m(this.f183519a, bArr);
                fileHeader.m161330S(Raw.m161544c(bArr, 0));
                m161168m(this.f183519a, bArr);
                fileHeader.m161314C(Raw.m161544c(bArr, 0));
                fileHeader.m161315D((byte[]) bArr.clone());
                m161168m(this.f183519a, bArr);
                fileHeader.m161312A(Raw.m161546e(m161157a(bArr), 0));
                m161168m(this.f183519a, bArr);
                fileHeader.m161334W(Raw.m161546e(m161157a(bArr), 0));
                m161168m(this.f183519a, bArr2);
                int iM161548g = Raw.m161548g(bArr2, 0);
                fileHeader.m161326O(iM161548g);
                m161168m(this.f183519a, bArr2);
                fileHeader.m161323L(Raw.m161548g(bArr2, 0));
                m161168m(this.f183519a, bArr2);
                int iM161548g2 = Raw.m161548g(bArr2, 0);
                fileHeader.m161324M(new String(bArr2));
                m161168m(this.f183519a, bArr2);
                fileHeader.m161318G(Raw.m161548g(bArr2, 0));
                m161168m(this.f183519a, bArr2);
                fileHeader.m161329R((byte[]) bArr2.clone());
                m161168m(this.f183519a, bArr);
                fileHeader.m161321J((byte[]) bArr.clone());
                m161168m(this.f183519a, bArr);
                fileHeader.m161331T(Raw.m161546e(m161157a(bArr), 0) & 4294967295L);
                if (iM161548g > 0) {
                    byte[] bArr3 = new byte[iM161548g];
                    m161168m(this.f183519a, bArr3);
                    String str = Zip4jUtil.m161581x(this.f183520b.m161443c()) ? new String(bArr3, this.f183520b.m161443c()) : Zip4jUtil.m161564g(bArr3, fileHeader.m161362y());
                    if (str == null) {
                        throw new ZipException("fileName is null when reading central directory");
                    }
                    if (str.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER + System.getProperty("file.separator")) >= 0) {
                        str = str.substring(str.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER + System.getProperty("file.separator")) + 2);
                    }
                    fileHeader.m161325N(str);
                    if (!str.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) && !str.endsWith("\\")) {
                        z2 = false;
                    }
                    fileHeader.m161317F(z2);
                } else {
                    fileHeader.m161325N(null);
                }
                m161161f(fileHeader);
                m161163h(fileHeader);
                m161159d(fileHeader);
                if (iM161548g2 > 0) {
                    byte[] bArr4 = new byte[iM161548g2];
                    m161168m(this.f183519a, bArr4);
                    fileHeader.m161324M(new String(bArr4));
                }
                arrayList.add(fileHeader);
            }
            centralDirectory.m161285b(arrayList);
            DigitalSignature digitalSignature = new DigitalSignature();
            m161168m(this.f183519a, bArr);
            int iM161544c2 = Raw.m161544c(bArr, 0);
            if (iM161544c2 != 84233040) {
                return centralDirectory;
            }
            digitalSignature.m161286a(iM161544c2);
            m161168m(this.f183519a, bArr2);
            int iM161548g3 = Raw.m161548g(bArr2, 0);
            digitalSignature.m161288c(iM161548g3);
            if (iM161548g3 > 0) {
                byte[] bArr5 = new byte[iM161548g3];
                m161168m(this.f183519a, bArr5);
                digitalSignature.m161287b(new String(bArr5));
            }
            return centralDirectory;
        } catch (IOException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: k */
    private EndCentralDirRecord m161166k() throws ZipException {
        RandomAccessFile randomAccessFile = this.f183519a;
        if (randomAccessFile == null) {
            throw new ZipException("random access file was null", 3);
        }
        try {
            byte[] bArr = new byte[4];
            long length = randomAccessFile.length() - 22;
            EndCentralDirRecord endCentralDirRecord = new EndCentralDirRecord();
            int i3 = 0;
            while (true) {
                long j3 = length - 1;
                this.f183519a.seek(length);
                i3++;
                if (Raw.m161545d(this.f183519a, bArr) == 101010256 || i3 > 3000) {
                    break;
                    break;
                }
                length = j3;
            }
            if (Raw.m161544c(bArr, 0) != 101010256) {
                throw new ZipException("zip headers not found. probably not a zip file");
            }
            byte[] bArr2 = new byte[4];
            byte[] bArr3 = new byte[2];
            endCentralDirRecord.m161302n(101010256L);
            m161168m(this.f183519a, bArr3);
            endCentralDirRecord.m161299k(Raw.m161548g(bArr3, 0));
            m161168m(this.f183519a, bArr3);
            endCentralDirRecord.m161300l(Raw.m161548g(bArr3, 0));
            m161168m(this.f183519a, bArr3);
            endCentralDirRecord.m161305q(Raw.m161548g(bArr3, 0));
            m161168m(this.f183519a, bArr3);
            endCentralDirRecord.m161304p(Raw.m161548g(bArr3, 0));
            m161168m(this.f183519a, bArr2);
            endCentralDirRecord.m161303o(Raw.m161544c(bArr2, 0));
            m161168m(this.f183519a, bArr2);
            endCentralDirRecord.m161301m(Raw.m161546e(m161157a(bArr2), 0));
            m161168m(this.f183519a, bArr3);
            int iM161548g = Raw.m161548g(bArr3, 0);
            endCentralDirRecord.m161298j(iM161548g);
            if (iM161548g > 0) {
                byte[] bArr4 = new byte[iM161548g];
                m161168m(this.f183519a, bArr4);
                endCentralDirRecord.m161296h(new String(bArr4));
                endCentralDirRecord.m161297i(bArr4);
            } else {
                endCentralDirRecord.m161296h(null);
            }
            if (endCentralDirRecord.m161290b() > 0) {
                this.f183520b.m161455r(true);
            } else {
                this.f183520b.m161455r(false);
            }
            return endCentralDirRecord;
        } catch (IOException e3) {
            throw new ZipException("Probably not a zip file or a corrupted zip file", e3, 4);
        }
    }

    /* JADX INFO: renamed from: l */
    private ArrayList m161167l(int i3) throws ZipException {
        if (i3 <= 0) {
            return null;
        }
        try {
            byte[] bArr = new byte[i3];
            this.f183519a.read(bArr);
            ArrayList arrayList = new ArrayList();
            int i4 = 0;
            while (i4 < i3) {
                ExtraDataRecord extraDataRecord = new ExtraDataRecord();
                extraDataRecord.m161310e(Raw.m161548g(bArr, i4));
                int i5 = i4 + 2;
                int iM161548g = Raw.m161548g(bArr, i5);
                if (iM161548g + 2 > i3) {
                    iM161548g = Raw.m161547f(bArr, i5);
                    if (iM161548g + 2 > i3) {
                        break;
                    }
                }
                extraDataRecord.m161311f(iM161548g);
                int i6 = i4 + 4;
                if (iM161548g > 0) {
                    byte[] bArr2 = new byte[iM161548g];
                    System.arraycopy(bArr, i6, bArr2, 0, iM161548g);
                    extraDataRecord.m161309d(bArr2);
                }
                i4 = i6 + iM161548g;
                arrayList.add(extraDataRecord);
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
            return null;
        } catch (IOException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: m */
    private byte[] m161168m(RandomAccessFile randomAccessFile, byte[] bArr) throws ZipException {
        try {
            if (randomAccessFile.read(bArr, 0, bArr.length) != -1) {
                return bArr;
            }
            throw new ZipException("unexpected end of file when reading short buff");
        } catch (IOException e3) {
            throw new ZipException("IOException when reading short buff", e3);
        }
    }

    /* JADX INFO: renamed from: o */
    private Zip64EndCentralDirLocator m161169o() throws ZipException {
        if (this.f183519a == null) {
            throw new ZipException("invalid file handler when trying to read Zip64EndCentralDirLocator");
        }
        try {
            Zip64EndCentralDirLocator zip64EndCentralDirLocator = new Zip64EndCentralDirLocator();
            m161172r();
            byte[] bArr = new byte[4];
            byte[] bArr2 = new byte[8];
            m161168m(this.f183519a, bArr);
            long jM161544c = Raw.m161544c(bArr, 0);
            if (jM161544c != 117853008) {
                this.f183520b.m161459v(false);
                return null;
            }
            this.f183520b.m161459v(true);
            zip64EndCentralDirLocator.m161416f(jM161544c);
            m161168m(this.f183519a, bArr);
            zip64EndCentralDirLocator.m161414d(Raw.m161544c(bArr, 0));
            m161168m(this.f183519a, bArr2);
            zip64EndCentralDirLocator.m161415e(Raw.m161546e(bArr2, 0));
            m161168m(this.f183519a, bArr);
            zip64EndCentralDirLocator.m161417g(Raw.m161544c(bArr, 0));
            return zip64EndCentralDirLocator;
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: p */
    private Zip64EndCentralDirRecord m161170p() throws ZipException {
        if (this.f183520b.m161446f() == null) {
            throw new ZipException("invalid zip64 end of central directory locator");
        }
        long jM161412b = this.f183520b.m161446f().m161412b();
        if (jM161412b < 0) {
            throw new ZipException("invalid offset for start of end of central directory record");
        }
        try {
            this.f183519a.seek(jM161412b);
            Zip64EndCentralDirRecord zip64EndCentralDirRecord = new Zip64EndCentralDirRecord();
            byte[] bArr = new byte[2];
            byte[] bArr2 = new byte[4];
            byte[] bArr3 = new byte[8];
            m161168m(this.f183519a, bArr2);
            long jM161544c = Raw.m161544c(bArr2, 0);
            if (jM161544c != 101075792) {
                throw new ZipException("invalid signature for zip64 end of central directory record");
            }
            zip64EndCentralDirRecord.m161426i(jM161544c);
            m161168m(this.f183519a, bArr3);
            zip64EndCentralDirRecord.m161428k(Raw.m161546e(bArr3, 0));
            m161168m(this.f183519a, bArr);
            zip64EndCentralDirRecord.m161431n(Raw.m161548g(bArr, 0));
            m161168m(this.f183519a, bArr);
            zip64EndCentralDirRecord.m161432o(Raw.m161548g(bArr, 0));
            m161168m(this.f183519a, bArr2);
            zip64EndCentralDirRecord.m161423f(Raw.m161544c(bArr2, 0));
            m161168m(this.f183519a, bArr2);
            zip64EndCentralDirRecord.m161424g(Raw.m161544c(bArr2, 0));
            m161168m(this.f183519a, bArr3);
            zip64EndCentralDirRecord.m161430m(Raw.m161546e(bArr3, 0));
            m161168m(this.f183519a, bArr3);
            zip64EndCentralDirRecord.m161429l(Raw.m161546e(bArr3, 0));
            m161168m(this.f183519a, bArr3);
            zip64EndCentralDirRecord.m161427j(Raw.m161546e(bArr3, 0));
            m161168m(this.f183519a, bArr3);
            zip64EndCentralDirRecord.m161425h(Raw.m161546e(bArr3, 0));
            long jM161420c = zip64EndCentralDirRecord.m161420c() - 44;
            if (jM161420c > 0) {
                byte[] bArr4 = new byte[(int) jM161420c];
                m161168m(this.f183519a, bArr4);
                zip64EndCentralDirRecord.m161422e(bArr4);
            }
            return zip64EndCentralDirRecord;
        } catch (IOException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: q */
    private Zip64ExtendedInfo m161171q(ArrayList arrayList, long j3, long j4, long j5, int i3) {
        int i4;
        boolean z2;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            ExtraDataRecord extraDataRecord = (ExtraDataRecord) arrayList.get(i5);
            if (extraDataRecord != null && extraDataRecord.m161307b() == 1) {
                Zip64ExtendedInfo zip64ExtendedInfo = new Zip64ExtendedInfo();
                byte[] bArrM161306a = extraDataRecord.m161306a();
                if (extraDataRecord.m161308c() <= 0) {
                    return null;
                }
                byte[] bArr = new byte[8];
                byte[] bArr2 = new byte[4];
                boolean z3 = true;
                if ((j3 & WebSocketProtocol.PAYLOAD_SHORT_MAX) != WebSocketProtocol.PAYLOAD_SHORT_MAX || extraDataRecord.m161308c() <= 0) {
                    i4 = 0;
                    z2 = false;
                } else {
                    System.arraycopy(bArrM161306a, 0, bArr, 0, 8);
                    zip64ExtendedInfo.m161440h(Raw.m161546e(bArr, 0));
                    i4 = 8;
                    z2 = true;
                }
                if ((j4 & WebSocketProtocol.PAYLOAD_SHORT_MAX) == WebSocketProtocol.PAYLOAD_SHORT_MAX && i4 < extraDataRecord.m161308c()) {
                    System.arraycopy(bArrM161306a, i4, bArr, 0, 8);
                    zip64ExtendedInfo.m161437e(Raw.m161546e(bArr, 0));
                    i4 += 8;
                    z2 = true;
                }
                if ((j5 & WebSocketProtocol.PAYLOAD_SHORT_MAX) == WebSocketProtocol.PAYLOAD_SHORT_MAX && i4 < extraDataRecord.m161308c()) {
                    System.arraycopy(bArrM161306a, i4, bArr, 0, 8);
                    zip64ExtendedInfo.m161439g(Raw.m161546e(bArr, 0));
                    i4 += 8;
                    z2 = true;
                }
                if ((i3 & Settings.DEFAULT_INITIAL_WINDOW_SIZE) != 65535 || i4 >= extraDataRecord.m161308c()) {
                    z3 = z2;
                } else {
                    System.arraycopy(bArrM161306a, i4, bArr2, 0, 4);
                    zip64ExtendedInfo.m161438f(Raw.m161544c(bArr2, 0));
                }
                if (z3) {
                    return zip64ExtendedInfo;
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    private void m161172r() throws ZipException {
        try {
            byte[] bArr = new byte[4];
            long length = this.f183519a.length() - 22;
            while (true) {
                long j3 = length - 1;
                this.f183519a.seek(length);
                if (Raw.m161545d(this.f183519a, bArr) == 101010256) {
                    RandomAccessFile randomAccessFile = this.f183519a;
                    randomAccessFile.seek(randomAccessFile.getFilePointer() - 24);
                    return;
                }
                length = j3;
            }
        } catch (IOException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public ZipModel m161173c(String str) {
        ZipModel zipModel = new ZipModel();
        this.f183520b = zipModel;
        zipModel.m161453p(str);
        this.f183520b.m161452o(m161166k());
        this.f183520b.m161457t(m161169o());
        if (this.f183520b.m161450m()) {
            this.f183520b.m161458u(m161170p());
            if (this.f183520b.m161447h() == null || this.f183520b.m161447h().m161418a() <= 0) {
                this.f183520b.m161455r(false);
            } else {
                this.f183520b.m161455r(true);
            }
        }
        this.f183520b.m161451n(m161165j());
        return this.f183520b;
    }

    /* JADX INFO: renamed from: n */
    public LocalFileHeader m161174n(FileHeader fileHeader) throws ZipException {
        if (fileHeader == null || this.f183519a == null) {
            throw new ZipException("invalid read parameters for local header");
        }
        long jM161353p = fileHeader.m161353p();
        if (fileHeader.m161359v() != null && fileHeader.m161359v().m161435c() > 0) {
            jM161353p = fileHeader.m161353p();
        }
        if (jM161353p < 0) {
            throw new ZipException("invalid local header offset");
        }
        try {
            this.f183519a.seek(jM161353p);
            LocalFileHeader localFileHeader = new LocalFileHeader();
            byte[] bArr = new byte[2];
            byte[] bArr2 = new byte[4];
            m161168m(this.f183519a, bArr2);
            int iM161544c = Raw.m161544c(bArr2, 0);
            if (iM161544c != 67324752) {
                throw new ZipException("invalid local header signature for file: " + fileHeader.m161349l());
            }
            localFileHeader.m161374K(iM161544c);
            m161168m(this.f183519a, bArr);
            localFileHeader.m161376M(Raw.m161548g(bArr, 0));
            m161168m(this.f183519a, bArr);
            localFileHeader.m161369F((Raw.m161548g(bArr, 0) & C13781a.f101803n) != 0);
            byte b3 = bArr[0];
            if ((b3 & 1) != 0) {
                localFileHeader.m161404z(true);
            }
            localFileHeader.m161370G(bArr);
            String binaryString = Integer.toBinaryString(b3);
            if (binaryString.length() >= 4) {
                localFileHeader.m161403y(binaryString.charAt(3) == '1');
            }
            m161168m(this.f183519a, bArr);
            localFileHeader.m161400v(Raw.m161548g(bArr, 0));
            m161168m(this.f183519a, bArr2);
            localFileHeader.m161371H(Raw.m161544c(bArr2, 0));
            m161168m(this.f183519a, bArr2);
            localFileHeader.m161401w(Raw.m161544c(bArr2, 0));
            localFileHeader.m161402x((byte[]) bArr2.clone());
            m161168m(this.f183519a, bArr2);
            localFileHeader.m161399u(Raw.m161546e(m161157a(bArr2), 0));
            m161168m(this.f183519a, bArr2);
            localFileHeader.m161375L(Raw.m161546e(m161157a(bArr2), 0));
            m161168m(this.f183519a, bArr);
            int iM161548g = Raw.m161548g(bArr, 0);
            localFileHeader.m161368E(iM161548g);
            m161168m(this.f183519a, bArr);
            int iM161548g2 = Raw.m161548g(bArr, 0);
            localFileHeader.m161366C(iM161548g2);
            int i3 = 30;
            if (iM161548g > 0) {
                byte[] bArr3 = new byte[iM161548g];
                m161168m(this.f183519a, bArr3);
                String strM161564g = Zip4jUtil.m161564g(bArr3, localFileHeader.m161396r());
                if (strM161564g == null) {
                    throw new ZipException("file name is null, cannot assign file name to local file header");
                }
                if (strM161564g.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER + System.getProperty("file.separator")) >= 0) {
                    strM161564g = strM161564g.substring(strM161564g.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER + System.getProperty("file.separator")) + 2);
                }
                localFileHeader.m161367D(strM161564g);
                i3 = 30 + iM161548g;
            } else {
                localFileHeader.m161367D(null);
            }
            m161162g(localFileHeader);
            localFileHeader.m161372I(jM161353p + ((long) (i3 + iM161548g2)));
            localFileHeader.m161373J(fileHeader.m161354q());
            m161164i(localFileHeader);
            m161160e(localFileHeader);
            if (localFileHeader.m161395q() && localFileHeader.m161383e() != 99) {
                if ((b3 & 64) == 64) {
                    localFileHeader.m161364A(1);
                } else {
                    localFileHeader.m161364A(0);
                }
            }
            if (localFileHeader.m161382d() <= 0) {
                localFileHeader.m161401w(fileHeader.m161342e());
                localFileHeader.m161402x(fileHeader.m161343f());
            }
            if (localFileHeader.m161380b() <= 0) {
                localFileHeader.m161399u(fileHeader.m161340c());
            }
            if (localFileHeader.m161393o() <= 0) {
                localFileHeader.m161375L(fileHeader.m161356s());
            }
            return localFileHeader;
        } catch (IOException e3) {
            throw new ZipException(e3);
        }
    }
}
