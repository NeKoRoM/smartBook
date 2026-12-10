package com.iab.omid.library.unity3d.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.unity3d.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.unity3d.weakreference.C12901a;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.internal.e */
/* JADX INFO: loaded from: classes10.dex */
public class C12870e {

    /* JADX INFO: renamed from: a */
    private final C12901a f95204a;

    /* JADX INFO: renamed from: b */
    private final String f95205b;

    /* JADX INFO: renamed from: c */
    private final FriendlyObstructionPurpose f95206c;

    /* JADX INFO: renamed from: d */
    private final String f95207d;

    public C12870e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f95204a = new C12901a(view);
        this.f95205b = view.getClass().getCanonicalName();
        this.f95206c = friendlyObstructionPurpose;
        this.f95207d = str;
    }

    /* JADX INFO: renamed from: a */
    public String m90440a() {
        return this.f95207d;
    }

    /* JADX INFO: renamed from: b */
    public FriendlyObstructionPurpose m90441b() {
        return this.f95206c;
    }

    /* JADX INFO: renamed from: c */
    public C12901a m90442c() {
        return this.f95204a;
    }

    /* JADX INFO: renamed from: d */
    public String m90443d() {
        return this.f95205b;
    }
}
