package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5052a;
import com.json.C13293am;
import com.unity3d.services.core.network.model.HttpRequest;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.im */
/* JADX INFO: loaded from: classes8.dex */
public class C4479im extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final b f55284h;

    /* JADX INFO: renamed from: i */
    private final String f55285i;

    /* JADX INFO: renamed from: j */
    private String f55286j;

    /* JADX INFO: renamed from: com.applovin.impl.im$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a extends AbstractC4295dn {
        a(C5052a c5052a, C5018j c5018j) {
            super(c5052a, c5018j);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, String str3) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to fetch app-ads.txt due to: " + str2 + ", and received error code: " + i3);
            }
            C4479im.this.f55284h.mo48854a(C5300y0.b.APPADSTXT_NOT_FOUND, C4479im.this.f55286j);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, String str2, int i3) {
            if (TextUtils.isEmpty(str2)) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "No app-ads.txt found");
                }
                C4479im.this.f55284h.mo48854a(C5300y0.b.APPADSTXT_NOT_FOUND, C4479im.this.f55286j);
            } else {
                if (C5030n.m52216a()) {
                    this.f60698c.m52227a(this.f60697b, "Found app-ads.txt");
                }
                C4479im.this.f55284h.mo48855a(str2, C4479im.this.f55286j);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.im$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo48854a(C5300y0.b bVar, String str);

        /* JADX INFO: renamed from: a */
        void mo48855a(String str, String str2);
    }

    public C4479im(C5018j c5018j, String str, b bVar) {
        super("TaskFetchAppAdsContent", c5018j);
        this.f55285i = str;
        this.f55284h = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList(Arrays.asList(Uri.parse(this.f55285i).getAuthority().split("\\.")));
        if (arrayList.size() > 0) {
            String str = (String) arrayList.get(0);
            if ("www".equals(str) || "m".equals(str)) {
                arrayList.remove(0);
            }
        }
        String strJoin = TextUtils.join(".", arrayList);
        Uri uriBuild = new Uri.Builder().scheme(HttpRequest.DEFAULT_SCHEME).authority(strJoin).appendPath("app-ads.txt").build();
        C5052a c5052aMo52288a = C5052a.m52259a(this.f60696a).mo52294c(C13293am.f99294a).mo52290b(uriBuild.toString()).mo52284a(new Uri.Builder().scheme("http").authority(strJoin).appendPath("app-ads.txt").build().toString()).mo52283a((Object) "").mo52287a(false).mo52288a();
        this.f55286j = uriBuild.toString();
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Looking up app-ads.txt at " + this.f55286j);
        }
        this.f60696a.m52066i0().m52697a(new a(c5052aMo52288a, this.f60696a));
    }
}
