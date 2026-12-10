package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.StringUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.applovin.impl.qg */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC4875qg {

    /* JADX INFO: renamed from: a */
    private static final AtomicReference f57559a = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public static String m50854a() {
        return "iabtechlab-Applovin";
    }

    /* JADX WARN: Code duplicated, block: B:53:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static String m50855a(C5018j c5018j) {
        InputStream inputStreamM52179a;
        String str = (String) f57559a.get();
        if (StringUtils.isValidString(str)) {
            return str;
        }
        URL urlM50856b = m50856b();
        BufferedReader bufferedReader = null;
        if (urlM50856b == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (((Boolean) c5018j.m52027a(C5097sj.f59102z)).booleanValue()) {
            try {
                InputStream inputStreamM52179a2 = c5018j.m51994A().m52179a(urlM50856b.toString(), (List) null, false, new C5154u2());
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamM52179a2));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                            sb.append("\n");
                        } catch (Throwable th) {
                            try {
                                bufferedReader2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        if (inputStreamM52179a2 != null) {
                            try {
                                inputStreamM52179a2.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                        }
                        throw th;
                    }
                    bufferedReader2.close();
                    if (inputStreamM52179a2 != null) {
                        inputStreamM52179a2.close();
                    }
                } catch (Throwable th4) {
                    if (inputStreamM52179a2 != null) {
                        inputStreamM52179a2.close();
                    }
                    throw th4;
                }
            } catch (Throwable th5) {
                c5018j.m52003I().m52229a("OpenMeasurementTestParameters", th5);
                c5018j.m51997D().m49517a("OpenMeasurementTestParameters", "getTestValidationJavaScriptContent", th5);
            }
        } else {
            try {
                inputStreamM52179a = c5018j.m51994A().m52179a(urlM50856b.toString(), (List) null, false, new C5154u2());
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(inputStreamM52179a));
                    while (true) {
                        try {
                            String line2 = bufferedReader3.readLine();
                            if (line2 == null) {
                                break;
                            }
                            sb.append(line2);
                            sb.append("\n");
                        } catch (Throwable unused) {
                            bufferedReader = bufferedReader3;
                            AbstractC5325yp.m54223a(inputStreamM52179a, c5018j);
                            AbstractC5325yp.m54223a(bufferedReader, c5018j);
                        }
                    }
                    AbstractC5325yp.m54223a(inputStreamM52179a, c5018j);
                    AbstractC5325yp.m54223a(bufferedReader3, c5018j);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                inputStreamM52179a = null;
            }
        }
        String string = sb.toString();
        f57559a.set(string);
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static URL m50856b() {
        try {
            return new URL("https://compliance.iabtechnologylab.com/compliance-js/omid-validation-verification-script-v1-APPLOVIN-01102024.js");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m50857c() {
        return "iabtechlab.com-omid";
    }
}
