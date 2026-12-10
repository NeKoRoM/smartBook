package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.me */
/* JADX INFO: loaded from: classes11.dex */
public final class C24291me extends AbstractC23997bd {

    /* JADX INFO: renamed from: d */
    public static final C24369pe f165330d = new C24369pe("UUID_RESULT", null);

    /* JADX INFO: renamed from: e */
    public static final C24369pe f165331e = new C24369pe("DEVICE_ID_RESULT", null);

    /* JADX INFO: renamed from: f */
    public static final C24369pe f165332f = new C24369pe("DEVICE_ID_HASH_RESULT", null);

    /* JADX INFO: renamed from: g */
    public static final C24369pe f165333g = new C24369pe("AD_URL_GET_RESULT", null);

    /* JADX INFO: renamed from: h */
    public static final C24369pe f165334h = new C24369pe("AD_URL_REPORT_RESULT", null);

    /* JADX INFO: renamed from: i */
    public static final C24369pe f165335i = new C24369pe("CUSTOM_HOSTS", null);

    /* JADX INFO: renamed from: j */
    public static final C24369pe f165336j = new C24369pe("SERVER_TIME_OFFSET", null);

    /* JADX INFO: renamed from: k */
    public static final C24369pe f165337k = new C24369pe("RESPONSE_CLIDS_RESULT", null);

    /* JADX INFO: renamed from: l */
    public static final C24369pe f165338l = new C24369pe("CUSTOM_SDK_HOSTS", null);

    /* JADX INFO: renamed from: m */
    public static final C24369pe f165339m = new C24369pe("CLIENT_CLIDS", null);

    /* JADX INFO: renamed from: n */
    public static final C24369pe f165340n = new C24369pe("DEFERRED_DEEP_LINK_WAS_CHECKED", null);

    /* JADX INFO: renamed from: o */
    public static final C24369pe f165341o = new C24369pe("API_LEVEL", null);

    /* JADX INFO: renamed from: p */
    public static final C24369pe f165342p = new C24369pe("NEXT_STARTUP_TIME", null);

    /* JADX INFO: renamed from: q */
    public static final C24369pe f165343q = new C24369pe(IronSourceConstants.TYPE_GAID, null);

    /* JADX INFO: renamed from: r */
    public static final C24369pe f165344r = new C24369pe("HOAID", null);

    /* JADX INFO: renamed from: s */
    public static final C24369pe f165345s = new C24369pe("YANDEX_ADV_ID", null);

    /* JADX INFO: renamed from: t */
    public static final C24369pe f165346t = new C24369pe("CLIENT_CLIDS_CHANGED_AFTER_LAST_IDENTIFIERS_UPDATE", null);

    /* JADX INFO: renamed from: u */
    public static final C24369pe f165347u = new C24369pe("SCREEN_INFO", null);

    /* JADX INFO: renamed from: v */
    public static final C24369pe f165348v = new C24369pe("SCREEN_SIZE_CHECKED_BY_DEPRECATED", null);

    /* JADX INFO: renamed from: w */
    public static final C24369pe f165349w = new C24369pe("FEATURES", null);

    /* JADX INFO: renamed from: x */
    public static final C24369pe f165350x = new C24369pe("APPMETRICA_CLIENT_CONFIG", null);

    public C24291me(InterfaceC23440Ea interfaceC23440Ea) {
        super(interfaceC23440Ea);
    }

