package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.He */
/* JADX INFO: loaded from: classes6.dex */
public class C20033He implements InterfaceC21065v2<C20133Le> {

    /* JADX INFO: renamed from: a */
    private final Context f145320a;

    public C20033He(@NonNull Context context) {
        this.f145320a = context;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21065v2, kotlin.jvm.functions.Function0
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20133Le invoke() {
        Cursor cursorQuery;
        JSONObject jSONObject;
        try {
            cursorQuery = this.f145320a.getContentResolver().query(Uri.parse("content://com.yandex.preinstallsatellite.appmetrica.provider/preload_info"), null, null, null, null);
            try {
                if (cursorQuery == null) {
                    C19871B2.m130083a("No Satellite content provider found", new Object[0]);
                } else {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("tracking_id"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("additional_parameters"));
                        try {
                            jSONObject = !TextUtils.isEmpty(string2) ? new JSONObject(string2) : new JSONObject();
                        } catch (Throwable unused) {
                        }
                        C19871B2.m130083a("Preload info from Satellite: {tracking id = %s, additional parameters = %s}", string, jSONObject);
                        C20133Le c20133Le = new C20133Le(string, jSONObject, !TextUtils.isEmpty(string), false, EnumC19944E0.SATELLITE);
                        C20345U2.m131413a(cursorQuery);
                        return c20133Le;
                    }
                    C19871B2.m130083a("No Preload Info data in Satellite content provider", new Object[0]);
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        C20345U2.m131413a(cursorQuery);
        return null;
    }
}
