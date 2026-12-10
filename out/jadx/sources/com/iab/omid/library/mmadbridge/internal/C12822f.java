package com.iab.omid.library.mmadbridge.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.f */
/* JADX INFO: loaded from: classes7.dex */
public class C12822f {

    /* JADX INFO: renamed from: b */
    private static final Pattern f95072b = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: a */
    private final List<C12821e> f95073a = new ArrayList();

    /* JADX INFO: renamed from: a */
    private void m90188a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m90189a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f95072b.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private C12821e m90190b(View view) {
        for (C12821e c12821e : this.f95073a) {
            if (c12821e.m90186c().get() == view) {
                return c12821e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public List<C12821e> m90191a() {
        return this.f95073a;
    }

    /* JADX INFO: renamed from: a */
    public void m90192a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        m90188a(view);
        m90189a(str);
        if (m90190b(view) == null) {
            this.f95073a.add(new C12821e(view, friendlyObstructionPurpose, str));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m90193b() {
        this.f95073a.clear();
    }

    /* JADX INFO: renamed from: c */
    public void m90194c(View view) {
        m90188a(view);
        C12821e c12821eM90190b = m90190b(view);
        if (c12821eM90190b != null) {
            this.f95073a.remove(c12821eM90190b);
        }
    }
}
