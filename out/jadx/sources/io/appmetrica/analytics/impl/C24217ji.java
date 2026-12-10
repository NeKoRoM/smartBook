package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ji */
/* JADX INFO: loaded from: classes5.dex */
public final class C24217ji implements InterfaceC24243ki {

    /* JADX INFO: renamed from: a */
    public final Context f165109a;

    /* JADX INFO: renamed from: b */
    public final String f165110b = "content://" + m145346a() + "/clids";

    /* JADX INFO: renamed from: c */
    public final String f165111c = "clid_key";

    /* JADX INFO: renamed from: d */
    public final String f165112d = "clid_value";

    public C24217ji(@NotNull Context context) {
        this.f165109a = context;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m145346a() {
        return "com.yandex.preinstallsatellite.appmetrica.provider";
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24243ki, kotlin.jvm.functions.Function0
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C23529I3 invoke() {
        Cursor cursorQuery;
        if (!PackageManagerUtils.hasContentProvider(this.f165109a, "com.yandex.preinstallsatellite.appmetrica.provider")) {
            AbstractC24529vi.m145916a("Satellite content provider with clids was not found.", new Object[0]);
            return null;
        }
        try {
            cursorQuery = this.f165109a.getContentResolver().query(Uri.parse(this.f165110b), null, null, null, null);
            try {
                if (cursorQuery == null) {
                    AbstractC24529vi.m145916a("No Satellite content provider found", new Object[0]);
                    AbstractC24168hn.m145262a(cursorQuery);
                    return null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(this.f165111c));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(this.f165112d));
                        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                            AbstractC24529vi.m145916a("Invalid clid {%s : %s}", string, string2);
                        } else {
                            linkedHashMap.put(string, string2);
                        }
                    } catch (Throwable unused) {
                    }
                }
                AbstractC24529vi.m145916a("Clids from satellite: %s", linkedHashMap);
                C23529I3 c23529i3 = new C23529I3(linkedHashMap, EnumC23701P7.f163703d);
                AbstractC24168hn.m145262a(cursorQuery);
                return c23529i3;
            } catch (Throwable th) {
                th = th;
                try {
                    ImportantLogger.INSTANCE.info("AppMetrica-Attribution", String.format("Error while getting satellite clids", new Object[0]) + "\n" + StringUtils.throwableToString(th), new Object[0]);
                } finally {
                    AbstractC24168hn.m145262a(cursorQuery);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }
}
