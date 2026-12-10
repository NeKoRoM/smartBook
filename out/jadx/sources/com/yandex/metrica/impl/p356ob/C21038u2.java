package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u2 */
/* JADX INFO: loaded from: classes6.dex */
public class C21038u2 implements InterfaceC21065v2<C20222P3.a> {

    /* JADX INFO: renamed from: a */
    private final Context f148840a;

    public C21038u2(@NonNull Context context) {
        this.f148840a = context;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21065v2, kotlin.jvm.functions.Function0
    @Nullable
    public Object invoke() {
        Cursor cursorQuery;
        C20222P3.a aVar = null;
        try {
            cursorQuery = this.f148840a.getContentResolver().query(Uri.parse("content://com.yandex.preinstallsatellite.appmetrica.provider/clids"), null, null, null, null);
            try {
                if (cursorQuery != null) {
                    HashMap map = new HashMap();
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("clid_key"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("clid_value"));
                            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                                C19871B2.m130083a("Invalid clid {%s : %s}", string, string2);
                            } else {
                                map.put(string, string2);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    C19871B2.m130083a("Clids from satellite: %s", map);
                    C20222P3.a aVar2 = new C20222P3.a(map, EnumC19944E0.SATELLITE);
                    C20345U2.m131413a(cursorQuery);
                    aVar = aVar2;
                } else {
                    C19871B2.m130083a("No Satellite content provider found", new Object[0]);
                    C20345U2.m131413a(cursorQuery);
                }
            } catch (Throwable th) {
                th = th;
                try {
                    C19871B2.m130084a(th, "Error while getting satellite clids", new Object[0]);
                } finally {
                    C20345U2.m131413a(cursorQuery);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
        return aVar;
    }
}
