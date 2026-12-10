package com.google.i18n.phonenumbers;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
public class AsYouTypeFormatter {

    /* JADX INFO: renamed from: a */
    private static final Phonemetadata.PhoneMetadata f92987a = Phonemetadata.PhoneMetadata.m87586D().mo87596K("<ignored>").mo87597L("NA").m87645k0();

    /* JADX INFO: renamed from: b */
    private static final Pattern f92988b = Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*(\\$\\d[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*)+");

    /* JADX INFO: renamed from: c */
    private static final Pattern f92989c = Pattern.compile("[- ]");

    /* JADX INFO: renamed from: d */
    private static final Pattern f92990d = Pattern.compile("\u2008");
}
