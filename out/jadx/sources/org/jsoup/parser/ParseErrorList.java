package org.jsoup.parser;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
public class ParseErrorList extends ArrayList<ParseError> {

    /* JADX INFO: renamed from: b */
    private final int f186744b;

    /* JADX INFO: renamed from: c */
    private final int f186745c;

    ParseErrorList(int i3, int i4) {
        super(i3);
        this.f186744b = i3;
        this.f186745c = i4;
    }

    /* JADX INFO: renamed from: e */
    public static ParseErrorList m164548e() {
        return new ParseErrorList(0, 0);
    }

    /* JADX INFO: renamed from: b */
    boolean m164549b() {
        return size() < this.f186745c;
    }

    @Override // java.util.ArrayList
    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: d */
    int m164550d() {
        return this.f186745c;
    }
}
