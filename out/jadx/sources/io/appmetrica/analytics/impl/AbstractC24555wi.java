package io.appmetrica.analytics.impl;

import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wi */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24555wi {
    /* JADX INFO: renamed from: a */
    public static byte[] m145937a(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        messageDigest.reset();
        messageDigest.update(str.getBytes(C16907C.UTF8_NAME));
        return messageDigest.digest();
    }
}
