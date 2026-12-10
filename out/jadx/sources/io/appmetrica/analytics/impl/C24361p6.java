package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p6 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24361p6 {

    /* JADX INFO: renamed from: a */
    public final C23894X9 f165513a;

    /* JADX INFO: renamed from: b */
    public final C24205j6 f165514b;

    /* JADX INFO: renamed from: c */
    public final Context f165515c;

    /* JADX INFO: renamed from: d */
    public final C23870W9 f165516d;

    public C24361p6(Context context) {
        this(context, new C23894X9(), new C24205j6(), C23870W9.m144695a(context));
    }

    public C24361p6(Context context, C23894X9 c23894x9, C24205j6 c24205j6, C23870W9 c23870w9) {
        this.f165515c = context;
        this.f165513a = c23894x9;
        this.f165514b = c24205j6;
        this.f165516d = c23870w9;
    }

    /* JADX INFO: renamed from: a */
    public final void m145657a(C23710Pg c23710Pg) {
        boolean zMkdir;
        C24468t9 c24468t9M144696a;
        PrintWriter printWriter;
        File crashesDirectory = FileUtils.getCrashesDirectory(this.f165515c);
        this.f165514b.getClass();
        if (crashesDirectory == null) {
            return;
        }
        try {
            try {
                if (crashesDirectory.exists()) {
                    if (!crashesDirectory.isDirectory()) {
                        if (!crashesDirectory.delete()) {
                            return;
                        } else {
                            zMkdir = crashesDirectory.mkdir();
                        }
                    }
                    C23755Re c23755Re = c23710Pg.f163721e.f164186a;
                    String str = c23755Re.f163793a.getAsInteger("PROCESS_CFG_PROCESS_ID") + "-" + c23755Re.f163793a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID");
                    c24468t9M144696a = this.f165516d.m144696a(str);
                    c24468t9M144696a.f165763a.lock();
                    c24468t9M144696a.f165764b.m144666a();
                    this.f165513a.getClass();
                    printWriter = new PrintWriter(new BufferedOutputStream(new FileOutputStream(new File(crashesDirectory, str))));
                    printWriter.write(new C24075eb(c23710Pg.f163717a, c23710Pg.f163721e, c23710Pg.f163720d).m145097k());
                    AbstractC24168hn.m145263a((Closeable) printWriter);
                    c24468t9M144696a.m145832c();
                    return;
                }
                zMkdir = crashesDirectory.mkdir();
                printWriter.write(new C24075eb(c23710Pg.f163717a, c23710Pg.f163721e, c23710Pg.f163720d).m145097k());
                AbstractC24168hn.m145263a((Closeable) printWriter);
                c24468t9M144696a.m145832c();
                return;
            } catch (Throwable unused) {
                AbstractC24168hn.m145263a((Closeable) printWriter);
                c24468t9M144696a.m145832c();
                return;
            }
            c24468t9M144696a.f165763a.lock();
            c24468t9M144696a.f165764b.m144666a();
            this.f165513a.getClass();
            printWriter = new PrintWriter(new BufferedOutputStream(new FileOutputStream(new File(crashesDirectory, str))));
        } catch (Throwable unused2) {
            printWriter = null;
        }
        if (!zMkdir) {
            return;
        }
        C23755Re c23755Re2 = c23710Pg.f163721e.f164186a;
        String str2 = c23755Re2.f163793a.getAsInteger("PROCESS_CFG_PROCESS_ID") + "-" + c23755Re2.f163793a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID");
        c24468t9M144696a = this.f165516d.m144696a(str2);
    }
}
