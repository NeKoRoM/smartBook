package com.google.mlkit.p202nl.languageid.bundled.internal;

import android.content.Context;
import com.google.mlkit.p202nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierCreatorDelegate;
import com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierDelegate;

/* JADX INFO: loaded from: classes11.dex */
public final class zbb implements LanguageIdentifierCreatorDelegate {
    @Override // com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierCreatorDelegate
    /* JADX INFO: renamed from: K */
    public final int mo87859K() {
        return 100;
    }

    @Override // com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierCreatorDelegate
    /* JADX INFO: renamed from: a */
    public final LanguageIdentifierDelegate mo87860a(Context context, LanguageIdentificationOptions languageIdentificationOptions) {
        return new ThickLanguageIdentifier(context, languageIdentificationOptions);
    }
}
