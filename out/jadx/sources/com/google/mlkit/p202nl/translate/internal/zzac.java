package com.google.mlkit.p202nl.translate.internal;

import com.google.android.gms.internal.mlkit_translate.zzt;
import com.google.mlkit.p202nl.translate.TranslateLanguage;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzac {

    /* JADX INFO: renamed from: a */
    private static final zzt f93557a = zzt.zzl("merged_dict_%1$s_%2$s_update.bin", "merged_dict_%1$s_%2$s_both.bin", "merged_dict_%1$s_%2$s_from_%3$s.bin", "merged_dict_%1$s_%2$s_from_%4$s.bin");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f93558b = 0;

    /* JADX INFO: renamed from: a */
    public static zzt m87907a(String str) {
        String[] strArrM87910d = m87910d(str);
        String str2 = strArrM87910d[0];
        String str3 = strArrM87910d[1];
        String[] strArr = new String[f93557a.size()];
        int i3 = 0;
        while (true) {
            zzt zztVar = f93557a;
            if (i3 >= zztVar.size()) {
                return zzt.zzh(strArr);
            }
            strArr[i3] = String.format((String) zztVar.get(i3), str, "25", str2, str3);
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m87908b(String str) {
        return m87909c("en", TranslateLanguage.m87875a(str));
    }

    /* JADX INFO: renamed from: c */
    public static String m87909c(String str, String str2) {
        if ((!str.equals("en") && !str2.equals("en")) || str.equals(str2)) {
            throw new IllegalArgumentException();
        }
        String[] strArr = {str, str2};
        Arrays.sort(strArr);
        return String.format("%s_%s", strArr[0], strArr[1]);
    }

    /* JADX INFO: renamed from: d */
    static String[] m87910d(String str) {
        if (str.matches("[a-z]{2,3}_[a-z]{2,3}")) {
            return str.split("_", -1);
        }
        throw new IllegalArgumentException(String.format("Model name expected to be matching %s", "[a-z]{2,3}_[a-z]{2,3}"));
    }
}
