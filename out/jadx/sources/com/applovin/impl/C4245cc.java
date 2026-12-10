package com.applovin.impl;

import android.R;
import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.sdk.C5388R;

/* JADX INFO: renamed from: com.applovin.impl.cc */
/* JADX INFO: loaded from: classes9.dex */
public class C4245cc {

    /* JADX INFO: renamed from: a */
    protected c f53575a;

    /* JADX INFO: renamed from: b */
    protected boolean f53576b;

    /* JADX INFO: renamed from: c */
    protected SpannedString f53577c;

    /* JADX INFO: renamed from: d */
    protected SpannedString f53578d;

    /* JADX INFO: renamed from: e */
    protected String f53579e;

    /* JADX INFO: renamed from: f */
    protected String f53580f;

    /* JADX INFO: renamed from: g */
    protected int f53581g;

    /* JADX INFO: renamed from: h */
    protected int f53582h;

    /* JADX INFO: renamed from: i */
    protected int f53583i;

    /* JADX INFO: renamed from: j */
    protected int f53584j;

    /* JADX INFO: renamed from: k */
    protected int f53585k;

    /* JADX INFO: renamed from: l */
    protected int f53586l;

    /* JADX INFO: renamed from: m */
    protected boolean f53587m;

    /* JADX INFO: renamed from: com.applovin.impl.cc$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        final c f53588a;

        /* JADX INFO: renamed from: b */
        boolean f53589b;

        /* JADX INFO: renamed from: c */
        SpannedString f53590c;

        /* JADX INFO: renamed from: d */
        SpannedString f53591d;

        /* JADX INFO: renamed from: e */
        String f53592e;

        /* JADX INFO: renamed from: f */
        String f53593f;

        /* JADX INFO: renamed from: g */
        int f53594g = 0;

        /* JADX INFO: renamed from: h */
        int f53595h = 0;

        /* JADX INFO: renamed from: i */
        int f53596i = -16777216;

        /* JADX INFO: renamed from: j */
        int f53597j = -16777216;

        /* JADX INFO: renamed from: k */
        int f53598k = 0;

        /* JADX INFO: renamed from: l */
        int f53599l = 0;

        /* JADX INFO: renamed from: m */
        boolean f53600m;

        public b(c cVar) {
            this.f53588a = cVar;
        }

        /* JADX INFO: renamed from: a */
        public b m46826a(int i3) {
            this.f53595h = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46827a(Context context) {
            this.f53595h = C5388R.drawable.applovin_ic_disclosure_arrow;
            this.f53599l = AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_disclosureButtonColor, context);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46828a(SpannedString spannedString) {
            this.f53591d = spannedString;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46829a(String str) {
            this.f53593f = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46830a(boolean z2) {
            this.f53589b = z2;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C4245cc m46831a() {
            return new C4245cc(this);
        }

        /* JADX INFO: renamed from: b */
        public b m46832b(int i3) {
            this.f53599l = i3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m46833b(SpannedString spannedString) {
            this.f53590c = spannedString;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m46834b(String str) {
            this.f53592e = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m46835b(boolean z2) {
            this.f53600m = z2;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m46836c(int i3) {
            this.f53597j = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m46837c(String str) {
            return m46828a(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        /* JADX INFO: renamed from: d */
        public b m46838d(int i3) {
            this.f53596i = i3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m46839d(String str) {
            return m46833b(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.cc$c */
    /* JADX INFO: loaded from: classes14.dex */
    public enum c {
        SECTION(0),
        SECTION_CENTERED(1),
        SIMPLE(2),
        DETAIL(3),
        RIGHT_DETAIL(4),
        COUNT(5);


        /* JADX INFO: renamed from: a */
        private final int f53608a;

        c(int i3) {
            this.f53608a = i3;
        }

        /* JADX INFO: renamed from: b */
        public int m46841b() {
            if (this == SECTION) {
                return C5388R.layout.mediation_debugger_list_section;
            }
            if (this == SECTION_CENTERED) {
                return C5388R.layout.mediation_debugger_list_section_centered;
            }
            if (this == SIMPLE) {
                return R.layout.simple_list_item_1;
            }
            return this == DETAIL ? C5388R.layout.applovin_debugger_list_item_detail : C5388R.layout.mediation_debugger_list_item_right_detail;
        }

        /* JADX INFO: renamed from: c */
        public int m46842c() {
            return this.f53608a;
        }
    }

    private C4245cc(b bVar) {
        this.f53581g = 0;
        this.f53582h = 0;
        this.f53583i = -16777216;
        this.f53584j = -16777216;
        this.f53585k = 0;
        this.f53586l = 0;
        this.f53575a = bVar.f53588a;
        this.f53576b = bVar.f53589b;
        this.f53577c = bVar.f53590c;
        this.f53578d = bVar.f53591d;
        this.f53579e = bVar.f53592e;
        this.f53580f = bVar.f53593f;
        this.f53581g = bVar.f53594g;
        this.f53582h = bVar.f53595h;
        this.f53583i = bVar.f53596i;
        this.f53584j = bVar.f53597j;
        this.f53585k = bVar.f53598k;
        this.f53586l = bVar.f53599l;
        this.f53587m = bVar.f53600m;
    }

    protected C4245cc(c cVar) {
        this.f53581g = 0;
        this.f53582h = 0;
        this.f53583i = -16777216;
        this.f53584j = -16777216;
        this.f53585k = 0;
        this.f53586l = 0;
        this.f53575a = cVar;
    }

    /* JADX INFO: renamed from: a */
    public static b m46813a() {
        return m46814a(c.RIGHT_DETAIL);
    }

    /* JADX INFO: renamed from: a */
    public static b m46814a(c cVar) {
        return new b(cVar);
    }

    /* JADX INFO: renamed from: n */
    public static int m46815n() {
        return c.COUNT.m46842c();
    }

    /* JADX INFO: renamed from: b */
    public String m46816b() {
        return this.f53580f;
    }

    /* JADX INFO: renamed from: c */
    public String m46817c() {
        return this.f53579e;
    }

    /* JADX INFO: renamed from: d */
    public int mo46572d() {
        return this.f53582h;
    }

    /* JADX INFO: renamed from: e */
    public int mo46573e() {
        return this.f53586l;
    }

    /* JADX INFO: renamed from: f */
    public SpannedString mo46818f() {
        return this.f53578d;
    }

    /* JADX INFO: renamed from: g */
    public int mo46819g() {
        return this.f53584j;
    }

    /* JADX INFO: renamed from: h */
    public int mo46574h() {
        return this.f53581g;
    }

    /* JADX INFO: renamed from: i */
    public int m46820i() {
        return this.f53585k;
    }

    /* JADX INFO: renamed from: j */
    public int m46821j() {
        return this.f53575a.m46841b();
    }

    /* JADX INFO: renamed from: k */
    public SpannedString mo46822k() {
        return this.f53577c;
    }

    /* JADX INFO: renamed from: l */
    public int m46823l() {
        return this.f53583i;
    }

    /* JADX INFO: renamed from: m */
    public int m46824m() {
        return this.f53575a.m46842c();
    }

    /* JADX INFO: renamed from: o */
    public boolean mo46575o() {
        return this.f53576b;
    }

    /* JADX INFO: renamed from: p */
    public boolean mo46825p() {
        return this.f53587m;
    }
}
