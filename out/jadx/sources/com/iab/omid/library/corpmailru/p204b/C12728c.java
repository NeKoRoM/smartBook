package com.iab.omid.library.corpmailru.p204b;

import android.support.annotation.Nullable;
import android.view.View;
import com.iab.omid.library.corpmailru.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.corpmailru.p207e.C12743a;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.b.c */
/* JADX INFO: loaded from: classes2.dex */
public class C12728c {

    /* JADX INFO: renamed from: a */
    private final C12743a f94817a;

    /* JADX INFO: renamed from: b */
    private final String f94818b;

    /* JADX INFO: renamed from: c */
    private final FriendlyObstructionPurpose f94819c;

    /* JADX INFO: renamed from: d */
    private final String f94820d;

    public C12728c(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f94817a = new C12743a(view);
        this.f94818b = view.getClass().getCanonicalName();
        this.f94819c = friendlyObstructionPurpose;
        this.f94820d = str;
    }

    /* JADX INFO: renamed from: a */
    public C12743a m89726a() {
        return this.f94817a;
    }

    /* JADX INFO: renamed from: b */
    public String m89727b() {
        return this.f94818b;
    }

    /* JADX INFO: renamed from: c */
    public FriendlyObstructionPurpose m89728c() {
        return this.f94819c;
    }

    /* JADX INFO: renamed from: d */
    public String m89729d() {
        return this.f94820d;
    }
}
