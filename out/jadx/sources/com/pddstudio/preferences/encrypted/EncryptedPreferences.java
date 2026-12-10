package com.pddstudio.preferences.encrypted;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.json.C14170v8;
import com.scottyab.aescrypt.AESCrypt;
import com.unity3d.services.UnityAdsConstants;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class EncryptedPreferences {

    /* JADX INFO: renamed from: g */
    private static final String f130402g = "EncryptedPreferences";

    /* JADX INFO: renamed from: h */
    private static EncryptedPreferences f130403h;

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f130404a;

    /* JADX INFO: renamed from: b */
    private final String f130405b;

    /* JADX INFO: renamed from: c */
    private final EncryptedEditor f130406c;

    /* JADX INFO: renamed from: d */
    private final Utils f130407d;

    /* JADX INFO: renamed from: e */
    private final boolean f130408e;

    /* JADX INFO: renamed from: f */
    private final List f130409f;

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final Context f130410a;

        /* JADX INFO: renamed from: b */
        private String f130411b;

        /* JADX INFO: renamed from: c */
        private String f130412c;

        /* JADX INFO: renamed from: d */
        private boolean f130413d = false;

        /* JADX INFO: renamed from: e */
        private final List f130414e = new ArrayList();

        public Builder(Context context) {
            this.f130410a = context.getApplicationContext();
        }

        /* JADX INFO: renamed from: f */
        public EncryptedPreferences m119177f() {
            return new EncryptedPreferences(this);
        }

        /* JADX INFO: renamed from: g */
        public Builder m119178g(String str) {
            this.f130411b = str;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public final class EncryptedEditor {

        /* JADX INFO: renamed from: a */
        private final String f130415a;

        /* JADX INFO: renamed from: b */
        private final EncryptedPreferences f130416b;

        /* JADX INFO: renamed from: c */
        private final SharedPreferences.Editor f130417c;

        private EncryptedEditor(EncryptedPreferences encryptedPreferences) {
            this.f130415a = EncryptedEditor.class.getSimpleName();
            this.f130416b = encryptedPreferences;
            this.f130417c = encryptedPreferences.f130404a.edit();
        }

        /* JADX INFO: renamed from: b */
        private SharedPreferences.Editor m119179b() {
            return this.f130417c;
        }

        /* JADX INFO: renamed from: c */
        private String m119180c(String str) {
            String strM119162n = this.f130416b.m119162n(str);
            m119181d("encryptValue() => " + strM119162n);
            return strM119162n;
        }

        /* JADX INFO: renamed from: d */
        private synchronized void m119181d(String str) {
            if (this.f130416b.f130408e) {
                Log.d(this.f130415a, str);
            }
        }

        /* JADX INFO: renamed from: h */
        private void m119182h(String str, String str2) {
            m119181d("putValue() => " + str + " [" + m119180c(str) + "] || " + str2 + " [" + m119180c(str2) + C14170v8.i.f104248e);
            m119179b().putString(m119180c(str), m119180c(str2));
        }

        /* JADX INFO: renamed from: a */
        public void m119183a() {
            m119179b().apply();
        }

        /* JADX INFO: renamed from: e */
        public EncryptedEditor m119184e(String str, boolean z2) {
            m119182h(str, String.valueOf(z2));
            return this;
        }

        /* JADX INFO: renamed from: f */
        public EncryptedEditor m119185f(String str, int i3) {
            m119182h(str, String.valueOf(i3));
            return this;
        }

        /* JADX INFO: renamed from: g */
        public EncryptedEditor m119186g(String str, String str2) {
            m119182h(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public EncryptedEditor m119187i(String str) {
            String strM119180c = m119180c(str);
            if (EncryptedPreferences.this.m119158i(strM119180c)) {
                m119181d("remove() => " + str + " [ " + strM119180c + " ]");
                m119179b().remove(strM119180c);
            }
            return this;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface OnSharedPreferenceChangeListener {
        /* JADX INFO: renamed from: a */
        void m119188a(EncryptedPreferences encryptedPreferences, String str);
    }

    /* JADX INFO: loaded from: classes10.dex */
    private class OnSharedPreferenceChangeListenerImpl implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* JADX INFO: renamed from: a */
        private final OnSharedPreferenceChangeListener f130419a;

        /* JADX INFO: renamed from: b */
        private final EncryptedPreferences f130420b;

        private OnSharedPreferenceChangeListenerImpl(EncryptedPreferences encryptedPreferences, OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            this.f130419a = onSharedPreferenceChangeListener;
            this.f130420b = encryptedPreferences;
        }

        /* JADX INFO: renamed from: a */
        protected OnSharedPreferenceChangeListener m119189a() {
            return this.f130419a;
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (!EncryptedPreferences.this.m119157h(this.f130419a)) {
                EncryptedPreferences.this.m119163t("onSharedPreferenceChanged() : couldn't find listener (" + this.f130419a + ")");
                return;
            }
            EncryptedPreferences.this.m119163t("onSharedPreferenceChanged() : found listener " + this.f130419a);
            OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = this.f130419a;
            EncryptedPreferences encryptedPreferences = this.f130420b;
            onSharedPreferenceChangeListener.m119188a(encryptedPreferences, encryptedPreferences.m119171s().m119190a(str));
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public final class Utils {

        /* JADX INFO: renamed from: a */
        private final EncryptedPreferences f130422a;

        private Utils(EncryptedPreferences encryptedPreferences) {
            this.f130422a = encryptedPreferences;
        }

        /* JADX INFO: renamed from: a */
        public String m119190a(String str) {
            return this.f130422a.m119159j(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private EncryptedPreferences(Builder builder) {
        this.f130404a = TextUtils.isEmpty(builder.f130412c) ? PreferenceManager.getDefaultSharedPreferences(builder.f130410a) : builder.f130410a.getSharedPreferences(builder.f130412c, 0);
        if (TextUtils.isEmpty(builder.f130411b)) {
            throw new RuntimeException("Unable to initialize EncryptedPreferences! Did you forget to set a password using Builder.withEncryptionPassword(encryptionKey) ?");
        }
        this.f130405b = builder.f130411b;
        this.f130406c = new EncryptedEditor(this);
        this.f130407d = new Utils(this);
        this.f130408e = builder.f130410a.getResources().getBoolean(R.bool.f130424a);
        this.f130409f = new ArrayList();
        if (!builder.f130414e.isEmpty()) {
            Iterator it = builder.f130414e.iterator();
            while (it.hasNext()) {
                m119164u((OnSharedPreferenceChangeListener) it.next());
            }
        }
        f130403h = builder.f130413d ? this : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m119157h(OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        for (OnSharedPreferenceChangeListenerImpl onSharedPreferenceChangeListenerImpl : this.f130409f) {
            if (onSharedPreferenceChangeListener.equals(onSharedPreferenceChangeListenerImpl.m119189a())) {
                m119163t("checkListener() : " + onSharedPreferenceChangeListener + " found implementation: " + onSharedPreferenceChangeListenerImpl);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public boolean m119158i(String str) {
        return this.f130404a.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public String m119159j(String str) {
        try {
            return AESCrypt.m119491b(this.f130405b, m119165v(str));
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    private Object m119160k(String str, Object obj, Object obj2) {
        String strM119162n = m119162n(str);
        m119163t("decryptType() => encryptedKey => " + strM119162n);
        if (TextUtils.isEmpty(strM119162n) || !m119158i(strM119162n)) {
            m119163t("unable to encrypt or find key => " + strM119162n);
            return obj2;
        }
        String string = this.f130404a.getString(strM119162n, null);
        m119163t("decryptType() => encryptedValue => " + string);
        if (TextUtils.isEmpty(string)) {
            return obj2;
        }
        String strM119159j = m119159j(string);
        m119163t("decryptType() => orgValue => " + strM119159j);
        if (TextUtils.isEmpty(strM119159j)) {
            return obj2;
        }
        if (obj instanceof String) {
            return strM119159j;
        }
        if (obj instanceof Integer) {
            try {
                return Integer.valueOf(Integer.parseInt(strM119159j));
            } catch (NumberFormatException unused) {
                return obj2;
            }
        }
        if (obj instanceof Long) {
            try {
                return Long.valueOf(Long.parseLong(strM119159j));
            } catch (NumberFormatException unused2) {
                return obj2;
            }
        }
        if (!(obj instanceof Float)) {
            return obj instanceof Boolean ? Boolean.valueOf(Boolean.parseBoolean(strM119159j)) : obj2;
        }
        try {
            return Float.valueOf(Float.parseFloat(strM119159j));
        } catch (NumberFormatException unused3) {
            return obj2;
        }
    }

    /* JADX INFO: renamed from: m */
    private String m119161m(String str) {
        String strReplaceAll = str.replaceAll("\\+", "x0P1Xx").replaceAll(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, "x0P2Xx").replaceAll(C14170v8.i.f104242b, "x0P3Xx");
        m119163t("encodeCharset() : " + str + " => " + strReplaceAll);
        return strReplaceAll;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public String m119162n(String str) {
        try {
            return m119161m(AESCrypt.m119493d(this.f130405b, str));
        } catch (GeneralSecurityException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public synchronized void m119163t(String str) {
        if (this.f130408e) {
            Log.d(f130402g, str);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m119164u(OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (m119157h(onSharedPreferenceChangeListener)) {
            m119163t("registerListener() : " + onSharedPreferenceChangeListener + " is already registered - skip adding.");
            return;
        }
        OnSharedPreferenceChangeListenerImpl onSharedPreferenceChangeListenerImpl = new OnSharedPreferenceChangeListenerImpl(this, onSharedPreferenceChangeListener);
        this.f130404a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListenerImpl);
        this.f130409f.add(onSharedPreferenceChangeListenerImpl);
        m119163t("registerListener() : interface registered: " + onSharedPreferenceChangeListener + " ");
    }

    /* JADX INFO: renamed from: v */
    private String m119165v(String str) {
        String strReplaceAll = str.replaceAll("x0P1Xx", "\\+").replaceAll("x0P2Xx", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH).replaceAll("x0P3Xx", C14170v8.i.f104242b);
        m119163t("removeEncoding() : " + str + " => " + strReplaceAll);
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: l */
    public EncryptedEditor m119166l() {
        return this.f130406c;
    }

    /* JADX INFO: renamed from: o */
    public Set m119167o(boolean z2) {
        if (!z2) {
            return this.f130404a.getAll().keySet();
        }
        HashSet hashSet = new HashSet();
        Iterator<String> it = this.f130404a.getAll().keySet().iterator();
        while (it.hasNext()) {
            hashSet.add(m119159j(it.next()));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: p */
    public boolean m119168p(String str, boolean z2) {
        ((Boolean) m119160k(str, Boolean.valueOf(z2), Boolean.valueOf(z2))).booleanValue();
        return true;
    }

    /* JADX INFO: renamed from: q */
    public int m119169q(String str, int i3) {
        return ((Integer) m119160k(str, 0, Integer.valueOf(i3))).intValue();
    }

    /* JADX INFO: renamed from: r */
    public String m119170r(String str, String str2) {
        return (String) m119160k(str, "", str2);
    }

    /* JADX INFO: renamed from: s */
    public Utils m119171s() {
        return this.f130407d;
    }
}
