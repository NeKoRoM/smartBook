package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerator;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultIndenter extends DefaultPrettyPrinter.NopIndenter {

    /* JADX INFO: renamed from: g */
    public static final String f69927g;

    /* JADX INFO: renamed from: h */
    public static final DefaultIndenter f69928h;

    /* JADX INFO: renamed from: c */
    private final char[] f69929c;

    /* JADX INFO: renamed from: d */
    private final int f69930d;

    /* JADX INFO: renamed from: f */
    private final String f69931f;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (Throwable unused) {
            property = "\n";
        }
        f69927g = property;
        f69928h = new DefaultIndenter("  ", property);
    }

    public DefaultIndenter(String str, String str2) {
        this.f69930d = str.length();
        this.f69929c = new char[str.length() * 16];
        int length = 0;
        for (int i3 = 0; i3 < 16; i3++) {
            str.getChars(0, str.length(), this.f69929c, length);
            length += str.length();
        }
        this.f69931f = str2;
    }

    @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.NopIndenter, com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
    /* JADX INFO: renamed from: a */
    public void mo62801a(JsonGenerator jsonGenerator, int i3) {
        jsonGenerator.mo61949k1(this.f69931f);
        if (i3 <= 0) {
            return;
        }
        int length = i3 * this.f69930d;
        while (true) {
            char[] cArr = this.f69929c;
            if (length <= cArr.length) {
                jsonGenerator.mo61953m1(cArr, 0, length);
                return;
            } else {
                jsonGenerator.mo61953m1(cArr, 0, cArr.length);
                length -= this.f69929c.length;
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.NopIndenter, com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
    public boolean isInline() {
        return false;
    }
}
