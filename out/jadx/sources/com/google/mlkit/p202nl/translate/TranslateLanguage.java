package com.google.mlkit.p202nl.translate;

import com.google.android.gms.internal.mlkit_translate.zzw;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes9.dex */
public class TranslateLanguage {

    /* JADX INFO: renamed from: a */
    private static final zzw f93516a = zzw.zze("iw", "he", ScarConstants.IN_SIGNAL_KEY, "id", "nb", "no");

    @Retention(RetentionPolicy.CLASS)
    public @interface Language {
    }

    /* JADX INFO: renamed from: a */
    public static String m87875a(String str) {
        return str.equals("he") ? "iw" : str;
    }
}
