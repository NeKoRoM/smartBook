package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ae */
/* JADX INFO: loaded from: classes12.dex */
public final class C23344Ae implements InterfaceC24243ki {

    /* JADX INFO: renamed from: a */
    public final Context f162949a;

    /* JADX INFO: renamed from: b */
    public final String f162950b = "content://" + m143947a() + "/preload_info";

    /* JADX INFO: renamed from: c */
    public final String f162951c = "tracking_id";

    /* JADX INFO: renamed from: d */
    public final String f162952d = "additional_parameters";

    public C23344Ae(@NotNull Context context) {
        this.f162949a = context;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m143947a() {
        return "com.yandex.preinstallsatellite.appmetrica.provider";
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24243ki, kotlin.jvm.functions.Function0
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C23516He invoke() {
        Cursor cursorQuery;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (!PackageManagerUtils.hasContentProvider(this.f162949a, "com.yandex.preinstallsatellite.appmetrica.provider")) {
            AbstractC24529vi.m145916a("Satellite content provider with preload info was not found.", new Object[0]);
            return null;
        }
        try {
            cursorQuery = this.f162949a.getContentResolver().query(Uri.parse(this.f162950b), null, null, null, null);
            try {
                if (cursorQuery == null) {
                    AbstractC24529vi.m145916a("No Satellite content provider found", new Object[0]);
                } else {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(this.f162951c));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(this.f162952d));
                        if (string2 != null) {
                            try {
                                if (string2.length() == 0) {
                                    jSONObject = new JSONObject();
                                    jSONObject2 = jSONObject;
                                } else {
                                    jSONObject2 = new JSONObject(string2);
                                }
                            } catch (Throwable unused) {
                                jSONObject = new JSONObject();
                            }
                        } else {
                            jSONObject = new JSONObject();
                            jSONObject2 = jSONObject;
                        }
                        if (!TextUtils.isEmpty(string) && ParseUtils.parseLong(string) == null) {
                            AbstractC24529vi.m145916a("Tracking id from Satellite is not a number.", new Object[0]);
                        }
                        AbstractC24529vi.m145916a("Preload info from Satellite: {tracking id = %s, additional parameters = %s}", string, jSONObject2);
                        C23516He c23516He = new C23516He(string, jSONObject2, !TextUtils.isEmpty(string), false, EnumC23701P7.f163703d);
                        AbstractC24168hn.m145262a(cursorQuery);
                        return c23516He;
                    }
                    AbstractC24529vi.m145916a("No Preload Info data in Satellite content provider", new Object[0]);
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        AbstractC24168hn.m145262a(cursorQuery);
        return null;
    }
}
