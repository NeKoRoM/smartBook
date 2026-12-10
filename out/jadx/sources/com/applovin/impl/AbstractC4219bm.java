package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5024l;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.applovin.impl.bm */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC4219bm extends AbstractRunnableC5321yl implements C5314ye.a {

    /* JADX INFO: renamed from: h */
    protected final AbstractC4963b f53425h;

    /* JADX INFO: renamed from: i */
    protected final C5154u2 f53426i;

    /* JADX INFO: renamed from: j */
    private AppLovinAdLoadListener f53427j;

    /* JADX INFO: renamed from: k */
    private final C5024l f53428k;

    /* JADX INFO: renamed from: l */
    private final Collection f53429l;

    /* JADX INFO: renamed from: m */
    private boolean f53430m;

    /* JADX INFO: renamed from: n */
    protected ExecutorService f53431n;

    /* JADX INFO: renamed from: o */
    protected ExecutorService f53432o;

    /* JADX INFO: renamed from: p */
    protected List f53433p;

    /* JADX INFO: renamed from: q */
    protected String f53434q;

    /* JADX INFO: renamed from: com.applovin.impl.bm$a */
    /* JADX INFO: loaded from: classes14.dex */
    class a implements C4347f1.a {
        a() {
        }

        @Override // com.applovin.impl.C4347f1.a
        /* JADX INFO: renamed from: a */
        public void mo46691a(Uri uri) {
            AbstractC4219bm.this.f53425h.m51743b(uri);
            C5030n c5030n = AbstractC4219bm.this.f60698c;
            if (C5030n.m52216a()) {
                AbstractC4219bm abstractC4219bm = AbstractC4219bm.this;
                abstractC4219bm.f60698c.m52227a(abstractC4219bm.f60697b, "Ad updated with muteImageUri = " + uri);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.bm$b */
    /* JADX INFO: loaded from: classes9.dex */
    class b implements C4347f1.a {
        b() {
        }

        @Override // com.applovin.impl.C4347f1.a
        /* JADX INFO: renamed from: a */
        public void mo46691a(Uri uri) {
            AbstractC4219bm.this.f53425h.m51748c(uri);
            C5030n c5030n = AbstractC4219bm.this.f60698c;
            if (C5030n.m52216a()) {
                AbstractC4219bm abstractC4219bm = AbstractC4219bm.this;
                abstractC4219bm.f60698c.m52227a(abstractC4219bm.f60697b, "Ad updated with unmuteImageUri = " + uri);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.bm$c */
    /* JADX INFO: loaded from: classes14.dex */
    class c implements C4347f1.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4347f1.a f53437a;

        c(C4347f1.a aVar) {
            this.f53437a = aVar;
        }

        @Override // com.applovin.impl.C4347f1.a
        /* JADX INFO: renamed from: a */
        public void mo46691a(Uri uri) {
            if (uri != null) {
                C5030n c5030n = AbstractC4219bm.this.f60698c;
                if (C5030n.m52216a()) {
                    AbstractC4219bm abstractC4219bm = AbstractC4219bm.this;
                    abstractC4219bm.f60698c.m52227a(abstractC4219bm.f60697b, "Finish caching video for ad #" + AbstractC4219bm.this.f53425h.getAdIdNumber() + ". Updating ad with cachedVideoURL = " + uri);
                }
                this.f53437a.mo46691a(uri);
                return;
            }
            C5030n c5030n2 = AbstractC4219bm.this.f60698c;
            if (C5030n.m52216a()) {
                AbstractC4219bm abstractC4219bm2 = AbstractC4219bm.this;
                abstractC4219bm2.f60698c.m52230b(abstractC4219bm2.f60697b, "Failed to cache video");
            }
            AbstractC4219bm.this.mo46676a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
            Bundle bundle = new Bundle();
            bundle.putLong("ad_id", AbstractC4219bm.this.f53425h.getAdIdNumber());
            bundle.putInt("load_response_code", AbstractC4219bm.this.f53426i.m52816b());
            Throwable thM52812a = AbstractC4219bm.this.f53426i.m52812a();
            if (thM52812a != null) {
                bundle.putString("load_exception_message", thM52812a.getMessage());
            }
            AbstractC4219bm.this.f60696a.m52079q().m51918a(bundle, "video_caching_failed");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.bm$d */
    /* JADX INFO: loaded from: classes4.dex */
    class d implements C4310e1.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ e f53439a;

        d(e eVar) {
            this.f53439a = eVar;
        }

        @Override // com.applovin.impl.C4310e1.c
        /* JADX INFO: renamed from: a */
        public void mo46692a(String str, boolean z2) {
            if (z2) {
                AbstractC4219bm.this.mo46676a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                return;
            }
            e eVar = this.f53439a;
            if (eVar != null) {
                eVar.mo46693a(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.bm$e */
    /* JADX INFO: loaded from: classes9.dex */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo46693a(String str);
    }

    AbstractC4219bm(String str, AbstractC4963b abstractC4963b, C5018j c5018j, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(str, c5018j);
        if (abstractC4963b == null) {
            throw new IllegalArgumentException("No ad specified.");
        }
        this.f53425h = abstractC4963b;
        this.f53427j = appLovinAdLoadListener;
        this.f53428k = c5018j.m51994A();
        this.f53429l = m46666h();
        this.f53426i = new C5154u2();
        if (((Boolean) c5018j.m52027a(C5097sj.f58780I0)).booleanValue()) {
            this.f53434q = StringUtils.isValidString(abstractC4963b.m51704I()) ? abstractC4963b.m51704I() : UUID.randomUUID().toString();
            this.f53431n = c5018j.m52066i0().m52696a("com.applovin.sdk.caching." + this.f53434q, ((Integer) c5018j.m52027a(C5097sj.f58787J0)).intValue());
            this.f53432o = c5018j.m52066i0().m52696a("com.applovin.sdk.caching.html." + this.f53434q, ((Integer) c5018j.m52027a(C5097sj.f58794K0)).intValue());
        }
    }

    /* JADX INFO: renamed from: a */
    private Uri m46663a(String str, String str2) {
        File fileM52178a = this.f53428k.m52178a(AbstractC5325yp.m54206a(Uri.parse(str2), this.f53425h.getCachePrefix(), this.f60696a), C5018j.m51984m());
        if (fileM52178a == null) {
            return null;
        }
        if (this.f53428k.m52184a(fileM52178a)) {
            this.f53426i.m52814a(fileM52178a.length());
            return Uri.parse("file://" + fileM52178a.getAbsolutePath());
        }
        String str3 = str + str2;
        if (!this.f53428k.m52185a(fileM52178a, str3, Arrays.asList(str), this.f53426i, this.f60696a.m51994A().m52177a(str3, this.f53425h))) {
            return null;
        }
        return Uri.parse("file://" + fileM52178a.getAbsolutePath());
    }

    /* JADX INFO: renamed from: a */
    private String m46664a(String str, boolean z2, List list, boolean z3) {
        return z2 ? m46681b(str, list, z3) : m46684d(str, list, z3);
    }

    /* JADX INFO: renamed from: h */
    private Collection m46666h() {
        HashSet hashSet = new HashSet();
        for (char c3 : ((String) this.f60696a.m52027a(C5097sj.f58745D0)).toCharArray()) {
            hashSet.add(Character.valueOf(c3));
        }
        hashSet.add('\"');
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m46667i() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.f53427j;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(this.f53425h);
            this.f53427j = null;
        }
    }

    /* JADX INFO: renamed from: a */
    protected Uri m46668a(Uri uri, String str) {
        if (uri == null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "No " + str + " image to cache");
            }
            return null;
        }
        String string = uri.toString();
        if (TextUtils.isEmpty(string)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Failed to cache " + str + " image");
            }
            return null;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Caching " + str + " image...");
        }
        return m46679b(string);
    }

    /* JADX INFO: renamed from: a */
    Uri m46669a(String str, List list, boolean z2) {
        try {
            String strM52180a = this.f53428k.m52180a(m54183a(), str, this.f53425h.getCachePrefix(), list, z2, this.f53426i, this.f60696a.m51994A().m52177a(str, this.f53425h));
            if (!StringUtils.isValidString(strM52180a)) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "Failed to cache image: " + str);
                }
                this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "cacheImageResource", (Map) CollectionUtils.hashMap("url", str));
                return null;
            }
            File fileM52178a = this.f53428k.m52178a(strM52180a, m54183a());
            if (fileM52178a != null) {
                Uri uriFromFile = Uri.fromFile(fileM52178a);
                if (uriFromFile != null) {
                    return uriFromFile;
                }
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "Unable to extract Uri from image file");
                }
                this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "extractUriFromImageFile", (Map) CollectionUtils.hashMap("url", strM52180a));
                return null;
            }
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to retrieve File from cached image filename = " + strM52180a);
            }
            this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "retrieveImageFile", (Map) CollectionUtils.hashMap("url", strM52180a));
            return null;
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Failed to cache image at url = " + str, th);
            }
            this.f60696a.m51997D().m49518a(this.f60697b, "cacheImageResource", th, CollectionUtils.hashMap("url", str));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    protected C4310e1 m46670a(String str, List list, e eVar) {
        return new C4310e1(str, this.f53425h, list, this.f53426i, this.f53432o, this.f60696a, new d(eVar));
    }

    /* JADX INFO: renamed from: a */
    protected C4347f1 m46671a(String str, C4347f1.a aVar) {
        return new C4347f1(str, this.f53425h, this.f53426i, this.f60696a, aVar);
    }

    /* JADX INFO: renamed from: a */
    protected C4347f1 m46672a(String str, List list, boolean z2, C4347f1.a aVar) {
        if (TextUtils.isEmpty(str)) {
            if (!C5030n.m52216a()) {
                return null;
            }
            this.f60698c.m52227a(this.f60697b, "No video to cache, skipping...");
            return null;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Caching video " + str + "...");
        }
        return new C4347f1(str, this.f53425h, list, z2, this.f53426i, this.f60696a, new c(aVar));
    }

    /* JADX INFO: renamed from: a */
    String m46673a(String str, String str2, boolean z2, List list, boolean z3) {
        if (StringUtils.isValidString(str2)) {
            String strM46664a = m46664a(str2, z2, list, z3);
            if (StringUtils.isValidString(strM46664a)) {
                return strM46664a;
            }
            if (TextUtils.isEmpty(str)) {
                mo46676a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "Could not retrieve HTML from: " + str2 + " and HTML source is invalid.");
                }
                this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "retrieveHtmlString", (Map) CollectionUtils.hashMap("url", str2));
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:46:0x0106  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00de, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x0106, please report this as an issue */
    /* JADX INFO: renamed from: a */
    String m46674a(String str, List list, AbstractC4963b abstractC4963b) {
        Uri uriM46663a;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!((Boolean) this.f60696a.m52027a(C5097sj.f58752E0)).booleanValue()) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Resource caching is disabled, skipping cache...");
            }
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        boolean zM51710M0 = abstractC4963b.m51710M0();
        List listM51729X = abstractC4963b.m51729X();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            int iIndexOf = 0;
            int i3 = 0;
            while (iIndexOf < sb.length()) {
                if (m46690l()) {
                    return str;
                }
                iIndexOf = sb.indexOf(str3, i3);
                if (iIndexOf == -1) {
                    break;
                }
                int length = sb.length();
                int i4 = iIndexOf;
                while (!this.f53429l.contains(Character.valueOf(sb.charAt(i4))) && i4 < length) {
                    i4++;
                }
                if (i4 <= iIndexOf || i4 == length) {
                    if (C5030n.m52216a()) {
                        this.f60698c.m52230b(this.f60697b, "Unable to cache resource; ad HTML is invalid.");
                    }
                    return str;
                }
                String strSubstring = sb.substring(str3.length() + iIndexOf, i4);
                if (StringUtils.isValidString(strSubstring)) {
                    if (zM51710M0) {
                        if (!abstractC4963b.mo46256Q().equals(str3 + strSubstring)) {
                            uriM46663a = m46663a(str3, strSubstring);
                            if (uriM46663a != null) {
                                sb.replace(iIndexOf, i4, uriM46663a.toString());
                                abstractC4963b.m51737a(uriM46663a);
                                this.f53426i.m52818d();
                            } else {
                                str2 = str3 + strSubstring;
                                if (listM51729X.contains(str2)) {
                                    mo46676a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                                    this.f53430m = true;
                                }
                                this.f53426i.m52817c();
                                if (C5030n.m52216a()) {
                                    this.f60698c.m52230b(this.f60697b, "Failed to cache HTML Resource: " + str2);
                                }
                                this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "cacheHtmlResource", (Map) CollectionUtils.hashMap("url", str2));
                            }
                        } else if (C5030n.m52216a()) {
                            this.f60698c.m52227a(this.f60697b, "Postponing caching for \"" + strSubstring + "\" video resource");
                        }
                    } else {
                        uriM46663a = m46663a(str3, strSubstring);
                        if (uriM46663a != null) {
                            sb.replace(iIndexOf, i4, uriM46663a.toString());
                            abstractC4963b.m51737a(uriM46663a);
                            this.f53426i.m52818d();
                        } else {
                            str2 = str3 + strSubstring;
                            if (listM51729X.contains(str2)) {
                                mo46676a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                                this.f53430m = true;
                            }
                            this.f53426i.m52817c();
                            if (C5030n.m52216a()) {
                                this.f60698c.m52230b(this.f60697b, "Failed to cache HTML Resource: " + str2);
                            }
                            this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "cacheHtmlResource", (Map) CollectionUtils.hashMap("url", str2));
                        }
                    }
                } else if (C5030n.m52216a()) {
                    this.f60698c.m52227a(this.f60697b, "Skip caching of non-resource " + strSubstring);
                }
                i3 = i4;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    protected List m46675a(List list) {
        this.f53433p = list;
        return this.f60696a.m52066i0().m52694a(list, this.f53431n);
    }

    /* JADX INFO: renamed from: a */
    void mo46676a(int i3) {
        if (this.f53427j != null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Calling back ad load failed with error code: " + i3);
            }
            this.f53427j.failedToReceiveAd(i3);
            this.f53427j = null;
        }
        m46687g();
    }

    @Override // com.applovin.impl.C5314ye.a
    /* JADX INFO: renamed from: a */
    public void mo46677a(AbstractC4360fe abstractC4360fe) {
        if (abstractC4360fe.m47982R().equalsIgnoreCase(this.f53425h.m51704I())) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Updating flag for timeout...");
            }
            m46687g();
        }
        this.f60696a.m52014R().m54154b(this);
    }

    /* JADX INFO: renamed from: a */
    void m46678a(AbstractC4963b abstractC4963b) {
        String strM46673a = m46673a(abstractC4963b.m51768i0(), abstractC4963b.m51770j0(), abstractC4963b.m51718R0(), abstractC4963b.m51731Y(), abstractC4963b.m51754d1());
        if (abstractC4963b.m51716Q0() && StringUtils.isValidString(strM46673a)) {
            String strM46674a = m46674a(strM46673a, abstractC4963b.m51731Y(), abstractC4963b);
            abstractC4963b.m51739a(strM46674a);
            this.f60698c.m52233f(this.f60697b, "Ad updated with video button HTML assets cached = " + strM46674a);
        }
    }

    /* JADX INFO: renamed from: b */
    protected Uri m46679b(String str) {
        return m46669a(str, this.f53425h.m51731Y(), true);
    }

    /* JADX INFO: renamed from: b */
    protected C4347f1 m46680b(String str, C4347f1.a aVar) {
        return m46672a(str, this.f53425h.m51731Y(), true, aVar);
    }

    /* JADX INFO: renamed from: b */
    String m46681b(String str, List list, boolean z2) {
        InputStream inputStreamM52179a;
        if (StringUtils.isValidString(str)) {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52227a(this.f60697b, "Nothing to cache, skipping...");
                }
                return null;
            }
            try {
                File fileM52178a = this.f53428k.m52178a(AbstractC5325yp.m54206a(uri, this.f53425h.getCachePrefix(), this.f60696a), m54183a());
                if (!this.f53428k.m52184a(fileM52178a)) {
                    if (((Boolean) this.f60696a.m52027a(C5097sj.f59102z)).booleanValue()) {
                        try {
                            InputStream inputStreamM52179a2 = this.f53428k.m52179a(str, list, z2, this.f53426i);
                            try {
                                if (inputStreamM52179a2 != null) {
                                    this.f53428k.m52186a(inputStreamM52179a2, fileM52178a);
                                } else {
                                    if (C5030n.m52216a()) {
                                        this.f60698c.m52230b(this.f60697b, "Failed to load resource: " + str);
                                    }
                                    this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "cacheStringResource", (Map) CollectionUtils.hashMap("url", str));
                                }
                                if (inputStreamM52179a2 != null) {
                                    inputStreamM52179a2.close();
                                }
                            } catch (Throwable th) {
                                if (inputStreamM52179a2 != null) {
                                    try {
                                        inputStreamM52179a2.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            this.f60698c.m52229a(this.f60697b, th3);
                            this.f60696a.m51997D().m49517a(this.f60697b, "cacheStringResource", th3);
                        }
                    } else {
                        try {
                            inputStreamM52179a = this.f53428k.m52179a(str, list, z2, this.f53426i);
                            try {
                                if (inputStreamM52179a != null) {
                                    this.f53428k.m52186a(inputStreamM52179a, fileM52178a);
                                } else {
                                    if (C5030n.m52216a()) {
                                        this.f60698c.m52230b(this.f60697b, "Failed to load resource: " + str);
                                    }
                                    this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "cacheStringResource", (Map) CollectionUtils.hashMap("url", str));
                                }
                                AbstractC5325yp.m54223a(inputStreamM52179a, this.f60696a);
                            } catch (Throwable th4) {
                                th = th4;
                                AbstractC5325yp.m54223a(inputStreamM52179a, this.f60696a);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            inputStreamM52179a = null;
                        }
                    }
                }
                return this.f53428k.m52193e(fileM52178a);
            } catch (Throwable th6) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52228a(this.f60697b, "Resource at " + str + " failed to load.", th6);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    Uri m46682c(String str) {
        return m46683c(str, this.f53425h.m51731Y(), true);
    }

    /* JADX INFO: renamed from: c */
    Uri m46683c(String str, List list, boolean z2) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Caching video " + str + "...");
        }
        String strM52180a = this.f53428k.m52180a(m54183a(), str, this.f53425h.getCachePrefix(), list, z2, this.f53426i, this.f60696a.m51994A().m52177a(str, this.f53425h));
        if (!StringUtils.isValidString(strM52180a)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Failed to cache video: " + str);
            }
            this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "cacheVideo", (Map) CollectionUtils.hashMap("url", str));
            mo46676a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
            return null;
        }
        File fileM52178a = this.f53428k.m52178a(strM52180a, m54183a());
        if (fileM52178a == null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to retrieve File from cached video filename = " + strM52180a);
            }
            this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "retrieveVideoFile", (Map) CollectionUtils.hashMap("url", strM52180a));
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileM52178a);
        if (uriFromFile != null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Finish caching video for ad #" + this.f53425h.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + strM52180a);
            }
            return uriFromFile;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Unable to create URI from cached video file = " + fileM52178a);
        }
        this.f60696a.m51997D().m49510a(C4540ka.f55749Q, "extractUriFromVideoFile", (Map) CollectionUtils.hashMap("url", strM52180a));
        return null;
    }

    /* JADX INFO: renamed from: d */
    protected String m46684d(String str, List list, boolean z2) {
        if (!((Boolean) this.f60696a.m52027a(C5097sj.f59102z)).booleanValue()) {
            InputStream inputStreamM52179a = this.f53428k.m52179a(str, list, z2, this.f53426i);
            if (inputStreamM52179a == null) {
                return null;
            }
            try {
                String strM52182a = this.f53428k.m52182a(inputStreamM52179a);
                AbstractC5325yp.m54223a(inputStreamM52179a, this.f60696a);
                return strM52182a;
            } catch (Throwable th) {
                try {
                    if (C5030n.m52216a()) {
                        this.f60698c.m52228a(this.f60697b, "Unknown failure to read input stream.", th);
                    }
                    this.f60696a.m51997D().m49517a(this.f60697b, "readInputStreamAsString", th);
                    return null;
                } finally {
                    AbstractC5325yp.m54223a(inputStreamM52179a, this.f60696a);
                }
            }
        }
        try {
            InputStream inputStreamM52179a2 = this.f53428k.m52179a(str, list, z2, this.f53426i);
            if (inputStreamM52179a2 == null) {
                if (inputStreamM52179a2 != null) {
                    inputStreamM52179a2.close();
                }
                return null;
            }
            try {
                String strM52182a2 = this.f53428k.m52182a(inputStreamM52179a2);
                inputStreamM52179a2.close();
                return strM52182a2;
            } catch (Throwable th2) {
                try {
                    inputStreamM52179a2.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Unknown failure to read input stream.", th4);
            }
            this.f60698c.m52229a(this.f60697b, th4);
            this.f60696a.m51997D().m49517a(this.f60697b, "readInputStreamAsString", th4);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    protected List m46685e() {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Caching mute images...");
        }
        ArrayList arrayList = new ArrayList();
        if (this.f53425h.m51709M() != null) {
            arrayList.add(m46671a(this.f53425h.m51709M().toString(), new a()));
        }
        if (this.f53425h.m51762g0() != null) {
            arrayList.add(m46671a(this.f53425h.m51762g0().toString(), new b()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    void mo46686f() {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Rendered new ad:" + this.f53425h);
        }
        MaxAdFormat maxAdFormatM48377d = this.f53425h.getAdZone().m48377d();
        if (((Boolean) this.f60696a.m52027a(C5097sj.f58892Y0)).booleanValue() && maxAdFormatM48377d != null && maxAdFormatM48377d.isFullscreenAd()) {
            this.f60696a.m52059g().m51862b(this.f53425h);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.fu
            @Override // java.lang.Runnable
            public final void run() {
                this.f54580b.m46667i();
            }
        });
    }

    /* JADX INFO: renamed from: g */
    protected void m46687g() {
        this.f53430m = true;
        List list = this.f53433p;
        if (list != null && !list.isEmpty()) {
            Iterator it = this.f53433p.iterator();
            while (it.hasNext()) {
                ((AbstractCallableC4273d1) it.next()).m47038a(true);
            }
        }
        ExecutorService executorService = this.f53431n;
        if (executorService != null) {
            executorService.shutdown();
            this.f53431n = null;
        }
        ExecutorService executorService2 = this.f53432o;
        if (executorService2 != null) {
            executorService2.shutdown();
            this.f53432o = null;
        }
    }

    /* JADX INFO: renamed from: j */
    void m46688j() {
        if (AbstractC5340z3.m54352f()) {
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Caching mute images...");
        }
        Uri uriM46668a = m46668a(this.f53425h.m51709M(), CampaignEx.JSON_NATIVE_VIDEO_MUTE);
        if (uriM46668a != null) {
            this.f53425h.m51743b(uriM46668a);
        }
        Uri uriM46668a2 = m46668a(this.f53425h.m51762g0(), CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
        if (uriM46668a2 != null) {
            this.f53425h.m51748c(uriM46668a2);
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Ad updated with muteImageFilename = " + this.f53425h.m51709M() + ", unmuteImageFilename = " + this.f53425h.m51762g0());
        }
    }

    /* JADX INFO: renamed from: k */
    protected void m46689k() {
        this.f60696a.m52014R().m54154b(this);
        ExecutorService executorService = this.f53431n;
        if (executorService != null) {
            executorService.shutdown();
            this.f53431n = null;
        }
        ExecutorService executorService2 = this.f53432o;
        if (executorService2 != null) {
            executorService2.shutdown();
            this.f53432o = null;
        }
    }

    /* JADX INFO: renamed from: l */
    protected boolean m46690l() {
        return this.f53430m;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f53425h.m51763g1()) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Subscribing to timeout events...");
            }
            this.f60696a.m52014R().m54153a(this);
        }
    }
}
