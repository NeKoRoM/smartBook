package com.google.android.material.resources;

import android.graphics.Typeface;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public final class CancelableFontCallback extends TextAppearanceFontCallback {

    /* JADX INFO: renamed from: a */
    private final Typeface f84085a;

    /* JADX INFO: renamed from: b */
    private final ApplyFont f84086b;

    /* JADX INFO: renamed from: c */
    private boolean f84087c;

    /* JADX INFO: loaded from: classes13.dex */
    public interface ApplyFont {
        /* JADX INFO: renamed from: a */
        void mo76876a(Typeface typeface);
    }

    public CancelableFontCallback(ApplyFont applyFont, Typeface typeface) {
        this.f84085a = typeface;
        this.f84086b = applyFont;
    }

    /* JADX INFO: renamed from: d */
    private void m77331d(Typeface typeface) {
        if (this.f84087c) {
            return;
        }
        this.f84086b.mo76876a(typeface);
    }

    @Override // com.google.android.material.resources.TextAppearanceFontCallback
    /* JADX INFO: renamed from: a */
    public void mo75659a(int i3) {
        m77331d(this.f84085a);
    }

    @Override // com.google.android.material.resources.TextAppearanceFontCallback
    /* JADX INFO: renamed from: b */
    public void mo75660b(Typeface typeface, boolean z2) {
        m77331d(typeface);
    }

    /* JADX INFO: renamed from: c */
    public void m77332c() {
        this.f84087c = true;
    }
}
