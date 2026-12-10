package nl.siegmann.epublib.domain;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;
import nl.siegmann.epublib.service.MediatypeService;
import nl.siegmann.epublib.util.IOUtil;
import nl.siegmann.epublib.util.StringUtil;
import nl.siegmann.epublib.util.commons.p415io.XmlStreamReader;

/* JADX INFO: loaded from: classes13.dex */
public class Resource implements Serializable {

    /* JADX INFO: renamed from: b */
    private String f184244b;

    /* JADX INFO: renamed from: c */
    private String f184245c;

    /* JADX INFO: renamed from: d */
    private String f184246d;

    /* JADX INFO: renamed from: f */
    protected String f184247f;

    /* JADX INFO: renamed from: g */
    private MediaType f184248g;

    /* JADX INFO: renamed from: h */
    private String f184249h;

    /* JADX INFO: renamed from: i */
    protected byte[] f184250i;

    public Resource(InputStream inputStream, String str) {
        this(null, IOUtil.m161890c(inputStream), str, MediatypeService.m161884a(str));
    }

    public Resource(String str, byte[] bArr, String str2, MediaType mediaType) {
        this(str, bArr, str2, mediaType, C16907C.UTF8_NAME);
    }

    public Resource(String str, byte[] bArr, String str2, MediaType mediaType, String str3) {
        this.f184244b = str;
        this.f184246d = str2;
        this.f184247f = str2;
        this.f184248g = mediaType;
        this.f184249h = str3;
        this.f184250i = bArr;
    }

    /* JADX INFO: renamed from: a */
    public byte[] mo161769a() {
        return this.f184250i;
    }

    /* JADX INFO: renamed from: b */
    public String m161793b() {
        return this.f184246d;
    }

    /* JADX INFO: renamed from: c */
    public String m161794c() {
        return this.f184244b;
    }

    /* JADX INFO: renamed from: d */
    public String m161795d() {
        return this.f184249h;
    }

    /* JADX INFO: renamed from: e */
    public MediaType m161796e() {
        return this.f184248g;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Resource) {
            return this.f184246d.equals(((Resource) obj).m161793b());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Reader m161797f() {
        return new XmlStreamReader(new ByteArrayInputStream(mo161769a()), m161795d());
    }

    /* JADX INFO: renamed from: g */
    public String m161798g() {
        return this.f184245c;
    }

    public int hashCode() {
        return this.f184246d.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public void m161799i(String str) {
        this.f184246d = str;
    }

    /* JADX INFO: renamed from: j */
    public void m161800j(String str) {
        this.f184244b = str;
    }

    /* JADX INFO: renamed from: k */
    public void m161801k(String str) {
        this.f184249h = str;
    }

    /* JADX INFO: renamed from: m */
    public void m161802m(MediaType mediaType) {
        this.f184248g = mediaType;
    }

    public String toString() {
        String str = this.f184244b;
        String str2 = this.f184245c;
        String str3 = this.f184249h;
        MediaType mediaType = this.f184248g;
        String str4 = this.f184246d;
        byte[] bArr = this.f184250i;
        return StringUtil.m161909n("id", str, "title", str2, "encoding", str3, "mediaType", mediaType, "href", str4, "size", Integer.valueOf(bArr == null ? 0 : bArr.length));
    }
}
