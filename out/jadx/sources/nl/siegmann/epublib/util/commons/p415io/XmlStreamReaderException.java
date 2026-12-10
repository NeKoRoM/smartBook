package nl.siegmann.epublib.util.commons.p415io;

import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
public class XmlStreamReaderException extends IOException {

    /* JADX INFO: renamed from: b */
    private final String f184317b;

    /* JADX INFO: renamed from: c */
    private final String f184318c;

    /* JADX INFO: renamed from: d */
    private final String f184319d;

    /* JADX INFO: renamed from: f */
    private final String f184320f;

    /* JADX INFO: renamed from: g */
    private final String f184321g;

    public XmlStreamReaderException(String str, String str2, String str3, String str4) {
        this(str, null, null, str2, str3, str4);
    }

    public XmlStreamReaderException(String str, String str2, String str3, String str4, String str5, String str6) {
        super(str);
        this.f184320f = str2;
        this.f184321g = str3;
        this.f184317b = str4;
        this.f184318c = str5;
        this.f184319d = str6;
    }

    /* JADX INFO: renamed from: a */
    public String m161930a() {
        return this.f184317b;
    }

    /* JADX INFO: renamed from: b */
    public String m161931b() {
        return this.f184321g;
    }

    /* JADX INFO: renamed from: c */
    public String m161932c() {
        return this.f184319d;
    }

    /* JADX INFO: renamed from: d */
    public String m161933d() {
        return this.f184318c;
    }
}
