package org.apache.commons.codec.net;

import java.nio.charset.Charset;
import org.apache.commons.codec.binary.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
abstract class RFC1522Codec {
    /* JADX INFO: renamed from: c */
    protected abstract byte[] mo162155c(byte[] bArr);

    /* JADX INFO: renamed from: d */
    protected String m162170d(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return "=?" + charset + '?' + mo162156e() + '?' + StringUtils.m162004b(mo162155c(str.getBytes(charset))) + "?=";
    }

    /* JADX INFO: renamed from: e */
    protected abstract String mo162156e();
}
