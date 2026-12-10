package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.f1 */
/* JADX INFO: loaded from: classes7.dex */
public class C4347f1 extends AbstractCallableC4273d1 {

    /* JADX INFO: renamed from: f */
    private final String f54353f;

    /* JADX INFO: renamed from: g */
    private final AbstractC4963b f54354g;

    /* JADX INFO: renamed from: h */
    private final List f54355h;

    /* JADX INFO: renamed from: i */
    private final boolean f54356i;

    /* JADX INFO: renamed from: j */
    private final C5154u2 f54357j;

    /* JADX INFO: renamed from: k */
    private final C5018j f54358k;

    /* JADX INFO: renamed from: l */
    private final a f54359l;

    /* JADX INFO: renamed from: com.applovin.impl.f1$a */
    /* JADX INFO: loaded from: classes9.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo46691a(Uri uri);
    }

    public C4347f1(String str, AbstractC4963b abstractC4963b, C5154u2 c5154u2, C5018j c5018j, a aVar) {
        this(str, abstractC4963b, abstractC4963b.m51731Y(), true, c5154u2, c5018j, aVar);
    }

    public C4347f1(String str, AbstractC4963b abstractC4963b, List list, boolean z2, C5154u2 c5154u2, C5018j c5018j, a aVar) {
        super("AsyncTaskCacheResource", c5018j);
        this.f54353f = str;
        this.f54354g = abstractC4963b;
        this.f54355h = list;
        this.f54356i = z2;
        this.f54357j = c5154u2;
        this.f54358k = c5018j;
        this.f54359l = aVar;
    }

    /* JADX INFO: renamed from: a */
    private void m47755a(Uri uri) {
        a aVar;
        if (this.f53780e.get() || (aVar = this.f54359l) == null) {
            return;
        }
        aVar.mo46691a(uri);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean call() {
        if (this.f53780e.get()) {
            return Boolean.FALSE;
        }
        String strM52180a = this.f54358k.m51994A().m52180a(m47037a(), this.f54353f, this.f54354g.getCachePrefix(), this.f54355h, this.f54356i, this.f54357j, this.f54358k.m51994A().m52177a(this.f54353f, this.f54354g));
        if (TextUtils.isEmpty(strM52180a)) {
            m47755a((Uri) null);
            return Boolean.FALSE;
        }
        if (this.f53780e.get()) {
            return Boolean.FALSE;
        }
        File fileM52178a = this.f54358k.m51994A().m52178a(strM52180a, m47037a());
        if (fileM52178a == null) {
            if (C5030n.m52216a()) {
                this.f53778c.m52230b(this.f53777b, "Unable to retrieve File for cached filename = " + strM52180a);
            }
            m47755a((Uri) null);
            return Boolean.FALSE;
        }
        if (this.f53780e.get()) {
            return Boolean.FALSE;
        }
        Uri uriFromFile = Uri.fromFile(fileM52178a);
        if (uriFromFile == null) {
            if (C5030n.m52216a()) {
                this.f53778c.m52230b(this.f53777b, "Unable to extract Uri from file");
            }
            m47755a((Uri) null);
            return Boolean.FALSE;
        }
        if (this.f53780e.get()) {
            return Boolean.FALSE;
        }
        m47755a(uriFromFile);
        return Boolean.TRUE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f54353f.equals(((C4347f1) obj).f54353f);
    }

    public int hashCode() {
        String str = this.f54353f;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
