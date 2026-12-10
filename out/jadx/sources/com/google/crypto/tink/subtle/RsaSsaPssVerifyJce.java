package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class RsaSsaPssVerifyJce implements PublicKeyVerify {
    private final Enums.HashType mgf1Hash;
    private final RSAPublicKey publicKey;
    private final int saltLength;
    private final Enums.HashType sigHash;

    public RsaSsaPssVerifyJce(RSAPublicKey rSAPublicKey, Enums.HashType hashType, Enums.HashType hashType2, int i3) throws GeneralSecurityException {
        Validators.validateSignatureHash(hashType);
        Validators.validateRsaModulusSize(rSAPublicKey.getModulus().bitLength());
        Validators.validateRsaPublicExponent(rSAPublicKey.getPublicExponent());
        this.publicKey = rSAPublicKey;
        this.sigHash = hashType;
        this.mgf1Hash = hashType2;
        this.saltLength = i3;
    }

    private void emsaPssVerify(byte[] bArr, byte[] bArr2, int i3) throws GeneralSecurityException {
        Validators.validateSignatureHash(this.sigHash);
        MessageDigest engineFactory = EngineFactory.MESSAGE_DIGEST.getInstance(SubtleUtil.toDigestAlgo(this.sigHash));
        byte[] bArrDigest = engineFactory.digest(bArr);
        int digestLength = engineFactory.getDigestLength();
        int length = bArr2.length;
        if (length < this.saltLength + digestLength + 2) {
            throw new GeneralSecurityException("inconsistent");
        }
        if (bArr2[bArr2.length - 1] != -68) {
            throw new GeneralSecurityException("inconsistent");
        }
        int i4 = length - digestLength;
        int i5 = i4 - 1;
        byte[] bArrCopyOf = Arrays.copyOf(bArr2, i5);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, bArrCopyOf.length, bArrCopyOf.length + digestLength);
        int i6 = 0;
        while (true) {
            int i7 = i5;
            MessageDigest messageDigest = engineFactory;
            byte[] bArr3 = bArrDigest;
            long j3 = (((long) length) * 8) - ((long) i3);
            if (i6 < j3) {
                if (((bArrCopyOf[i6 / 8] >> (7 - (i6 % 8))) & 1) != 0) {
                    throw new GeneralSecurityException("inconsistent");
                }
                i6++;
                i5 = i7;
                engineFactory = messageDigest;
                bArrDigest = bArr3;
            } else {
                byte[] bArrMgf1 = SubtleUtil.mgf1(bArrCopyOfRange, i7, this.mgf1Hash);
                int length2 = bArrMgf1.length;
                byte[] bArr4 = new byte[length2];
                for (int i8 = 0; i8 < length2; i8++) {
                    bArr4[i8] = (byte) (bArrMgf1[i8] ^ bArrCopyOf[i8]);
                }
                for (int i9 = 0; i9 <= j3; i9++) {
                    int i10 = i9 / 8;
                    bArr4[i10] = (byte) ((~(1 << (7 - (i9 % 8)))) & bArr4[i10]);
                }
                int i11 = 0;
                while (true) {
                    int i12 = this.saltLength;
                    if (i11 >= (i4 - i12) - 2) {
                        if (bArr4[(i4 - i12) - 2] != 1) {
                            throw new GeneralSecurityException("inconsistent");
                        }
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr4, length2 - i12, length2);
                        int i13 = digestLength + 8;
                        byte[] bArr5 = new byte[this.saltLength + i13];
                        System.arraycopy(bArr3, 0, bArr5, 8, bArr3.length);
                        System.arraycopy(bArrCopyOfRange2, 0, bArr5, i13, bArrCopyOfRange2.length);
                        if (!Bytes.equal(messageDigest.digest(bArr5), bArrCopyOfRange)) {
                            throw new GeneralSecurityException("inconsistent");
                        }
                        return;
                    }
                    if (bArr4[i11] != 0) {
                        throw new GeneralSecurityException("inconsistent");
                    }
                    i11++;
                }
            }
        }
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void verify(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        BigInteger publicExponent = this.publicKey.getPublicExponent();
        BigInteger modulus = this.publicKey.getModulus();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        int iBitLength2 = (modulus.bitLength() + 6) / 8;
        if (iBitLength != bArr.length) {
            throw new GeneralSecurityException("invalid signature's length");
        }
        BigInteger bigIntegerBytes2Integer = SubtleUtil.bytes2Integer(bArr);
        if (bigIntegerBytes2Integer.compareTo(modulus) >= 0) {
            throw new GeneralSecurityException("signature out of range");
        }
        emsaPssVerify(bArr2, SubtleUtil.integer2Bytes(bigIntegerBytes2Integer.modPow(publicExponent, modulus), iBitLength2), modulus.bitLength() - 1);
    }
}
