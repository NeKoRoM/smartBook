package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C20579d2 {

    /* JADX INFO: renamed from: a */
    private static Map<EnumC21177z6, Integer> f147160a;

    /* JADX INFO: renamed from: b */
    private static SparseArray<EnumC21177z6> f147161b;

    /* JADX INFO: renamed from: c */
    private static final Map<EnumC20767k1, Integer> f147162c;

    /* JADX INFO: renamed from: d */
    private static final Map<EnumC20767k1, C20457Ye> f147163d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f147164e = 0;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d2$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements InterfaceC20835mf {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20835mf
        @NonNull
        /* JADX INFO: renamed from: a */
        public byte[] mo131022a(@NonNull C20432Xe c20432Xe, @NonNull C20756jh c20756jh) {
            if (!TextUtils.isEmpty(c20432Xe.f146745b)) {
                try {
                    C19985Fg c19985FgM130308a = C19985Fg.m130308a(Base64.decode(c20432Xe.f146745b, 0));
                    C20433Xf c20433Xf = new C20433Xf();
                    String str = c19985FgM130308a.f145174a;
                    c20433Xf.f146770b = str == null ? new byte[0] : str.getBytes();
                    c20433Xf.f146772d = c19985FgM130308a.f145175b;
                    c20433Xf.f146771c = c19985FgM130308a.f145176c;
                    int iOrdinal = c19985FgM130308a.f145177d.ordinal();
                    int i3 = 1;
                    if (iOrdinal != 1) {
                        i3 = 2;
                        if (iOrdinal != 2) {
                            i3 = 0;
                        }
                    }
                    c20433Xf.f146773e = i3;
                    return AbstractC20603e.m131990a(c20433Xf);
                } catch (Throwable unused) {
                }
            }
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d2$b */
    /* JADX INFO: loaded from: classes10.dex */
    class b implements InterfaceC20482Ze {
        b() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20482Ze
        @Nullable
        /* JADX INFO: renamed from: a */
        public Integer mo131716a(@NonNull C20432Xe c20432Xe) {
            return c20432Xe.f146754k;
        }
    }

    static {
        HashMap map = new HashMap();
        EnumC21177z6 enumC21177z6 = EnumC21177z6.FOREGROUND;
        map.put(enumC21177z6, 0);
        EnumC21177z6 enumC21177z7 = EnumC21177z6.BACKGROUND;
        map.put(enumC21177z7, 1);
        f147160a = Collections.unmodifiableMap(map);
        SparseArray<EnumC21177z6> sparseArray = new SparseArray<>();
        sparseArray.put(0, enumC21177z6);
        sparseArray.put(1, enumC21177z7);
        f147161b = sparseArray;
        HashMap map2 = new HashMap();
        EnumC20767k1 enumC20767k1 = EnumC20767k1.EVENT_TYPE_INIT;
        map2.put(enumC20767k1, 1);
        EnumC20767k1 enumC20767k2 = EnumC20767k1.EVENT_TYPE_REGULAR;
        map2.put(enumC20767k2, 4);
        EnumC20767k1 enumC20767k3 = EnumC20767k1.EVENT_TYPE_SEND_REFERRER;
        map2.put(enumC20767k3, 5);
        EnumC20767k1 enumC20767k4 = EnumC20767k1.EVENT_TYPE_ALIVE;
        map2.put(enumC20767k4, 7);
        EnumC20767k1 enumC20767k5 = EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED;
        map2.put(enumC20767k5, 3);
        EnumC20767k1 enumC20767k6 = EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF;
        map2.put(enumC20767k6, 26);
        EnumC20767k1 enumC20767k7 = EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT;
        map2.put(enumC20767k7, 26);
        EnumC20767k1 enumC20767k8 = EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        map2.put(enumC20767k8, 26);
        EnumC20767k1 enumC20767k9 = EnumC20767k1.EVENT_TYPE_ANR;
        map2.put(enumC20767k9, 25);
        EnumC20767k1 enumC20767k10 = EnumC20767k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH;
        map2.put(enumC20767k10, 3);
        EnumC20767k1 enumC20767k11 = EnumC20767k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC20767k11, 26);
        EnumC20767k1 enumC20767k12 = EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH;
        map2.put(enumC20767k12, 3);
        EnumC20767k1 enumC20767k13 = EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC20767k13, 26);
        EnumC20767k1 enumC20767k14 = EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_CRASHPAD_CRASH_PROTOBUF;
        map2.put(enumC20767k14, 26);
        EnumC20767k1 enumC20767k15 = EnumC20767k1.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC20767k15, 26);
        EnumC20767k1 enumC20767k16 = EnumC20767k1.EVENT_TYPE_EXCEPTION_USER;
        map2.put(enumC20767k16, 6);
        EnumC20767k1 enumC20767k17 = EnumC20767k1.EVENT_TYPE_EXCEPTION_USER_PROTOBUF;
        map2.put(enumC20767k17, 27);
        EnumC20767k1 enumC20767k18 = EnumC20767k1.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF;
        map2.put(enumC20767k18, 27);
        EnumC20767k1 enumC20767k19 = EnumC20767k1.EVENT_TYPE_IDENTITY;
        map2.put(enumC20767k19, 8);
        map2.put(EnumC20767k1.EVENT_TYPE_IDENTITY_LIGHT, 28);
        EnumC20767k1 enumC20767k20 = EnumC20767k1.EVENT_TYPE_STATBOX;
        map2.put(enumC20767k20, 11);
        EnumC20767k1 enumC20767k21 = EnumC20767k1.EVENT_TYPE_SET_USER_INFO;
        map2.put(enumC20767k21, 12);
        EnumC20767k1 enumC20767k22 = EnumC20767k1.EVENT_TYPE_REPORT_USER_INFO;
        map2.put(enumC20767k22, 12);
        EnumC20767k1 enumC20767k23 = EnumC20767k1.EVENT_TYPE_FIRST_ACTIVATION;
        map2.put(enumC20767k23, 13);
        EnumC20767k1 enumC20767k24 = EnumC20767k1.EVENT_TYPE_START;
        map2.put(enumC20767k24, 2);
        EnumC20767k1 enumC20767k25 = EnumC20767k1.EVENT_TYPE_APP_OPEN;
        map2.put(enumC20767k25, 16);
        EnumC20767k1 enumC20767k26 = EnumC20767k1.EVENT_TYPE_APP_UPDATE;
        map2.put(enumC20767k26, 17);
        EnumC20767k1 enumC20767k27 = EnumC20767k1.EVENT_TYPE_PERMISSIONS;
        map2.put(enumC20767k27, 18);
        EnumC20767k1 enumC20767k28 = EnumC20767k1.EVENT_TYPE_APP_FEATURES;
        map2.put(enumC20767k28, 19);
        EnumC20767k1 enumC20767k29 = EnumC20767k1.EVENT_TYPE_SEND_USER_PROFILE;
        map2.put(enumC20767k29, 20);
        EnumC20767k1 enumC20767k30 = EnumC20767k1.EVENT_TYPE_SEND_REVENUE_EVENT;
        map2.put(enumC20767k30, 21);
        EnumC20767k1 enumC20767k31 = EnumC20767k1.EVENT_TYPE_SEND_AD_REVENUE_EVENT;
        map2.put(enumC20767k31, 40);
        EnumC20767k1 enumC20767k32 = EnumC20767k1.EVENT_TYPE_SEND_ECOMMERCE_EVENT;
        map2.put(enumC20767k32, 35);
        map2.put(EnumC20767k1.EVENT_TYPE_CLEANUP, 29);
        EnumC20767k1 enumC20767k33 = EnumC20767k1.EVENT_TYPE_VIEW_TREE;
        map2.put(enumC20767k33, 30);
        EnumC20767k1 enumC20767k34 = EnumC20767k1.EVENT_TYPE_RAW_VIEW_TREE;
        map2.put(enumC20767k34, 34);
        EnumC20767k1 enumC20767k35 = EnumC20767k1.EVENT_TYPE_STATBOX_EXP;
        map2.put(enumC20767k35, 36);
        EnumC20767k1 enumC20767k36 = EnumC20767k1.EVENT_TYPE_WEBVIEW_SYNC;
        map2.put(enumC20767k36, 38);
        f147162c = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        C20332Te c20332Te = new C20332Te();
        C20407We c20407We = new C20407We();
        C20357Ue c20357Ue = new C20357Ue();
        C20258Qe c20258Qe = new C20258Qe();
        C20808lf c20808lf = new C20808lf();
        C20700hf c20700hf = new C20700hf();
        C20457Ye c20457YeM131681a = C20457Ye.m131660a().m131680a((InterfaceC20835mf) c20700hf).m131675a((InterfaceC20382Ve) c20700hf).m131681a();
        C20457Ye c20457YeM131681a2 = C20457Ye.m131660a().m131680a(c20407We).m131681a();
        C20457Ye c20457YeM131681a3 = C20457Ye.m131660a().m131680a(c20258Qe).m131681a();
        C20457Ye c20457YeM131681a4 = C20457Ye.m131660a().m131680a(c20808lf).m131681a();
        C20457Ye c20457YeM131681a5 = C20457Ye.m131660a().m131678a(c20332Te).m131681a();
        C20457Ye c20457YeM131681a6 = C20457Ye.m131660a().m131680a(new C20862nf()).m131681a();
        map3.put(enumC20767k2, c20457YeM131681a2);
        map3.put(enumC20767k3, C20457Ye.m131660a().m131680a(new a()).m131681a());
        map3.put(enumC20767k4, C20457Ye.m131660a().m131678a(c20332Te).m131680a(c20357Ue).m131677a(new C20282Re()).m131679a(new C20307Se()).m131681a());
        map3.put(enumC20767k10, c20457YeM131681a);
        map3.put(enumC20767k12, c20457YeM131681a);
        map3.put(enumC20767k11, c20457YeM131681a);
        map3.put(enumC20767k13, c20457YeM131681a);
        map3.put(enumC20767k14, c20457YeM131681a);
        map3.put(enumC20767k15, c20457YeM131681a);
        map3.put(enumC20767k16, c20457YeM131681a2);
        map3.put(enumC20767k17, c20457YeM131681a3);
        map3.put(enumC20767k18, c20457YeM131681a3);
        map3.put(enumC20767k19, C20457Ye.m131660a().m131680a(c20407We).m131675a(new C20564cf()).m131681a());
        map3.put(enumC20767k20, c20457YeM131681a2);
        map3.put(enumC20767k21, c20457YeM131681a2);
        map3.put(enumC20767k22, c20457YeM131681a2);
        map3.put(enumC20767k5, c20457YeM131681a2);
        map3.put(enumC20767k6, c20457YeM131681a3);
        map3.put(enumC20767k7, c20457YeM131681a3);
        map3.put(enumC20767k8, c20457YeM131681a3);
        map3.put(enumC20767k9, c20457YeM131681a3);
        map3.put(enumC20767k24, C20457Ye.m131660a().m131678a(new C20332Te()).m131680a(c20258Qe).m131681a());
        map3.put(EnumC20767k1.EVENT_TYPE_CUSTOM_EVENT, C20457Ye.m131660a().m131676a(new b()).m131681a());
        map3.put(enumC20767k25, c20457YeM131681a2);
        map3.put(enumC20767k27, c20457YeM131681a5);
        map3.put(enumC20767k28, c20457YeM131681a5);
        map3.put(enumC20767k29, c20457YeM131681a3);
        map3.put(enumC20767k30, c20457YeM131681a3);
        map3.put(enumC20767k31, c20457YeM131681a3);
        map3.put(enumC20767k32, c20457YeM131681a4);
        map3.put(enumC20767k33, c20457YeM131681a2);
        map3.put(enumC20767k34, c20457YeM131681a2);
        map3.put(enumC20767k1, c20457YeM131681a6);
        map3.put(enumC20767k26, c20457YeM131681a6);
        map3.put(enumC20767k23, c20457YeM131681a2);
        map3.put(enumC20767k35, c20457YeM131681a2);
        map3.put(enumC20767k36, c20457YeM131681a2);
        f147163d = Collections.unmodifiableMap(map3);
    }

    /* JADX INFO: renamed from: a */
    public static int m131903a(@NonNull C20143M.b.a aVar) {
        int iOrdinal = aVar.ordinal();
        int i3 = 1;
        if (iOrdinal != 1) {
            i3 = 2;
            if (iOrdinal != 2) {
                i3 = 3;
                if (iOrdinal != 3) {
                    i3 = 4;
                    if (iOrdinal != 4) {
                        return 0;
                    }
                }
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static int m131904a(@NonNull C20405Wc.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 1) {
            return 0;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? 3 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: a */
    static int m131905a(@NonNull EnumC21177z6 enumC21177z6) {
        Integer num = f147160a.get(enumC21177z6);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C20383Vf.f m131906a(ContentValues contentValues) {
        Long asLong = contentValues.getAsLong("start_time");
        Long asLong2 = contentValues.getAsLong("server_time_offset");
        Boolean asBoolean = contentValues.getAsBoolean("obtained_before_first_sync");
        C20383Vf.f fVar = new C20383Vf.f();
        if (asLong != null) {
            fVar.f146571b = asLong.longValue();
            fVar.f146572c = C20711i.m132243a(asLong.longValue());
        }
        if (asLong2 != null) {
            fVar.f146573d = asLong2.longValue();
        }
        if (asBoolean != null) {
            fVar.f146574e = asBoolean.booleanValue();
        }
        return fVar;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static C20408Wf m131907a(JSONObject jSONObject) {
        try {
            C20408Wf c20408Wf = new C20408Wf();
            c20408Wf.f146651b = jSONObject.getString("mac");
            c20408Wf.f146652c = jSONObject.getInt("signal_strength");
            c20408Wf.f146653d = jSONObject.getString("ssid");
            c20408Wf.f146654e = jSONObject.optBoolean("is_connected");
            c20408Wf.f146655f = jSONObject.optLong("last_visible_offset_seconds", 0L);
            return c20408Wf;
        } catch (Throwable unused) {
            C20408Wf c20408Wf2 = new C20408Wf();
            c20408Wf2.f146651b = jSONObject.optString("mac");
            return c20408Wf2;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C20457Ye m131908a(@Nullable EnumC20767k1 enumC20767k1) {
        C20457Ye c20457Ye = enumC20767k1 != null ? f147163d.get(enumC20767k1) : null;
        return c20457Ye == null ? C20457Ye.m131662b() : c20457Ye;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    static EnumC21177z6 m131909a(int i3) {
        EnumC21177z6 enumC21177z6 = f147161b.get(i3);
        return enumC21177z6 == null ? EnumC21177z6.FOREGROUND : enumC21177z6;
    }

    /* JADX INFO: renamed from: a */
    public static C20408Wf[] m131910a(JSONArray jSONArray) {
        try {
            C20408Wf[] c20408WfArr = new C20408Wf[jSONArray.length()];
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                try {
                    c20408WfArr[i3] = m131907a(jSONArray.getJSONObject(i3));
                } catch (Throwable unused) {
                    return c20408WfArr;
                }
            }
            return c20408WfArr;
        } catch (Throwable unused2) {
            return null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C20333Tf m131911b(JSONObject jSONObject) {
        C20333Tf c20333Tf = new C20333Tf();
        int iOptInt = jSONObject.optInt("signal_strength", c20333Tf.f146347c);
        if (iOptInt != -1) {
            c20333Tf.f146347c = iOptInt;
        }
        c20333Tf.f146346b = jSONObject.optInt("cell_id", c20333Tf.f146346b);
        c20333Tf.f146348d = jSONObject.optInt("lac", c20333Tf.f146348d);
        c20333Tf.f146349e = jSONObject.optInt("country_code", c20333Tf.f146349e);
        c20333Tf.f146350f = jSONObject.optInt("operator_id", c20333Tf.f146350f);
        c20333Tf.f146351g = jSONObject.optString("operator_name", c20333Tf.f146351g);
        c20333Tf.f146352h = jSONObject.optBoolean("is_connected", c20333Tf.f146352h);
        c20333Tf.f146353i = jSONObject.optInt("cell_type", 0);
        c20333Tf.f146354j = jSONObject.optInt("pci", c20333Tf.f146354j);
        c20333Tf.f146355k = jSONObject.optLong("last_visible_time_offset", c20333Tf.f146355k);
        c20333Tf.f146356l = jSONObject.optInt("lte_rsrq", c20333Tf.f146356l);
        c20333Tf.f146357m = jSONObject.optInt("lte_rssnr", c20333Tf.f146357m);
        c20333Tf.f146359o = jSONObject.optInt("arfcn", c20333Tf.f146359o);
        c20333Tf.f146358n = jSONObject.optInt("lte_rssi", c20333Tf.f146358n);
        c20333Tf.f146360p = jSONObject.optInt("lte_bandwidth", c20333Tf.f146360p);
        c20333Tf.f146361q = jSONObject.optInt("lte_cqi", c20333Tf.f146361q);
        return c20333Tf;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static Integer m131912b(@Nullable EnumC20767k1 enumC20767k1) {
        if (enumC20767k1 == null) {
            return null;
        }
        return f147162c.get(enumC20767k1);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static C20333Tf[] m131913b(@NonNull JSONArray jSONArray) {
        try {
            C20333Tf[] c20333TfArr = new C20333Tf[jSONArray.length()];
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null) {
                        c20333TfArr[i3] = m131911b(jSONObjectOptJSONObject);
                    }
                } catch (Throwable unused) {
                    return c20333TfArr;
                }
            }
            return c20333TfArr;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
