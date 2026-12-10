package com.google.firebase.database.core.utilities;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
public class Validation {

    /* JADX INFO: renamed from: a */
    private static final Pattern f90662a = Pattern.compile("[\\[\\]\\.#$]");

    /* JADX INFO: renamed from: b */
    private static final Pattern f90663b = Pattern.compile("[\\[\\]\\.#\\$\\/\\u0000-\\u001F\\u007F]");

    /* JADX INFO: renamed from: a */
    private static boolean m84594a(String str) {
        return !f90662a.matcher(str).find();
    }

    /* JADX INFO: renamed from: b */
    private static boolean m84595b(String str) {
        return str != null && str.length() > 0 && (str.equals(".value") || str.equals(".priority") || !(str.startsWith(".") || f90663b.matcher(str).find()));
    }

    /* JADX INFO: renamed from: c */
    private static boolean m84596c(Path path) {
        ChildKey childKeyM84192n = path.m84192n();
        return childKeyM84192n == null || !childKeyM84192n.m84779b().startsWith(".");
    }

    /* JADX INFO: renamed from: d */
    private static void m84597d(double d3) {
        if (Double.isInfinite(d3) || Double.isNaN(d3)) {
            throw new DatabaseException("Invalid value: Value cannot be NaN, Inf or -Inf.");
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m84598e(String str) {
        if (m84594a(str)) {
            return;
        }
        throw new DatabaseException("Invalid Firebase Database path: " + str + ". Firebase Database paths must not contain '.', '#', '$', '[', or ']'");
    }

    /* JADX INFO: renamed from: f */
    public static void m84599f(String str) {
        if (str.startsWith(".info")) {
            m84598e(str.substring(5));
        } else if (str.startsWith("/.info")) {
            m84598e(str.substring(6));
        } else {
            m84598e(str);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m84600g(String str) {
        if (m84595b(str)) {
            return;
        }
        throw new DatabaseException("Invalid key: " + str + ". Keys must not contain '/', '.', '#', '$', '[', or ']'");
    }

    /* JADX INFO: renamed from: h */
    public static void m84601h(Object obj) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.containsKey(".sv")) {
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                m84600g((String) entry.getKey());
                m84601h(entry.getValue());
            }
            return;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m84601h(it.next());
            }
        } else if ((obj instanceof Double) || (obj instanceof Float)) {
            m84597d(((Double) obj).doubleValue());
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m84602i(Path path) {
        if (m84596c(path)) {
            return;
        }
        throw new DatabaseException("Invalid write location: " + path.toString());
    }
}
