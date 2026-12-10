package com.google.gson;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class FormattingStyle {

    /* JADX INFO: renamed from: d */
    public static final FormattingStyle f92603d = new FormattingStyle("", "", false);

    /* JADX INFO: renamed from: e */
    public static final FormattingStyle f92604e = new FormattingStyle("\n", "  ", true);

    /* JADX INFO: renamed from: a */
    private final String f92605a;

    /* JADX INFO: renamed from: b */
    private final String f92606b;

    /* JADX INFO: renamed from: c */
    private final boolean f92607c;

    private FormattingStyle(String str, String str2, boolean z2) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f92605a = str;
        this.f92606b = str2;
        this.f92607c = z2;
    }

    /* JADX INFO: renamed from: a */
    public String m87063a() {
        return this.f92606b;
    }

    /* JADX INFO: renamed from: b */
    public String m87064b() {
        return this.f92605a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m87065c() {
        return this.f92607c;
    }
}
