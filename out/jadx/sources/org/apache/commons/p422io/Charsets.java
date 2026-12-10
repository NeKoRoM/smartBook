package org.apache.commons.p422io;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
public class Charsets {

    /* JADX INFO: renamed from: a */
    private static final SortedMap f184565a;

    /* JADX INFO: renamed from: b */
    public static final Charset f184566b;

    /* JADX INFO: renamed from: c */
    public static final Charset f184567c;

    /* JADX INFO: renamed from: d */
    public static final Charset f184568d;

    /* JADX INFO: renamed from: e */
    public static final Charset f184569e;

    /* JADX INFO: renamed from: f */
    public static final Charset f184570f;

    /* JADX INFO: renamed from: g */
    public static final Charset f184571g;

    static {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Charset charset = StandardCharsets.ISO_8859_1;
        treeMap.put(charset.name(), charset);
        Charset charset2 = StandardCharsets.US_ASCII;
        treeMap.put(charset2.name(), charset2);
        Charset charset3 = StandardCharsets.UTF_16;
        treeMap.put(charset3.name(), charset3);
        Charset charset4 = StandardCharsets.UTF_16BE;
        treeMap.put(charset4.name(), charset4);
        Charset charset5 = StandardCharsets.UTF_16LE;
        treeMap.put(charset5.name(), charset5);
        Charset charset6 = StandardCharsets.UTF_8;
        treeMap.put(charset6.name(), charset6);
        f184565a = Collections.unmodifiableSortedMap(treeMap);
        f184566b = charset;
        f184567c = charset2;
        f184568d = charset3;
        f184569e = charset4;
        f184570f = charset5;
        f184571g = charset6;
    }

    /* JADX INFO: renamed from: a */
    public static Charset m162179a(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }

    /* JADX INFO: renamed from: b */
    public static Charset m162180b(Charset charset, Charset charset2) {
        return charset == null ? charset2 : charset;
    }
}
