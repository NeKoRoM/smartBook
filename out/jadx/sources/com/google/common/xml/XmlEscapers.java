package com.google.common.xml;

import com.google.common.annotations.GwtCompatible;
import com.google.common.escape.Escaper;
import com.google.common.escape.Escapers;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public class XmlEscapers {

    /* JADX INFO: renamed from: a */
    private static final Escaper f88628a;

    /* JADX INFO: renamed from: b */
    private static final Escaper f88629b;

    /* JADX INFO: renamed from: c */
    private static final Escaper f88630c;

    static {
        Escapers.Builder builderM81237a = Escapers.m81237a();
        builderM81237a.m81241d((char) 0, Utf8.REPLACEMENT_CHARACTER);
        builderM81237a.m81242e("�");
        for (char c3 = 0; c3 <= 31; c3 = (char) (c3 + 1)) {
            if (c3 != '\t' && c3 != '\n' && c3 != '\r') {
                builderM81237a.m81239b(c3, "�");
            }
        }
        builderM81237a.m81239b('&', "&amp;");
        builderM81237a.m81239b('<', "&lt;");
        builderM81237a.m81239b('>', "&gt;");
        f88629b = builderM81237a.m81240c();
        builderM81237a.m81239b('\'', "&apos;");
        builderM81237a.m81239b('\"', "&quot;");
        f88628a = builderM81237a.m81240c();
        builderM81237a.m81239b('\t', "&#x9;");
        builderM81237a.m81239b('\n', "&#xA;");
        builderM81237a.m81239b('\r', "&#xD;");
        f88630c = builderM81237a.m81240c();
    }
}
