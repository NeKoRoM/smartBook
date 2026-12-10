package com.google.mlkit.p202nl.languageid.thin.internal;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.p202nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierCreatorDelegate;
import com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierDelegate;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class ThinLanguageIdentifierCreator implements LanguageIdentifierCreatorDelegate {
    @Override // com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierCreatorDelegate
    /* JADX INFO: renamed from: K */
    public final int mo87859K() {
        return 0;
    }

    @Override // com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierCreatorDelegate
    /* JADX INFO: renamed from: a */
    public final LanguageIdentifierDelegate mo87860a(Context context, LanguageIdentificationOptions languageIdentificationOptions) {
        return new zzb(context, languageIdentificationOptions);
    }
}
