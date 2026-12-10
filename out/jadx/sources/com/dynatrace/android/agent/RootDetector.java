package com.dynatrace.android.agent;

import android.os.Build;
import com.dynatrace.android.agent.util.Utility;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class RootDetector {

    /* JADX INFO: renamed from: a */
    private static final String f68527a = Global.f68522a + "RootDetector";

    /* JADX INFO: renamed from: b */
    private static final File f68528b = new File("/system/app/Superuser.apk");

    /* JADX INFO: renamed from: c */
    private static final String[] f68529c = {"/system/xbin/which", "su"};

    /* JADX INFO: renamed from: a */
    private static boolean m61050a() {
        try {
            Process processExec = Runtime.getRuntime().exec(f68529c);
            BufferedReader bufferedReader = null;
            try {
                ArrayList arrayList = new ArrayList();
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayList.add(line);
                    } catch (Exception e3) {
                        e = e3;
                        bufferedReader = bufferedReader2;
                        if (Global.f68523b) {
                            Utility.m61512u(f68527a, "unable to read response from 'which' command", e);
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                if (Global.f68523b) {
                                    Utility.m61512u(f68527a, "unable to close stream", e4);
                                }
                            }
                        }
                        return false;
                    }
                }
                return arrayList.size() > 0;
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m61051b() {
        try {
            return f68528b.exists();
        } catch (Exception e3) {
            if (!Global.f68523b) {
                return false;
            }
            Utility.m61512u(f68527a, f68528b.toString(), e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m61052c() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m61053d() {
        return m61052c() || m61051b() || m61050a();
    }
}
