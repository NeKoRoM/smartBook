package com.bykv.p040vk.openvk.preload.geckox.utils;

import android.os.Process;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FileLock {

    /* JADX INFO: renamed from: a */
    private static final Map<String, Integer> f62886a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final int f62887b;

    /* JADX INFO: renamed from: c */
    private final String f62888c;

    static {
        System.loadLibrary("file_lock_pg");
    }

    private FileLock(String str, int i3) {
        this.f62888c = str;
        this.f62887b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static FileLock m56107a(String str) {
        try {
            int iM56111d = m56111d(str);
            nLockFile(iM56111d);
            return new FileLock(str, iM56111d);
        } catch (Exception e3) {
            throw new RuntimeException("lock failed, file:" + str + ", pid:" + Process.myPid() + " caused by:" + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static FileLock m56108a(String str, int i3) {
        try {
            int iM56111d = m56111d(str);
            nLockFileSegment(iM56111d, i3);
            return new FileLock(str, iM56111d);
        } catch (Exception e3) {
            throw new RuntimeException("lock segment failed, file:" + str + " caused by:" + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public static FileLock m56109b(String str) {
        try {
            int iM56111d = m56111d(str);
            if (nTryLock(iM56111d)) {
                return new FileLock(str, iM56111d);
            }
            return null;
        } catch (Exception e3) {
            throw new RuntimeException("try lock failed, file:" + str + " caused by:" + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public static FileLock m56110c(String str) throws Exception {
        try {
            int iM56111d = m56111d(str);
            if (nTryLock(iM56111d)) {
                return new FileLock(str, iM56111d);
            }
            new FileLock(str, iM56111d).m56113b();
            return null;
        } catch (Exception e3) {
            throw new RuntimeException("try lock failed, file:" + str + " caused by:" + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    private static int m56111d(String str) throws Exception {
        Integer numValueOf;
        Map<String, Integer> map = f62886a;
        synchronized (map) {
            try {
                numValueOf = map.get(str);
                if (numValueOf == null) {
                    new File(str).getParentFile().mkdirs();
                    numValueOf = Integer.valueOf(nGetFD(str));
                    map.put(str, numValueOf);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return numValueOf.intValue();
    }

    private static native int nGetFD(String str) throws Exception;

    private static native void nLockFile(int i3) throws Exception;

    private static native void nLockFileSegment(int i3, int i4) throws Exception;

    private static native void nRelease(int i3) throws Exception;

    private static native boolean nTryLock(int i3) throws Exception;

    private static native void nUnlockFile(int i3) throws Exception;

    /* JADX INFO: renamed from: a */
    public final void m56112a() {
        try {
            nUnlockFile(this.f62887b);
        } catch (Exception unused) {
            throw new RuntimeException("release lock failed，path:" + this.f62888c);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m56113b() {
        Integer numRemove;
        Map<String, Integer> map = f62886a;
        synchronized (map) {
            numRemove = map.remove(this.f62888c);
        }
        try {
            nRelease(numRemove.intValue());
        } catch (Exception e3) {
            throw new RuntimeException("release lock failed, file:" + this.f62888c + " caused by:" + e3.getMessage());
        }
    }
}
