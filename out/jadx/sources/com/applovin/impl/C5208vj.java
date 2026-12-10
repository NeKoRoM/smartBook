package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.vj */
/* JADX INFO: loaded from: classes14.dex */
public final class C5208vj {

    /* JADX INFO: renamed from: b */
    private static C5018j f59851b;

    /* JADX INFO: renamed from: c */
    private static SharedPreferences f59852c;

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f59853a;

    public C5208vj(C5018j c5018j) {
        this.f59853a = C5018j.m51984m().getSharedPreferences("com.applovin.sdk.preferences." + c5018j.m52043a0(), 0);
        f59851b = c5018j;
    }

    /* JADX INFO: renamed from: a */
    private static SharedPreferences m53194a(Context context) {
        if (f59852c == null) {
            f59852c = context.getSharedPreferences("com.applovin.sdk.shared", 0);
        }
        return f59852c;
    }

    /* JADX INFO: renamed from: a */
    public static Object m53195a(C5171uj c5171uj, Object obj, Context context) {
        return m53197a(c5171uj.m53005a(), obj, c5171uj.m53006b(), m53194a(context));
    }

    /* JADX INFO: renamed from: a */
    public static Object m53196a(C5171uj c5171uj, Object obj, SharedPreferences sharedPreferences, boolean z2) {
        return m53198a(c5171uj.m53005a(), obj, c5171uj.m53006b(), sharedPreferences, z2);
    }

    /* JADX INFO: renamed from: a */
    public static Object m53197a(String str, Object obj, Class cls, SharedPreferences sharedPreferences) {
        return m53198a(str, obj, cls, sharedPreferences, true);
    }

    /* JADX INFO: renamed from: a */
    public static Object m53198a(String str, Object obj, Class cls, SharedPreferences sharedPreferences, boolean z2) {
        Object stringSet;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            if (!sharedPreferences.contains(str)) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                return obj;
            }
            if (Boolean.class.equals(cls)) {
                stringSet = obj != null ? Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue())) : Boolean.valueOf(sharedPreferences.getBoolean(str, false));
            } else if (Float.class.equals(cls)) {
                stringSet = obj != null ? Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue())) : Float.valueOf(sharedPreferences.getFloat(str, 0.0f));
            } else if (Integer.class.equals(cls)) {
                if (obj != null) {
                    stringSet = Integer.valueOf(sharedPreferences.getInt(str, obj.getClass().equals(Long.class) ? ((Long) obj).intValue() : ((Integer) obj).intValue()));
                } else {
                    stringSet = Integer.valueOf(sharedPreferences.getInt(str, 0));
                }
            } else if (Long.class.equals(cls)) {
                if (obj != null) {
                    stringSet = Long.valueOf(sharedPreferences.getLong(str, obj.getClass().equals(Integer.class) ? ((Integer) obj).longValue() : ((Long) obj).longValue()));
                } else {
                    stringSet = Long.valueOf(sharedPreferences.getLong(str, 0L));
                }
            } else if (Double.class.equals(cls)) {
                stringSet = obj != null ? Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong(str, Double.doubleToRawLongBits(((Double) obj).doubleValue())))) : Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong(str, 0L)));
            } else if (String.class.equals(cls)) {
                stringSet = sharedPreferences.getString(str, (String) obj);
            } else {
                stringSet = Set.class.isAssignableFrom(cls) ? sharedPreferences.getStringSet(str, (Set) obj) : obj;
            }
            if (stringSet == null) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                return obj;
            }
            Object objCast = cls.cast(stringSet);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return objCast;
        } catch (Throwable th) {
            if (z2) {
                try {
                    C5030n.m52220c("SharedPreferencesManager", "Error getting value for key: " + str, th);
                } finally {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                }
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m53199a(final SharedPreferences.Editor editor) {
        try {
            if (AbstractC5325yp.m54279h()) {
                C5018j c5018j = f59851b;
                if (c5018j == null || c5018j.m52066i0() == null) {
                    editor.apply();
                } else {
                    C5137tm c5137tmM52066i0 = f59851b.m52066i0();
                    C5018j c5018j2 = f59851b;
                    Objects.requireNonNull(editor);
                    c5137tmM52066i0.m52699a((AbstractRunnableC5321yl) new C4516jn(c5018j2, true, "commitSharedPreferencesChanges", new Runnable() { // from class: com.applovin.impl.s70
                        @Override // java.lang.Runnable
                        public final void run() {
                            editor.commit();
                        }
                    }), C5137tm.b.OTHER);
                }
            } else {
                editor.commit();
            }
        } catch (Throwable th) {
            C5030n.m52220c("SharedPreferencesManager", "Unable to apply changes", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m53200a(String str, Object obj, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        boolean z2 = editor != null;
        if (!z2) {
            editor = sharedPreferences.edit();
        }
        if (obj == null) {
            editor.remove(str);
        } else if (obj instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editor.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof Double) {
            editor.putLong(str, Double.doubleToRawLongBits(((Double) obj).doubleValue()));
        } else if (obj instanceof String) {
            editor.putString(str, (String) obj);
        } else {
            if (!(obj instanceof Set)) {
                C5030n.m52223h("SharedPreferencesManager", "Unable to put default value of invalid type: " + obj);
                return;
            }
            editor.putStringSet(str, (Set) obj);
        }
        if (z2) {
            return;
        }
        m53199a(editor);
    }

    /* JADX INFO: renamed from: b */
    public static void m53201b(C5171uj c5171uj, Object obj, Context context) {
        m53200a(c5171uj.m53005a(), obj, m53194a(context), (SharedPreferences.Editor) null);
    }

    /* JADX INFO: renamed from: a */
    public Object m53202a(C5171uj c5171uj) {
        Object objM53203a = m53203a(c5171uj, null);
        m53208b(c5171uj);
        return objM53203a;
    }

    /* JADX INFO: renamed from: a */
    public Object m53203a(C5171uj c5171uj, Object obj) {
        return m53204a(c5171uj, obj, this.f59853a);
    }

    /* JADX INFO: renamed from: a */
    public Object m53204a(C5171uj c5171uj, Object obj, SharedPreferences sharedPreferences) {
        return m53197a(c5171uj.m53005a(), obj, c5171uj.m53006b(), sharedPreferences);
    }

    /* JADX INFO: renamed from: a */
    public void m53205a(SharedPreferences sharedPreferences) {
        m53199a(sharedPreferences.edit().clear());
    }

    /* JADX INFO: renamed from: a */
    public void m53206a(String str, Object obj, SharedPreferences.Editor editor) {
        m53200a(str, obj, (SharedPreferences) null, editor);
    }

    /* JADX INFO: renamed from: a */
    public void m53207a(String str, Object obj, SharedPreferences sharedPreferences) {
        m53200a(str, obj, sharedPreferences, (SharedPreferences.Editor) null);
    }

    /* JADX INFO: renamed from: b */
    public void m53208b(C5171uj c5171uj) {
        m53199a(this.f59853a.edit().remove(c5171uj.m53005a()));
    }

    /* JADX INFO: renamed from: b */
    public void m53209b(C5171uj c5171uj, Object obj) {
        m53210b(c5171uj, obj, this.f59853a);
    }

    /* JADX INFO: renamed from: b */
    public void m53210b(C5171uj c5171uj, Object obj, SharedPreferences sharedPreferences) {
        m53207a(c5171uj.m53005a(), obj, sharedPreferences);
    }
}
