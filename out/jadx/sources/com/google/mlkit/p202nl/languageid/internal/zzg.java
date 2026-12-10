package com.google.mlkit.p202nl.languageid.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.sdkinternal.ModelResource;
import com.google.mlkit.p202nl.languageid.IdentifiedLanguage;
import com.google.mlkit.p202nl.languageid.LanguageIdentificationOptions;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class zzg extends ModelResource {

    /* JADX INFO: renamed from: d */
    private LanguageIdentifierDelegate f93502d;

    /* JADX INFO: renamed from: e */
    private LanguageIdentificationOptions f93503e;

    /* JADX INFO: renamed from: f */
    private final Context f93504f;

    /* JADX INFO: renamed from: g */
    private final LanguageIdentifierCreatorDelegate f93505g;

    /* JADX INFO: renamed from: h */
    private final boolean f93506h;

    public zzg(Context context, LanguageIdentifierCreatorDelegate languageIdentifierCreatorDelegate) {
        this.f93504f = context;
        this.f93505g = languageIdentifierCreatorDelegate;
        this.f93506h = languageIdentifierCreatorDelegate.mo87859K() == 100;
    }

    @Override // com.google.mlkit.common.sdkinternal.ModelResource
    /* JADX INFO: renamed from: c */
    public final void mo87764c() {
        this.f93327a.m87796a();
        if (this.f93502d == null) {
            LanguageIdentifierDelegate languageIdentifierDelegateMo87860a = this.f93505g.mo87860a(this.f93504f, this.f93503e);
            this.f93502d = languageIdentifierDelegateMo87860a;
            languageIdentifierDelegateMo87860a.init();
        }
    }

    @Override // com.google.mlkit.common.sdkinternal.ModelResource
    /* JADX INFO: renamed from: e */
    public final void mo87766e() {
        this.f93327a.m87796a();
        LanguageIdentifierDelegate languageIdentifierDelegate = this.f93502d;
        if (languageIdentifierDelegate != null) {
            languageIdentifierDelegate.release();
            this.f93502d = null;
        }
    }

    /* JADX INFO: renamed from: j */
    public final String m87869j(String str, float f3) {
        String strM87851b;
        if (this.f93502d == null) {
            mo87764c();
        }
        if (str.isEmpty()) {
            return C16907C.LANGUAGE_UNDETERMINED;
        }
        Iterator it = ((LanguageIdentifierDelegate) Preconditions.checkNotNull(this.f93502d)).mo87858a(str, f3).iterator();
        while (true) {
            if (!it.hasNext()) {
                strM87851b = "";
                break;
            }
            IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) it.next();
            if (!"unknown".equals(identifiedLanguage.m87851b())) {
                strM87851b = identifiedLanguage.m87851b();
                break;
            }
        }
        if (strM87851b.isEmpty()) {
            return C16907C.LANGUAGE_UNDETERMINED;
        }
        return "iw".equals(strM87851b) ? "he" : strM87851b;
    }

    /* JADX INFO: renamed from: k */
    public final List m87870k(String str, float f3) {
        if (this.f93502d == null) {
            mo87764c();
        }
        ArrayList arrayList = new ArrayList();
        if (str.isEmpty()) {
            arrayList.add(new IdentifiedLanguage(C16907C.LANGUAGE_UNDETERMINED, 1.0f));
            return arrayList;
        }
        for (IdentifiedLanguage identifiedLanguage : ((LanguageIdentifierDelegate) Preconditions.checkNotNull(this.f93502d)).mo87858a(str, f3)) {
            if (!"unknown".equals(identifiedLanguage.m87851b())) {
                arrayList.add(new IdentifiedLanguage("iw".equals(identifiedLanguage.m87851b()) ? "he" : identifiedLanguage.m87851b(), identifiedLanguage.m87850a()));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new IdentifiedLanguage(C16907C.LANGUAGE_UNDETERMINED, 1.0f));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    final void m87871l(LanguageIdentificationOptions languageIdentificationOptions) {
        this.f93503e = languageIdentificationOptions;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m87872m() {
        return this.f93506h;
    }
}
