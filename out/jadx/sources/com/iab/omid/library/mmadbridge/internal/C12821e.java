package com.iab.omid.library.mmadbridge.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.weakreference.C12855a;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.e */
/* JADX INFO: loaded from: classes14.dex */
public class C12821e {

    /* JADX INFO: renamed from: a */
    private final C12855a f95068a;

    /* JADX INFO: renamed from: b */
    private final String f95069b;

    /* JADX INFO: renamed from: c */
    private final FriendlyObstructionPurpose f95070c;

    /* JADX INFO: renamed from: d */
    private final String f95071d;

    public C12821e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f95068a = new C12855a(view);
        this.f95069b = view.getClass().getCanonicalName();
        this.f95070c = friendlyObstructionPurpose;
        this.f95071d = str;
    }

    /* JADX INFO: renamed from: a */
    public String m90184a() {
        return this.f95071d;
    }

    /* JADX INFO: renamed from: b */
    public FriendlyObstructionPurpose m90185b() {
        return this.f95070c;
    }

    /* JADX INFO: renamed from: c */
    public C12855a m90186c() {
        return this.f95068a;
    }

    /* JADX INFO: renamed from: d */
    public String m90187d() {
        return this.f95069b;
    }
}
