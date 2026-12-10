package androidx.p507navigation;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b!\b&\u0018\u0000 \"*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0006'()*+,B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H&¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH¦\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0018\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010&\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010 ¨\u0006-"}, m150671d2 = {"Landroidx/navigation/NavType;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "isNullableAllowed", "<init>", "(Z)V", "Landroid/os/Bundle;", "bundle", "", C14170v8.h.f104159W, "value", "", "h", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V", "a", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "previousValue", "g", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "e", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "i", "(Ljava/lang/Object;)Ljava/lang/String;", "other", "j", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "Z", "c", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "name", "Companion", "EnumType", "ParcelableArrayType", "ParcelableType", "SerializableArrayType", "SerializableType", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class NavType<T> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    public static final NavType f45915d = new NavType<Integer>() { // from class: androidx.navigation.NavType$Companion$IntType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "integer";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ void mo38862h(Bundle bundle, String str, Object obj) {
            m38919m(bundle, str, ((Number) obj).intValue());
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Object obj = bundle.get(key);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Int");
            return (Integer) obj;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer mo38958l(String value) {
            int i3;
            Intrinsics.m151744j(value, "value");
            if (StringsKt.m157971R(value, "0x", false, 2, null)) {
                String strSubstring = value.substring(2);
                Intrinsics.m151743i(strSubstring, "substring(...)");
                i3 = Integer.parseInt(strSubstring, CharsKt.m157860a(16));
            } else {
                i3 = Integer.parseInt(value);
            }
            return Integer.valueOf(i3);
        }

        /* JADX INFO: renamed from: m */
        public void m38919m(Bundle bundle, String key, int value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putInt(key, value);
        }
    };

    /* JADX INFO: renamed from: e */
    public static final NavType f45916e = new NavType<Integer>() { // from class: androidx.navigation.NavType$Companion$ReferenceType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "reference";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ void mo38862h(Bundle bundle, String str, Object obj) {
            m38939m(bundle, str, ((Number) obj).intValue());
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Object obj = bundle.get(key);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Int");
            return (Integer) obj;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer mo38958l(String value) {
            int i3;
            Intrinsics.m151744j(value, "value");
            if (StringsKt.m157971R(value, "0x", false, 2, null)) {
                String strSubstring = value.substring(2);
                Intrinsics.m151743i(strSubstring, "substring(...)");
                i3 = Integer.parseInt(strSubstring, CharsKt.m157860a(16));
            } else {
                i3 = Integer.parseInt(value);
            }
            return Integer.valueOf(i3);
        }

        /* JADX INFO: renamed from: m */
        public void m38939m(Bundle bundle, String key, int value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putInt(key, value);
        }
    };

    /* JADX INFO: renamed from: f */
    public static final NavType f45917f = new CollectionNavType<int[]>() { // from class: androidx.navigation.NavType$Companion$IntArrayType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "integer[]";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public int[] mo38528k() {
            return new int[0];
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public int[] mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (int[]) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public int[] mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return new int[]{((Number) NavType.f45915d.mo38958l(value)).intValue()};
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public int[] mo38861g(String value, int[] previousValue) {
            int[] iArrH;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (iArrH = ArraysKt.m150853H(previousValue, mo38958l(value))) == null) ? mo38958l(value) : iArrH;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, int[] value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putIntArray(key, value);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(int[] value) {
            List listW1;
            if (value == null || (listW1 = ArraysKt.m151009w1(value)) == null) {
                return CollectionsKt.m151042n();
            }
            List list = listW1;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).intValue()));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(int[] value, int[] other) {
            return ArraysKt.m150843c(value != null ? ArraysKt.m150867V(value) : null, other != null ? ArraysKt.m150867V(other) : null);
        }
    };

    /* JADX INFO: renamed from: g */
    public static final NavType f45918g = new CollectionNavType<List<? extends Integer>>() { // from class: androidx.navigation.NavType$Companion$IntListType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "List<Int>";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public List mo38528k() {
            return CollectionsKt.m151042n();
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            int[] iArr = (int[]) bundle.get(key);
            if (iArr != null) {
                return ArraysKt.m151009w1(iArr);
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return CollectionsKt.m151033e(NavType.f45915d.mo38958l(value));
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public List mo38861g(String value, List previousValue) {
            List listT0;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (listT0 = CollectionsKt.m151106T0(previousValue, mo38958l(value))) == null) ? mo38958l(value) : listT0;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, List value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putIntArray(key, value != null ? CollectionsKt.m151135n1(value) : null);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(List value) {
            if (value == null) {
                return CollectionsKt.m151042n();
            }
            List list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).intValue()));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(List value, List other) {
            return ArraysKt.m150843c(value != null ? (Integer[]) value.toArray(new Integer[0]) : null, other != null ? (Integer[]) other.toArray(new Integer[0]) : null);
        }
    };

    /* JADX INFO: renamed from: h */
    public static final NavType f45919h = new NavType<Long>() { // from class: androidx.navigation.NavType$Companion$LongType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "long";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ void mo38862h(Bundle bundle, String str, Object obj) {
            m38936m(bundle, str, ((Number) obj).longValue());
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Long mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Object obj = bundle.get(key);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Long");
            return (Long) obj;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Long mo38958l(String value) {
            String strSubstring;
            long j3;
            Intrinsics.m151744j(value, "value");
            if (StringsKt.m157980z(value, "L", false, 2, null)) {
                strSubstring = value.substring(0, value.length() - 1);
                Intrinsics.m151743i(strSubstring, "substring(...)");
            } else {
                strSubstring = value;
            }
            if (StringsKt.m157971R(value, "0x", false, 2, null)) {
                String strSubstring2 = strSubstring.substring(2);
                Intrinsics.m151743i(strSubstring2, "substring(...)");
                j3 = Long.parseLong(strSubstring2, CharsKt.m157860a(16));
            } else {
                j3 = Long.parseLong(strSubstring);
            }
            return Long.valueOf(j3);
        }

        /* JADX INFO: renamed from: m */
        public void m38936m(Bundle bundle, String key, long value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putLong(key, value);
        }
    };

    /* JADX INFO: renamed from: i */
    public static final NavType f45920i = new CollectionNavType<long[]>() { // from class: androidx.navigation.NavType$Companion$LongArrayType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "long[]";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public long[] mo38528k() {
            return new long[0];
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public long[] mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (long[]) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public long[] mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return new long[]{((Number) NavType.f45919h.mo38958l(value)).longValue()};
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public long[] mo38861g(String value, long[] previousValue) {
            long[] jArrI;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (jArrI = ArraysKt.m150854I(previousValue, mo38958l(value))) == null) ? mo38958l(value) : jArrI;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, long[] value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putLongArray(key, value);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(long[] value) {
            List listX1;
            if (value == null || (listX1 = ArraysKt.m151011x1(value)) == null) {
                return CollectionsKt.m151042n();
            }
            List list = listX1;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(long[] value, long[] other) {
            return ArraysKt.m150843c(value != null ? ArraysKt.m150868W(value) : null, other != null ? ArraysKt.m150868W(other) : null);
        }
    };

    /* JADX INFO: renamed from: j */
    public static final NavType f45921j = new CollectionNavType<List<? extends Long>>() { // from class: androidx.navigation.NavType$Companion$LongListType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "List<Long>";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public List mo38528k() {
            return CollectionsKt.m151042n();
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            long[] jArr = (long[]) bundle.get(key);
            if (jArr != null) {
                return ArraysKt.m151011x1(jArr);
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return CollectionsKt.m151033e(NavType.f45919h.mo38958l(value));
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public List mo38861g(String value, List previousValue) {
            List listT0;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (listT0 = CollectionsKt.m151106T0(previousValue, mo38958l(value))) == null) ? mo38958l(value) : listT0;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, List value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putLongArray(key, value != null ? CollectionsKt.m151139p1(value) : null);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(List value) {
            if (value == null) {
                return CollectionsKt.m151042n();
            }
            List list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(List value, List other) {
            return ArraysKt.m150843c(value != null ? (Long[]) value.toArray(new Long[0]) : null, other != null ? (Long[]) other.toArray(new Long[0]) : null);
        }
    };

    /* JADX INFO: renamed from: k */
    public static final NavType f45922k = new NavType<Float>() { // from class: androidx.navigation.NavType$Companion$FloatType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "float";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ void mo38862h(Bundle bundle, String str, Object obj) {
            m38902m(bundle, str, ((Number) obj).floatValue());
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Float mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Object obj = bundle.get(key);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Float");
            return (Float) obj;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Float mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return Float.valueOf(Float.parseFloat(value));
        }

        /* JADX INFO: renamed from: m */
        public void m38902m(Bundle bundle, String key, float value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putFloat(key, value);
        }
    };

    /* JADX INFO: renamed from: l */
    public static final NavType f45923l = new CollectionNavType<float[]>() { // from class: androidx.navigation.NavType$Companion$FloatArrayType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "float[]";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public float[] mo38528k() {
            return new float[0];
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public float[] mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (float[]) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public float[] mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return new float[]{((Number) NavType.f45922k.mo38958l(value)).floatValue()};
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public float[] mo38861g(String value, float[] previousValue) {
            float[] fArrF;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (fArrF = ArraysKt.m150851F(previousValue, mo38958l(value))) == null) ? mo38958l(value) : fArrF;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, float[] value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putFloatArray(key, value);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(float[] value) {
            List listV1;
            if (value == null || (listV1 = ArraysKt.m151007v1(value)) == null) {
                return CollectionsKt.m151042n();
            }
            List list = listV1;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).floatValue()));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(float[] value, float[] other) {
            return ArraysKt.m150843c(value != null ? ArraysKt.m150866U(value) : null, other != null ? ArraysKt.m150866U(other) : null);
        }
    };

    /* JADX INFO: renamed from: m */
    public static final NavType f45924m = new CollectionNavType<List<? extends Float>>() { // from class: androidx.navigation.NavType$Companion$FloatListType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "List<Float>";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public List mo38528k() {
            return CollectionsKt.m151042n();
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            float[] fArr = (float[]) bundle.get(key);
            if (fArr != null) {
                return ArraysKt.m151007v1(fArr);
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return CollectionsKt.m151033e(NavType.f45922k.mo38958l(value));
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public List mo38861g(String value, List previousValue) {
            List listT0;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (listT0 = CollectionsKt.m151106T0(previousValue, mo38958l(value))) == null) ? mo38958l(value) : listT0;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, List value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putFloatArray(key, value != null ? CollectionsKt.m151131l1(value) : null);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(List value) {
            if (value == null) {
                return CollectionsKt.m151042n();
            }
            List list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).floatValue()));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(List value, List other) {
            return ArraysKt.m150843c(value != null ? (Float[]) value.toArray(new Float[0]) : null, other != null ? (Float[]) other.toArray(new Float[0]) : null);
        }
    };

    /* JADX INFO: renamed from: n */
    public static final NavType f45925n = new NavType<Boolean>() { // from class: androidx.navigation.NavType$Companion$BoolType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "boolean";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ void mo38862h(Bundle bundle, String str, Object obj) {
            m38885m(bundle, str, ((Boolean) obj).booleanValue());
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Boolean mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (Boolean) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Boolean mo38958l(String value) {
            boolean z2;
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(value, C13781a.f101796g)) {
                z2 = true;
            } else {
                if (!Intrinsics.m151739e(value, "false")) {
                    throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                }
                z2 = false;
            }
            return Boolean.valueOf(z2);
        }

        /* JADX INFO: renamed from: m */
        public void m38885m(Bundle bundle, String key, boolean value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putBoolean(key, value);
        }
    };

    /* JADX INFO: renamed from: o */
    public static final NavType f45926o = new CollectionNavType<boolean[]>() { // from class: androidx.navigation.NavType$Companion$BoolArrayType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "boolean[]";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean[] mo38528k() {
            return new boolean[0];
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean[] mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (boolean[]) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean[] mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return new boolean[]{((Boolean) NavType.f45925n.mo38958l(value)).booleanValue()};
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public boolean[] mo38861g(String value, boolean[] previousValue) {
            boolean[] zArrM;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (zArrM = ArraysKt.m150858M(previousValue, mo38958l(value))) == null) ? mo38958l(value) : zArrM;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, boolean[] value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putBooleanArray(key, value);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(boolean[] value) {
            List listA1;
            if (value == null || (listA1 = ArraysKt.m150923A1(value)) == null) {
                return CollectionsKt.m151042n();
            }
            List list = listA1;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(boolean[] value, boolean[] other) {
            return ArraysKt.m150843c(value != null ? ArraysKt.m150864S(value) : null, other != null ? ArraysKt.m150864S(other) : null);
        }
    };

    /* JADX INFO: renamed from: p */
    public static final NavType f45927p = new CollectionNavType<List<? extends Boolean>>() { // from class: androidx.navigation.NavType$Companion$BoolListType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "List<Boolean>";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public List mo38528k() {
            return CollectionsKt.m151042n();
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            boolean[] zArr = (boolean[]) bundle.get(key);
            if (zArr != null) {
                return ArraysKt.m150923A1(zArr);
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return CollectionsKt.m151033e(NavType.f45925n.mo38958l(value));
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public List mo38861g(String value, List previousValue) {
            List listT0;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (listT0 = CollectionsKt.m151106T0(previousValue, mo38958l(value))) == null) ? mo38958l(value) : listT0;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, List value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putBooleanArray(key, value != null ? CollectionsKt.m151123h1(value) : null);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(List value) {
            if (value == null) {
                return CollectionsKt.m151042n();
            }
            List list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(List value, List other) {
            return ArraysKt.m150843c(value != null ? (Boolean[]) value.toArray(new Boolean[0]) : null, other != null ? (Boolean[]) other.toArray(new Boolean[0]) : null);
        }
    };

    /* JADX INFO: renamed from: q */
    public static final NavType f45928q = new NavType<String>() { // from class: androidx.navigation.NavType$Companion$StringType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "string";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public String mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (String) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public String mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(value, "null")) {
                return null;
            }
            return value;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, String value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putString(key, value);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public String mo38863i(String value) {
            String strEncode = value != null ? Uri.encode(value) : null;
            return strEncode == null ? "null" : strEncode;
        }
    };

    /* JADX INFO: renamed from: r */
    public static final NavType f45929r = new CollectionNavType<String[]>() { // from class: androidx.navigation.NavType$Companion$StringArrayType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "string[]";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public String[] mo38528k() {
            return new String[0];
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public String[] mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (String[]) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public String[] mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return new String[]{value};
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public String[] mo38861g(String value, String[] previousValue) {
            String[] strArr;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (strArr = (String[]) ArraysKt.m150857L(previousValue, mo38958l(value))) == null) ? mo38958l(value) : strArr;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, String[] value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putStringArray(key, value);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(String[] value) {
            if (value == null) {
                return CollectionsKt.m151042n();
            }
            ArrayList arrayList = new ArrayList(value.length);
            for (String str : value) {
                arrayList.add(Uri.encode(str));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(String[] value, String[] other) {
            return ArraysKt.m150843c(value, other);
        }
    };

    /* JADX INFO: renamed from: s */
    public static final NavType f45930s = new CollectionNavType<List<? extends String>>() { // from class: androidx.navigation.NavType$Companion$StringListType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "List<String>";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public List mo38528k() {
            return CollectionsKt.m151042n();
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            String[] strArr = (String[]) bundle.get(key);
            if (strArr != null) {
                return ArraysKt.m151013y1(strArr);
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            return CollectionsKt.m151033e(value);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public List mo38861g(String value, List previousValue) {
            List listT0;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (listT0 = CollectionsKt.m151106T0(previousValue, mo38958l(value))) == null) ? mo38958l(value) : listT0;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, List value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putStringArray(key, value != null ? (String[]) value.toArray(new String[0]) : null);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(List value) {
            if (value == null) {
                return CollectionsKt.m151042n();
            }
            List list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Uri.encode((String) it.next()));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(List value, List other) {
            return ArraysKt.m150843c(value != null ? (String[]) value.toArray(new String[0]) : null, other != null ? (String[]) other.toArray(new String[0]) : null);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean isNullableAllowed;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String name = "nav_type";

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00180\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\"\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00180\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0017R\"\u0010#\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00180\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0017R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0017R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0017R\"\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020'\u0018\u00010\u00180\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0017R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0017R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0017R\"\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010+0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0017R\"\u0010-\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00180\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0017R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0017¨\u0006/"}, m150671d2 = {"Landroidx/navigation/NavType$Companion;", "", "<init>", "()V", "", "type", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "Landroidx/navigation/NavType;", "a", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/NavType;", "Ljava/lang/Class;", "clazz", "", "isArray", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Class;Z)Landroidx/navigation/NavType;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Landroidx/navigation/NavType;", "c", "(Ljava/lang/Object;)Landroidx/navigation/NavType;", "", "BoolArrayType", "Landroidx/navigation/NavType;", "", "BoolListType", "BoolType", "", "FloatArrayType", "", "FloatListType", "FloatType", "", "IntArrayType", "", "IntListType", "IntType", "", "LongArrayType", "", "LongListType", "LongType", "ReferenceType", "", "StringArrayType", "StringListType", "StringType", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public NavType m38865a(String type, String packageName) {
            String strSubstring;
            NavType navType = NavType.f45915d;
            if (Intrinsics.m151739e(navType.getName(), type)) {
                return navType;
            }
            NavType navType2 = NavType.f45917f;
            if (Intrinsics.m151739e(navType2.getName(), type)) {
                return navType2;
            }
            NavType navType3 = NavType.f45918g;
            if (Intrinsics.m151739e(navType3.getName(), type)) {
                return navType3;
            }
            NavType navType4 = NavType.f45919h;
            if (Intrinsics.m151739e(navType4.getName(), type)) {
                return navType4;
            }
            NavType navType5 = NavType.f45920i;
            if (Intrinsics.m151739e(navType5.getName(), type)) {
                return navType5;
            }
            NavType navType6 = NavType.f45921j;
            if (Intrinsics.m151739e(navType6.getName(), type)) {
                return navType6;
            }
            NavType navType7 = NavType.f45925n;
            if (Intrinsics.m151739e(navType7.getName(), type)) {
                return navType7;
            }
            NavType navType8 = NavType.f45926o;
            if (Intrinsics.m151739e(navType8.getName(), type)) {
                return navType8;
            }
            NavType navType9 = NavType.f45927p;
            if (Intrinsics.m151739e(navType9.getName(), type)) {
                return navType9;
            }
            NavType navType10 = NavType.f45928q;
            if (Intrinsics.m151739e(navType10.getName(), type)) {
                return navType10;
            }
            NavType navType11 = NavType.f45929r;
            if (Intrinsics.m151739e(navType11.getName(), type)) {
                return navType11;
            }
            NavType navType12 = NavType.f45930s;
            if (Intrinsics.m151739e(navType12.getName(), type)) {
                return navType12;
            }
            NavType navType13 = NavType.f45922k;
            if (Intrinsics.m151739e(navType13.getName(), type)) {
                return navType13;
            }
            NavType navType14 = NavType.f45923l;
            if (Intrinsics.m151739e(navType14.getName(), type)) {
                return navType14;
            }
            NavType navType15 = NavType.f45924m;
            if (Intrinsics.m151739e(navType15.getName(), type)) {
                return navType15;
            }
            NavType navType16 = NavType.f45916e;
            if (Intrinsics.m151739e(navType16.getName(), type)) {
                return navType16;
            }
            if (type == null || type.length() == 0) {
                return navType10;
            }
            try {
                if (!StringsKt.m157971R(type, ".", false, 2, null) || packageName == null) {
                    strSubstring = type;
                } else {
                    strSubstring = packageName + type;
                }
                boolean z2 = StringsKt.m157980z(type, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, false, 2, null);
                if (z2) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                    Intrinsics.m151743i(strSubstring, "substring(...)");
                }
                Class<?> clazz = Class.forName(strSubstring);
                Intrinsics.m151743i(clazz, "clazz");
                NavType navTypeM38868d = m38868d(clazz, z2);
                if (navTypeM38868d != null) {
                    return navTypeM38868d;
                }
                throw new IllegalArgumentException((strSubstring + " is not Serializable or Parcelable.").toString());
            } catch (ClassNotFoundException e3) {
                throw new RuntimeException(e3);
            }
        }

        /* JADX INFO: renamed from: b */
        public final NavType m38866b(String value) {
            Intrinsics.m151744j(value, "value");
            try {
                try {
                    try {
                        try {
                            NavType navType = NavType.f45915d;
                            navType.mo38958l(value);
                            Intrinsics.m151742h(navType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                            return navType;
                        } catch (IllegalArgumentException unused) {
                            NavType navType2 = NavType.f45925n;
                            navType2.mo38958l(value);
                            Intrinsics.m151742h(navType2, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                            return navType2;
                        }
                    } catch (IllegalArgumentException unused2) {
                        NavType navType3 = NavType.f45919h;
                        navType3.mo38958l(value);
                        Intrinsics.m151742h(navType3, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                        return navType3;
                    }
                } catch (IllegalArgumentException unused3) {
                    NavType navType4 = NavType.f45928q;
                    Intrinsics.m151742h(navType4, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                    return navType4;
                }
            } catch (IllegalArgumentException unused4) {
                NavType navType5 = NavType.f45922k;
                navType5.mo38958l(value);
                Intrinsics.m151742h(navType5, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType5;
            }
        }

        /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:48:0x00da  */
        /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:52:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:55:0x0100  */
        /* JADX WARN: Instruction removed from duplicated block: B:55:0x0100, please report this as an issue */
        /* JADX INFO: renamed from: c */
        public final NavType m38867c(Object value) {
            NavType serializableType;
            Class<?> componentType;
            if (value instanceof Integer) {
                NavType navType = NavType.f45915d;
                Intrinsics.m151742h(navType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType;
            }
            if (value instanceof int[]) {
                NavType navType2 = NavType.f45917f;
                Intrinsics.m151742h(navType2, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType2;
            }
            if (value instanceof Long) {
                NavType navType3 = NavType.f45919h;
                Intrinsics.m151742h(navType3, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType3;
            }
            if (value instanceof long[]) {
                NavType navType4 = NavType.f45920i;
                Intrinsics.m151742h(navType4, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType4;
            }
            if (value instanceof Float) {
                NavType navType5 = NavType.f45922k;
                Intrinsics.m151742h(navType5, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType5;
            }
            if (value instanceof float[]) {
                NavType navType6 = NavType.f45923l;
                Intrinsics.m151742h(navType6, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType6;
            }
            if (value instanceof Boolean) {
                NavType navType7 = NavType.f45925n;
                Intrinsics.m151742h(navType7, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType7;
            }
            if (value instanceof boolean[]) {
                NavType navType8 = NavType.f45926o;
                Intrinsics.m151742h(navType8, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType8;
            }
            if ((value instanceof String) || value == null) {
                NavType navType9 = NavType.f45928q;
                Intrinsics.m151742h(navType9, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType9;
            }
            if ((value instanceof Object[]) && (((Object[]) value) instanceof String[])) {
                NavType navType10 = NavType.f45929r;
                Intrinsics.m151742h(navType10, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return navType10;
            }
            if (value.getClass().isArray()) {
                Class<?> componentType2 = value.getClass().getComponentType();
                Intrinsics.m151741g(componentType2);
                if (Parcelable.class.isAssignableFrom(componentType2)) {
                    Class<?> componentType3 = value.getClass().getComponentType();
                    Intrinsics.m151742h(componentType3, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                    serializableType = new ParcelableArrayType(componentType3);
                } else if (value.getClass().isArray()) {
                    componentType = value.getClass().getComponentType();
                    Intrinsics.m151741g(componentType);
                    if (Serializable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType4 = value.getClass().getComponentType();
                        Intrinsics.m151742h(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                        serializableType = new SerializableArrayType(componentType4);
                    } else if (value instanceof Parcelable) {
                        serializableType = new ParcelableType(value.getClass());
                    } else if (value instanceof Enum) {
                        serializableType = new EnumType(value.getClass());
                    } else {
                        if (value instanceof Serializable) {
                            throw new IllegalArgumentException("Object of type " + value.getClass().getName() + " is not supported for navigation arguments.");
                        }
                        serializableType = new SerializableType(value.getClass());
                    }
                } else if (value instanceof Parcelable) {
                    serializableType = new ParcelableType(value.getClass());
                } else if (value instanceof Enum) {
                    serializableType = new EnumType(value.getClass());
                } else {
                    if (value instanceof Serializable) {
                        throw new IllegalArgumentException("Object of type " + value.getClass().getName() + " is not supported for navigation arguments.");
                    }
                    serializableType = new SerializableType(value.getClass());
                }
            } else if (value.getClass().isArray()) {
                componentType = value.getClass().getComponentType();
                Intrinsics.m151741g(componentType);
                if (Serializable.class.isAssignableFrom(componentType)) {
                    Class<?> componentType5 = value.getClass().getComponentType();
                    Intrinsics.m151742h(componentType5, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                    serializableType = new SerializableArrayType(componentType5);
                } else if (value instanceof Parcelable) {
                    serializableType = new ParcelableType(value.getClass());
                } else if (value instanceof Enum) {
                    serializableType = new EnumType(value.getClass());
                } else {
                    if (value instanceof Serializable) {
                        throw new IllegalArgumentException("Object of type " + value.getClass().getName() + " is not supported for navigation arguments.");
                    }
                    serializableType = new SerializableType(value.getClass());
                }
            } else if (value instanceof Parcelable) {
                serializableType = new ParcelableType(value.getClass());
            } else if (value instanceof Enum) {
                serializableType = new EnumType(value.getClass());
            } else {
                if (value instanceof Serializable) {
                    throw new IllegalArgumentException("Object of type " + value.getClass().getName() + " is not supported for navigation arguments.");
                }
                serializableType = new SerializableType(value.getClass());
            }
            return serializableType;
        }

        /* JADX INFO: renamed from: d */
        public final NavType m38868d(Class clazz, boolean isArray) {
            Intrinsics.m151744j(clazz, "clazz");
            if (Parcelable.class.isAssignableFrom(clazz)) {
                return isArray ? new ParcelableArrayType(clazz) : new ParcelableType(clazz);
            }
            if (Enum.class.isAssignableFrom(clazz) && !isArray) {
                return new EnumType(clazz);
            }
            if (Serializable.class.isAssignableFrom(clazz)) {
                return isArray ? new SerializableArrayType(clazz) : new SerializableType(clazz);
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\f\b\u0001\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00028\u00012\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Landroidx/navigation/NavType$EnumType;", "", "D", "Landroidx/navigation/NavType$SerializableType;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "", "value", C13832nb.f102296q, "(Ljava/lang/String;)Ljava/lang/Enum;", "u", "Ljava/lang/Class;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "name", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class EnumType<D extends Enum<?>> extends SerializableType<D> {

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        private final Class type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EnumType(Class type) {
            super(false, type);
            Intrinsics.m151744j(type, "type");
            if (type.isEnum()) {
                this.type = type;
                return;
            }
            throw new IllegalArgumentException((type + " is not an Enum type.").toString());
        }

        @Override // androidx.navigation.NavType.SerializableType, androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            String name = this.type.getName();
            Intrinsics.m151743i(name, "type.name");
            return name;
        }

        @Override // androidx.navigation.NavType.SerializableType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Enum mo38958l(String value) {
            Object obj;
            Intrinsics.m151744j(value, "value");
            Object[] enumConstants = this.type.getEnumConstants();
            Intrinsics.m151743i(enumConstants, "type.enumConstants");
            int length = enumConstants.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    obj = null;
                    break;
                }
                obj = enumConstants[i3];
                if (StringsKt.m157954A(((Enum) obj).name(), value, true)) {
                    break;
                }
                i3++;
            }
            Enum r3 = (Enum) obj;
            if (r3 != null) {
                return r3;
            }
            throw new IllegalArgumentException("Enum value " + value + " not found for type " + this.type.getName() + '.');
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001d\u001a\u00020\u00172\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Landroidx/navigation/NavType$ParcelableArrayType;", "Landroid/os/Parcelable;", "D", "Landroidx/navigation/NavType;", "", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "bundle", "", C14170v8.h.f104159W, "value", "", "m", "(Landroid/os/Bundle;Ljava/lang/String;[Landroid/os/Parcelable;)V", CampaignEx.JSON_KEY_AD_K, "(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Parcelable;", "l", "(Ljava/lang/String;)[Landroid/os/Parcelable;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", C13832nb.f102296q, "([Landroid/os/Parcelable;[Landroid/os/Parcelable;)Z", "t", "Ljava/lang/Class;", "arrayType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "name", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class ParcelableArrayType<D extends Parcelable> extends NavType<D[]> {

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private final Class arrayType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParcelableArrayType(Class type) {
            super(true);
            Intrinsics.m151744j(type, "type");
            if (!Parcelable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Parcelable.").toString());
            }
            try {
                Class<?> cls = Class.forName("[L" + type.getName() + ';');
                Intrinsics.m151742h(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.ParcelableArrayType>>");
                this.arrayType = cls;
            } catch (ClassNotFoundException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            String name = this.arrayType.getName();
            Intrinsics.m151743i(name, "arrayType.name");
            return name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || !Intrinsics.m151739e(ParcelableArrayType.class, other.getClass())) {
                return false;
            }
            return Intrinsics.m151739e(this.arrayType, ((ParcelableArrayType) other).arrayType);
        }

        public int hashCode() {
            return this.arrayType.hashCode();
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Parcelable[] mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (Parcelable[]) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Parcelable[] mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, Parcelable[] value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            this.arrayType.cast(value);
            bundle.putParcelableArray(key, value);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(Parcelable[] value, Parcelable[] other) {
            return ArraysKt.m150843c(value, other);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u000f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Landroidx/navigation/NavType$ParcelableType;", "D", "Landroidx/navigation/NavType;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "bundle", "", C14170v8.h.f104159W, "value", "", "h", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V", "a", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "t", "Ljava/lang/Class;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "name", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class ParcelableType<D> extends NavType<D> {

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private final Class type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParcelableType(Class type) {
            super(true);
            Intrinsics.m151744j(type, "type");
            if (Parcelable.class.isAssignableFrom(type) || Serializable.class.isAssignableFrom(type)) {
                this.type = type;
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Parcelable or Serializable.").toString());
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: a */
        public Object mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            String name = this.type.getName();
            Intrinsics.m151743i(name, "type.name");
            return name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || !Intrinsics.m151739e(ParcelableType.class, other.getClass())) {
                return false;
            }
            return Intrinsics.m151739e(this.type, ((ParcelableType) other).type);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: f */
        public Object mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: h */
        public void mo38862h(Bundle bundle, String key, Object value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            this.type.cast(value);
            if (value == null || (value instanceof Parcelable)) {
                bundle.putParcelable(key, (Parcelable) value);
            } else if (value instanceof Serializable) {
                bundle.putSerializable(key, (Serializable) value);
            }
        }

        public int hashCode() {
            return this.type.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001d\u001a\u00020\u00172\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Landroidx/navigation/NavType$SerializableArrayType;", "Ljava/io/Serializable;", "D", "Landroidx/navigation/NavType;", "", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "bundle", "", C14170v8.h.f104159W, "value", "", "m", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/io/Serializable;)V", CampaignEx.JSON_KEY_AD_K, "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/io/Serializable;", "l", "(Ljava/lang/String;)[Ljava/io/Serializable;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", C13832nb.f102296q, "([Ljava/io/Serializable;[Ljava/io/Serializable;)Z", "t", "Ljava/lang/Class;", "arrayType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "name", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class SerializableArrayType<D extends Serializable> extends NavType<D[]> {

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private final Class arrayType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SerializableArrayType(Class type) {
            super(true);
            Intrinsics.m151744j(type, "type");
            if (!Serializable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
            }
            try {
                Class<?> cls = Class.forName("[L" + type.getName() + ';');
                Intrinsics.m151742h(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.SerializableArrayType>>");
                this.arrayType = cls;
            } catch (ClassNotFoundException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            String name = this.arrayType.getName();
            Intrinsics.m151743i(name, "arrayType.name");
            return name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || !Intrinsics.m151739e(SerializableArrayType.class, other.getClass())) {
                return false;
            }
            return Intrinsics.m151739e(this.arrayType, ((SerializableArrayType) other).arrayType);
        }

        public int hashCode() {
            return this.arrayType.hashCode();
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Serializable[] mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (Serializable[]) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Serializable[] mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, Serializable[] value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            this.arrayType.cast(value);
            bundle.putSerializable(key, value);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(Serializable[] value, Serializable[] other) {
            return ArraysKt.m150843c(value, other);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001f\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Landroidx/navigation/NavType$SerializableType;", "Ljava/io/Serializable;", "D", "Landroidx/navigation/NavType;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "", "nullableAllowed", "(ZLjava/lang/Class;)V", "Landroid/os/Bundle;", "bundle", "", C14170v8.h.f104159W, "value", "", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/io/Serializable;)V", CampaignEx.JSON_KEY_AD_K, "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "l", "(Ljava/lang/String;)Ljava/io/Serializable;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "t", "Ljava/lang/Class;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "name", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static class SerializableType<D extends Serializable> extends NavType<D> {

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private final Class type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SerializableType(Class type) {
            super(true);
            Intrinsics.m151744j(type, "type");
            if (!Serializable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
            }
            if (!type.isEnum()) {
                this.type = type;
                return;
            }
            throw new IllegalArgumentException((type + " is an Enum. You should use EnumType instead.").toString());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SerializableType(boolean z2, Class type) {
            super(z2);
            Intrinsics.m151744j(type, "type");
            if (Serializable.class.isAssignableFrom(type)) {
                this.type = type;
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            String name = this.type.getName();
            Intrinsics.m151743i(name, "type.name");
            return name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof SerializableType) {
                return Intrinsics.m151739e(this.type, ((SerializableType) other).type);
            }
            return false;
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Serializable mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (Serializable) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l */
        public Serializable mo38958l(String value) {
            Intrinsics.m151744j(value, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, Serializable value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(value, "value");
            this.type.cast(value);
            bundle.putSerializable(key, value);
        }
    }

    public NavType(boolean z2) {
        this.isNullableAllowed = z2;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo38855a(Bundle bundle, String key);

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsNullableAllowed() {
        return this.isNullableAllowed;
    }

    /* JADX INFO: renamed from: d */
    public final Object m38858d(Bundle bundle, String key, String value) {
        Intrinsics.m151744j(bundle, "bundle");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        Object objMo38958l = mo38958l(value);
        mo38862h(bundle, key, objMo38958l);
        return objMo38958l;
    }

    /* JADX INFO: renamed from: e */
    public final Object m38859e(Bundle bundle, String key, String value, Object previousValue) {
        Intrinsics.m151744j(bundle, "bundle");
        Intrinsics.m151744j(key, "key");
        if (!bundle.containsKey(key)) {
            throw new IllegalArgumentException("There is no previous value in this bundle.");
        }
        if (value == null) {
            return previousValue;
        }
        Object objMo38861g = mo38861g(value, previousValue);
        mo38862h(bundle, key, objMo38861g);
        return objMo38861g;
    }

    /* JADX INFO: renamed from: f */
    public abstract Object mo38958l(String value);

    /* JADX INFO: renamed from: g */
    public Object mo38861g(String value, Object previousValue) {
        Intrinsics.m151744j(value, "value");
        return mo38958l(value);
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo38862h(Bundle bundle, String key, Object value);

    /* JADX INFO: renamed from: i */
    public String mo38863i(Object value) {
        return String.valueOf(value);
    }

    /* JADX INFO: renamed from: j */
    public boolean mo38864j(Object value, Object other) {
        return Intrinsics.m151739e(value, other);
    }

    public String toString() {
        return getName();
    }
}
