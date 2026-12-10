package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xe */
/* JADX INFO: loaded from: classes5.dex */
public class C20432Xe {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f146744a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public String f146745b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final Integer f146746c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f146747d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final Integer f146748e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final Long f146749f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final String f146750g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final String f146751h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final String f146752i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public final EnumC20767k1 f146753j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public final Integer f146754k;

    /* JADX INFO: renamed from: l */
    @Nullable
    public final String f146755l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public final String f146756m;

    /* JADX INFO: renamed from: n */
    @Nullable
    public final Integer f146757n;

    /* JADX INFO: renamed from: o */
    @Nullable
    public final Integer f146758o;

    /* JADX INFO: renamed from: p */
    @Nullable
    public final String f146759p;

    /* JADX INFO: renamed from: q */
    @Nullable
    public final String f146760q;

    /* JADX INFO: renamed from: r */
    @NonNull
    public final EnumC20843mn f146761r;

    /* JADX INFO: renamed from: s */
    @Nullable
    public final EnumC20169N0 f146762s;

    /* JADX INFO: renamed from: t */
    @Nullable
    public final C20143M.b.a f146763t;

    /* JADX INFO: renamed from: u */
    @Nullable
    public final C20405Wc.a f146764u;

    /* JADX INFO: renamed from: v */
    @Nullable
    public final Integer f146765v;

    /* JADX INFO: renamed from: w */
    @Nullable
    public final Integer f146766w;

    /* JADX INFO: renamed from: x */
    @Nullable
    public final EnumC20044I0 f146767x;

    /* JADX INFO: renamed from: y */
    @Nullable
    public final Boolean f146768y;

    /* JADX INFO: renamed from: z */
    @Nullable
    public final Integer f146769z;

    public C20432Xe(@NonNull ContentValues contentValues) {
        Integer asInteger = contentValues.getAsInteger("type");
        this.f146753j = asInteger == null ? null : EnumC20767k1.m132435a(asInteger.intValue());
        this.f146754k = contentValues.getAsInteger("custom_type");
        this.f146744a = contentValues.getAsString("name");
        this.f146745b = contentValues.getAsString("value");
        this.f146749f = contentValues.getAsLong("time");
        this.f146746c = contentValues.getAsInteger("number");
        this.f146747d = contentValues.getAsInteger("global_number");
        this.f146748e = contentValues.getAsInteger("number_of_type");
        this.f146751h = contentValues.getAsString("cell_info");
        this.f146750g = contentValues.getAsString("location_info");
        this.f146752i = contentValues.getAsString("wifi_network_info");
        this.f146755l = contentValues.getAsString("error_environment");
        this.f146756m = contentValues.getAsString("user_info");
        this.f146757n = contentValues.getAsInteger("truncated");
        this.f146758o = contentValues.getAsInteger("connection_type");
        this.f146759p = contentValues.getAsString("cellular_connection_type");
        this.f146760q = contentValues.getAsString("profile_id");
        this.f146761r = EnumC20843mn.m132624a(contentValues.getAsInteger("encrypting_mode"));
        this.f146762s = EnumC20169N0.m130810a(contentValues.getAsInteger("first_occurrence_status"));
        this.f146763t = C20143M.b.a.m130742a(contentValues.getAsInteger("battery_charge_type"));
        this.f146764u = C20405Wc.a.m131561a(contentValues.getAsString("collection_mode"));
        this.f146765v = contentValues.getAsInteger("has_omitted_data");
        this.f146766w = contentValues.getAsInteger("call_state");
        Integer asInteger2 = contentValues.getAsInteger("source");
        this.f146767x = asInteger2 != null ? EnumC20044I0.m130448a(asInteger2.intValue()) : null;
        this.f146768y = contentValues.getAsBoolean("attribution_id_changed");
        this.f146769z = contentValues.getAsInteger("open_id");
    }
}
