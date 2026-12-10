package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class HeartBeatInfoStorage {

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f90986a;

    public HeartBeatInfoStorage(Context context, String str) {
        this.f90986a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m85049a() {
        try {
            long j3 = this.f90986a.getLong("fire-count", 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.f90986a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f90986a.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.f90986a.edit().putStringSet(key, hashSet).putLong("fire-count", j3 - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private synchronized String m85050d(long j3) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Date(j3).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j3));
    }

    /* JADX INFO: renamed from: e */
    private synchronized String m85051e(String str) {
        for (Map.Entry<String, ?> entry : this.f90986a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private synchronized void m85052h(String str) {
        try {
            String strM85051e = m85051e(str);
            if (strM85051e == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f90986a.getStringSet(strM85051e, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f90986a.edit().remove(strM85051e).commit();
            } else {
                this.f90986a.edit().putStringSet(strM85051e, hashSet).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    private synchronized void m85053m(String str, String str2) {
        m85052h(str2);
        HashSet hashSet = new HashSet(this.f90986a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f90986a.edit().putStringSet(str, hashSet).commit();
    }

    /* JADX INFO: renamed from: b */
    synchronized void m85054b() {
        try {
            SharedPreferences.Editor editorEdit = this.f90986a.edit();
            int i3 = 0;
            for (Map.Entry<String, ?> entry : this.f90986a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String strM85050d = m85050d(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(strM85050d)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(strM85050d);
                        i3++;
                        editorEdit.putStringSet(key, hashSet);
                    } else {
                        editorEdit.remove(key);
                    }
                }
            }
            if (i3 == 0) {
                editorEdit.remove("fire-count");
            } else {
                editorEdit.putLong("fire-count", i3);
            }
            editorEdit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    synchronized List m85055c() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f90986a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(m85050d(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(HeartBeatResult.m85062a(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            m85061l(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    synchronized boolean m85056f(long j3, long j4) {
        return m85050d(j3).equals(m85050d(j4));
    }

    /* JADX INFO: renamed from: g */
    synchronized void m85057g() {
        String strM85050d = m85050d(System.currentTimeMillis());
        this.f90986a.edit().putString("last-used-date", strM85050d).commit();
        m85052h(strM85050d);
    }

    /* JADX INFO: renamed from: i */
    synchronized boolean m85058i(long j3) {
        return m85059j("fire-global", j3);
    }

    /* JADX INFO: renamed from: j */
    synchronized boolean m85059j(String str, long j3) {
        if (!this.f90986a.contains(str)) {
            this.f90986a.edit().putLong(str, j3).commit();
            return true;
        }
        if (m85056f(this.f90986a.getLong(str, -1L), j3)) {
            return false;
        }
        this.f90986a.edit().putLong(str, j3).commit();
        return true;
    }

    /* JADX INFO: renamed from: k */
    synchronized void m85060k(long j3, String str) {
        String strM85050d = m85050d(j3);
        if (this.f90986a.getString("last-used-date", "").equals(strM85050d)) {
            String strM85051e = m85051e(strM85050d);
            if (strM85051e == null) {
                return;
            }
            if (strM85051e.equals(str)) {
                return;
            }
            m85053m(str, strM85050d);
            return;
        }
        long j4 = this.f90986a.getLong("fire-count", 0L);
        if (j4 + 1 == 30) {
            m85049a();
            j4 = this.f90986a.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f90986a.getStringSet(str, new HashSet()));
        hashSet.add(strM85050d);
        this.f90986a.edit().putStringSet(str, hashSet).putLong("fire-count", j4 + 1).putString("last-used-date", strM85050d).commit();
    }

    /* JADX INFO: renamed from: l */
    synchronized void m85061l(long j3) {
        this.f90986a.edit().putLong("fire-global", j3).commit();
    }
}
