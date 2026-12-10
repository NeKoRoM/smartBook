package com.google.android.exoplayer2.metadata.icy;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class IcyDecoder extends SimpleMetadataDecoder {

    /* JADX INFO: renamed from: c */
    private static final Pattern f76580c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a */
    private final CharsetDecoder f76581a = Charsets.f85968c.newDecoder();

    /* JADX INFO: renamed from: b */
    private final CharsetDecoder f76582b = Charsets.f85967b.newDecoder();

    /* JADX INFO: renamed from: c */
    private String m70301c(ByteBuffer byteBuffer) {
        try {
            String string = this.f76581a.decode(byteBuffer).toString();
            this.f76581a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f76581a.reset();
            byteBuffer.rewind();
            try {
                return this.f76582b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f76582b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.f76581a.reset();
            byteBuffer.rewind();
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: b */
    protected Metadata mo70284b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        String strM70301c = m70301c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strM70301c == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f76580c.matcher(strM70301c);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strM79169e = Ascii.m79169e(strGroup);
                strM79169e.hashCode();
                if (strM79169e.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strM79169e.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str, str2));
    }
}
