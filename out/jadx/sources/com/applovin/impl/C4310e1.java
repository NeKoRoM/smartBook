package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.applovin.impl.e1 */
/* JADX INFO: loaded from: classes2.dex */
public class C4310e1 extends AbstractCallableC4273d1 {

    /* JADX INFO: renamed from: f */
    private final String f54060f;

    /* JADX INFO: renamed from: g */
    private final AbstractC4963b f54061g;

    /* JADX INFO: renamed from: h */
    private final List f54062h;

    /* JADX INFO: renamed from: i */
    private final C5154u2 f54063i;

    /* JADX INFO: renamed from: j */
    private final c f54064j;

    /* JADX INFO: renamed from: k */
    private StringBuffer f54065k;

    /* JADX INFO: renamed from: l */
    private final Object f54066l;

    /* JADX INFO: renamed from: m */
    private final ExecutorService f54067m;

    /* JADX INFO: renamed from: n */
    private List f54068n;

    /* JADX INFO: renamed from: com.applovin.impl.e1$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a implements C4347f1.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f54069a;

        a(String str) {
            this.f54069a = str;
        }

        @Override // com.applovin.impl.C4347f1.a
        /* JADX INFO: renamed from: a */
        public void mo46691a(Uri uri) {
            if (uri != null) {
                if (((Boolean) C4310e1.this.f53776a.m52027a(C5097sj.f58871V0)).booleanValue()) {
                    synchronized (C4310e1.this.f54066l) {
                        StringUtils.replaceAll(C4310e1.this.f54065k, this.f54069a, uri.toString());
                    }
                } else {
                    StringUtils.replaceAll(C4310e1.this.f54065k, this.f54069a, uri.toString());
                }
                C4310e1.this.f54061g.m51737a(uri);
                C4310e1.this.f54063i.m52818d();
                return;
            }
            C5030n c5030n = C4310e1.this.f53778c;
            if (C5030n.m52216a()) {
                C4310e1 c4310e1 = C4310e1.this;
                c4310e1.f53778c.m52227a(c4310e1.f53777b, "Failed to cache JavaScript resource " + this.f54069a);
            }
            if (C4310e1.this.f54064j != null) {
                C4310e1.this.f54064j.mo46692a(C4310e1.this.f54060f, true);
            }
            C4310e1.this.f54063i.m52817c();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.e1$b */
    /* JADX INFO: loaded from: classes.dex */
    class b implements C4347f1.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f54071a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f54072b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f54073c;

        b(String str, String str2, String str3) {
            this.f54071a = str;
            this.f54072b = str2;
            this.f54073c = str3;
        }

        @Override // com.applovin.impl.C4347f1.a
        /* JADX INFO: renamed from: a */
        public void mo46691a(Uri uri) {
            if (uri != null) {
                if (((Boolean) C4310e1.this.f53776a.m52027a(C5097sj.f58871V0)).booleanValue()) {
                    synchronized (C4310e1.this.f54066l) {
                        StringUtils.replaceAll(C4310e1.this.f54065k, this.f54071a, uri.toString());
                    }
                } else {
                    StringUtils.replaceAll(C4310e1.this.f54065k, this.f54071a, uri.toString());
                }
                C4310e1.this.f54061g.m51737a(uri);
                C4310e1.this.f54063i.m52818d();
                return;
            }
            if (C4310e1.this.f54061g.m51729X().contains(this.f54072b + this.f54073c) && C4310e1.this.f54064j != null) {
                C4310e1.this.f54064j.mo46692a(C4310e1.this.f54060f, true);
            }
            C4310e1.this.f54063i.m52817c();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.e1$c */
    /* JADX INFO: loaded from: classes9.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo46692a(String str, boolean z2);
    }

    public C4310e1(String str, AbstractC4963b abstractC4963b, List list, C5154u2 c5154u2, ExecutorService executorService, C5018j c5018j, c cVar) {
        super("AsyncTaskCacheHTMLResources", c5018j);
        this.f54060f = str;
        this.f54061g = abstractC4963b;
        this.f54062h = list;
        this.f54063i = c5154u2;
        this.f54067m = executorService;
        this.f54064j = cVar;
        this.f54065k = new StringBuffer(str);
        this.f54066l = new Object();
    }

    /* JADX INFO: renamed from: a */
    private void m47414a(String str) {
        c cVar;
        if (this.f53780e.get() || (cVar = this.f54064j) == null) {
            return;
        }
        cVar.mo46692a(str, false);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00b3, please report this as an issue */
    /* JADX INFO: renamed from: c */
    private HashSet m47417c() {
        HashSet hashSet = new HashSet();
        Collection collectionM47421e = m47421e();
        for (String str : this.f54062h) {
            int iIndexOf = 0;
            int i3 = 0;
            while (iIndexOf < this.f54060f.length()) {
                if (this.f53780e.get()) {
                    return null;
                }
                iIndexOf = this.f54060f.indexOf(str, i3);
                if (iIndexOf == -1) {
                    break;
                }
                int length = this.f54060f.length();
                int i4 = iIndexOf;
                while (!collectionM47421e.contains(Character.valueOf(this.f54060f.charAt(i4))) && i4 < length) {
                    i4++;
                }
                if (i4 <= iIndexOf || i4 == length) {
                    if (C5030n.m52216a()) {
                        this.f53778c.m52230b(this.f53777b, "Unable to cache resource; ad HTML is invalid.");
                    }
                    return null;
                }
                String strSubstring = this.f54060f.substring(str.length() + iIndexOf, i4);
                if (StringUtils.isValidString(strSubstring)) {
                    if (this.f54061g.m51710M0()) {
                        if (!this.f54061g.mo46256Q().equals(str + strSubstring)) {
                            String str2 = str + strSubstring;
                            hashSet.add(new C4347f1(str2, this.f54061g, Arrays.asList(str), true, this.f54063i, this.f53776a, new b(str2, str, strSubstring)));
                        } else if (C5030n.m52216a()) {
                            this.f53778c.m52227a(this.f53777b, "Postponing caching for \"" + strSubstring + "\" video resource");
                        }
                    } else {
                        String str3 = str + strSubstring;
                        hashSet.add(new C4347f1(str3, this.f54061g, Arrays.asList(str), true, this.f54063i, this.f53776a, new b(str3, str, strSubstring)));
                    }
                } else if (C5030n.m52216a()) {
                    this.f53778c.m52227a(this.f53777b, "Skip caching of non-resource " + strSubstring);
                }
                i3 = i4;
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: d */
    private HashSet m47419d() {
        HashSet hashSet = new HashSet();
        for (String str : StringUtils.getRegexMatches(StringUtils.match(this.f54060f, (String) this.f53776a.m52027a(C5097sj.f58896Y4)), 1)) {
            if (this.f53780e.get()) {
                return null;
            }
            if (StringUtils.isValidString(str)) {
                hashSet.add(new C4347f1(str, this.f54061g, Collections.emptyList(), false, this.f54063i, this.f53776a, new a(str)));
            } else if (C5030n.m52216a()) {
                this.f53778c.m52227a(this.f53777b, "Skip caching of non-resource " + str);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: e */
    private Collection m47421e() {
        HashSet hashSet = new HashSet();
        for (char c3 : ((String) this.f53776a.m52027a(C5097sj.f58745D0)).toCharArray()) {
            hashSet.add(Character.valueOf(c3));
        }
        hashSet.add('\"');
        return hashSet;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws InterruptedException {
        HashSet hashSetM47419d;
        if (this.f53780e.get()) {
            return Boolean.FALSE;
        }
        if (TextUtils.isEmpty(this.f54060f)) {
            m47414a(this.f54060f);
            return Boolean.FALSE;
        }
        if (!((Boolean) this.f53776a.m52027a(C5097sj.f58752E0)).booleanValue()) {
            if (C5030n.m52216a()) {
                this.f53778c.m52227a(this.f53777b, "Resource caching is disabled, skipping cache...");
            }
            m47414a(this.f54060f);
            return Boolean.FALSE;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSetM47417c = m47417c();
        if (hashSetM47417c != null) {
            hashSet.addAll(hashSetM47417c);
        }
        if (((Boolean) this.f53776a.m52027a(C5097sj.f58882W4)).booleanValue() && (hashSetM47419d = m47419d()) != null) {
            hashSet.addAll(hashSetM47419d);
        }
        this.f54068n = new ArrayList(hashSet);
        if (this.f53780e.get()) {
            return Boolean.FALSE;
        }
        List list = this.f54068n;
        if (list == null || list.isEmpty()) {
            m47414a(this.f54060f);
            return Boolean.FALSE;
        }
        if (C5030n.m52216a()) {
            this.f53778c.m52227a(this.f53777b, "Executing " + this.f54068n.size() + " caching operations...");
        }
        this.f54067m.invokeAll(this.f54068n);
        if (((Boolean) this.f53776a.m52027a(C5097sj.f58871V0)).booleanValue()) {
            synchronized (this.f54066l) {
                m47414a(this.f54065k.toString());
            }
        } else {
            m47414a(this.f54065k.toString());
        }
        return Boolean.TRUE;
    }
}
