package org.slf4j.impl;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

/* JADX INFO: loaded from: classes4.dex */
class AndroidLoggerFactory implements ILoggerFactory {

    /* JADX INFO: renamed from: a */
    private final ConcurrentMap f187567a = new ConcurrentHashMap();

    AndroidLoggerFactory() {
    }

    /* JADX INFO: renamed from: b */
    private static String m165339b(String str) {
        int length = str.length();
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            int i3 = iLastIndexOf + 1;
            if (length - i3 <= 23) {
                return str.substring(i3);
            }
        }
        return '*' + str.substring(length - 22);
    }

    /* JADX INFO: renamed from: c */
    static String m165340c(String str) {
        if (str == null) {
            return "null";
        }
        int length = str.length();
        if (length <= 23) {
            return str;
        }
        StringBuilder sb = new StringBuilder(26);
        int i3 = 0;
        int length2 = 0;
        do {
            int iIndexOf = str.indexOf(46, i3);
            if (iIndexOf == -1) {
                int i4 = length - i3;
                if (length2 == 0 || length2 + i4 > 23) {
                    return m165339b(str);
                }
                sb.append((CharSequence) str, i3, length);
                return sb.toString();
            }
            sb.append(str.charAt(i3));
            if (iIndexOf - i3 > 1) {
                sb.append('*');
            }
            sb.append('.');
            i3 = iIndexOf + 1;
            length2 = sb.length();
        } while (length2 <= 23);
        return m165339b(str);
    }

    @Override // org.slf4j.ILoggerFactory
    /* JADX INFO: renamed from: a */
    public Logger mo165238a(String str) {
        String strM165340c = m165340c(str);
        Logger logger = (Logger) this.f187567a.get(strM165340c);
        if (logger != null) {
            return logger;
        }
        AndroidLoggerAdapter androidLoggerAdapter = new AndroidLoggerAdapter(strM165340c);
        Logger logger2 = (Logger) this.f187567a.putIfAbsent(strM165340c, androidLoggerAdapter);
        return logger2 == null ? androidLoggerAdapter : logger2;
    }
}
