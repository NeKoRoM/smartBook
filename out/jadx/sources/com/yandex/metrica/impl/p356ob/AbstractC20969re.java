package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.re */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC20969re {

    /* JADX INFO: renamed from: e */
    private static final C21158ye f148570e = new C21158ye("UNDEFINED_", null);

    /* JADX INFO: renamed from: a */
    protected final String f148571a;

    /* JADX INFO: renamed from: b */
    protected final SharedPreferences f148572b;

    /* JADX INFO: renamed from: c */
    private final Map<String, Object> f148573c = new HashMap();

    /* JADX INFO: renamed from: d */
    private boolean f148574d = false;

    public AbstractC20969re(Context context, String str) {
        this.f148571a = str;
        this.f148572b = m132880a(context);
        new C21158ye(f148570e.m133435b(), str);
    }

    /* JADX INFO: renamed from: a */
    private SharedPreferences m132880a(Context context) {
        return C20711i.m132246a(context, mo132805d());
    }

    /* JADX INFO: renamed from: a */
    private void m132881a() {
        SharedPreferences.Editor editorEdit = this.f148572b.edit();
        if (this.f148574d) {
            editorEdit.clear();
            editorEdit.apply();
            return;
        }
        for (Map.Entry<String, Object> entry : this.f148573c.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == this) {
                editorEdit.remove(key);
            } else if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Integer) {
                editorEdit.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value != null) {
                throw new UnsupportedOperationException();
            }
        }
        editorEdit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    protected <T extends AbstractC20969re> T m132882a(String str) {
        synchronized (this) {
            this.f148573c.put(str, this);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    protected <T extends AbstractC20969re> T m132883a(String str, Object obj) {
        synchronized (this) {
            if (obj != null) {
                try {
                    this.f148573c.put(str, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m132884b() {
        synchronized (this) {
            m132881a();
            this.f148573c.clear();
            this.f148574d = false;
        }
    }

    /* JADX INFO: renamed from: c */
    protected String m132885c() {
        return this.f148571a;
    }

    /* JADX INFO: renamed from: d */
    protected abstract String mo132805d();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    protected <T extends AbstractC20969re> T m132886e() {
        synchronized (this) {
            this.f148574d = true;
            this.f148573c.clear();
        }
        return this;
    }
}
