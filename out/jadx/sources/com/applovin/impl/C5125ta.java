package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.ta */
/* JADX INFO: loaded from: classes13.dex */
public final class C5125ta extends AbstractC4292dk {

    /* JADX INFO: renamed from: c */
    private static final Pattern f59230c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a */
    private final CharsetDecoder f59231a = Charsets.UTF_8.newDecoder();

    /* JADX INFO: renamed from: b */
    private final CharsetDecoder f59232b = Charsets.ISO_8859_1.newDecoder();

    /* JADX INFO: renamed from: a */
    private String m52612a(ByteBuffer byteBuffer) {
        try {
            String string = this.f59231a.decode(byteBuffer).toString();
            this.f59231a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f59231a.reset();
            byteBuffer.rewind();
            try {
                return this.f59232b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f59232b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.f59231a.reset();
            byteBuffer.rewind();
            throw th;
        }
    }

    @Override // com.applovin.impl.AbstractC4292dk
    /* JADX INFO: renamed from: a */
    protected C4175af mo45732a(C4287df c4287df, ByteBuffer byteBuffer) {
        String strM52612a = m52612a(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strM52612a == null) {
            return new C4175af(new C5199va(bArr, null, null));
        }
        Matcher matcher = f59230c.matcher(strM52612a);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String lowerCase = Ascii.toLowerCase(strGroup);
                lowerCase.hashCode();
                if (lowerCase.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (lowerCase.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new C4175af(new C5199va(bArr, str, str2));
    }
}
