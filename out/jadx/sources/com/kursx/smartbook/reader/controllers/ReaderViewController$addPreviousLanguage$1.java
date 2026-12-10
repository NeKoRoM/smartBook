package com.kursx.smartbook.reader.controllers;

import com.kursx.smartbook.prefs.Preferences;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class ReaderViewController$addPreviousLanguage$1 extends FunctionReferenceImpl implements Function0<String> {
    ReaderViewController$addPreviousLanguage$1(Object obj) {
        super(0, obj, Preferences.class, "getToLang", "getToLang()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return ((Preferences) this.receiver).m104959v();
    }
}
