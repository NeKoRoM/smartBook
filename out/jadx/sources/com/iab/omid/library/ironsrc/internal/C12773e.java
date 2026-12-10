package com.iab.omid.library.ironsrc.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.ironsrc.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.ironsrc.weakreference.C12804a;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.internal.e */
/* JADX INFO: loaded from: classes.dex */
public class C12773e {

    /* JADX INFO: renamed from: a */
    private final C12804a f94944a;

    /* JADX INFO: renamed from: b */
    private final String f94945b;

    /* JADX INFO: renamed from: c */
    private final FriendlyObstructionPurpose f94946c;

    /* JADX INFO: renamed from: d */
    private final String f94947d;

    public C12773e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f94944a = new C12804a(view);
        this.f94945b = view.getClass().getCanonicalName();
        this.f94946c = friendlyObstructionPurpose;
        this.f94947d = str;
    }

    /* JADX INFO: renamed from: a */
    public String m89952a() {
        return this.f94947d;
    }

    /* JADX INFO: renamed from: b */
    public FriendlyObstructionPurpose m89953b() {
        return this.f94946c;
    }

    /* JADX INFO: renamed from: c */
    public C12804a m89954c() {
        return this.f94944a;
    }

    /* JADX INFO: renamed from: d */
    public String m89955d() {
        return this.f94945b;
    }
}
