package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5052a;
import com.json.C13293am;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.km */
/* JADX INFO: loaded from: classes14.dex */
public class C4552km extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final b f55892h;

    /* JADX INFO: renamed from: com.applovin.impl.km$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends AbstractC4295dn {
        a(C5052a c5052a, C5018j c5018j) {
            super(c5052a, c5018j);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, String str3) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to fetch app details due to: " + str2 + ", and received error code: " + i3);
            }
            C4552km.this.f55892h.mo49321a(C5300y0.b.APP_DETAILS_NOT_FOUND);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, String str2, int i3) {
            if (TextUtils.isEmpty(str2)) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "No developer URI found - response from the Play Store is empty");
                }
                C4552km.this.f55892h.mo49321a(C5300y0.b.APP_DETAILS_NOT_FOUND);
                return;
            }
            Matcher matcher = Pattern.compile("(?<=\"appstore:developer_url\" content=\").*?(?=\">)").matcher(str2);
            if (!matcher.find()) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "No developer URI found - unable to find the developer_url meta tag from the Play Store listing");
                }
                C4552km.this.f55892h.mo49321a(C5300y0.b.INVALID_DEVELOPER_URI);
                return;
            }
            String strGroup = matcher.group();
            if (URLUtil.isValidUrl(strGroup)) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52227a(this.f60697b, "Found developer URI: " + strGroup);
                }
                C4552km.this.f55892h.mo49322a(strGroup);
                return;
            }
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Developer URI (" + strGroup + ") is not valid");
            }
            C4552km.this.f55892h.mo49321a(C5300y0.b.INVALID_DEVELOPER_URI);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.km$b */
    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo49321a(C5300y0.b bVar);

        /* JADX INFO: renamed from: a */
        void mo49322a(String str);
    }

    public C4552km(C5018j c5018j, b bVar) {
        super("TaskFetchDeveloperUri", c5018j);
        this.f55892h = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strValueOf = String.valueOf(this.f60696a.m52092x().m52139B().get("package_name"));
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Looking up developer URI for package name: " + strValueOf);
        }
        this.f60696a.m52066i0().m52697a(new a(C5052a.m52259a(this.f60696a).mo52294c(C13293am.f99294a).mo52290b("https://play.google.com/store/apps/details?id=" + strValueOf).mo52283a((Object) "").mo52287a(false).mo52288a(), this.f60696a));
    }
}
