package com.iab.omid.library.applovin.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.applovin.weakreference.C12670a;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.e */
/* JADX INFO: loaded from: classes5.dex */
public class C12637e {

    /* JADX INFO: renamed from: a */
    private final C12670a f94575a;

    /* JADX INFO: renamed from: b */
    private final String f94576b;

    /* JADX INFO: renamed from: c */
    private final FriendlyObstructionPurpose f94577c;

    /* JADX INFO: renamed from: d */
    private final String f94578d;

    public C12637e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f94575a = new C12670a(view);
        this.f94576b = view.getClass().getCanonicalName();
        this.f94577c = friendlyObstructionPurpose;
        this.f94578d = str;
    }

    /* JADX INFO: renamed from: a */
    public String m89264a() {
        return this.f94578d;
    }

    /* JADX INFO: renamed from: b */
    public FriendlyObstructionPurpose m89265b() {
        return this.f94577c;
    }

    /* JADX INFO: renamed from: c */
    public C12670a m89266c() {
        return this.f94575a;
    }

    /* JADX INFO: renamed from: d */
    public String m89267d() {
        return this.f94576b;
    }
}
