package com.yandex.metrica.impl.p356ob;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.json.C14170v8;
import com.yandex.metrica.YandexMetrica;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.O8 */
/* JADX INFO: loaded from: classes10.dex */
public final class C20202O8 {

    /* JADX INFO: renamed from: a */
    public static final int f145803a = YandexMetrica.getLibraryApiLevel();

    /* JADX INFO: renamed from: b */
    private static final C21071v8 f145804b;

    /* JADX INFO: renamed from: c */
    private static final C21125x8 f145805c;

    /* JADX INFO: renamed from: d */
    private static final C21044u8 f145806d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.O8$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final List<String> f145807a = C20345U2.m131410a("incremental_id", "timestamp", "data");

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.O8$a$a, reason: collision with other inner class name */
        public interface InterfaceC28381a {

            /* JADX INFO: renamed from: a */
            public static final String f145808a;

            /* JADX INFO: renamed from: b */
            public static final String f145809b;

            static {
                Locale locale = Locale.US;
                f145808a = String.format(locale, "CREATE TABLE IF NOT EXISTS %s (incremental_id INTEGER NOT NULL,timestamp INTEGER, data TEXT)", "lbs_dat");
                f145809b = String.format(locale, "DROP TABLE IF EXISTS %s", "lbs_dat");
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.O8$a$b */
        /* JADX INFO: loaded from: classes10.dex */
        public interface b {

            /* JADX INFO: renamed from: a */
            public static final String f145810a;

            /* JADX INFO: renamed from: b */
            public static final String f145811b;

            static {
                Locale locale = Locale.US;
                f145810a = String.format(locale, "CREATE TABLE IF NOT EXISTS %s (incremental_id INTEGER NOT NULL,timestamp INTEGER, data TEXT)", "l_dat");
                f145811b = String.format(locale, "DROP TABLE IF EXISTS %s", "l_dat");
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.O8$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final List<String> f145812a = C20345U2.m131410a("data_key", "value");
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.O8$c */
    public interface c {

        /* JADX INFO: renamed from: a */
        public static final List<String> f145813a = C20345U2.m131410a(C14170v8.h.f104159W, "value", "type");
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.O8$d */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final List<String> f145814a = C20345U2.m131410a("id", "number", "global_number", "number_of_type", "name", "value", "type", "time", "session_id", "wifi_network_info", "cell_info", "location_info", "error_environment", "user_info", "session_type", "app_environment", "app_environment_revision", "truncated", "connection_type", "cellular_connection_type", "custom_type", "wifi_access_point", "encrypting_mode", "profile_id", "first_occurrence_status", "battery_charge_type", "collection_mode", "has_omitted_data", "call_state", "source", "attribution_id_changed", "open_id");

        /* JADX INFO: renamed from: b */
        public static final String f145815b = "CREATE TABLE IF NOT EXISTS reports (id INTEGER PRIMARY KEY,name TEXT,value TEXT,number INTEGER,global_number INTEGER,number_of_type INTEGER,type INTEGER,time INTEGER,session_id TEXT,wifi_network_info TEXT DEFAULT '',cell_info TEXT DEFAULT '',location_info TEXT DEFAULT '',error_environment TEXT,user_info TEXT,session_type INTEGER DEFAULT " + EnumC21177z6.FOREGROUND.m133524a() + StringUtils.COMMA + "app_environment TEXT DEFAULT '" + JsonUtils.EMPTY_JSON + "',app_environment_revision INTEGER DEFAULT 0" + StringUtils.COMMA + "truncated INTEGER DEFAULT 0,connection_type INTEGER DEFAULT 2" + StringUtils.COMMA + "cellular_connection_type TEXT,custom_type INTEGER DEFAULT 0, wifi_access_point TEXT, encrypting_mode INTEGER DEFAULT " + EnumC20843mn.NONE.m132625a() + ", profile_id TEXT, first_occurrence_status INTEGER DEFAULT 0, battery_charge_type INTEGER DEFAULT " + C20143M.b.a.UNKNOWN.m130743a() + ", collection_mode TEXT, has_omitted_data INTEGER DEFAULT -1, call_state INTEGER DEFAULT 0, source INTEGER DEFAULT 0, attribution_id_changed INTEGER DEFAULT 0, open_id INTEGER DEFAULT " + new C20383Vf.d.a().f146555x + " )";
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.O8$e */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public static final List<String> f145816a = C20345U2.m131410a("id", "start_time", "network_info", "report_request_parameters", "server_time_offset", "type", "obtained_before_first_sync");

        /* JADX INFO: renamed from: b */
        public static final String f145817b = "CREATE TABLE IF NOT EXISTS sessions (id INTEGER,start_time INTEGER,network_info TEXT,report_request_parameters TEXT,server_time_offset INTEGER,type INTEGER DEFAULT " + EnumC21177z6.FOREGROUND.m133524a() + StringUtils.COMMA + "obtained_before_first_sync INTEGER DEFAULT 0 )";

        /* JADX INFO: renamed from: c */
        public static final String f145818c;

        /* JADX INFO: renamed from: d */
        public static final String f145819d;

        static {
            Locale locale = Locale.US;
            f145818c = String.format(locale, "SELECT DISTINCT %s  FROM %s WHERE %s >=0 AND (SELECT count() FROM %5$s WHERE %5$s.%6$s = %2$s.%3$s AND %5$s.%7$s = %2$s.%4$s) > 0 ORDER BY %3$s LIMIT 1", "report_request_parameters", "sessions", "id", "type", "reports", "session_id", "session_type");
            f145819d = String.format(locale, "(select count(%s.%s) from %s where %s.%s = %s.%s) = 0 and cast(%s as integer) < ?", "reports", "id", "reports", "reports", "session_id", "sessions", "id", "id");
        }
    }

    static {
        C21071v8 c21071v8 = new C21071v8();
        f145804b = c21071v8;
        C21125x8 c21125x8 = new C21125x8();
        f145805c = c21125x8;
        f145806d = new C21044u8(c21071v8, c21125x8, new C19952E8.b());
    }

    /* JADX INFO: renamed from: a */
    public static C21044u8 m130869a() {
        return f145806d;
    }
}
