package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.y0 */
/* JADX INFO: loaded from: classes13.dex */
public class C5300y0 implements C4552km.b, C4479im.b {

    /* JADX INFO: renamed from: a */
    private final C5018j f60559a;

    /* JADX INFO: renamed from: b */
    private final a f60560b;

    /* JADX INFO: renamed from: c */
    private C5226w0 f60561c;

    /* JADX INFO: renamed from: d */
    private String f60562d;

    /* JADX INFO: renamed from: com.applovin.impl.y0$a */
    /* JADX INFO: loaded from: classes11.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo52478a(C5226w0 c5226w0, String str);

        /* JADX INFO: renamed from: a */
        void mo52479a(b bVar, String str);
    }

    /* JADX INFO: renamed from: com.applovin.impl.y0$b */
    /* JADX INFO: loaded from: classes6.dex */
    public enum b {
        APP_DETAILS_NOT_FOUND,
        INVALID_DEVELOPER_URI,
        APPADSTXT_NOT_FOUND,
        MISSING_APPLOVIN_ENTRIES,
        MISSING_NON_APPLOVIN_ENTRIES
    }

    public C5300y0(C5018j c5018j, a aVar) {
        this.f60559a = c5018j;
        this.f60560b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m54050a() {
        C5226w0 c5226w0 = this.f60561c;
        if (c5226w0 != null) {
            this.f60560b.mo52478a(c5226w0, this.f60562d);
        } else {
            this.f60559a.m52066i0().m52697a(new C4552km(this.f60559a, this));
        }
    }

    @Override // com.applovin.impl.C4552km.b
    /* JADX INFO: renamed from: a */
    public void mo49321a(b bVar) {
        this.f60560b.mo52479a(bVar, (String) null);
    }

    @Override // com.applovin.impl.C4479im.b
    /* JADX INFO: renamed from: a */
    public void mo48854a(b bVar, String str) {
        this.f60560b.mo52479a(bVar, str);
    }

    @Override // com.applovin.impl.C4552km.b
    /* JADX INFO: renamed from: a */
    public void mo49322a(String str) {
        this.f60559a.m52066i0().m52697a(new C4479im(this.f60559a, str, this));
    }

    @Override // com.applovin.impl.C4479im.b
    /* JADX INFO: renamed from: a */
    public void mo48855a(String str, String str2) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split("\n");
        int length = strArrSplit.length;
        int i3 = 1;
        int i4 = 0;
        while (i4 < length) {
            int i5 = i3 + 1;
            C5263x0 c5263x0 = new C5263x0(strArrSplit[i4], i3);
            if (c5263x0.m53662h()) {
                String strM53656b = c5263x0.m53656b();
                List arrayList2 = map.containsKey(strM53656b) ? (List) map.get(strM53656b) : new ArrayList();
                if (arrayList2 != null) {
                    arrayList2.add(c5263x0);
                    map.put(strM53656b, arrayList2);
                }
            } else {
                arrayList.add(c5263x0);
            }
            i4++;
            i3 = i5;
        }
        this.f60561c = new C5226w0(map, arrayList);
        this.f60562d = str2;
        this.f60559a.m52003I();
        if (C5030n.m52216a()) {
            this.f60559a.m52003I().m52227a("AppAdsTxtService", "app-ads.txt fetched: " + this.f60561c);
        }
        this.f60560b.mo52478a(this.f60561c, str2);
    }
}
