package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzaov {
    public static X509Certificate[][] zza(String str) throws zzaor, SecurityException, IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            Pair pairZzc = zzaow.zzc(randomAccessFile);
            if (pairZzc == null) {
                throw new zzaor("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
            }
            ByteBuffer byteBuffer = (ByteBuffer) pairZzc.first;
            long jLongValue = ((Long) pairZzc.second).longValue();
            long j3 = (-20) + jLongValue;
            if (j3 >= 0) {
                randomAccessFile.seek(j3);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new zzaor("ZIP64 APK not supported");
                }
            }
            long jZza = zzaow.zza(byteBuffer);
            if (jZza >= jLongValue) {
                throw new zzaor("ZIP Central Directory offset out of range: " + jZza + ". ZIP End of Central Directory offset: " + jLongValue);
            }
            if (zzaow.zzb(byteBuffer) + jZza != jLongValue) {
                throw new zzaor("ZIP Central Directory is not immediately followed by End of Central Directory");
            }
            if (jZza < 32) {
                throw new zzaor("APK too small for APK Signing Block. ZIP Central Directory offset: " + jZza);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            randomAccessFile.seek(jZza - ((long) byteBufferAllocate.capacity()));
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                throw new zzaor("No APK Signing Block before ZIP Central Directory");
            }
            int i3 = 0;
            long j4 = byteBufferAllocate.getLong(0);
            if (j4 < byteBufferAllocate.capacity() || j4 > 2147483639) {
                throw new zzaor("APK Signing Block size out of range: " + j4);
            }
            int i4 = (int) (8 + j4);
            long j5 = jZza - ((long) i4);
            if (j5 < 0) {
                throw new zzaor("APK Signing Block offset out of range: " + j5);
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i4);
            byteBufferAllocate2.order(byteOrder);
            randomAccessFile.seek(j5);
            randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
            long j6 = byteBufferAllocate2.getLong(0);
            if (j6 != j4) {
                throw new zzaor("APK Signing Block sizes in header and footer do not match: " + j6 + " vs " + j4);
            }
            Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j5));
            ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
            long jLongValue2 = ((Long) pairCreate.second).longValue();
            if (byteBuffer2.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            int iCapacity = byteBuffer2.capacity() - 24;
            if (iCapacity < 8) {
                throw new IllegalArgumentException("end < start: " + iCapacity + " < 8");
            }
            int iCapacity2 = byteBuffer2.capacity();
            if (iCapacity > byteBuffer2.capacity()) {
                throw new IllegalArgumentException("end > capacity: " + iCapacity + " > " + iCapacity2);
            }
            int iLimit = byteBuffer2.limit();
            int iPosition = byteBuffer2.position();
            try {
                byteBuffer2.position(0);
                byteBuffer2.limit(iCapacity);
                byteBuffer2.position(8);
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferSlice.order(byteBuffer2.order());
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                while (byteBufferSlice.hasRemaining()) {
                    i3++;
                    if (byteBufferSlice.remaining() < 8) {
                        throw new zzaor("Insufficient data to read size of APK Signing Block entry #" + i3);
                    }
                    long j7 = byteBufferSlice.getLong();
                    if (j7 < 4 || j7 > 2147483647L) {
                        throw new zzaor("APK Signing Block entry #" + i3 + " size out of range: " + j7);
                    }
                    int i5 = (int) j7;
                    int iPosition2 = byteBufferSlice.position() + i5;
                    if (i5 > byteBufferSlice.remaining()) {
                        throw new zzaor("APK Signing Block entry #" + i3 + " size out of range: " + i5 + ", available: " + byteBufferSlice.remaining());
                    }
                    if (byteBufferSlice.getInt() == 1896449818) {
                        X509Certificate[][] x509CertificateArrZzl = zzl(randomAccessFile.getChannel(), new zzaoq(zze(byteBufferSlice, i5 - 4), jLongValue2, jZza, jLongValue, byteBuffer, null));
                        randomAccessFile.close();
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused) {
                        }
                        return x509CertificateArrZzl;
                    }
                    byteBufferSlice.position(iPosition2);
                }
                throw new zzaor("No APK Signature Scheme v2 block in APK Signing Block");
            } catch (Throwable th) {
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            throw th2;
        }
    }

    private static int zzb(int i3) {
        if (i3 == 1) {
            return 32;
        }
        if (i3 == 2) {
            return 64;
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: " + i3);
    }

    private static int zzc(int i3) {
        if (i3 == 513) {
            return 1;
        }
        if (i3 == 514) {
            return 2;
        }
        if (i3 == 769) {
            return 1;
        }
        switch (i3) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i3))));
        }
    }

    private static String zzd(int i3) {
        if (i3 == 1) {
            return "SHA-256";
        }
        if (i3 == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: " + i3);
    }

    private static ByteBuffer zze(ByteBuffer byteBuffer, int i3) throws BufferUnderflowException {
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i4 = i3 + iPosition;
        if (i4 < iPosition || i4 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i4);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i4);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    private static ByteBuffer zzf(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
        int i3 = byteBuffer.getInt();
        if (i3 < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        if (i3 <= byteBuffer.remaining()) {
            return zze(byteBuffer, i3);
        }
        throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i3 + ", remaining: " + byteBuffer.remaining());
    }

    private static void zzg(int i3, byte[] bArr, int i4) {
        bArr[1] = (byte) (i3 & 255);
        bArr[2] = (byte) ((i3 >>> 8) & 255);
        bArr[3] = (byte) ((i3 >>> 16) & 255);
        bArr[4] = (byte) (i3 >> 24);
    }

    private static void zzh(Map map, FileChannel fileChannel, long j3, long j4, long j5, ByteBuffer byteBuffer) throws SecurityException {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        zzaop zzaopVar = new zzaop(fileChannel, 0L, j3);
        zzaop zzaopVar2 = new zzaop(fileChannel, j4, j5 - j4);
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        zzaow.zzd(byteBufferDuplicate, j3);
        zzaon zzaonVar = new zzaon(byteBufferDuplicate);
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            iArr[i3] = ((Integer) it.next()).intValue();
            i3++;
        }
        try {
            byte[][] bArrZzk = zzk(iArr, new zzaoo[]{zzaopVar, zzaopVar2, zzaonVar});
            for (int i4 = 0; i4 < size; i4++) {
                int i5 = iArr[i4];
                if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i5)), bArrZzk[i4])) {
                    throw new SecurityException(zzd(i5).concat(" digest of contents did not verify"));
                }
            }
        } catch (DigestException e3) {
            throw new SecurityException("Failed to compute digest(s) of contents", e3);
        }
    }

    private static byte[] zzi(ByteBuffer byteBuffer) throws IOException {
        int i3 = byteBuffer.getInt();
        if (i3 < 0) {
            throw new IOException("Negative length");
        }
        if (i3 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i3];
            byteBuffer.get(bArr);
            return bArr;
        }
        throw new IOException("Underflow while reading length-prefixed value. Length: " + i3 + ", available: " + byteBuffer.remaining());
    }

    private static X509Certificate[] zzj(ByteBuffer byteBuffer, Map map, CertificateFactory certificateFactory) throws IOException, SecurityException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferZzf = zzf(byteBuffer);
        ByteBuffer byteBufferZzf2 = zzf(byteBuffer);
        byte[] bArrZzi = zzi(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrZzi2 = null;
        byte[] bArrZzi3 = null;
        int i3 = -1;
        int i4 = 0;
        while (byteBufferZzf2.hasRemaining()) {
            i4++;
            try {
                ByteBuffer byteBufferZzf3 = zzf(byteBufferZzf2);
                if (byteBufferZzf3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i5 = byteBufferZzf3.getInt();
                arrayList.add(Integer.valueOf(i5));
                if (i5 != 513 && i5 != 514 && i5 != 769) {
                    switch (i5) {
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                            break;
                        default:
                            continue;
                    }
                }
                if (i3 != -1) {
                    int iZzc = zzc(i5);
                    int iZzc2 = zzc(i3);
                    if (iZzc != 1 && iZzc2 == 1) {
                    }
                }
                bArrZzi3 = zzi(byteBufferZzf3);
                i3 = i5;
            } catch (IOException e3) {
                e = e3;
                throw new SecurityException("Failed to parse signature record #" + i4, e);
            } catch (BufferUnderflowException e4) {
                e = e4;
                throw new SecurityException("Failed to parse signature record #" + i4, e);
            }
        }
        if (i3 == -1) {
            if (i4 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i3 == 513 || i3 == 514) {
            str = "EC";
        } else if (i3 != 769) {
            switch (i3) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i3))));
            }
        } else {
            str = "DSA";
        }
        if (i3 == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i3 == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i3 != 769) {
            switch (i3) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case 259:
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i3))));
            }
        } else {
            pairCreate = Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrZzi));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferZzf);
            if (!signature.verify(bArrZzi3)) {
                throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
            }
            byteBufferZzf.clear();
            ByteBuffer byteBufferZzf4 = zzf(byteBufferZzf);
            ArrayList arrayList2 = new ArrayList();
            int i6 = 0;
            while (byteBufferZzf4.hasRemaining()) {
                i6++;
                try {
                    ByteBuffer byteBufferZzf5 = zzf(byteBufferZzf4);
                    if (byteBufferZzf5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i7 = byteBufferZzf5.getInt();
                    arrayList2.add(Integer.valueOf(i7));
                    if (i7 == i3) {
                        bArrZzi2 = zzi(byteBufferZzf5);
                    }
                } catch (IOException e5) {
                    e = e5;
                    throw new IOException("Failed to parse digest record #" + i6, e);
                } catch (BufferUnderflowException e6) {
                    e = e6;
                    throw new IOException("Failed to parse digest record #" + i6, e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iZzc3 = zzc(i3);
            byte[] bArr = (byte[]) map.put(Integer.valueOf(iZzc3), bArrZzi2);
            if (bArr != null && !MessageDigest.isEqual(bArr, bArrZzi2)) {
                throw new SecurityException(zzd(iZzc3).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer byteBufferZzf6 = zzf(byteBufferZzf);
            ArrayList arrayList3 = new ArrayList();
            int i8 = 0;
            while (byteBufferZzf6.hasRemaining()) {
                i8++;
                byte[] bArrZzi4 = zzi(byteBufferZzf6);
                try {
                    arrayList3.add(new zzaos((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrZzi4)), bArrZzi4));
                } catch (CertificateException e7) {
                    throw new SecurityException("Failed to decode certificate #" + i8, e7);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrZzi, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException e8) {
            e = e8;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (InvalidKeyException e9) {
            e = e9;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (NoSuchAlgorithmException e10) {
            e = e10;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (SignatureException e11) {
            e = e11;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (InvalidKeySpecException e12) {
            e = e12;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        }
    }

    private static byte[][] zzk(int[] iArr, zzaoo[] zzaooVarArr) throws DigestException {
        long j3;
        int i3;
        int length;
        int i4 = 0;
        long j4 = 0;
        long jZza = 0;
        int i5 = 0;
        while (true) {
            j3 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            if (i5 >= 3) {
                break;
            }
            jZza += (zzaooVarArr[i5].zza() + 1048575) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            i5++;
        }
        if (jZza >= 2097151) {
            throw new DigestException("Too many chunks: " + jZza);
        }
        byte[][] bArr = new byte[iArr.length][];
        int i6 = 0;
        while (true) {
            length = iArr.length;
            if (i6 >= length) {
                break;
            }
            int i7 = (int) jZza;
            byte[] bArr2 = new byte[(zzb(iArr[i6]) * i7) + 5];
            bArr2[0] = 90;
            zzg(i7, bArr2, 1);
            bArr[i6] = bArr2;
            i6++;
        }
        byte[] bArr3 = new byte[5];
        bArr3[0] = -91;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        for (int i8 = 0; i8 < iArr.length; i8++) {
            String strZzd = zzd(iArr[i8]);
            try {
                messageDigestArr[i8] = MessageDigest.getInstance(strZzd);
            } catch (NoSuchAlgorithmException e3) {
                throw new RuntimeException(strZzd.concat(" digest not supported"), e3);
            }
        }
        int i9 = 0;
        int i10 = 0;
        for (i3 = 3; i9 < i3; i3 = 3) {
            zzaoo zzaooVar = zzaooVarArr[i9];
            long j5 = j4;
            long jZza2 = zzaooVar.zza();
            while (jZza2 > j4) {
                int iMin = (int) Math.min(jZza2, j3);
                zzg(iMin, bArr3, 1);
                for (int i11 = 0; i11 < length; i11++) {
                    messageDigestArr[i11].update(bArr3);
                }
                long j6 = j5;
                try {
                    zzaooVar.zzb(messageDigestArr, j6, iMin);
                    byte[] bArr4 = bArr3;
                    int i12 = 0;
                    while (i12 < iArr.length) {
                        int i13 = iArr[i12];
                        zzaoo zzaooVar2 = zzaooVar;
                        byte[] bArr5 = bArr[i12];
                        int iZzb = zzb(i13);
                        int i14 = length;
                        MessageDigest messageDigest = messageDigestArr[i12];
                        MessageDigest[] messageDigestArr2 = messageDigestArr;
                        int iDigest = messageDigest.digest(bArr5, (i10 * iZzb) + 5, iZzb);
                        if (iDigest != iZzb) {
                            throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                        }
                        i12++;
                        zzaooVar = zzaooVar2;
                        length = i14;
                        messageDigestArr = messageDigestArr2;
                    }
                    long j7 = iMin;
                    long j8 = j6 + j7;
                    jZza2 -= j7;
                    i10++;
                    j4 = 0;
                    j3 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                    bArr3 = bArr4;
                    j5 = j8;
                    messageDigestArr = messageDigestArr;
                } catch (IOException e4) {
                    throw new DigestException("Failed to digest chunk #" + i10 + " of section #" + i4, e4);
                }
            }
            i4++;
            i9++;
            j4 = 0;
            j3 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        byte[][] bArr6 = new byte[iArr.length][];
        for (int i15 = 0; i15 < iArr.length; i15++) {
            int i16 = iArr[i15];
            byte[] bArr7 = bArr[i15];
            String strZzd2 = zzd(i16);
            try {
                bArr6[i15] = MessageDigest.getInstance(strZzd2).digest(bArr7);
            } catch (NoSuchAlgorithmException e5) {
                throw new RuntimeException(strZzd2.concat(" digest not supported"), e5);
            }
        }
        return bArr6;
    }

    private static X509Certificate[][] zzl(FileChannel fileChannel, zzaoq zzaoqVar) throws SecurityException {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            try {
                ByteBuffer byteBufferZzf = zzf(zzaoqVar.zza);
                int i3 = 0;
                while (byteBufferZzf.hasRemaining()) {
                    i3++;
                    try {
                        arrayList.add(zzj(zzf(byteBufferZzf), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e3) {
                        throw new SecurityException("Failed to parse/verify signer #" + i3 + " block", e3);
                    }
                }
                if (i3 <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                zzh(map, fileChannel, zzaoqVar.zzb, zzaoqVar.zzc, zzaoqVar.zzd, zzaoqVar.zze);
                return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
            } catch (IOException e4) {
                throw new SecurityException("Failed to read list of signers", e4);
            }
        } catch (CertificateException e5) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e5);
        }
    }
}
