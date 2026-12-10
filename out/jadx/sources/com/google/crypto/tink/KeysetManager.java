package com.google.crypto.tink;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Iterator;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes9.dex */
public final class KeysetManager {

    @GuardedBy
    private final Keyset.Builder keysetBuilder;

    private KeysetManager(Keyset.Builder builder) {
        this.keysetBuilder = builder;
    }

    private synchronized boolean keyIdExists(int i3) {
        Iterator<Keyset.Key> it = this.keysetBuilder.getKeyList().iterator();
        while (it.hasNext()) {
            if (it.next().getKeyId() == i3) {
                return true;
            }
        }
        return false;
    }

    private synchronized Keyset.Key newKey(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws GeneralSecurityException {
        KeyData keyDataNewKeyData;
        int iNewKeyId;
        OutputPrefixType outputPrefixType;
        try {
            keyDataNewKeyData = Registry.newKeyData(keyTemplate);
            iNewKeyId = newKeyId();
            outputPrefixType = keyTemplate.getOutputPrefixType();
            if (outputPrefixType == OutputPrefixType.UNKNOWN_PREFIX) {
                outputPrefixType = OutputPrefixType.TINK;
            }
        } catch (Throwable th) {
            throw th;
        }
        return Keyset.Key.newBuilder().setKeyData(keyDataNewKeyData).setKeyId(iNewKeyId).setStatus(KeyStatusType.ENABLED).setOutputPrefixType(outputPrefixType).build();
    }

    private synchronized int newKeyId() {
        int iRandPositiveInt;
        iRandPositiveInt = randPositiveInt();
        while (keyIdExists(iRandPositiveInt)) {
            iRandPositiveInt = randPositiveInt();
        }
        return iRandPositiveInt;
    }

    private static int randPositiveInt() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i3 = 0;
        while (i3 == 0) {
            secureRandom.nextBytes(bArr);
            i3 = ((bArr[0] & Ascii.DEL) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i3;
    }

    public static KeysetManager withEmptyKeyset() {
        return new KeysetManager(Keyset.newBuilder());
    }

    public static KeysetManager withKeysetHandle(KeysetHandle keysetHandle) {
        return new KeysetManager(keysetHandle.getKeyset().toBuilder());
    }

    public synchronized KeysetManager add(KeyTemplate keyTemplate) throws GeneralSecurityException {
        addNewKey(keyTemplate.getProto(), false);
        return this;
    }

    @Deprecated
    public synchronized KeysetManager add(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws GeneralSecurityException {
        addNewKey(keyTemplate, false);
        return this;
    }

    @Deprecated
    public synchronized int addNewKey(com.google.crypto.tink.proto.KeyTemplate keyTemplate, boolean z2) throws GeneralSecurityException {
        Keyset.Key keyNewKey;
        try {
            keyNewKey = newKey(keyTemplate);
            this.keysetBuilder.addKey(keyNewKey);
            if (z2) {
                this.keysetBuilder.setPrimaryKeyId(keyNewKey.getKeyId());
            }
        } catch (Throwable th) {
            throw th;
        }
        return keyNewKey.getKeyId();
    }

    public synchronized KeysetManager delete(int i3) throws GeneralSecurityException {
        if (i3 == this.keysetBuilder.getPrimaryKeyId()) {
            throw new GeneralSecurityException("cannot delete the primary key");
        }
        for (int i4 = 0; i4 < this.keysetBuilder.getKeyCount(); i4++) {
            if (this.keysetBuilder.getKey(i4).getKeyId() == i3) {
                this.keysetBuilder.removeKey(i4);
            }
        }
        throw new GeneralSecurityException("key not found: " + i3);
        return this;
    }

    public synchronized KeysetManager destroy(int i3) throws GeneralSecurityException {
        try {
            if (i3 == this.keysetBuilder.getPrimaryKeyId()) {
                throw new GeneralSecurityException("cannot destroy the primary key");
            }
            for (int i4 = 0; i4 < this.keysetBuilder.getKeyCount(); i4++) {
                Keyset.Key key = this.keysetBuilder.getKey(i4);
                if (key.getKeyId() == i3) {
                    if (key.getStatus() != KeyStatusType.ENABLED && key.getStatus() != KeyStatusType.DISABLED && key.getStatus() != KeyStatusType.DESTROYED) {
                        throw new GeneralSecurityException("cannot destroy key with id " + i3 + " and status " + key.getStatus());
                    }
                    this.keysetBuilder.setKey(i4, key.toBuilder().setStatus(KeyStatusType.DESTROYED).clearKeyData().build());
                }
            }
            throw new GeneralSecurityException("key not found: " + i3);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized KeysetManager disable(int i3) throws GeneralSecurityException {
        try {
            if (i3 == this.keysetBuilder.getPrimaryKeyId()) {
                throw new GeneralSecurityException("cannot disable the primary key");
            }
            for (int i4 = 0; i4 < this.keysetBuilder.getKeyCount(); i4++) {
                Keyset.Key key = this.keysetBuilder.getKey(i4);
                if (key.getKeyId() == i3) {
                    if (key.getStatus() != KeyStatusType.ENABLED && key.getStatus() != KeyStatusType.DISABLED) {
                        throw new GeneralSecurityException("cannot disable key with id " + i3 + " and status " + key.getStatus());
                    }
                    this.keysetBuilder.setKey(i4, key.toBuilder().setStatus(KeyStatusType.DISABLED).build());
                }
            }
            throw new GeneralSecurityException("key not found: " + i3);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized KeysetManager enable(int i3) throws GeneralSecurityException {
        for (int i4 = 0; i4 < this.keysetBuilder.getKeyCount(); i4++) {
            try {
                Keyset.Key key = this.keysetBuilder.getKey(i4);
                if (key.getKeyId() == i3) {
                    KeyStatusType status = key.getStatus();
                    KeyStatusType keyStatusType = KeyStatusType.ENABLED;
                    if (status != keyStatusType && key.getStatus() != KeyStatusType.DISABLED) {
                        throw new GeneralSecurityException("cannot enable key with id " + i3 + " and status " + key.getStatus());
                    }
                    this.keysetBuilder.setKey(i4, key.toBuilder().setStatus(keyStatusType).build());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        throw new GeneralSecurityException("key not found: " + i3);
        return this;
    }

    public synchronized KeysetHandle getKeysetHandle() throws GeneralSecurityException {
        return KeysetHandle.fromKeyset(this.keysetBuilder.build());
    }

    @Deprecated
    public synchronized KeysetManager promote(int i3) throws GeneralSecurityException {
        return setPrimary(i3);
    }

    @Deprecated
    public synchronized KeysetManager rotate(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws GeneralSecurityException {
        addNewKey(keyTemplate, true);
        return this;
    }

    public synchronized KeysetManager setPrimary(int i3) throws GeneralSecurityException {
        for (int i4 = 0; i4 < this.keysetBuilder.getKeyCount(); i4++) {
            Keyset.Key key = this.keysetBuilder.getKey(i4);
            if (key.getKeyId() == i3) {
                if (!key.getStatus().equals(KeyStatusType.ENABLED)) {
                    throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + i3);
                }
                this.keysetBuilder.setPrimaryKeyId(i3);
            }
        }
        throw new GeneralSecurityException("key not found: " + i3);
        return this;
    }
}
