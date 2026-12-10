package com.google.firebase.database;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import ru.yoomoney.sdk.auth.YooMoneyAuth;

/* JADX INFO: loaded from: classes12.dex */
public class DatabaseError {

    /* JADX INFO: renamed from: d */
    private static final Map f89938d;

    /* JADX INFO: renamed from: e */
    private static final Map f89939e;

    /* JADX INFO: renamed from: a */
    private final int f89940a;

    /* JADX INFO: renamed from: b */
    private final String f89941b;

    /* JADX INFO: renamed from: c */
    private final String f89942c;

    static {
        HashMap map = new HashMap();
        f89938d = map;
        map.put(-1, "The transaction needs to be run again with current data");
        map.put(-2, "The server indicated that this operation failed");
        map.put(-3, "This client does not have permission to perform this operation");
        map.put(-4, "The operation had to be aborted due to a network disconnect");
        map.put(-6, "The supplied auth token has expired");
        map.put(-7, "The supplied auth token was invalid");
        map.put(-8, "The transaction had too many retries");
        map.put(-9, "The transaction was overridden by a subsequent set");
        map.put(-10, "The service is unavailable");
        map.put(-11, "User code called from the Firebase Database runloop threw an exception:\n");
        map.put(-24, "The operation could not be performed due to a network error");
        map.put(-25, "The write was canceled by the user.");
        map.put(-999, "An unknown error occurred");
        HashMap map2 = new HashMap();
        f89939e = map2;
        map2.put("datastale", -1);
        map2.put(YooMoneyAuth.KEY_FAILURE, -2);
        map2.put("permission_denied", -3);
        map2.put("disconnected", -4);
        map2.put("expired_token", -6);
        map2.put("invalid_token", -7);
        map2.put("maxretries", -8);
        map2.put("overriddenbyset", -9);
        map2.put("unavailable", -10);
        map2.put("network_error", -24);
        map2.put("write_canceled", -25);
    }

    private DatabaseError(int i3, String str) {
        this(i3, str, null);
    }

    private DatabaseError(int i3, String str, String str2) {
        this.f89940a = i3;
        this.f89941b = str;
        this.f89942c = str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: a */
    public static DatabaseError m83683a(int i3) {
        Map map = f89938d;
        if (map.containsKey(Integer.valueOf(i3))) {
            return new DatabaseError(i3, (String) map.get(Integer.valueOf(i3)), null);
        }
        throw new IllegalArgumentException("Invalid Firebase Database error code: " + i3);
    }

    /* JADX INFO: renamed from: b */
    public static DatabaseError m83684b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return new DatabaseError(-11, ((String) f89938d.get(-11)) + stringWriter.toString());
    }

    /* JADX INFO: renamed from: c */
    public static DatabaseError m83685c(String str) {
        return m83686d(str, null);
    }

    /* JADX INFO: renamed from: d */
    public static DatabaseError m83686d(String str, String str2) {
        return m83687e(str, str2, null);
    }

    /* JADX INFO: renamed from: e */
    public static DatabaseError m83687e(String str, String str2, String str3) {
        Integer num = (Integer) f89939e.get(str.toLowerCase(Locale.US));
        if (num == null) {
            num = -999;
        }
        if (str2 == null) {
            str2 = (String) f89938d.get(num);
        }
        return new DatabaseError(num.intValue(), str2, str3);
    }

    /* JADX INFO: renamed from: f */
    public int m83688f() {
        return this.f89940a;
    }

    /* JADX INFO: renamed from: g */
    public DatabaseException m83689g() {
        return new DatabaseException("Firebase Database error: " + this.f89941b);
    }

    public String toString() {
        return "DatabaseError: " + this.f89941b;
    }
}
