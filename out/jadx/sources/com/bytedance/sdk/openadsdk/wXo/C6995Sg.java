package com.bytedance.sdk.openadsdk.wXo;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.wXo.Sg */
/* JADX INFO: loaded from: classes2.dex */
public class C6995Sg {

    /* JADX INFO: renamed from: Sg */
    private final Context f67615Sg;
    private SharedPreferences YFl;

    /* JADX INFO: renamed from: tN */
    private final String f67616tN;

    public C6995Sg(Context context, String str) {
        this.f67615Sg = context;
        this.f67616tN = str;
    }

    /* JADX INFO: renamed from: Sg */
    private SharedPreferences m60224Sg() {
        Context context;
        SharedPreferences sharedPreferences = this.YFl;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (TextUtils.isEmpty(this.f67616tN) || (context = this.f67615Sg) == null) {
            return null;
        }
        try {
            this.YFl = context.getSharedPreferences(this.f67616tN, 0);
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
        return this.YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public long m60225Sg(String str, long j3) {
        try {
            SharedPreferences sharedPreferencesM60224Sg = m60224Sg();
            if (sharedPreferencesM60224Sg != null && sharedPreferencesM60224Sg.contains(str)) {
                return sharedPreferencesM60224Sg.getLong(str, j3);
            }
            return j3;
        } catch (Throwable th) {
            Log.i("SPUnit", this.f67616tN + th.getMessage());
            return j3;
        }
    }

    public int YFl(String str, int i3) {
        try {
            SharedPreferences sharedPreferencesM60224Sg = m60224Sg();
            if (sharedPreferencesM60224Sg != null && sharedPreferencesM60224Sg.contains(str)) {
                return sharedPreferencesM60224Sg.getInt(str, i3);
            }
            return i3;
        } catch (Throwable th) {
            Log.i("SPUnit", this.f67616tN + th.getMessage());
            return i3;
        }
    }

    public String YFl(String str, String str2) {
        try {
            SharedPreferences sharedPreferencesM60224Sg = m60224Sg();
            if (sharedPreferencesM60224Sg != null && sharedPreferencesM60224Sg.contains(str)) {
                return sharedPreferencesM60224Sg.getString(str, str2);
            }
            return str2;
        } catch (Throwable th) {
            Log.i("SPUnit", this.f67616tN + th.getMessage());
            return str2;
        }
    }

    public void YFl() {
        SharedPreferences sharedPreferencesM60224Sg = m60224Sg();
        if (sharedPreferencesM60224Sg != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM60224Sg.edit();
            editorEdit.clear();
            editorEdit.commit();
        }
    }

    public void YFl(String str, long j3) {
        try {
            SharedPreferences sharedPreferencesM60224Sg = m60224Sg();
            if (sharedPreferencesM60224Sg != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesM60224Sg.edit();
                editorEdit.putLong(str, j3);
                editorEdit.apply();
            }
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
    }

    public void YFl(JSONObject jSONObject) {
        try {
            SharedPreferences sharedPreferencesM60224Sg = m60224Sg();
            if (sharedPreferencesM60224Sg != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesM60224Sg.edit();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        if (!TextUtils.isEmpty(next)) {
                            Object obj = jSONObject.get(next);
                            if (obj instanceof Integer) {
                                editorEdit.putInt(next, ((Integer) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(next, ((Long) obj).longValue());
                            } else if (obj instanceof String) {
                                editorEdit.putString(next, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(next, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(next, ((Float) obj).floatValue());
                            } else if (obj instanceof Double) {
                                Double d3 = (Double) obj;
                                d3.doubleValue();
                                editorEdit.putFloat(next, d3.floatValue());
                            }
                        }
                    } catch (Throwable th) {
                        Log.e("SPUnit", th.getMessage());
                    }
                }
                editorEdit.apply();
            }
        } catch (Throwable th2) {
            Log.e("SPUnit", th2.getMessage());
        }
    }

    public boolean YFl(String str, boolean z2) {
        try {
            SharedPreferences sharedPreferencesM60224Sg = m60224Sg();
            if (sharedPreferencesM60224Sg != null && sharedPreferencesM60224Sg.contains(str)) {
                return sharedPreferencesM60224Sg.getBoolean(str, z2);
            }
            return z2;
        } catch (Throwable th) {
            Log.i("SPUnit", this.f67616tN + th.getMessage());
            return z2;
        }
    }
}
