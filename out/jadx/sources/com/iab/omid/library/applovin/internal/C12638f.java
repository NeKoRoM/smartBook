package com.iab.omid.library.applovin.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.f */
/* JADX INFO: loaded from: classes10.dex */
public class C12638f {

    /* JADX INFO: renamed from: b */
    private static final Pattern f94579b = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: a */
    private final List<C12637e> f94580a = new ArrayList();

    /* JADX INFO: renamed from: a */
    private void m89268a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89269a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f94579b.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private C12637e m89270b(View view) {
        for (C12637e c12637e : this.f94580a) {
            if (c12637e.m89266c().get() == view) {
                return c12637e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public List<C12637e> m89271a() {
        return this.f94580a;
    }

    /* JADX INFO: renamed from: a */
    public void m89272a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        m89268a(view);
        m89269a(str);
        if (m89270b(view) == null) {
            this.f94580a.add(new C12637e(view, friendlyObstructionPurpose, str));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m89273b() {
        this.f94580a.clear();
    }

    /* JADX INFO: renamed from: c */
    public void m89274c(View view) {
        m89268a(view);
        C12637e c12637eM89270b = m89270b(view);
        if (c12637eM89270b != null) {
            this.f94580a.remove(c12637eM89270b);
        }
    }
}
