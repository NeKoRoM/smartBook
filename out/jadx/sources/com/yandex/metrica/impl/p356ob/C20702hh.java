package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C12918ad;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hh */
/* JADX INFO: loaded from: classes8.dex */
public class C20702hh {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f147546a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f147547b;

    /* JADX INFO: renamed from: c */
    @Nullable
    @Deprecated
    public final String f147548c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final String f147549d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final String f147550e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final String f147551f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final String f147552g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final String f147553h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final String f147554i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public final String f147555j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public final String f147556k;

    /* JADX INFO: renamed from: l */
    @Nullable
    public final String f147557l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public final String f147558m;

    /* JADX INFO: renamed from: n */
    @Nullable
    public final String f147559n;

    /* JADX INFO: renamed from: o */
    @Nullable
    public final String f147560o;

    /* JADX INFO: renamed from: p */
    @Nullable
    public final String f147561p;

    public C20702hh() {
        this.f147546a = null;
        this.f147547b = null;
        this.f147548c = null;
        this.f147549d = null;
        this.f147550e = null;
        this.f147551f = null;
        this.f147552g = null;
        this.f147553h = null;
        this.f147554i = null;
        this.f147555j = null;
        this.f147556k = null;
        this.f147557l = null;
        this.f147558m = null;
        this.f147559n = null;
        this.f147560o = null;
        this.f147561p = null;
    }

    public C20702hh(@NonNull C21166ym.a aVar) {
        this.f147546a = aVar.m133509c("dId");
        this.f147547b = aVar.m133509c("uId");
        this.f147548c = aVar.m133508b("kitVer");
        this.f147549d = aVar.m133509c("analyticsSdkVersionName");
        this.f147550e = aVar.m133509c("kitBuildNumber");
        this.f147551f = aVar.m133509c("kitBuildType");
        this.f147552g = aVar.m133509c("appVer");
        this.f147553h = aVar.optString("app_debuggable", "0");
        this.f147554i = aVar.m133509c("appBuild");
        this.f147555j = aVar.m133509c("osVer");
        this.f147557l = aVar.m133509c(C12918ad.f95477p);
        this.f147558m = aVar.m133509c("root");
        this.f147561p = aVar.m133509c("commit_hash");
        this.f147559n = aVar.optString(CommonUrlParts.APP_FRAMEWORK, C19871B2.m130082a());
        int iOptInt = aVar.optInt("osApiLev", -1);
        this.f147556k = iOptInt == -1 ? null : String.valueOf(iOptInt);
        int iOptInt2 = aVar.optInt("attribution_id", 0);
        this.f147560o = iOptInt2 > 0 ? String.valueOf(iOptInt2) : null;
    }
}
