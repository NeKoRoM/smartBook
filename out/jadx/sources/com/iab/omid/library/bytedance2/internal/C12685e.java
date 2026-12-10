package com.iab.omid.library.bytedance2.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.weakreference.C12716a;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.internal.e */
/* JADX INFO: loaded from: classes8.dex */
public class C12685e {

    /* JADX INFO: renamed from: a */
    private final C12716a f94705a;

    /* JADX INFO: renamed from: b */
    private final String f94706b;

    /* JADX INFO: renamed from: c */
    private final FriendlyObstructionPurpose f94707c;

    /* JADX INFO: renamed from: d */
    private final String f94708d;

    public C12685e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f94705a = new C12716a(view);
        this.f94706b = view.getClass().getCanonicalName();
        this.f94707c = friendlyObstructionPurpose;
        this.f94708d = str;
    }

    /* JADX INFO: renamed from: a */
    public String m89508a() {
        return this.f94708d;
    }

    /* JADX INFO: renamed from: b */
    public FriendlyObstructionPurpose m89509b() {
        return this.f94707c;
    }

    /* JADX INFO: renamed from: c */
    public C12716a m89510c() {
        return this.f94705a;
    }

    /* JADX INFO: renamed from: d */
    public String m89511d() {
        return this.f94706b;
    }
}
