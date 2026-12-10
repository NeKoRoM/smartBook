package com.yandex.mobile.ads.impl;

import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.icy.IcyInfo;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class ke0 extends yr1 {

    /* JADX INFO: renamed from: c */
    private static final Pattern f154616c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a */
    private final CharsetDecoder f154617a = C21557em.f152019c.newDecoder();

    /* JADX INFO: renamed from: b */
    private final CharsetDecoder f154618b = C21557em.f152018b.newDecoder();

    @Override // com.yandex.mobile.ads.impl.yr1
    /* JADX INFO: renamed from: a */
    protected final Metadata mo116276a(mv0 mv0Var, ByteBuffer byteBuffer) {
        String string;
        String str = null;
        try {
            string = this.f154617a.decode(byteBuffer).toString();
            this.f154617a.reset();
            byteBuffer.rewind();
        } catch (CharacterCodingException unused) {
            this.f154617a.reset();
            byteBuffer.rewind();
            try {
                string = this.f154618b.decode(byteBuffer).toString();
                this.f154618b.reset();
                byteBuffer.rewind();
            } catch (CharacterCodingException unused2) {
                this.f154618b.reset();
                byteBuffer.rewind();
                string = null;
            } catch (Throwable th) {
                this.f154618b.reset();
                byteBuffer.rewind();
                throw th;
            }
        } catch (Throwable th2) {
            this.f154617a.reset();
            byteBuffer.rewind();
            throw th2;
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (string == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f154616c.matcher(string);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strM137755b = C21863je.m137755b(strGroup);
                strM137755b.getClass();
                if (strM137755b.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strM137755b.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str, str2));
    }
}
