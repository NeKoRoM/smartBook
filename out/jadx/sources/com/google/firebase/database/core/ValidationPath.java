package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.snapshot.ChildKey;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ValidationPath {

    /* JADX INFO: renamed from: a */
    private final List f90544a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private int f90545b;

    private ValidationPath(Path path) {
        this.f90545b = 0;
        Iterator<ChildKey> it = path.iterator();
        while (it.hasNext()) {
            this.f90544a.add(it.next().m84779b());
        }
        this.f90545b = Math.max(1, this.f90544a.size());
        for (int i3 = 0; i3 < this.f90544a.size(); i3++) {
            this.f90545b += m84419f((CharSequence) this.f90544a.get(i3));
        }
        m84414a();
    }

    /* JADX INFO: renamed from: a */
    private void m84414a() {
        if (this.f90545b > 768) {
            throw new DatabaseException("Data has a key path longer than 768 bytes (" + this.f90545b + ").");
        }
        if (this.f90544a.size() <= 32) {
            return;
        }
        throw new DatabaseException("Path specified exceeds the maximum depth that can be written (32) or object contains a cycle " + m84418e());
    }

    /* JADX INFO: renamed from: b */
    private static String m84415b(String str, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i3 > 0) {
                sb.append(str);
            }
            sb.append((String) list.get(i3));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    private String m84416c() {
        List list = this.f90544a;
        String str = (String) list.remove(list.size() - 1);
        this.f90545b -= m84419f(str);
        if (this.f90544a.size() > 0) {
            this.f90545b--;
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    private void m84417d(String str) {
        if (this.f90544a.size() > 0) {
            this.f90545b++;
        }
        this.f90544a.add(str);
        this.f90545b += m84419f(str);
        m84414a();
    }

    /* JADX INFO: renamed from: e */
    private String m84418e() {
        if (this.f90544a.size() == 0) {
            return "";
        }
        return "in path '" + m84415b(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, this.f90544a) + "'";
    }

    /* JADX INFO: renamed from: f */
    private static int m84419f(CharSequence charSequence) {
        int length = charSequence.length();
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt <= 127) {
                i4++;
            } else if (cCharAt <= 2047) {
                i4 += 2;
            } else if (Character.isHighSurrogate(cCharAt)) {
                i4 += 4;
                i3++;
            } else {
                i4 += 3;
            }
            i3++;
        }
        return i4;
    }

    /* JADX INFO: renamed from: g */
    public static void m84420g(Path path, Object obj) {
        new ValidationPath(path).m84421h(obj);
    }

    /* JADX INFO: renamed from: h */
    private void m84421h(Object obj) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            for (String str : map.keySet()) {
                if (!str.startsWith(".")) {
                    m84417d(str);
                    m84421h(map.get(str));
                    m84416c();
                }
            }
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i3 = 0; i3 < list.size(); i3++) {
                m84417d(Integer.toString(i3));
                m84421h(list.get(i3));
                m84416c();
            }
        }
    }
}
