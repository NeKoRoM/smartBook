package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.al */
/* JADX INFO: loaded from: classes6.dex */
public final class C23978al extends BaseRequestConfig.BaseRequestArguments {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f164364a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f164365b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final Map<String, String> f164366c;

    /* JADX INFO: renamed from: d */
    public final boolean f164367d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final List<String> f164368e;

    public C23978al() {
        this(null, null, null, false, null);
    }

    public C23978al(@NonNull C23912Y3 c23912y3) {
        this(c23912y3.m144770a().m144518d(), c23912y3.m144770a().m144520e(), c23912y3.m144770a().m144512a(), c23912y3.m144770a().m144524i(), c23912y3.m144770a().m144514b());
    }

    public C23978al(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map, boolean z2, @Nullable List<String> list) {
        this.f164364a = str;
        this.f164365b = str2;
        this.f164366c = map;
        this.f164367d = z2;
        this.f164368e = list;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m144881a(@NonNull C23978al c23978al) {
        return false;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C23978al mergeFrom(@NonNull C23978al c23978al) {
        return new C23978al((String) WrapUtils.getOrDefaultNullable(this.f164364a, c23978al.f164364a), (String) WrapUtils.getOrDefaultNullable(this.f164365b, c23978al.f164365b), (Map) WrapUtils.getOrDefaultNullable(this.f164366c, c23978al.f164366c), this.f164367d || c23978al.f164367d, c23978al.f164367d ? c23978al.f164368e : this.f164368e);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    public final boolean compareWithOtherArguments(@NonNull Object obj) {
        return false;
    }

    public final String toString() {
        return "Arguments{distributionReferrer='" + this.f164364a + "', installReferrerSource='" + this.f164365b + "', clientClids=" + this.f164366c + ", hasNewCustomHosts=" + this.f164367d + ", newCustomHosts=" + this.f164368e + '}';
    }
}
