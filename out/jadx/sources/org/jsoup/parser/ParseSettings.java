package org.jsoup.parser;

import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Attributes;

/* JADX INFO: loaded from: classes10.dex */
public class ParseSettings {

    /* JADX INFO: renamed from: c */
    public static final ParseSettings f186746c = new ParseSettings(false, false);

    /* JADX INFO: renamed from: d */
    public static final ParseSettings f186747d = new ParseSettings(true, true);

    /* JADX INFO: renamed from: a */
    private final boolean f186748a;

    /* JADX INFO: renamed from: b */
    private final boolean f186749b;

    public ParseSettings(boolean z2, boolean z3) {
        this.f186748a = z2;
        this.f186749b = z3;
    }

    /* JADX INFO: renamed from: a */
    static String m164551a(String str) {
        return Normalizer.m164112a(str.trim());
    }

    /* JADX INFO: renamed from: b */
    public String m164552b(String str) {
        String strTrim = str.trim();
        return !this.f186749b ? Normalizer.m164112a(strTrim) : strTrim;
    }

    /* JADX INFO: renamed from: c */
    Attributes m164553c(Attributes attributes) {
        if (attributes != null && !this.f186749b) {
            attributes.m164159E();
        }
        return attributes;
    }

    /* JADX INFO: renamed from: d */
    public String m164554d(String str) {
        String strTrim = str.trim();
        return !this.f186748a ? Normalizer.m164112a(strTrim) : strTrim;
    }

    /* JADX INFO: renamed from: e */
    public boolean m164555e() {
        return this.f186749b;
    }

    /* JADX INFO: renamed from: f */
    public boolean m164556f() {
        return this.f186748a;
    }
}
