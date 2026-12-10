package org.apache.commons.p422io.input;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class XmlStreamReaderException extends IOException {

    /* JADX INFO: renamed from: b */
    private final String f185077b;

    /* JADX INFO: renamed from: c */
    private final String f185078c;

    /* JADX INFO: renamed from: d */
    private final String f185079d;

    /* JADX INFO: renamed from: f */
    private final String f185080f;

    /* JADX INFO: renamed from: g */
    private final String f185081g;

    public XmlStreamReaderException(String str, String str2, String str3, String str4) {
        this(str, null, null, str2, str3, str4);
    }

    public XmlStreamReaderException(String str, String str2, String str3, String str4, String str5, String str6) {
        super(str);
        this.f185080f = str2;
        this.f185081g = str3;
        this.f185077b = str4;
        this.f185078c = str5;
        this.f185079d = str6;
    }

    /* JADX INFO: renamed from: a */
    public String m162815a() {
        return this.f185077b;
    }

    /* JADX INFO: renamed from: b */
    public String m162816b() {
        return this.f185081g;
    }

    /* JADX INFO: renamed from: c */
    public String m162817c() {
        return this.f185079d;
    }

    /* JADX INFO: renamed from: d */
    public String m162818d() {
        return this.f185078c;
    }
}