    /* JADX INFO: renamed from: a */
    public final long m145465a(long j3) {
        return this.f165477a.getLong(f165341o.f165528b, j3);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24291me m145466a(@NonNull C23774S9 c23774s9) {
        String str = f165349w.f165528b;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("libSslEnabled", c23774s9.f163828a).put("STATUS", c23774s9.f163829b.getValue()).putOpt("ERROR_EXPLANATION", c23774s9.f163830c);
        } catch (Throwable unused) {
        }
        return (C24291me) m145627b(str, jSONObject.toString());
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24291me m145467a(@Nullable IdentifiersResult identifiersResult) {
        return m145468a(f165333g.f165528b, identifiersResult);
    }

    /* JADX INFO: renamed from: a */
    public final C24291me m145468a(String str, IdentifiersResult identifiersResult) {
        String string;
        if (identifiersResult != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ID", identifiersResult.f166092id).put("STATUS", identifiersResult.status.getValue()).put("ERROR_EXPLANATION", identifiersResult.errorExplanation);
                } catch (Throwable unused) {
                }
                string = jSONObject.toString();
            } catch (Throwable unused2) {
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            m145627b(str, string);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C24291me m145469a(List<String> list) {
        return (C24291me) m145627b(f165335i.f165528b, AbstractC24168hn.m145266a((Collection) list) ? null : new JSONArray((Collection) list).toString());
    }

    /* JADX INFO: renamed from: a */
    public final void m145470a(@NonNull AppMetricaConfig appMetricaConfig) {
        m145627b(f165350x.f165528b, appMetricaConfig.toJson());
    }

    /* JADX INFO: renamed from: a */
    public final void m145471a(@Nullable ScreenInfo screenInfo) {
        m145627b(f165347u.f165528b, AbstractC23995bb.m144921a(screenInfo));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m145472a(boolean z2) {
        return this.f165477a.getBoolean(f165346t.f165528b, z2);
    }

    /* JADX INFO: renamed from: b */
    public final long m145473b(long j3) {
        return this.f165477a.getLong(f165336j.f165527a, j3);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final C24291me m145474b(@Nullable IdentifiersResult identifiersResult) {
        return m145468a(f165334h.f165528b, identifiersResult);
    }

    /* JADX INFO: renamed from: b */
    public final C24291me m145475b(boolean z2) {
        return (C24291me) m145628b(f165346t.f165528b, z2);
    }

    /* JADX INFO: renamed from: c */
    public final C24291me m145476c(long j3) {
        return (C24291me) m145626b(f165341o.f165528b, j3);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final C24291me m145477c(@Nullable IdentifiersResult identifiersResult) {
        return m145468a(f165338l.f165528b, identifiersResult);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final C24291me m145478d(long j3) {
        return (C24291me) m145626b(f165342p.f165528b, j3);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final C24291me m145479d(@Nullable IdentifiersResult identifiersResult) {
        return m145468a(f165332f.f165528b, identifiersResult);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final IdentifiersResult m145480d() {
        return m145490h(f165333g.f165528b);
    }

    /* JADX INFO: renamed from: e */
    public final C24291me m145481e(long j3) {
        return (C24291me) m145626b(f165336j.f165528b, j3);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public final C24291me m145482e(@Nullable IdentifiersResult identifiersResult) {
        return m145468a(f165331e.f165528b, identifiersResult);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public final IdentifiersResult m145483e() {
        return m145490h(f165334h.f165528b);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final AppMetricaConfig m145484f() {
        String string = this.f165477a.getString(f165350x.f165528b, null);
        if (string == null) {
            return null;
        }
        return AppMetricaConfig.fromJson(string);
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public final C24291me m145485f(@Nullable IdentifiersResult identifiersResult) {
        return m145468a(f165343q.f165528b, identifiersResult);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23997bd
    @NonNull
    /* JADX INFO: renamed from: f */
    public final String mo144940f(@NonNull String str) {
        return new C24369pe(str, null).f165528b;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public final C24291me m145486g(@Nullable IdentifiersResult identifiersResult) {
        return m145468a(f165344r.f165528b, identifiersResult);
    }

    /* JADX INFO: renamed from: g */
    public final List<String> m145487g() {
        String string = this.f165477a.getString(f165335i.f165528b, null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return AbstractC23995bb.m144927b(string);
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public final C24291me m145488h(@Nullable IdentifiersResult identifiersResult) {
        return m145468a(f165337k.f165528b, identifiersResult);
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public final IdentifiersResult m145489h() {
        return m145490h(f165338l.f165528b);
    }

    /* JADX INFO: renamed from: h */
    public final IdentifiersResult m145490h(String str) {
        IdentifiersResult identifiersResult;
        try {
            String string = this.f165477a.getString(str, null);
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                identifiersResult = new IdentifiersResult(JsonUtils.optStringOrNull(jSONObject, "ID"), IdentifierStatus.from(JsonUtils.optStringOrNull(jSONObject, "STATUS")), JsonUtils.optStringOrNull(jSONObject, "ERROR_EXPLANATION"));
            } else {
                identifiersResult = null;
            }
        } catch (Throwable unused) {
        }
        return identifiersResult == null ? new IdentifiersResult(null, IdentifierStatus.UNKNOWN, "no identifier in preferences") : identifiersResult;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public final C24291me m145491i(@Nullable IdentifiersResult identifiersResult) {
        return m145468a(f165330d.f165528b, identifiersResult);
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public final IdentifiersResult m145492i() {
        return m145490h(f165332f.f165528b);
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final String m145493i(@Nullable String str) {
        return this.f165477a.getString(f165339m.f165528b, str);
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public final C24291me m145494j(@Nullable IdentifiersResult identifiersResult) {
        return m145468a(f165345s.f165528b, identifiersResult);
    }

    /* JADX INFO: renamed from: j */
    public final C24291me m145495j(@Nullable String str) {
        return (C24291me) m145627b(f165339m.f165528b, str);
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public final IdentifiersResult m145496j() {
        return m145490h(f165331e.f165528b);
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public final C23774S9 m145497k() {
        String string = this.f165477a.getString(f165349w.f165528b, null);
        try {
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                return new C23774S9(JsonUtils.optBooleanOrNull(jSONObject, "libSslEnabled"), IdentifierStatus.from(JsonUtils.optStringOrNull(jSONObject, "STATUS")), JsonUtils.optStringOrNull(jSONObject, "ERROR_EXPLANATION"));
            }
        } catch (Throwable unused) {
        }
        return new C23774S9(null, IdentifierStatus.UNKNOWN, null);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23997bd
    @NonNull
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final C24291me mo144941g(@NonNull String str) {
        return (C24291me) m145632d(new C24369pe(str, null).f165528b);
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public final IdentifiersResult m145499l() {
        return m145490h(f165343q.f165528b);
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public final IdentifiersResult m145500m() {
        return m145490h(f165344r.f165528b);
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public final long m145501n() {
        return this.f165477a.getLong(f165342p.f165528b, 0L);
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public final IdentifiersResult m145502o() {
        return m145490h(f165337k.f165528b);
    }

    @Nullable
    /* JADX INFO: renamed from: p */
    public final ScreenInfo m145503p() {
        return AbstractC23995bb.m144930e(this.f165477a.getString(f165347u.f165528b, null));
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public final IdentifiersResult m145504q() {
        return m145490h(f165330d.f165528b);
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public final IdentifiersResult m145505r() {
        return m145490h(f165345s.f165528b);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m145506s() {
        return this.f165477a.getBoolean(f165340n.f165528b, false);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m145507t() {
        return this.f165477a.getBoolean(f165348v.f165528b, false);
    }

    /* JADX INFO: renamed from: u */
    public final C24291me m145508u() {
        return (C24291me) m145628b(f165340n.f165528b, true);
    }

    /* JADX INFO: renamed from: v */
    public final void m145509v() {
        m145628b(f165348v.f165528b, true);
    }
}
