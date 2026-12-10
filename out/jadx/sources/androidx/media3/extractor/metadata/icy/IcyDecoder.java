package androidx.media3.extractor.metadata.icy;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class IcyDecoder extends SimpleMetadataDecoder {

    /* JADX INFO: renamed from: c */
    private static final Pattern f44300c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a */
    private final CharsetDecoder f44301a = Charsets.f85968c.newDecoder();

    /* JADX INFO: renamed from: b */
    private final CharsetDecoder f44302b = Charsets.f85967b.newDecoder();

    /* JADX INFO: renamed from: c */
    private String m37481c(ByteBuffer byteBuffer) {
        try {
            String string = this.f44301a.decode(byteBuffer).toString();
            this.f44301a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f44301a.reset();
            byteBuffer.rewind();
            try {
                return this.f44302b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f44302b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.f44301a.reset();
            byteBuffer.rewind();
            throw th;
        }
    }

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: b */
    protected Metadata mo37467b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        String strM37481c = m37481c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strM37481c == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f44300c.matcher(strM37481c);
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
