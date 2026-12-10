package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.CounterConfiguration;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X3 */
/* JADX INFO: loaded from: classes14.dex */
public class C20421X3 {

    /* JADX INFO: renamed from: a */
    public final C20783kh.b f146706a;

    /* JADX INFO: renamed from: b */
    public final a f146707b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final ResultReceiver f146708c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X3$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static class a implements InterfaceC20566ch<a, a> {

        /* JADX INFO: renamed from: a */
        @Nullable
        public final String f146709a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final String f146710b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public final String f146711c;

        /* JADX INFO: renamed from: d */
        @Nullable
        public final String f146712d;

        /* JADX INFO: renamed from: e */
        @Nullable
        public final Boolean f146713e;

        /* JADX INFO: renamed from: f */
        @Nullable
        public final Location f146714f;

        /* JADX INFO: renamed from: g */
        @Nullable
        public final Boolean f146715g;

        /* JADX INFO: renamed from: h */
        @Nullable
        public final Integer f146716h;

        /* JADX INFO: renamed from: i */
        @Nullable
        public final Integer f146717i;

        /* JADX INFO: renamed from: j */
        @Nullable
        public final Integer f146718j;

        /* JADX INFO: renamed from: k */
        @Nullable
        public final Boolean f146719k;

        /* JADX INFO: renamed from: l */
        @Nullable
        public final Boolean f146720l;

        /* JADX INFO: renamed from: m */
        @Nullable
        public final Map<String, String> f146721m;

        /* JADX INFO: renamed from: n */
        @Nullable
        public final Integer f146722n;

        /* JADX INFO: renamed from: o */
        @Nullable
        public final Boolean f146723o;

        /* JADX INFO: renamed from: p */
        @Nullable
        public final Boolean f146724p;

        /* JADX INFO: renamed from: q */
        @Nullable
        public final Boolean f146725q;

        public a() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public a(@NonNull CounterConfiguration counterConfiguration, @Nullable Map<String, String> map) {
            this(counterConfiguration.m129842E(), counterConfiguration.m129864y(), counterConfiguration.m129861k(), counterConfiguration.m129857c(), counterConfiguration.m129854W(), counterConfiguration.m129846M(), counterConfiguration.m129853V(), counterConfiguration.m129851T(), counterConfiguration.m129847O(), counterConfiguration.m129844I(), counterConfiguration.m129855X(), counterConfiguration.m129852U(), map, counterConfiguration.m129848Q(), counterConfiguration.m129849R(), counterConfiguration.m129845K(), counterConfiguration.m129856Y());
        }

        a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @Nullable Location location, @Nullable Boolean bool2, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Map<String, String> map, @Nullable Integer num4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Boolean bool7) {
            this.f146709a = str;
            this.f146710b = str2;
            this.f146711c = str3;
            this.f146712d = str4;
            this.f146713e = bool;
            this.f146714f = location;
            this.f146715g = bool2;
            this.f146716h = num;
            this.f146717i = num2;
            this.f146718j = num3;
            this.f146719k = bool3;
            this.f146720l = bool4;
            this.f146721m = map;
            this.f146722n = num4;
            this.f146723o = bool5;
            this.f146724p = bool6;
            this.f146725q = bool7;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20566ch
        @NonNull
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public a mo131587a(@NonNull a aVar) {
            String str = this.f146709a;
            String str2 = aVar.f146709a;
            if (str == null) {
                str = str2;
            }
            String str3 = this.f146710b;
            String str4 = aVar.f146710b;
            if (str3 == null) {
                str3 = str4;
            }
            String str5 = this.f146711c;
            String str6 = aVar.f146711c;
            if (str5 == null) {
                str5 = str6;
            }
            String str7 = this.f146712d;
            String str8 = aVar.f146712d;
            if (str7 == null) {
                str7 = str8;
            }
            Boolean bool = this.f146713e;
            Boolean bool2 = aVar.f146713e;
            if (bool == null) {
                bool = bool2;
            }
            Location location = this.f146714f;
            Location location2 = aVar.f146714f;
            if (location == null) {
                location = location2;
            }
            Boolean bool3 = this.f146715g;
            Boolean bool4 = aVar.f146715g;
            if (bool3 == null) {
                bool3 = bool4;
            }
            Integer num = this.f146716h;
            Integer num2 = aVar.f146716h;
            if (num == null) {
                num = num2;
            }
            Integer num3 = this.f146717i;
            Integer num4 = aVar.f146717i;
            if (num3 == null) {
                num3 = num4;
            }
            Integer num5 = this.f146718j;
            Integer num6 = aVar.f146718j;
            if (num5 == null) {
                num5 = num6;
            }
            Boolean bool5 = this.f146719k;
            Boolean bool6 = aVar.f146719k;
            if (bool5 == null) {
                bool5 = bool6;
            }
            Boolean bool7 = this.f146720l;
            Boolean bool8 = aVar.f146720l;
            if (bool7 == null) {
                bool7 = bool8;
            }
            Map<String, String> map = this.f146721m;
            Map<String, String> map2 = aVar.f146721m;
            if (map == null) {
                map = map2;
            }
            Integer num7 = this.f146722n;
            Map<String, String> map3 = map;
            Integer num8 = aVar.f146722n;
            if (num7 == null) {
                num7 = num8;
            }
            Boolean bool9 = this.f146723o;
            Integer num9 = num7;
            Boolean bool10 = bool9 == null ? aVar.f146723o : bool9;
            Boolean bool11 = this.f146724p;
            Boolean bool12 = bool11 == null ? aVar.f146724p : bool11;
            Boolean bool13 = this.f146725q;
            return new a(str, str3, str5, str7, bool, location, bool3, num, num3, num5, bool5, bool7, map3, num9, bool10, bool12, bool13 == null ? aVar.f146725q : bool13);
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20566ch
        /* JADX INFO: renamed from: b */
        public boolean mo131588b(@NonNull a aVar) {
            return equals(aVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.f146709a;
            if (str == null ? aVar.f146709a != null : !str.equals(aVar.f146709a)) {
                return false;
            }
            String str2 = this.f146710b;
            if (str2 == null ? aVar.f146710b != null : !str2.equals(aVar.f146710b)) {
                return false;
            }
            String str3 = this.f146711c;
            if (str3 == null ? aVar.f146711c != null : !str3.equals(aVar.f146711c)) {
                return false;
            }
            String str4 = this.f146712d;
            if (str4 == null ? aVar.f146712d != null : !str4.equals(aVar.f146712d)) {
                return false;
            }
            Boolean bool = this.f146713e;
            if (bool == null ? aVar.f146713e != null : !bool.equals(aVar.f146713e)) {
                return false;
            }
            Location location = this.f146714f;
            if (location == null ? aVar.f146714f != null : !location.equals(aVar.f146714f)) {
                return false;
            }
            Boolean bool2 = this.f146715g;
            if (bool2 == null ? aVar.f146715g != null : !bool2.equals(aVar.f146715g)) {
                return false;
            }
            Integer num = this.f146716h;
            if (num == null ? aVar.f146716h != null : !num.equals(aVar.f146716h)) {
                return false;
            }
            Integer num2 = this.f146717i;
            if (num2 == null ? aVar.f146717i != null : !num2.equals(aVar.f146717i)) {
                return false;
            }
            Integer num3 = this.f146718j;
            if (num3 == null ? aVar.f146718j != null : !num3.equals(aVar.f146718j)) {
                return false;
            }
            Boolean bool3 = this.f146719k;
            if (bool3 == null ? aVar.f146719k != null : !bool3.equals(aVar.f146719k)) {
                return false;
            }
            Boolean bool4 = this.f146720l;
            if (bool4 == null ? aVar.f146720l != null : !bool4.equals(aVar.f146720l)) {
                return false;
            }
            Map<String, String> map = this.f146721m;
            if (map == null ? aVar.f146721m != null : !map.equals(aVar.f146721m)) {
                return false;
            }
            Integer num4 = this.f146722n;
            if (num4 == null ? aVar.f146722n != null : !num4.equals(aVar.f146722n)) {
                return false;
            }
            Boolean bool5 = this.f146723o;
            if (bool5 == null ? aVar.f146723o != null : !bool5.equals(aVar.f146723o)) {
                return false;
            }
            Boolean bool6 = this.f146724p;
            if (bool6 == null ? aVar.f146724p != null : !bool6.equals(aVar.f146724p)) {
                return false;
            }
            Boolean bool7 = this.f146725q;
            if (bool7 != null) {
                return bool7.equals(aVar.f146725q);
            }
            return aVar.f146725q == null;
        }

        public int hashCode() {
            String str = this.f146709a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f146710b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f146711c;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f146712d;
            int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            Boolean bool = this.f146713e;
            int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
            Location location = this.f146714f;
            int iHashCode6 = (iHashCode5 + (location != null ? location.hashCode() : 0)) * 31;
            Boolean bool2 = this.f146715g;
            int iHashCode7 = (iHashCode6 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
            Integer num = this.f146716h;
            int iHashCode8 = (iHashCode7 + (num != null ? num.hashCode() : 0)) * 31;
            Integer num2 = this.f146717i;
            int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
            Integer num3 = this.f146718j;
            int iHashCode10 = (iHashCode9 + (num3 != null ? num3.hashCode() : 0)) * 31;
            Boolean bool3 = this.f146719k;
            int iHashCode11 = (iHashCode10 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
            Boolean bool4 = this.f146720l;
            int iHashCode12 = (iHashCode11 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
            Map<String, String> map = this.f146721m;
            int iHashCode13 = (iHashCode12 + (map != null ? map.hashCode() : 0)) * 31;
            Integer num4 = this.f146722n;
            int iHashCode14 = (iHashCode13 + (num4 != null ? num4.hashCode() : 0)) * 31;
            Boolean bool5 = this.f146723o;
            int iHashCode15 = (iHashCode14 + (bool5 != null ? bool5.hashCode() : 0)) * 31;
            Boolean bool6 = this.f146724p;
            int iHashCode16 = (iHashCode15 + (bool6 != null ? bool6.hashCode() : 0)) * 31;
            Boolean bool7 = this.f146725q;
            return iHashCode16 + (bool7 != null ? bool7.hashCode() : 0);
        }
    }

    public C20421X3(@NonNull C20321T3 c20321t3) {
        this(new C20783kh.b(c20321t3), new a(c20321t3.m131342b(), c20321t3.m131341a().m131428a()), c20321t3.m131341a().m131435c());
    }

    public C20421X3(@NonNull C20783kh.b bVar, @NonNull a aVar, @Nullable ResultReceiver resultReceiver) {
        this.f146706a = bVar;
        this.f146707b = aVar;
        this.f146708c = resultReceiver;
    }
}
