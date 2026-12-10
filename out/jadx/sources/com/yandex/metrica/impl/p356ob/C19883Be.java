package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Be */
/* JADX INFO: loaded from: classes6.dex */
public class C19883Be implements InterfaceC19894C0<a, C20133Le> {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C20133Le f144888a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final List<a> f144889b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Be$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        @Nullable
        public final String f144890a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public final JSONObject f144891b;

        /* JADX INFO: renamed from: c */
        @NonNull
        public final EnumC19944E0 f144892c;

        public a(@Nullable String str, @NonNull JSONObject jSONObject, @NonNull EnumC19944E0 enumC19944E0) {
            this.f144890a = str;
            this.f144891b = jSONObject;
            this.f144892c = enumC19944E0;
        }

        public String toString() {
            return "Candidate{trackingId='" + this.f144890a + "', additionalParams=" + this.f144891b + ", source=" + this.f144892c + '}';
        }
    }

    public C19883Be(@NonNull C20133Le c20133Le, @NonNull List<a> list) {
        this.f144888a = c20133Le;
        this.f144889b = list;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19894C0
    @NonNull
    /* JADX INFO: renamed from: a */
    public List<a> mo130108a() {
        return this.f144889b;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19894C0
    @Nullable
    /* JADX INFO: renamed from: b */
    public C20133Le mo130109b() {
        return this.f144888a;
    }

    public String toString() {
        return "PreloadInfoData{chosenPreloadInfo=" + this.f144888a + ", candidates=" + this.f144889b + '}';
    }
}
