package androidx.p507navigation.serialization;

import android.net.Uri;
import android.os.Bundle;
import androidx.p507navigation.CollectionNavType;
import androidx.p507navigation.NavType;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002'(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0010\u0010\tR\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\f\u0010\tR\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u0012\u0010\tR\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0017\u0010\tR\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u001a\u0010\tR'\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001c0\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b\u001e\u0010\tR'\u0010#\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010 0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\"\u0010\tR\u001f\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b\u0006\u0010\t¨\u0006)"}, m150671d2 = {"Landroidx/navigation/serialization/InternalNavType;", "", "<init>", "()V", "Landroidx/navigation/NavType;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/navigation/NavType;", "f", "()Landroidx/navigation/NavType;", "IntNullableType", "", "c", "a", "BoolNullableType", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "DoubleType", "e", "DoubleNullableType", "", "FloatNullableType", "", "g", "LongNullableType", "", "h", "StringNonNullableType", "", "i", "getStringNullableArrayType", "StringNullableArrayType", "", "j", "getStringNullableListType", "StringNullableListType", "", CampaignEx.JSON_KEY_AD_K, "DoubleArrayType", "EnumNullableType", "SerializableNullableType", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class InternalNavType {

    /* JADX INFO: renamed from: a */
    public static final InternalNavType f46067a = new InternalNavType();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final NavType IntNullableType = new NavType<Integer>() { // from class: androidx.navigation.serialization.InternalNavType$IntNullableType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "integer_nullable";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Object obj = bundle.get(key);
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(value, "null")) {
                return null;
            }
            return (Integer) NavType.f45915d.mo39096l(value);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, Integer value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            if (value == null) {
                bundle.putSerializable(key, null);
            } else {
                NavType.f45915d.mo38862h(bundle, key, value);
            }
        }
    };

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final NavType BoolNullableType = new NavType<Boolean>() { // from class: androidx.navigation.serialization.InternalNavType$BoolNullableType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "boolean_nullable";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Boolean mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Object obj = bundle.get(key);
            if (obj instanceof Boolean) {
                return (Boolean) obj;
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Boolean mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(value, "null")) {
                return null;
            }
            return (Boolean) NavType.f45925n.mo39096l(value);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, Boolean value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            if (value == null) {
                bundle.putSerializable(key, null);
            } else {
                NavType.f45925n.mo38862h(bundle, key, value);
            }
        }
    };

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final NavType DoubleType = new NavType<Double>() { // from class: androidx.navigation.serialization.InternalNavType$DoubleType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "double";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ void mo38862h(Bundle bundle, String str, Object obj) {
            m39095m(bundle, str, ((Number) obj).doubleValue());
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Double mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Object obj = bundle.get(key);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Double");
            return (Double) obj;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Double mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            return Double.valueOf(Double.parseDouble(value));
        }

        /* JADX INFO: renamed from: m */
        public void m39095m(Bundle bundle, String key, double value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putDouble(key, value);
        }
    };

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final NavType DoubleNullableType = new NavType<Double>() { // from class: androidx.navigation.serialization.InternalNavType$DoubleNullableType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "double_nullable";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Double mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Object obj = bundle.get(key);
            if (obj instanceof Double) {
                return (Double) obj;
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Double mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(value, "null")) {
                return null;
            }
            return (Double) InternalNavType.f46067a.m39075d().mo39096l(value);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, Double value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            if (value == null) {
                bundle.putSerializable(key, null);
            } else {
                InternalNavType.f46067a.m39075d().mo38862h(bundle, key, value);
            }
        }
    };

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final NavType FloatNullableType = new NavType<Float>() { // from class: androidx.navigation.serialization.InternalNavType$FloatNullableType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "float_nullable";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Float mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Object obj = bundle.get(key);
            if (obj instanceof Float) {
                return (Float) obj;
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Float mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(value, "null")) {
                return null;
            }
            return (Float) NavType.f45922k.mo39096l(value);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, Float value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            if (value == null) {
                bundle.putSerializable(key, null);
            } else {
                NavType.f45922k.mo38862h(bundle, key, value);
            }
        }
    };

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final NavType LongNullableType = new NavType<Long>() { // from class: androidx.navigation.serialization.InternalNavType$LongNullableType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "long_nullable";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Long mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Object obj = bundle.get(key);
            if (obj instanceof Long) {
                return (Long) obj;
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Long mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(value, "null")) {
                return null;
            }
            return (Long) NavType.f45919h.mo39096l(value);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, Long value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            if (value == null) {
                bundle.putSerializable(key, null);
            } else {
                NavType.f45919h.mo38862h(bundle, key, value);
            }
        }
    };

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final NavType StringNonNullableType = new NavType<String>() { // from class: androidx.navigation.serialization.InternalNavType$StringNonNullableType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "string_non_nullable";
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public String mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            String string = bundle.getString(key);
            return string == null ? "null" : string;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public String mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            return value;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, String value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(value, "value");
            bundle.putString(key, value);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public String mo38863i(String value) {
            Intrinsics.m151744j(value, "value");
            String strEncode = Uri.encode(value);
            Intrinsics.m151743i(strEncode, "encode(value)");
            return strEncode;
        }
    };

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final NavType StringNullableArrayType = new CollectionNavType<String[]>() { // from class: androidx.navigation.serialization.InternalNavType$StringNullableArrayType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "string_nullable[]";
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

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public String[] mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            return new String[]{NavType.f45928q.mo39096l(value)};
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public String[] mo38861g(String value, String[] previousValue) {
            String[] strArr;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (strArr = (String[]) ArraysKt.m150857L(previousValue, mo39096l(value))) == null) ? mo39096l(value) : strArr;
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

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final NavType StringNullableListType = new CollectionNavType<List<? extends String>>() { // from class: androidx.navigation.serialization.InternalNavType$StringNullableListType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "List<String?>";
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
        public List mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            return CollectionsKt.m151033e(NavType.f45928q.mo39096l(value));
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public List mo38861g(String value, List previousValue) {
            List listT0;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (listT0 = CollectionsKt.m151106T0(previousValue, mo39096l(value))) == null) ? mo39096l(value) : listT0;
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

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final NavType DoubleArrayType = new CollectionNavType<double[]>() { // from class: androidx.navigation.serialization.InternalNavType$DoubleArrayType$1
        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "double[]";
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public double[] mo38528k() {
            return new double[0];
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public double[] mo38855a(Bundle bundle, String key) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            return (double[]) bundle.get(key);
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public double[] mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            return new double[]{((Number) InternalNavType.f46067a.m39075d().mo39096l(value)).doubleValue()};
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public double[] mo38861g(String value, double[] previousValue) {
            double[] dArrE;
            Intrinsics.m151744j(value, "value");
            return (previousValue == null || (dArrE = ArraysKt.m150850E(previousValue, mo39096l(value))) == null) ? mo39096l(value) : dArrE;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, double[] value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putDoubleArray(key, value);
        }

        @Override // androidx.p507navigation.CollectionNavType
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List mo38529l(double[] value) {
            List listU1;
            if (value == null || (listU1 = ArraysKt.m151005u1(value)) == null) {
                return CollectionsKt.m151042n();
            }
            List list = listU1;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).doubleValue()));
            }
            return arrayList;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo38864j(double[] value, double[] other) {
            return ArraysKt.m150843c(value != null ? ArraysKt.m150865T(value) : null, other != null ? ArraysKt.m150865T(other) : null);
        }
    };

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0002\b\u0003\u0018\u00010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Landroidx/navigation/serialization/InternalNavType$EnumNullableType;", "", "D", "Landroidx/navigation/serialization/InternalNavType$SerializableNullableType;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "", "value", C13832nb.f102296q, "(Ljava/lang/String;)Ljava/lang/Enum;", "u", "Ljava/lang/Class;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "name", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class EnumNullableType<D extends Enum<?>> extends SerializableNullableType<D> {

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        private final Class type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EnumNullableType(Class type) {
            super(type);
            Intrinsics.m151744j(type, "type");
            if (type.isEnum()) {
                this.type = type;
                return;
            }
            throw new IllegalArgumentException((type + " is not an Enum type.").toString());
        }

        @Override // androidx.navigation.serialization.InternalNavType.SerializableNullableType, androidx.p507navigation.NavType
        /* JADX INFO: renamed from: b */
        public String getName() {
            String name = this.type.getName();
            Intrinsics.m151743i(name, "type.name");
            return name;
        }

        @Override // androidx.navigation.serialization.InternalNavType.SerializableNullableType
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Enum mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            Enum r2 = null;
            Object obj = null;
            if (!Intrinsics.m151739e(value, "null")) {
                Object[] enumConstants = this.type.getEnumConstants();
                Intrinsics.m151741g(enumConstants);
                for (Object obj2 : enumConstants) {
                    Enum r5 = (Enum) obj2;
                    Intrinsics.m151741g(r5);
                    if (StringsKt.m157954A(r5.name(), value, true)) {
                        obj = obj2;
                        break;
                    }
                }
                r2 = (Enum) obj;
                if (r2 == null) {
                    throw new IllegalArgumentException("Enum value " + value + " not found for type " + this.type.getName() + '.');
                }
            }
            return r2;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m150671d2 = {"Landroidx/navigation/serialization/InternalNavType$SerializableNullableType;", "Ljava/io/Serializable;", "D", "Landroidx/navigation/NavType;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "bundle", "", C14170v8.h.f104159W, "value", "", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/io/Serializable;)V", CampaignEx.JSON_KEY_AD_K, "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "l", "(Ljava/lang/String;)Ljava/io/Serializable;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "t", "Ljava/lang/Class;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "name", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static class SerializableNullableType<D extends Serializable> extends NavType<D> {

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private final Class type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SerializableNullableType(Class type) {
            super(true);
            Intrinsics.m151744j(type, "type");
            this.type = type;
            if (Serializable.class.isAssignableFrom(type)) {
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
            if (other instanceof SerializableNullableType) {
                return Intrinsics.m151739e(this.type, ((SerializableNullableType) other).type);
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
            Object obj = bundle.get(key);
            if (obj instanceof Serializable) {
                return (Serializable) obj;
            }
            return null;
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: l */
        public Serializable mo39096l(String value) {
            Intrinsics.m151744j(value, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        @Override // androidx.p507navigation.NavType
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo38862h(Bundle bundle, String key, Serializable value) {
            Intrinsics.m151744j(bundle, "bundle");
            Intrinsics.m151744j(key, "key");
            bundle.putSerializable(key, (Serializable) this.type.cast(value));
        }
    }

    private InternalNavType() {
    }

    /* JADX INFO: renamed from: a */
    public final NavType m39072a() {
        return BoolNullableType;
    }

    /* JADX INFO: renamed from: b */
    public final NavType m39073b() {
        return DoubleArrayType;
    }

    /* JADX INFO: renamed from: c */
    public final NavType m39074c() {
        return DoubleNullableType;
    }

    /* JADX INFO: renamed from: d */
    public final NavType m39075d() {
        return DoubleType;
    }

    /* JADX INFO: renamed from: e */
    public final NavType m39076e() {
        return FloatNullableType;
    }

    /* JADX INFO: renamed from: f */
    public final NavType m39077f() {
        return IntNullableType;
    }

    /* JADX INFO: renamed from: g */
    public final NavType m39078g() {
        return LongNullableType;
    }

    /* JADX INFO: renamed from: h */
    public final NavType m39079h() {
        return StringNonNullableType;
    }
}
